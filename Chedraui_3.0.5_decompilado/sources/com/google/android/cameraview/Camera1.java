package com.google.android.cameraview;

import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.media.CamcorderProfile;
import android.media.MediaActionSound;
import android.media.MediaRecorder;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.view.SurfaceHolder;
import androidx.collection.SparseArrayCompat;
import androidx.core.app.NotificationManagerCompat;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ViewProps;
import com.google.android.cameraview.CameraViewImpl;
import com.google.android.cameraview.PreviewImpl;
import com.google.android.gms.auth.api.credentials.CredentialsApi;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;
import java.util.Set;
import java.util.SortedSet;
import java.util.concurrent.atomic.AtomicBoolean;
import org.reactnative.camera.utils.ObjectUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class Camera1 extends CameraViewImpl implements MediaRecorder.OnInfoListener, MediaRecorder.OnErrorListener, Camera.PreviewCallback {
    private static final String[] BROKEN_ROTATION_DEVICE_MODELS;
    private static final int DELAY_MILLIS_BEFORE_RESETTING_FOCUS = 3000;
    private static final SparseArrayCompat<String> FLASH_MODES;
    private static final int FOCUS_AREA_SIZE_DEFAULT = 300;
    private static final int FOCUS_METERING_AREA_WEIGHT_DEFAULT = 1000;
    private static final int INVALID_CAMERA_ID = -1;
    private static final SparseArrayCompat<String> WB_MODES;
    private String _mCameraId;
    private final AtomicBoolean isPictureCaptureInProgress;
    private AspectRatio mAspectRatio;
    private boolean mAutoFocus;
    Camera mCamera;
    private int mCameraId;
    private final Camera.CameraInfo mCameraInfo;
    private Camera.Parameters mCameraParameters;
    private int mDeviceOrientation;
    private int mDisplayOrientation;
    private float mExposure;
    private int mFacing;
    private int mFlash;
    private Handler mHandler;
    private boolean mIsPreviewActive;
    private final AtomicBoolean mIsRecording;
    private boolean mIsScanning;
    private MediaRecorder mMediaRecorder;
    private int mOrientation;
    private Size mPictureSize;
    private final SizeMap mPictureSizes;
    private Boolean mPlaySoundOnCapture;
    private Boolean mPlaySoundOnRecord;
    private final SizeMap mPreviewSizes;
    private SurfaceTexture mPreviewTexture;
    private boolean mShowingPreview;
    private String mVideoPath;
    private int mWhiteBalance;
    private float mZoom;
    private boolean mustUpdateSurface;
    MediaActionSound sound;
    private boolean surfaceWasDestroyed;

    private boolean isLandscape(int orientationDegrees) {
        return orientationDegrees == 90 || orientationDegrees == 270;
    }

    int displayOrientationToOrientationEnum(int rotation) {
        if (rotation == 90) {
            return 4;
        }
        if (rotation != 180) {
            return rotation != 270 ? 1 : 3;
        }
        return 2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.cameraview.CameraViewImpl
    public float getFocusDepth() {
        return 0.0f;
    }

    int orientationEnumToRotation(int orientation) {
        if (orientation == 2) {
            return 180;
        }
        if (orientation != 3) {
            return orientation != 4 ? 0 : 90;
        }
        return 270;
    }

    @Override // com.google.android.cameraview.CameraViewImpl
    public void setFocusDepth(float value) {
    }

    static {
        SparseArrayCompat<String> sparseArrayCompat = new SparseArrayCompat<>();
        FLASH_MODES = sparseArrayCompat;
        BROKEN_ROTATION_DEVICE_MODELS = new String[]{"SM-G532M", "SM-T813", "SM-T819", "SM-T307U", "SM-T713"};
        sparseArrayCompat.put(0, "off");
        sparseArrayCompat.put(1, ViewProps.ON);
        sparseArrayCompat.put(2, "torch");
        sparseArrayCompat.put(3, "auto");
        sparseArrayCompat.put(4, "red-eye");
        SparseArrayCompat<String> sparseArrayCompat2 = new SparseArrayCompat<>();
        WB_MODES = sparseArrayCompat2;
        sparseArrayCompat2.put(0, "auto");
        sparseArrayCompat2.put(1, "cloudy-daylight");
        sparseArrayCompat2.put(2, "daylight");
        sparseArrayCompat2.put(3, "shade");
        sparseArrayCompat2.put(4, "fluorescent");
        sparseArrayCompat2.put(5, "incandescent");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Camera1(CameraViewImpl.Callback callback, PreviewImpl preview, Handler bgHandler) {
        super(callback, preview, bgHandler);
        this.mHandler = new Handler();
        this._mCameraId = "";
        this.isPictureCaptureInProgress = new AtomicBoolean(false);
        this.sound = new MediaActionSound();
        this.mCameraInfo = new Camera.CameraInfo();
        this.mIsRecording = new AtomicBoolean(false);
        this.mPreviewSizes = new SizeMap();
        this.mIsPreviewActive = false;
        this.mShowingPreview = true;
        this.mPictureSizes = new SizeMap();
        this.mOrientation = 0;
        this.mPlaySoundOnCapture = false;
        this.mPlaySoundOnRecord = false;
        preview.setCallback(new PreviewImpl.Callback() { // from class: com.google.android.cameraview.Camera1.1
            @Override // com.google.android.cameraview.PreviewImpl.Callback
            public void onSurfaceChanged() {
                synchronized (Camera1.this) {
                    if (!Camera1.this.surfaceWasDestroyed) {
                        Camera1.this.updateSurface();
                    } else {
                        Camera1.this.mBgHandler.post(new Runnable() { // from class: com.google.android.cameraview.Camera1.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                Camera1.this.start();
                            }
                        });
                    }
                }
            }

            @Override // com.google.android.cameraview.PreviewImpl.Callback
            public void onSurfaceDestroyed() {
                Camera1.this.surfaceWasDestroyed = true;
                if (Camera1.this.mCamera != null) {
                    Camera1.this.mBgHandler.post(new Runnable() { // from class: com.google.android.cameraview.Camera1.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            Camera1.this.stop();
                        }
                    });
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateSurface() {
        if (this.mCamera != null) {
            if (!this.isPictureCaptureInProgress.get() && !this.mIsRecording.get()) {
                this.mBgHandler.post(new Runnable() { // from class: com.google.android.cameraview.Camera1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        synchronized (Camera1.this) {
                            if (Camera1.this.mCamera != null) {
                                Camera1.this.mustUpdateSurface = false;
                                Camera1.this.setUpPreview();
                                Camera1.this.adjustCameraParameters();
                                if (Camera1.this.mShowingPreview) {
                                    Camera1.this.startCameraPreview();
                                }
                            }
                        }
                    }
                });
            } else {
                this.mustUpdateSurface = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.cameraview.CameraViewImpl
    public boolean start() {
        synchronized (this) {
            chooseCamera();
            if (!openCamera()) {
                this.mCallback.onMountError();
                return true;
            }
            if (this.mPreview.isReady()) {
                setUpPreview();
                if (this.mShowingPreview) {
                    startCameraPreview();
                }
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.cameraview.CameraViewImpl
    public void stop() {
        synchronized (this) {
            MediaRecorder mediaRecorder = this.mMediaRecorder;
            if (mediaRecorder != null) {
                try {
                    mediaRecorder.stop();
                } catch (RuntimeException e) {
                    Log.e("CAMERA_1::", "mMediaRecorder.stop() failed", e);
                }
                try {
                    this.mMediaRecorder.reset();
                    this.mMediaRecorder.release();
                } catch (RuntimeException e2) {
                    Log.e("CAMERA_1::", "mMediaRecorder.release() failed", e2);
                }
                this.mMediaRecorder = null;
                if (this.mIsRecording.get()) {
                    this.mCallback.onRecordingEnd();
                    int displayOrientationToOrientationEnum = displayOrientationToOrientationEnum(this.mDeviceOrientation);
                    CameraViewImpl.Callback callback = this.mCallback;
                    String str = this.mVideoPath;
                    int i = this.mOrientation;
                    if (i == 0) {
                        i = displayOrientationToOrientationEnum;
                    }
                    callback.onVideoRecorded(str, i, displayOrientationToOrientationEnum);
                }
            }
            Camera camera = this.mCamera;
            if (camera != null) {
                this.mIsPreviewActive = false;
                try {
                    camera.stopPreview();
                    this.mCamera.setPreviewCallback(null);
                } catch (Exception e3) {
                    Log.e("CAMERA_1::", "stop preview cleanup failed", e3);
                }
            }
            releaseCamera();
        }
    }

    void setUpPreview() {
        try {
            this.surfaceWasDestroyed = false;
            Camera camera = this.mCamera;
            if (camera != null) {
                SurfaceTexture surfaceTexture = this.mPreviewTexture;
                if (surfaceTexture != null) {
                    camera.setPreviewTexture(surfaceTexture);
                    return;
                }
                if (this.mPreview.getOutputClass() == SurfaceHolder.class) {
                    boolean z = this.mIsPreviewActive && Build.VERSION.SDK_INT < 14;
                    if (z) {
                        this.mCamera.stopPreview();
                        this.mIsPreviewActive = false;
                    }
                    this.mCamera.setPreviewDisplay(this.mPreview.getSurfaceHolder());
                    if (z) {
                        startCameraPreview();
                        return;
                    }
                    return;
                }
                this.mCamera.setPreviewTexture((SurfaceTexture) this.mPreview.getSurfaceTexture());
            }
        } catch (Exception e) {
            Log.e("CAMERA_1::", "setUpPreview failed", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startCameraPreview() {
        Camera camera;
        if (this.mIsPreviewActive || (camera = this.mCamera) == null) {
            return;
        }
        try {
            this.mIsPreviewActive = true;
            camera.startPreview();
            if (this.mIsScanning) {
                this.mCamera.setPreviewCallback(this);
            }
        } catch (Exception e) {
            this.mIsPreviewActive = false;
            Log.e("CAMERA_1::", "startCameraPreview failed", e);
        }
    }

    @Override // com.google.android.cameraview.CameraViewImpl
    public void resumePreview() {
        this.mBgHandler.post(new Runnable() { // from class: com.google.android.cameraview.Camera1.3
            @Override // java.lang.Runnable
            public void run() {
                synchronized (this) {
                    Camera1.this.mShowingPreview = true;
                    Camera1.this.startCameraPreview();
                }
            }
        });
    }

    @Override // com.google.android.cameraview.CameraViewImpl
    public void pausePreview() {
        synchronized (this) {
            this.mIsPreviewActive = false;
            this.mShowingPreview = false;
            Camera camera = this.mCamera;
            if (camera != null) {
                camera.stopPreview();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.cameraview.CameraViewImpl
    public boolean isCameraOpened() {
        return this.mCamera != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.cameraview.CameraViewImpl
    public void setFacing(int facing) {
        if (this.mFacing == facing) {
            return;
        }
        this.mFacing = facing;
        this.mBgHandler.post(new Runnable() { // from class: com.google.android.cameraview.Camera1.4
            @Override // java.lang.Runnable
            public void run() {
                if (Camera1.this.isCameraOpened()) {
                    Camera1.this.stop();
                    Camera1.this.start();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.cameraview.CameraViewImpl
    public int getFacing() {
        return this.mFacing;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.cameraview.CameraViewImpl
    public void setCameraId(String id) {
        if (ObjectUtils.equals(this._mCameraId, id)) {
            return;
        }
        this._mCameraId = id;
        if (ObjectUtils.equals(id, String.valueOf(this.mCameraId))) {
            return;
        }
        this.mBgHandler.post(new Runnable() { // from class: com.google.android.cameraview.Camera1.5
            @Override // java.lang.Runnable
            public void run() {
                if (Camera1.this.isCameraOpened()) {
                    Camera1.this.stop();
                    Camera1.this.start();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.cameraview.CameraViewImpl
    public String getCameraId() {
        return this._mCameraId;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.cameraview.CameraViewImpl
    public Set<AspectRatio> getSupportedAspectRatios() {
        SizeMap sizeMap = this.mPreviewSizes;
        for (AspectRatio aspectRatio : sizeMap.ratios()) {
            if (this.mPictureSizes.sizes(aspectRatio) == null) {
                sizeMap.remove(aspectRatio);
            }
        }
        return sizeMap.ratios();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.cameraview.CameraViewImpl
    public List<Properties> getCameraIds() {
        ArrayList arrayList = new ArrayList();
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        int numberOfCameras = Camera.getNumberOfCameras();
        for (int i = 0; i < numberOfCameras; i++) {
            Properties properties = new Properties();
            Camera.getCameraInfo(i, cameraInfo);
            properties.put("id", String.valueOf(i));
            properties.put("type", String.valueOf(cameraInfo.facing));
            arrayList.add(properties);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.cameraview.CameraViewImpl
    public SortedSet<Size> getAvailablePictureSizes(AspectRatio ratio) {
        return this.mPictureSizes.sizes(ratio);
    }

    private Size getBestSizeMatch(int desiredWidth, int desiredHeight, SortedSet<Size> sizes) {
        if (sizes == null || sizes.isEmpty()) {
            return null;
        }
        Size last = sizes.last();
        if (desiredWidth == 0 || desiredHeight == 0) {
            return last;
        }
        for (Size size : sizes) {
            if (desiredWidth <= size.getWidth() && desiredHeight <= size.getHeight()) {
                return size;
            }
        }
        return last;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.cameraview.CameraViewImpl
    public void setPictureSize(Size size) {
        if (size == null && this.mPictureSize == null) {
            return;
        }
        if (size == null || !size.equals(this.mPictureSize)) {
            this.mPictureSize = size;
            if (isCameraOpened()) {
                this.mBgHandler.post(new Runnable() { // from class: com.google.android.cameraview.Camera1.6
                    @Override // java.lang.Runnable
                    public void run() {
                        synchronized (Camera1.this) {
                            if (Camera1.this.mCamera != null) {
                                Camera1.this.adjustCameraParameters();
                            }
                        }
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.cameraview.CameraViewImpl
    public Size getPictureSize() {
        return this.mPictureSize;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.cameraview.CameraViewImpl
    public boolean setAspectRatio(final AspectRatio ratio) {
        if (this.mAspectRatio == null || !isCameraOpened()) {
            this.mAspectRatio = ratio;
            return true;
        }
        if (this.mAspectRatio.equals(ratio)) {
            return false;
        }
        if (this.mPreviewSizes.sizes(ratio) == null) {
            Log.w("CAMERA_1::", "setAspectRatio received an unsupported value and will be ignored.");
            return false;
        }
        this.mAspectRatio = ratio;
        this.mBgHandler.post(new Runnable() { // from class: com.google.android.cameraview.Camera1.7
            @Override // java.lang.Runnable
            public void run() {
                synchronized (Camera1.this) {
                    if (Camera1.this.mCamera != null) {
                        Camera1.this.adjustCameraParameters();
                    }
                }
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.cameraview.CameraViewImpl
    public AspectRatio getAspectRatio() {
        return this.mAspectRatio;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.cameraview.CameraViewImpl
    public void setAutoFocus(boolean autoFocus) {
        if (this.mAutoFocus == autoFocus) {
            return;
        }
        synchronized (this) {
            if (setAutoFocusInternal(autoFocus)) {
                try {
                    Camera camera = this.mCamera;
                    if (camera != null) {
                        camera.setParameters(this.mCameraParameters);
                    }
                } catch (RuntimeException e) {
                    Log.e("CAMERA_1::", "setParameters failed", e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.cameraview.CameraViewImpl
    public boolean getAutoFocus() {
        if (!isCameraOpened()) {
            return this.mAutoFocus;
        }
        String focusMode = this.mCameraParameters.getFocusMode();
        return focusMode != null && focusMode.contains("continuous");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.cameraview.CameraViewImpl
    public void setFlash(int flash) {
        if (flash != this.mFlash && setFlashInternal(flash)) {
            try {
                Camera camera = this.mCamera;
                if (camera != null) {
                    camera.setParameters(this.mCameraParameters);
                }
            } catch (RuntimeException e) {
                Log.e("CAMERA_1::", "setParameters failed", e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.cameraview.CameraViewImpl
    public int getFlash() {
        return this.mFlash;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.cameraview.CameraViewImpl
    public float getExposureCompensation() {
        return this.mExposure;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.cameraview.CameraViewImpl
    public void setExposureCompensation(float exposure) {
        if (exposure != this.mExposure && setExposureInternal(exposure)) {
            try {
                Camera camera = this.mCamera;
                if (camera != null) {
                    camera.setParameters(this.mCameraParameters);
                }
            } catch (RuntimeException e) {
                Log.e("CAMERA_1::", "setParameters failed", e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.cameraview.CameraViewImpl
    public void setZoom(float zoom) {
        if (zoom != this.mZoom && setZoomInternal(zoom)) {
            try {
                Camera camera = this.mCamera;
                if (camera != null) {
                    camera.setParameters(this.mCameraParameters);
                }
            } catch (RuntimeException e) {
                Log.e("CAMERA_1::", "setParameters failed", e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.cameraview.CameraViewImpl
    public float getZoom() {
        return this.mZoom;
    }

    @Override // com.google.android.cameraview.CameraViewImpl
    public void setWhiteBalance(int whiteBalance) {
        if (whiteBalance != this.mWhiteBalance && setWhiteBalanceInternal(whiteBalance)) {
            try {
                Camera camera = this.mCamera;
                if (camera != null) {
                    camera.setParameters(this.mCameraParameters);
                }
            } catch (RuntimeException e) {
                Log.e("CAMERA_1::", "setParameters failed", e);
            }
        }
    }

    @Override // com.google.android.cameraview.CameraViewImpl
    public int getWhiteBalance() {
        return this.mWhiteBalance;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.cameraview.CameraViewImpl
    public void setScanning(boolean isScanning) {
        if (isScanning == this.mIsScanning) {
            return;
        }
        setScanningInternal(isScanning);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.cameraview.CameraViewImpl
    public boolean getScanning() {
        return this.mIsScanning;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.cameraview.CameraViewImpl
    public void takePicture(final ReadableMap options) {
        if (!isCameraOpened()) {
            throw new IllegalStateException("Camera is not ready. Call start() before takePicture().");
        }
        if (!this.mIsPreviewActive) {
            throw new IllegalStateException("Preview is paused - resume it before taking a picture.");
        }
        takePictureInternal(options);
    }

    boolean fallbackToSoftwareRotation() {
        return Arrays.asList(BROKEN_ROTATION_DEVICE_MODELS).contains(Build.MODEL);
    }

    void takePictureInternal(final ReadableMap options) {
        if (!this.mIsRecording.get() && this.isPictureCaptureInProgress.compareAndSet(false, true)) {
            try {
                if (options.hasKey("orientation") && options.getInt("orientation") != 0) {
                    int i = options.getInt("orientation");
                    this.mOrientation = i;
                    this.mCameraParameters.setRotation(calcCameraRotation(orientationEnumToRotation(i)));
                    try {
                        this.mCamera.setParameters(this.mCameraParameters);
                    } catch (RuntimeException e) {
                        Log.e("CAMERA_1::", "setParameters rotation failed", e);
                    }
                }
                final int calcCameraRotation = calcCameraRotation(orientationEnumToRotation(this.mOrientation));
                if (calcCameraRotation == 0 || !fallbackToSoftwareRotation()) {
                    calcCameraRotation = 0;
                } else {
                    this.mCameraParameters.setRotation(0);
                    try {
                        this.mCamera.setParameters(this.mCameraParameters);
                    } catch (RuntimeException e2) {
                        Log.e("CAMERA_1::", "setParameters 0 rotation failed", e2);
                    }
                }
                if (options.hasKey("quality")) {
                    this.mCameraParameters.setJpegQuality((int) (options.getDouble("quality") * 100.0d));
                    try {
                        this.mCamera.setParameters(this.mCameraParameters);
                    } catch (RuntimeException e3) {
                        Log.e("CAMERA_1::", "setParameters quality failed", e3);
                    }
                }
                this.mCamera.takePicture(null, null, null, new Camera.PictureCallback() { // from class: com.google.android.cameraview.Camera1.8
                    @Override // android.hardware.Camera.PictureCallback
                    public void onPictureTaken(byte[] data, Camera camera) {
                        if (Camera1.this.mPlaySoundOnCapture.booleanValue()) {
                            Camera1.this.sound.play(0);
                        }
                        synchronized (Camera1.this) {
                            if (Camera1.this.mCamera != null) {
                                if (options.hasKey("pauseAfterCapture") && !options.getBoolean("pauseAfterCapture")) {
                                    try {
                                        Camera1.this.mCamera.startPreview();
                                        Camera1.this.mIsPreviewActive = true;
                                        if (Camera1.this.mIsScanning) {
                                            Camera1.this.mCamera.setPreviewCallback(Camera1.this);
                                        }
                                    } catch (Exception e4) {
                                        Camera1.this.mIsPreviewActive = false;
                                        Camera1.this.mCamera.setPreviewCallback(null);
                                        Log.e("CAMERA_1::", "camera startPreview failed", e4);
                                    }
                                } else {
                                    try {
                                        Camera1.this.mCamera.stopPreview();
                                    } catch (Exception e5) {
                                        Log.e("CAMERA_1::", "camera stopPreview failed", e5);
                                    }
                                    Camera1.this.mIsPreviewActive = false;
                                    Camera1.this.mCamera.setPreviewCallback(null);
                                }
                            }
                        }
                        Camera1.this.isPictureCaptureInProgress.set(false);
                        Camera1.this.mOrientation = 0;
                        CameraViewImpl.Callback callback = Camera1.this.mCallback;
                        Camera1 camera1 = Camera1.this;
                        callback.onPictureTaken(data, camera1.displayOrientationToOrientationEnum(camera1.mDeviceOrientation), calcCameraRotation);
                        if (Camera1.this.mustUpdateSurface) {
                            Camera1.this.updateSurface();
                        }
                    }
                });
                return;
            } catch (Exception e4) {
                this.isPictureCaptureInProgress.set(false);
                throw e4;
            }
        }
        throw new IllegalStateException("Camera capture failed. Camera is already capturing.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.cameraview.CameraViewImpl
    public boolean record(String path, int maxDuration, int maxFileSize, boolean recordAudio, CamcorderProfile profile, int orientation, int fps) {
        if (!this.isPictureCaptureInProgress.get() && this.mIsRecording.compareAndSet(false, true)) {
            if (orientation != 0) {
                this.mOrientation = orientation;
            }
            try {
                setUpMediaRecorder(path, maxDuration, maxFileSize, recordAudio, profile, fps);
                this.mMediaRecorder.prepare();
                this.mMediaRecorder.start();
                try {
                    this.mCamera.setParameters(this.mCameraParameters);
                } catch (Exception e) {
                    Log.e("CAMERA_1::", "Record setParameters failed", e);
                }
                int displayOrientationToOrientationEnum = displayOrientationToOrientationEnum(this.mDeviceOrientation);
                CameraViewImpl.Callback callback = this.mCallback;
                int i = this.mOrientation;
                if (i == 0) {
                    i = displayOrientationToOrientationEnum;
                }
                callback.onRecordingStart(path, i, displayOrientationToOrientationEnum);
                if (this.mPlaySoundOnRecord.booleanValue()) {
                    this.sound.play(2);
                }
                return true;
            } catch (Exception e2) {
                this.mIsRecording.set(false);
                Log.e("CAMERA_1::", "Record start failed", e2);
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.cameraview.CameraViewImpl
    public void stopRecording() {
        if (this.mIsRecording.compareAndSet(true, false)) {
            stopMediaRecorder();
            Camera camera = this.mCamera;
            if (camera != null) {
                camera.lock();
            }
            if (this.mustUpdateSurface) {
                updateSurface();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.cameraview.CameraViewImpl
    public void pauseRecording() {
        pauseMediaRecorder();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.cameraview.CameraViewImpl
    public void resumeRecording() {
        resumeMediaRecorder();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.cameraview.CameraViewImpl
    public int getCameraOrientation() {
        return this.mCameraInfo.orientation;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.cameraview.CameraViewImpl
    public void setDisplayOrientation(final int displayOrientation) {
        synchronized (this) {
            if (this.mDisplayOrientation == displayOrientation) {
                return;
            }
            this.mDisplayOrientation = displayOrientation;
            if (isCameraOpened()) {
                boolean z = this.mIsPreviewActive && Build.VERSION.SDK_INT < 14;
                if (z) {
                    this.mCamera.stopPreview();
                    this.mIsPreviewActive = false;
                }
                try {
                    this.mCamera.setDisplayOrientation(calcDisplayOrientation(displayOrientation));
                } catch (RuntimeException e) {
                    Log.e("CAMERA_1::", "setDisplayOrientation failed", e);
                }
                if (z) {
                    startCameraPreview();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.cameraview.CameraViewImpl
    public void setDeviceOrientation(final int deviceOrientation) {
        synchronized (this) {
            if (this.mDeviceOrientation == deviceOrientation) {
                return;
            }
            this.mDeviceOrientation = deviceOrientation;
            if (isCameraOpened() && this.mOrientation == 0 && !this.mIsRecording.get() && !this.isPictureCaptureInProgress.get()) {
                try {
                    this.mCameraParameters.setRotation(calcCameraRotation(deviceOrientation));
                    this.mCamera.setParameters(this.mCameraParameters);
                } catch (RuntimeException e) {
                    Log.e("CAMERA_1::", "setParameters failed", e);
                }
            }
        }
    }

    @Override // com.google.android.cameraview.CameraViewImpl
    public void setPreviewTexture(final SurfaceTexture surfaceTexture) {
        this.mBgHandler.post(new Runnable() { // from class: com.google.android.cameraview.Camera1.9
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (Camera1.this.mCamera == null) {
                        Camera1.this.mPreviewTexture = surfaceTexture;
                        return;
                    }
                    Camera1.this.mCamera.stopPreview();
                    Camera1.this.mIsPreviewActive = false;
                    if (surfaceTexture == null) {
                        Camera1.this.mCamera.setPreviewTexture((SurfaceTexture) Camera1.this.mPreview.getSurfaceTexture());
                    } else {
                        Camera1.this.mCamera.setPreviewTexture(surfaceTexture);
                    }
                    Camera1.this.mPreviewTexture = surfaceTexture;
                    Camera1.this.startCameraPreview();
                } catch (IOException e) {
                    Log.e("CAMERA_1::", "setPreviewTexture failed", e);
                }
            }
        });
    }

    @Override // com.google.android.cameraview.CameraViewImpl
    public Size getPreviewSize() {
        Camera.Size previewSize = this.mCameraParameters.getPreviewSize();
        return new Size(previewSize.width, previewSize.height);
    }

    private void chooseCamera() {
        String str = this._mCameraId;
        if (str == null || str.isEmpty()) {
            try {
                int numberOfCameras = Camera.getNumberOfCameras();
                if (numberOfCameras == 0) {
                    this.mCameraId = -1;
                    Log.w("CAMERA_1::", "getNumberOfCameras returned 0. No camera available.");
                    return;
                }
                for (int i = 0; i < numberOfCameras; i++) {
                    Camera.getCameraInfo(i, this.mCameraInfo);
                    if (this.mCameraInfo.facing == this.mFacing) {
                        this.mCameraId = i;
                        return;
                    }
                }
                this.mCameraId = 0;
                Camera.getCameraInfo(0, this.mCameraInfo);
                return;
            } catch (Exception e) {
                Log.e("CAMERA_1::", "chooseCamera failed.", e);
                this.mCameraId = -1;
                return;
            }
        }
        try {
            int parseInt = Integer.parseInt(this._mCameraId);
            this.mCameraId = parseInt;
            Camera.getCameraInfo(parseInt, this.mCameraInfo);
        } catch (Exception unused) {
            this.mCameraId = -1;
        }
    }

    private boolean openCamera() {
        if (this.mCamera != null) {
            releaseCamera();
        }
        int i = this.mCameraId;
        if (i == -1) {
            return false;
        }
        try {
            try {
                Camera open = Camera.open(i);
                this.mCamera = open;
                this.mCameraParameters = open.getParameters();
                this.mPreviewSizes.clear();
                for (Camera.Size size : this.mCameraParameters.getSupportedPreviewSizes()) {
                    this.mPreviewSizes.add(new Size(size.width, size.height));
                }
                this.mPictureSizes.clear();
                for (Camera.Size size2 : this.mCameraParameters.getSupportedPictureSizes()) {
                    this.mPictureSizes.add(new Size(size2.width, size2.height));
                }
                for (AspectRatio aspectRatio : this.mPreviewSizes.ratios()) {
                    if (this.mPictureSizes.sizes(aspectRatio) == null) {
                        this.mPreviewSizes.remove(aspectRatio);
                    }
                }
                if (this.mAspectRatio == null) {
                    this.mAspectRatio = Constants.DEFAULT_ASPECT_RATIO;
                }
                adjustCameraParameters();
                this.mCamera.setDisplayOrientation(calcDisplayOrientation(this.mDisplayOrientation));
                this.mCallback.onCameraOpened();
                return true;
            } catch (RuntimeException unused) {
                return false;
            }
        } catch (RuntimeException unused2) {
            this.mCamera.release();
            this.mCamera = null;
            return false;
        }
    }

    private AspectRatio chooseAspectRatio() {
        Iterator<AspectRatio> it = this.mPreviewSizes.ratios().iterator();
        AspectRatio aspectRatio = null;
        while (it.hasNext()) {
            aspectRatio = it.next();
            if (aspectRatio.equals(Constants.DEFAULT_ASPECT_RATIO)) {
                break;
            }
        }
        return aspectRatio;
    }

    void adjustCameraParameters() {
        Size bestSizeMatch;
        SortedSet<Size> sizes = this.mPreviewSizes.sizes(this.mAspectRatio);
        if (sizes == null) {
            Log.w("CAMERA_1::", "adjustCameraParameters received an unsupported aspect ratio value and will be ignored.");
            AspectRatio chooseAspectRatio = chooseAspectRatio();
            this.mAspectRatio = chooseAspectRatio;
            sizes = this.mPreviewSizes.sizes(chooseAspectRatio);
        }
        Size chooseOptimalSize = chooseOptimalSize(sizes);
        Size size = this.mPictureSize;
        if (size != null) {
            bestSizeMatch = getBestSizeMatch(size.getWidth(), this.mPictureSize.getHeight(), this.mPictureSizes.sizes(this.mAspectRatio));
        } else {
            bestSizeMatch = getBestSizeMatch(0, 0, this.mPictureSizes.sizes(this.mAspectRatio));
        }
        boolean z = this.mIsPreviewActive;
        if (z) {
            this.mCamera.stopPreview();
            this.mIsPreviewActive = false;
        }
        this.mCameraParameters.setPreviewSize(chooseOptimalSize.getWidth(), chooseOptimalSize.getHeight());
        this.mCameraParameters.setPictureSize(bestSizeMatch.getWidth(), bestSizeMatch.getHeight());
        this.mCameraParameters.setJpegThumbnailSize(0, 0);
        int i = this.mOrientation;
        if (i != 0) {
            this.mCameraParameters.setRotation(calcCameraRotation(orientationEnumToRotation(i)));
        } else {
            this.mCameraParameters.setRotation(calcCameraRotation(this.mDeviceOrientation));
        }
        setAutoFocusInternal(this.mAutoFocus);
        setFlashInternal(this.mFlash);
        setExposureInternal(this.mExposure);
        setAspectRatio(this.mAspectRatio);
        setZoomInternal(this.mZoom);
        setWhiteBalanceInternal(this.mWhiteBalance);
        setScanningInternal(this.mIsScanning);
        setPlaySoundInternal(this.mPlaySoundOnCapture.booleanValue());
        try {
            this.mCamera.setParameters(this.mCameraParameters);
        } catch (RuntimeException e) {
            Log.e("CAMERA_1::", "setParameters failed", e);
        }
        if (z) {
            startCameraPreview();
        }
    }

    private Size chooseOptimalSize(SortedSet<Size> sizes) {
        if (!this.mPreview.isReady()) {
            return sizes.first();
        }
        int width = this.mPreview.getWidth();
        int height = this.mPreview.getHeight();
        if (isLandscape(this.mDisplayOrientation)) {
            height = width;
            width = height;
        }
        Size size = null;
        Iterator<Size> it = sizes.iterator();
        while (it.hasNext()) {
            size = it.next();
            if (width <= size.getWidth() && height <= size.getHeight()) {
                break;
            }
        }
        return size;
    }

    private void releaseCamera() {
        Camera camera = this.mCamera;
        if (camera != null) {
            camera.release();
            this.mCamera = null;
            this.mCallback.onCameraClosed();
            this.isPictureCaptureInProgress.set(false);
            this.mIsRecording.set(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.cameraview.CameraViewImpl
    public void setFocusArea(final float x, final float y) {
        this.mBgHandler.post(new Runnable() { // from class: com.google.android.cameraview.Camera1.10
            @Override // java.lang.Runnable
            public void run() {
                synchronized (Camera1.this) {
                    if (Camera1.this.mCamera != null) {
                        Camera.Parameters parameters = Camera1.this.mCameraParameters;
                        if (parameters == null) {
                            return;
                        }
                        String focusMode = parameters.getFocusMode();
                        Rect calculateFocusArea = Camera1.this.calculateFocusArea(x, y);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new Camera.Area(calculateFocusArea, 1000));
                        if (parameters.getMaxNumFocusAreas() != 0 && focusMode != null && (focusMode.equals("auto") || focusMode.equals("macro") || focusMode.equals("continuous-picture") || focusMode.equals("continuous-video"))) {
                            parameters.setFocusMode("auto");
                            parameters.setFocusAreas(arrayList);
                            if (parameters.getMaxNumMeteringAreas() > 0) {
                                parameters.setMeteringAreas(arrayList);
                            }
                            if (!parameters.getSupportedFocusModes().contains("auto")) {
                                return;
                            }
                            try {
                                Camera1.this.mCamera.setParameters(parameters);
                            } catch (RuntimeException e) {
                                Log.e("CAMERA_1::", "setParameters failed", e);
                            }
                            try {
                                Camera1.this.mCamera.autoFocus(new Camera.AutoFocusCallback() { // from class: com.google.android.cameraview.Camera1.10.1
                                    @Override // android.hardware.Camera.AutoFocusCallback
                                    public void onAutoFocus(boolean success, Camera camera) {
                                    }
                                });
                            } catch (RuntimeException e2) {
                                Log.e("CAMERA_1::", "autoFocus failed", e2);
                            }
                        } else if (parameters.getMaxNumMeteringAreas() > 0) {
                            if (!parameters.getSupportedFocusModes().contains("auto")) {
                                return;
                            }
                            parameters.setFocusMode("auto");
                            parameters.setFocusAreas(arrayList);
                            parameters.setMeteringAreas(arrayList);
                            try {
                                Camera1.this.mCamera.setParameters(parameters);
                            } catch (RuntimeException e3) {
                                Log.e("CAMERA_1::", "setParameters failed", e3);
                            }
                            try {
                                Camera1.this.mCamera.autoFocus(new Camera.AutoFocusCallback() { // from class: com.google.android.cameraview.Camera1.10.2
                                    @Override // android.hardware.Camera.AutoFocusCallback
                                    public void onAutoFocus(boolean success, Camera camera) {
                                    }
                                });
                            } catch (RuntimeException e4) {
                                Log.e("CAMERA_1::", "autoFocus failed", e4);
                            }
                        } else {
                            try {
                                Camera1.this.mCamera.autoFocus(new Camera.AutoFocusCallback() { // from class: com.google.android.cameraview.Camera1.10.3
                                    @Override // android.hardware.Camera.AutoFocusCallback
                                    public void onAutoFocus(boolean success, Camera camera) {
                                    }
                                });
                            } catch (RuntimeException e5) {
                                Log.e("CAMERA_1::", "autoFocus failed", e5);
                            }
                        }
                    }
                }
            }
        });
    }

    private void resetFocus(final boolean success, final Camera camera) {
        this.mHandler.removeCallbacksAndMessages(null);
        this.mHandler.postDelayed(new Runnable() { // from class: com.google.android.cameraview.Camera1.11
            @Override // java.lang.Runnable
            public void run() {
                if (Camera1.this.mCamera != null) {
                    Camera1.this.mCamera.cancelAutoFocus();
                    Camera.Parameters parameters = Camera1.this.mCameraParameters;
                    if (parameters == null) {
                        return;
                    }
                    if (parameters.getFocusMode() != "continuous-picture") {
                        parameters.setFocusMode("continuous-picture");
                        parameters.setFocusAreas(null);
                        parameters.setMeteringAreas(null);
                        try {
                            Camera1.this.mCamera.setParameters(parameters);
                        } catch (RuntimeException e) {
                            Log.e("CAMERA_1::", "setParameters failed", e);
                        }
                    }
                    Camera1.this.mCamera.cancelAutoFocus();
                }
            }
        }, 3000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect calculateFocusArea(float x, float y) {
        int i = (int) (x * 2000.0f);
        int i2 = (int) (y * 2000.0f);
        int i3 = i - 150;
        int i4 = i2 - 150;
        int i5 = i + 150;
        int i6 = i2 + 150;
        if (i3 < 0) {
            i3 = 0;
        }
        if (i5 > 2000) {
            i5 = CredentialsApi.CREDENTIAL_PICKER_REQUEST_CODE;
        }
        if (i4 < 0) {
            i4 = 0;
        }
        if (i6 > 2000) {
            i6 = CredentialsApi.CREDENTIAL_PICKER_REQUEST_CODE;
        }
        return new Rect(i3 + NotificationManagerCompat.IMPORTANCE_UNSPECIFIED, i4 + NotificationManagerCompat.IMPORTANCE_UNSPECIFIED, i5 + NotificationManagerCompat.IMPORTANCE_UNSPECIFIED, i6 + NotificationManagerCompat.IMPORTANCE_UNSPECIFIED);
    }

    private int calcDisplayOrientation(int screenOrientationDegrees) {
        if (this.mCameraInfo.facing == 1) {
            return (360 - ((this.mCameraInfo.orientation + screenOrientationDegrees) % 360)) % 360;
        }
        return ((this.mCameraInfo.orientation - screenOrientationDegrees) + 360) % 360;
    }

    private int calcCameraRotation(int screenOrientationDegrees) {
        if (this.mCameraInfo.facing == 0) {
            return (this.mCameraInfo.orientation + screenOrientationDegrees) % 360;
        }
        return ((this.mCameraInfo.orientation + screenOrientationDegrees) + (isLandscape(screenOrientationDegrees) ? 180 : 0)) % 360;
    }

    private boolean setAutoFocusInternal(boolean autoFocus) {
        this.mAutoFocus = autoFocus;
        if (!isCameraOpened()) {
            return false;
        }
        List<String> supportedFocusModes = this.mCameraParameters.getSupportedFocusModes();
        if (autoFocus && supportedFocusModes.contains("continuous-picture")) {
            this.mCameraParameters.setFocusMode("continuous-picture");
            return true;
        }
        if (this.mIsScanning && supportedFocusModes.contains("macro")) {
            this.mCameraParameters.setFocusMode("macro");
            return true;
        }
        if (supportedFocusModes.contains("fixed")) {
            this.mCameraParameters.setFocusMode("fixed");
            return true;
        }
        if (supportedFocusModes.contains("infinity")) {
            this.mCameraParameters.setFocusMode("infinity");
            return true;
        }
        this.mCameraParameters.setFocusMode(supportedFocusModes.get(0));
        return true;
    }

    private boolean setFlashInternal(int flash) {
        if (isCameraOpened()) {
            List<String> supportedFlashModes = this.mCameraParameters.getSupportedFlashModes();
            SparseArrayCompat<String> sparseArrayCompat = FLASH_MODES;
            String str = sparseArrayCompat.get(flash);
            if (supportedFlashModes == null) {
                return false;
            }
            if (supportedFlashModes.contains(str)) {
                this.mCameraParameters.setFlashMode(str);
                this.mFlash = flash;
                return true;
            }
            if (supportedFlashModes.contains(sparseArrayCompat.get(this.mFlash))) {
                return false;
            }
            this.mCameraParameters.setFlashMode("off");
            return true;
        }
        this.mFlash = flash;
        return false;
    }

    private boolean setExposureInternal(float exposure) {
        int minExposureCompensation;
        int maxExposureCompensation;
        this.mExposure = exposure;
        int i = 0;
        if (!isCameraOpened() || (minExposureCompensation = this.mCameraParameters.getMinExposureCompensation()) == (maxExposureCompensation = this.mCameraParameters.getMaxExposureCompensation())) {
            return false;
        }
        float f = this.mExposure;
        if (f >= 0.0f && f <= 1.0f) {
            i = ((int) (f * (maxExposureCompensation - minExposureCompensation))) + minExposureCompensation;
        }
        this.mCameraParameters.setExposureCompensation(i);
        return true;
    }

    private boolean setZoomInternal(float zoom) {
        if (isCameraOpened() && this.mCameraParameters.isZoomSupported()) {
            this.mCameraParameters.setZoom((int) (this.mCameraParameters.getMaxZoom() * zoom));
            this.mZoom = zoom;
            return true;
        }
        this.mZoom = zoom;
        return false;
    }

    private boolean setWhiteBalanceInternal(int whiteBalance) {
        this.mWhiteBalance = whiteBalance;
        if (!isCameraOpened()) {
            return false;
        }
        List<String> supportedWhiteBalance = this.mCameraParameters.getSupportedWhiteBalance();
        SparseArrayCompat<String> sparseArrayCompat = WB_MODES;
        String str = sparseArrayCompat.get(whiteBalance);
        if (supportedWhiteBalance != null && supportedWhiteBalance.contains(str)) {
            this.mCameraParameters.setWhiteBalance(str);
            return true;
        }
        String str2 = sparseArrayCompat.get(this.mWhiteBalance);
        if (supportedWhiteBalance != null && supportedWhiteBalance.contains(str2)) {
            return false;
        }
        this.mCameraParameters.setWhiteBalance("auto");
        return true;
    }

    private void setScanningInternal(boolean isScanning) {
        this.mIsScanning = isScanning;
        if (isCameraOpened()) {
            if (this.mIsScanning) {
                this.mCamera.setPreviewCallback(this);
            } else {
                this.mCamera.setPreviewCallback(null);
            }
        }
    }

    private void setPlaySoundInternal(boolean playSoundOnCapture) {
        this.mPlaySoundOnCapture = Boolean.valueOf(playSoundOnCapture);
        Camera camera = this.mCamera;
        if (camera != null) {
            try {
                if (camera.enableShutterSound(false)) {
                    return;
                }
                this.mPlaySoundOnCapture = false;
            } catch (Exception e) {
                Log.e("CAMERA_1::", "setPlaySoundInternal failed", e);
                this.mPlaySoundOnCapture = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.cameraview.CameraViewImpl
    public void setPlaySoundOnCapture(boolean playSoundOnCapture) {
        if (playSoundOnCapture == this.mPlaySoundOnCapture.booleanValue()) {
            return;
        }
        setPlaySoundInternal(playSoundOnCapture);
    }

    @Override // com.google.android.cameraview.CameraViewImpl
    public boolean getPlaySoundOnCapture() {
        return this.mPlaySoundOnCapture.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.cameraview.CameraViewImpl
    public void setPlaySoundOnRecord(boolean playSoundOnRecord) {
        this.mPlaySoundOnRecord = Boolean.valueOf(playSoundOnRecord);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.cameraview.CameraViewImpl
    public boolean getPlaySoundOnRecord() {
        return this.mPlaySoundOnRecord.booleanValue();
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] data, Camera camera) {
        Camera.Size previewSize = this.mCameraParameters.getPreviewSize();
        this.mCallback.onFramePreview(data, previewSize.width, previewSize.height, this.mDeviceOrientation);
    }

    private void setUpMediaRecorder(String path, int maxDuration, int maxFileSize, boolean recordAudio, CamcorderProfile profile, int fps) {
        CamcorderProfile camcorderProfile;
        this.mMediaRecorder = new MediaRecorder();
        this.mCamera.unlock();
        this.mMediaRecorder.setCamera(this.mCamera);
        this.mMediaRecorder.setVideoSource(1);
        if (recordAudio) {
            this.mMediaRecorder.setAudioSource(5);
        }
        this.mMediaRecorder.setOutputFile(path);
        this.mVideoPath = path;
        if (CamcorderProfile.hasProfile(this.mCameraId, profile.quality)) {
            camcorderProfile = CamcorderProfile.get(this.mCameraId, profile.quality);
        } else {
            camcorderProfile = CamcorderProfile.get(this.mCameraId, 1);
        }
        camcorderProfile.videoBitRate = profile.videoBitRate;
        setCamcorderProfile(camcorderProfile, recordAudio, fps);
        MediaRecorder mediaRecorder = this.mMediaRecorder;
        int i = this.mOrientation;
        mediaRecorder.setOrientationHint(calcCameraRotation(i != 0 ? orientationEnumToRotation(i) : this.mDeviceOrientation));
        if (maxDuration != -1) {
            this.mMediaRecorder.setMaxDuration(maxDuration);
        }
        if (maxFileSize != -1) {
            this.mMediaRecorder.setMaxFileSize(maxFileSize);
        }
        this.mMediaRecorder.setOnInfoListener(this);
        this.mMediaRecorder.setOnErrorListener(this);
    }

    private void stopMediaRecorder() {
        synchronized (this) {
            MediaRecorder mediaRecorder = this.mMediaRecorder;
            if (mediaRecorder != null) {
                try {
                    mediaRecorder.stop();
                } catch (RuntimeException e) {
                    Log.e("CAMERA_1::", "stopMediaRecorder stop failed", e);
                }
                try {
                    this.mMediaRecorder.reset();
                    this.mMediaRecorder.release();
                } catch (RuntimeException e2) {
                    Log.e("CAMERA_1::", "stopMediaRecorder reset failed", e2);
                }
                this.mMediaRecorder = null;
            }
            this.mCallback.onRecordingEnd();
            if (this.mPlaySoundOnRecord.booleanValue()) {
                this.sound.play(3);
            }
            int displayOrientationToOrientationEnum = displayOrientationToOrientationEnum(this.mDeviceOrientation);
            if (this.mVideoPath != null && new File(this.mVideoPath).exists()) {
                CameraViewImpl.Callback callback = this.mCallback;
                String str = this.mVideoPath;
                int i = this.mOrientation;
                if (i == 0) {
                    i = displayOrientationToOrientationEnum;
                }
                callback.onVideoRecorded(str, i, displayOrientationToOrientationEnum);
                this.mVideoPath = null;
                return;
            }
            CameraViewImpl.Callback callback2 = this.mCallback;
            int i2 = this.mOrientation;
            if (i2 == 0) {
                i2 = displayOrientationToOrientationEnum;
            }
            callback2.onVideoRecorded(null, i2, displayOrientationToOrientationEnum);
        }
    }

    private void pauseMediaRecorder() {
        if (Build.VERSION.SDK_INT >= 24) {
            this.mMediaRecorder.pause();
        }
    }

    private void resumeMediaRecorder() {
        if (Build.VERSION.SDK_INT >= 24) {
            this.mMediaRecorder.resume();
        }
    }

    @Override // com.google.android.cameraview.CameraViewImpl
    public ArrayList<int[]> getSupportedPreviewFpsRange() {
        return (ArrayList) this.mCameraParameters.getSupportedPreviewFpsRange();
    }

    private boolean isCompatibleWithDevice(int fps) {
        boolean z;
        int i = fps * 1000;
        Iterator<int[]> it = getSupportedPreviewFpsRange().iterator();
        do {
            z = false;
            if (it.hasNext()) {
                int[] next = it.next();
                boolean z2 = i >= next[0] && i <= next[1];
                boolean z3 = i > 0;
                if (z2 && z3) {
                    z = true;
                }
            } else {
                Log.w("CAMERA_1::", "fps (framePerSecond) received an unsupported value and will be ignored.");
                return false;
            }
        } while (!z);
        return true;
    }

    private void setCamcorderProfile(CamcorderProfile profile, boolean recordAudio, int fps) {
        if (!isCompatibleWithDevice(fps)) {
            fps = profile.videoFrameRate;
        }
        this.mMediaRecorder.setOutputFormat(profile.fileFormat);
        this.mMediaRecorder.setVideoFrameRate(fps);
        this.mMediaRecorder.setVideoSize(profile.videoFrameWidth, profile.videoFrameHeight);
        this.mMediaRecorder.setVideoEncodingBitRate(profile.videoBitRate);
        this.mMediaRecorder.setVideoEncoder(profile.videoCodec);
        if (recordAudio) {
            this.mMediaRecorder.setAudioEncodingBitRate(profile.audioBitRate);
            this.mMediaRecorder.setAudioChannels(profile.audioChannels);
            this.mMediaRecorder.setAudioSamplingRate(profile.audioSampleRate);
            this.mMediaRecorder.setAudioEncoder(profile.audioCodec);
        }
    }

    @Override // android.media.MediaRecorder.OnInfoListener
    public void onInfo(MediaRecorder mr, int what, int extra) {
        if (what == 800 || what == 801) {
            stopRecording();
        }
    }

    @Override // android.media.MediaRecorder.OnErrorListener
    public void onError(MediaRecorder mr, int what, int extra) {
        stopRecording();
    }
}
