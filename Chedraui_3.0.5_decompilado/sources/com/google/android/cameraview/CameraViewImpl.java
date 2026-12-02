package com.google.android.cameraview;

import android.graphics.SurfaceTexture;
import android.media.CamcorderProfile;
import android.os.Handler;
import android.view.View;
import com.facebook.react.bridge.ReadableMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.Set;
import java.util.SortedSet;

/* loaded from: classes.dex */
abstract class CameraViewImpl {
    protected final Handler mBgHandler;
    protected final Callback mCallback;
    protected final PreviewImpl mPreview;

    /* loaded from: classes.dex */
    interface Callback {
        void onCameraClosed();

        void onCameraOpened();

        void onFramePreview(byte[] data, int width, int height, int orientation);

        void onMountError();

        void onPictureTaken(byte[] data, int deviceOrientation, int softwareRotation);

        void onRecordingEnd();

        void onRecordingStart(String path, int videoOrientation, int deviceOrientation);

        void onVideoRecorded(String path, int videoOrientation, int deviceOrientation);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract AspectRatio getAspectRatio();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract boolean getAutoFocus();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract SortedSet<Size> getAvailablePictureSizes(AspectRatio ratio);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract String getCameraId();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract List<Properties> getCameraIds();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract int getCameraOrientation();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract float getExposureCompensation();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract int getFacing();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract int getFlash();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract float getFocusDepth();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract Size getPictureSize();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract boolean getPlaySoundOnCapture();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract boolean getPlaySoundOnRecord();

    public abstract Size getPreviewSize();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract boolean getScanning();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract Set<AspectRatio> getSupportedAspectRatios();

    public abstract ArrayList<int[]> getSupportedPreviewFpsRange();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract int getWhiteBalance();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract float getZoom();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract boolean isCameraOpened();

    public abstract void pausePreview();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void pauseRecording();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract boolean record(String path, int maxDuration, int maxFileSize, boolean recordAudio, CamcorderProfile profile, int orientation, int fps);

    public abstract void resumePreview();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void resumeRecording();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract boolean setAspectRatio(AspectRatio ratio);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void setAutoFocus(boolean autoFocus);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void setCameraId(String id);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void setDeviceOrientation(int deviceOrientation);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void setDisplayOrientation(int displayOrientation);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void setExposureCompensation(float exposure);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void setFacing(int facing);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void setFlash(int flash);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void setFocusArea(float x, float y);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void setFocusDepth(float value);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void setPictureSize(Size size);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void setPlaySoundOnCapture(boolean playSoundOnCapture);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void setPlaySoundOnRecord(boolean playSoundOnRecord);

    public abstract void setPreviewTexture(SurfaceTexture surfaceTexture);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void setScanning(boolean isScanning);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void setWhiteBalance(int whiteBalance);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void setZoom(float zoom);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract boolean start();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void stop();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void stopRecording();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void takePicture(ReadableMap options);

    /* JADX INFO: Access modifiers changed from: package-private */
    public CameraViewImpl(Callback callback, PreviewImpl preview, Handler bgHandler) {
        this.mCallback = callback;
        this.mPreview = preview;
        this.mBgHandler = bgHandler;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View getView() {
        return this.mPreview.getView();
    }
}
