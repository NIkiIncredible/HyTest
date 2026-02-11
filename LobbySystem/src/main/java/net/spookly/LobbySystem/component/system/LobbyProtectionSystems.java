package net.spookly.LobbySystem.component.system;

import com.hypixel.hytale.component.*;
import com.hypixel.hytale.component.query.Query;
import com.hypixel.hytale.component.system.CancellableEcsEvent;
import com.hypixel.hytale.component.system.EntityEventSystem;
import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.server.core.event.events.ecs.BreakBlockEvent;
import com.hypixel.hytale.server.core.event.events.ecs.PlaceBlockEvent;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import java.util.logging.Level;
import javax.annotation.Nonnull;
import net.spookly.LobbySystem.LobbySystem;
import net.spookly.LobbySystem.command.BuildCommand;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public class LobbyProtectionSystems {

  private static final HytaleLogger logger = LobbySystem.getLOGGER();

  public static class BreakBlockSystem extends EntityEventSystem<EntityStore, BreakBlockEvent> {
    public BreakBlockSystem() {
      super(BreakBlockEvent.class);
    }

    @Override
    public void handle(
        int index,
        @Nonnull ArchetypeChunk<EntityStore> archetypeChunk,
        @Nonnull Store<EntityStore> store,
        @Nonnull CommandBuffer<EntityStore> commandBuffer,
        @Nonnull BreakBlockEvent event) {
      aaa(index, archetypeChunk, store, event);
    }

    @Override
    public Query<EntityStore> getQuery() {
      return Archetype.empty();
    }
  }

  public static class PlaceBlockSystem extends EntityEventSystem<EntityStore, PlaceBlockEvent> {
    public PlaceBlockSystem() {
      super(PlaceBlockEvent.class);
    }

    @Override
    public void handle(
        int index,
        @Nonnull ArchetypeChunk<EntityStore> archetypeChunk,
        @Nonnull Store<EntityStore> store,
        @Nonnull CommandBuffer<EntityStore> commandBuffer,
        @Nonnull PlaceBlockEvent event) {
      aaa(index, archetypeChunk, store, event);
    }

    @NullableDecl
    @Override
    public Query<EntityStore> getQuery() {
      return Archetype.empty();
    }
  }

  public static void aaa(
      int index,
      ArchetypeChunk<EntityStore> archetypeChunk,
      Store<EntityStore> store,
      CancellableEcsEvent event) {
    Ref<EntityStore> ref = archetypeChunk.getReferenceTo(index);
    if (!ref.isValid()) {
      return;
    }

    PlayerRef playerRef = store.getComponent(ref, PlayerRef.getComponentType());
    if (playerRef == null) {
      return;
    }

    if (!BuildCommand.playersInBuildMode.contains(playerRef)) {
      event.setCancelled(true);
    }
  }
}
