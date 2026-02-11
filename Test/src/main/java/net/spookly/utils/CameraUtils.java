package net.spookly.utils;

import com.hypixel.hytale.protocol.*;
import com.hypixel.hytale.protocol.packets.camera.SetServerCamera;
import com.hypixel.hytale.server.core.universe.PlayerRef;

public class CameraUtils {

  public static void setCameraToSidescroll(PlayerRef playerRef) {
    ServerCameraSettings cameraSettings = new ServerCameraSettings();
    cameraSettings.positionLerpSpeed = 0.2F;
    cameraSettings.rotationLerpSpeed = 0.2F;
    cameraSettings.distance = 15.0F;
    cameraSettings.displayCursor = true;
    cameraSettings.isFirstPerson = false;
    cameraSettings.movementForceRotationType = MovementForceRotationType.AttachedToHead;

    cameraSettings.movementMultiplier = new Vector3f(1.0F, 1.0F, 0.0F);
    cameraSettings.eyeOffset = true;
    cameraSettings.positionDistanceOffsetType = PositionDistanceOffsetType.DistanceOffset;
    cameraSettings.rotationType = RotationType.Custom;
    cameraSettings.mouseInputType = MouseInputType.LookAtPlane;
    cameraSettings.planeNormal = new Vector3f(0.0F, 0.0F, 1.0F);
    playerRef
        .getPacketHandler()
        .writeNoCache(new SetServerCamera(ClientCameraView.Custom, true, cameraSettings));
  }

  public static void setCameraToTopdown(PlayerRef playerRef) {
    ServerCameraSettings cameraSettings = new ServerCameraSettings();
    cameraSettings.positionLerpSpeed = 0.2F;
    cameraSettings.rotationLerpSpeed = 0.2F;
    cameraSettings.distance = 20.0F;
    cameraSettings.displayCursor = true;
    cameraSettings.isFirstPerson = false;
    cameraSettings.movementForceRotationType = MovementForceRotationType.Custom;
    cameraSettings.eyeOffset = true;
    cameraSettings.positionDistanceOffsetType = PositionDistanceOffsetType.DistanceOffset;
    cameraSettings.rotationType = RotationType.Custom;
    cameraSettings.rotation = new Direction(0.0F, (-(float) Math.PI / 2F), 0.0F);
    cameraSettings.mouseInputType = MouseInputType.LookAtPlane;
    cameraSettings.planeNormal = new Vector3f(0.0F, 1.0F, 0.0F);
    playerRef
        .getPacketHandler()
        .writeNoCache(new SetServerCamera(ClientCameraView.Custom, true, cameraSettings));
  }

  public static void setCamera(PlayerRef playerRef, ServerCameraSettings cameraSettings) {
    playerRef
        .getPacketHandler()
        .writeNoCache(new SetServerCamera(ClientCameraView.Custom, true, cameraSettings));
  }

  public static void resetCamera(PlayerRef playerRef) {
    playerRef
        .getPacketHandler()
        .writeNoCache(
            new SetServerCamera(ClientCameraView.Custom, false, (ServerCameraSettings) null));
  }
}
