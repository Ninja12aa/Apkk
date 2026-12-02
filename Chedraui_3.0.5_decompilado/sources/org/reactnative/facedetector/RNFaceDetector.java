package org.reactnative.facedetector;

import android.content.Context;
import android.util.Log;
import com.google.mlkit.vision.face.FaceDetection;
import com.google.mlkit.vision.face.FaceDetector;
import com.google.mlkit.vision.face.FaceDetectorOptions;

/* loaded from: classes3.dex */
public class RNFaceDetector {
    public static int ACCURATE_MODE = 2;
    public static int ALL_CLASSIFICATIONS = 2;
    public static int ALL_CONTOURS = 2;
    public static int ALL_LANDMARKS = 2;
    public static int FAST_MODE = 1;
    public static int NO_CLASSIFICATIONS = 1;
    public static int NO_CONTOURS = 1;
    public static int NO_LANDMARKS = 1;
    private FaceDetector mFaceDetector = null;
    private int mClassificationType = NO_CLASSIFICATIONS;
    private int mLandmarkType = NO_LANDMARKS;
    private float mMinFaceSize = 0.15f;
    private int mMode = FAST_MODE;
    private FaceDetectorOptions.Builder mBuilder = new FaceDetectorOptions.Builder().setPerformanceMode(this.mMode).setLandmarkMode(this.mLandmarkType).setClassificationMode(this.mClassificationType).setMinFaceSize(this.mMinFaceSize);

    public boolean isOperational() {
        return true;
    }

    public RNFaceDetector(Context context) {
    }

    public FaceDetector getDetector() {
        if (this.mFaceDetector == null) {
            createFaceDetector();
        }
        return this.mFaceDetector;
    }

    public void setClassificationType(int classificationType) {
        if (classificationType != this.mClassificationType) {
            release();
            this.mBuilder.setClassificationMode(classificationType);
            this.mClassificationType = classificationType;
        }
    }

    public void setLandmarkType(int landmarkType) {
        if (landmarkType != this.mLandmarkType) {
            release();
            this.mBuilder.setLandmarkMode(landmarkType);
            this.mLandmarkType = landmarkType;
        }
    }

    public void setMode(int mode) {
        if (mode != this.mMode) {
            release();
            this.mBuilder.setPerformanceMode(mode);
            this.mMode = mode;
        }
    }

    public void setTracking(boolean tracking) {
        release();
        if (tracking) {
            this.mBuilder.enableTracking();
        }
    }

    public void release() {
        FaceDetector faceDetector = this.mFaceDetector;
        if (faceDetector != null) {
            try {
                faceDetector.close();
            } catch (Exception unused) {
                Log.e("RNCamera", "Attempt to close FaceDetector failed");
            }
            this.mFaceDetector = null;
        }
    }

    private void createFaceDetector() {
        this.mFaceDetector = FaceDetection.getClient(this.mBuilder.build());
    }
}
