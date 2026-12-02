package org.reactnative.camera.tasks;

import com.facebook.react.bridge.WritableArray;
import org.reactnative.facedetector.RNFaceDetector;

/* loaded from: classes3.dex */
public interface FaceDetectorAsyncTaskDelegate {
    void onFaceDetectingTaskCompleted();

    void onFaceDetectionError(RNFaceDetector faceDetector);

    void onFacesDetected(WritableArray faces);
}
