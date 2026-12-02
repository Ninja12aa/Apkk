package org.reactnative.facedetector;

import android.graphics.PointF;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.google.mlkit.vision.face.Face;
import com.google.mlkit.vision.face.FaceLandmark;

/* loaded from: classes3.dex */
public class FaceDetectorUtils {
    private static final String[] landmarkNames = {"bottomMouthPosition", "leftCheekPosition", "leftEarPosition", "leftEyePosition", "leftMouthPosition", "noseBasePosition", "rightCheekPosition", "rightEarPosition", "rightEyePosition", "rightMouthPosition"};

    public static double valueMirroredHorizontally(double elementX, int containerWidth, double scaleX) {
        return (containerWidth - (elementX / scaleX)) * scaleX;
    }

    public static WritableMap serializeFace(Face face) {
        return serializeFace(face, 1.0d, 1.0d, 0, 0, 0, 0);
    }

    public static WritableMap serializeFace(Face face, double scaleX, double scaleY, int width, int height, int paddingLeft, int paddingTop) {
        WritableMap createMap = Arguments.createMap();
        createMap.putInt("faceID", face.getTrackingId() != null ? face.getTrackingId().intValue() : 0);
        createMap.putDouble("rollAngle", face.getHeadEulerAngleZ());
        createMap.putDouble("yawAngle", face.getHeadEulerAngleY());
        if (face.getSmilingProbability() != null) {
            createMap.putDouble("smilingProbability", face.getSmilingProbability().floatValue());
        }
        if (face.getLeftEyeOpenProbability() != null) {
            createMap.putDouble("leftEyeOpenProbability", face.getLeftEyeOpenProbability().floatValue());
        }
        if (face.getRightEyeOpenProbability() != null) {
            createMap.putDouble("rightEyeOpenProbability", face.getRightEyeOpenProbability().floatValue());
        }
        int[] iArr = {0, 1, 3, 4, 5, 6, 7, 9, 10, 11};
        for (int i = 0; i < 10; i++) {
            FaceLandmark landmark = face.getLandmark(iArr[i]);
            if (landmark != null) {
                createMap.putMap(landmarkNames[i], mapFromPoint(landmark.getPosition(), scaleX, scaleY, width, height, paddingLeft, paddingTop));
            }
        }
        WritableMap createMap2 = Arguments.createMap();
        Float valueOf = Float.valueOf(face.getBoundingBox().exactCenterX() - (face.getBoundingBox().width() / 2));
        Float valueOf2 = Float.valueOf(face.getBoundingBox().exactCenterY() - (face.getBoundingBox().height() / 2));
        float f = width / 2;
        if (face.getBoundingBox().exactCenterX() < f) {
            valueOf = Float.valueOf(valueOf.floatValue() + (paddingLeft / 2));
        } else if (face.getBoundingBox().exactCenterX() > f) {
            valueOf = Float.valueOf(valueOf.floatValue() - (paddingLeft / 2));
        }
        float f2 = height / 2;
        if (face.getBoundingBox().exactCenterY() < f2) {
            valueOf2 = Float.valueOf(valueOf2.floatValue() + (paddingTop / 2));
        } else if (face.getBoundingBox().exactCenterY() > f2) {
            valueOf2 = Float.valueOf(valueOf2.floatValue() - (paddingTop / 2));
        }
        createMap2.putDouble("x", valueOf.floatValue() * scaleX);
        createMap2.putDouble("y", valueOf2.floatValue() * scaleY);
        WritableMap createMap3 = Arguments.createMap();
        createMap3.putDouble("width", face.getBoundingBox().width() * scaleX);
        createMap3.putDouble("height", face.getBoundingBox().height() * scaleY);
        WritableMap createMap4 = Arguments.createMap();
        createMap4.putMap("origin", createMap2);
        createMap4.putMap("size", createMap3);
        createMap.putMap("bounds", createMap4);
        return createMap;
    }

    public static WritableMap rotateFaceX(WritableMap face, int sourceWidth, double scaleX) {
        ReadableMap map = face.getMap("bounds");
        WritableMap positionTranslatedHorizontally = positionTranslatedHorizontally(positionMirroredHorizontally(map.getMap("origin"), sourceWidth, scaleX), -map.getMap("size").getDouble("width"));
        WritableMap createMap = Arguments.createMap();
        createMap.merge(map);
        createMap.putMap("origin", positionTranslatedHorizontally);
        for (String str : landmarkNames) {
            ReadableMap map2 = face.hasKey(str) ? face.getMap(str) : null;
            if (map2 != null) {
                face.putMap(str, positionMirroredHorizontally(map2, sourceWidth, scaleX));
            }
        }
        face.putMap("bounds", createMap);
        return face;
    }

    public static WritableMap changeAnglesDirection(WritableMap face) {
        face.putDouble("rollAngle", ((-face.getDouble("rollAngle")) + 360.0d) % 360.0d);
        face.putDouble("yawAngle", ((-face.getDouble("yawAngle")) + 360.0d) % 360.0d);
        return face;
    }

    public static WritableMap mapFromPoint(PointF point, double scaleX, double scaleY, int width, int height, int paddingLeft, int paddingTop) {
        WritableMap createMap = Arguments.createMap();
        Float valueOf = Float.valueOf(point.x);
        Float valueOf2 = Float.valueOf(point.y);
        float f = width / 2;
        if (point.x < f) {
            valueOf = Float.valueOf(valueOf.floatValue() + (paddingLeft / 2));
        } else if (point.x > f) {
            valueOf = Float.valueOf(valueOf.floatValue() - (paddingLeft / 2));
        }
        float f2 = height / 2;
        if (point.y < f2) {
            valueOf2 = Float.valueOf(valueOf2.floatValue() + (paddingTop / 2));
        } else if (point.y > f2) {
            valueOf2 = Float.valueOf(valueOf2.floatValue() - (paddingTop / 2));
        }
        createMap.putDouble("x", valueOf.floatValue() * scaleX);
        createMap.putDouble("y", valueOf2.floatValue() * scaleY);
        return createMap;
    }

    public static WritableMap positionTranslatedHorizontally(ReadableMap position, double translateX) {
        WritableMap createMap = Arguments.createMap();
        createMap.merge(position);
        createMap.putDouble("x", position.getDouble("x") + translateX);
        return createMap;
    }

    public static WritableMap positionMirroredHorizontally(ReadableMap position, int containerWidth, double scaleX) {
        WritableMap createMap = Arguments.createMap();
        createMap.merge(position);
        createMap.putDouble("x", valueMirroredHorizontally(position.getDouble("x"), containerWidth, scaleX));
        return createMap;
    }
}
