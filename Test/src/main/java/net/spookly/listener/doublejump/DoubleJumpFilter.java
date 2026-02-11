package net.spookly.listener.doublejump;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.math.vector.Vector3d;
import com.hypixel.hytale.protocol.*;
import com.hypixel.hytale.protocol.packets.entities.ChangeVelocity;
import com.hypixel.hytale.protocol.packets.player.ClientMovement;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.asset.type.soundevent.config.SoundEvent;
import com.hypixel.hytale.server.core.entity.entities.player.movement.MovementManager;
import com.hypixel.hytale.server.core.entity.movement.MovementStatesComponent;
import com.hypixel.hytale.server.core.io.adapter.PlayerPacketFilter;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.SoundUtil;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import java.awt.*;
import java.awt.Color;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import javax.annotation.Nonnull;
import net.spookly.Main;

public final class DoubleJumpFilter implements PlayerPacketFilter {
  private static final float DEFAULT_DOUBLE_JUMP_FORCE = 11.8F;
  private static final boolean DEBUG = true;

  private final ConcurrentHashMap<UUID, JumpState> states = new ConcurrentHashMap<>();

  @Override
  public boolean test(@Nonnull PlayerRef playerRef, @Nonnull Packet packet) {
    if (!(packet instanceof ClientMovement movement)) {
      return false;
    }

    if (movement.movementStates == null) {
      return false;
    }
    MovementStates movementState = movement.movementStates;

    if (movementState.sprinting && movementState.jumping) {
      playerRef.sendMessage(Message.raw("Sprint jumping!").color(Color.RED));
      applyBoost(playerRef, movement);
    }
    return false; // do NOT cancel movement packets
  }

  public void clear(@Nonnull PlayerRef playerRef) {
    states.remove(playerRef.getUuid());
  }

  private void applyBoost(@Nonnull PlayerRef playerRef, @Nonnull ClientMovement state) {
    Ref<EntityStore> ref = playerRef.getReference();
    if (ref == null || !ref.isValid()) {
      if (DEBUG) {
        Main.getLOGGER()
            .at(Level.INFO)
            .log("[DoubleJump] no valid entity ref for %s", playerRef.getUsername());
      }
      return;
    }

    Store<EntityStore> store = ref.getStore();
    World world = store.getExternalData().getWorld();
    world.execute(
        () -> {
          MovementManager mm = store.getComponent(ref, MovementManager.getComponentType());
          int index = SoundEvent.getAssetMap().getIndex("SFX_Daggers_T1_Pounce_Locale");
          Vector3d soundPosition = playerRef.getTransform().getPosition();
          float jumpForce =
              (mm != null && mm.getSettings() != null)
                  ? mm.getSettings().jumpForce
                  : DEFAULT_DOUBLE_JUMP_FORCE;

          double addY = Math.max(0.0, jumpForce);
          playerRef
              .getPacketHandler()
              .writeNoCache(
                  new ChangeVelocity(0.0F, (float) addY, 0.0F, ChangeVelocityType.Add, null));

          SoundUtil.playSoundEvent3dToPlayer(
              playerRef.getReference(), index, SoundCategory.Ambient, soundPosition, store);
          // codex resume 019c39fb-7ef4-7963-adf3-fc479b4bf605
          if (DEBUG) {
            playerRef.sendMessage(Message.raw("Jump boost applied!").color(Color.GREEN));
          }
        });
  }

  private void maybeQueueGroundCheck(
      @Nonnull PlayerRef playerRef, @Nonnull JumpState state, long nowMs) {
    if (state.groundCheckQueued || nowMs - state.lastGroundCheckMs < 50) {
      return;
    }
    state.groundCheckQueued = true;
    Ref<EntityStore> ref = playerRef.getReference();
    if (ref == null || !ref.isValid()) {
      state.groundCheckQueued = false;
      return;
    }
    Store<EntityStore> store = ref.getStore();
    World world = store.getExternalData().getWorld();
    world.execute(
        () -> {
          try {
            MovementStatesComponent comp =
                store.getComponent(ref, MovementStatesComponent.getComponentType());
            if (comp != null) {
              state.serverOnGround = comp.getMovementStates().onGround;
              state.lastGroundCheckMs = System.currentTimeMillis();
            }
          } finally {
            state.groundCheckQueued = false;
          }
        });
  }

  private static final class JumpState {
    private boolean held;
    private boolean used;
    private int airTicks;
    private double lastClientVelocityY;
    private MovementStates lastMovementStates;
    private volatile boolean serverOnGround;
    private volatile boolean groundCheckQueued;
    private volatile long lastGroundCheckMs;
    private long groundedSinceMs;
    private long lastGroundedMs;
  }
}
