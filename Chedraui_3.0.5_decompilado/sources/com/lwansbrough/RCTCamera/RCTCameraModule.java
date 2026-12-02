package com.lwansbrough.RCTCamera;

import android.content.ContentValues;
import android.hardware.Camera;
import android.media.CamcorderProfile;
import android.media.MediaActionSound;
import android.media.MediaRecorder;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.events.TouchesHelper;
import com.lwansbrough.RCTCamera.MutableImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

/* loaded from: classes2.dex */
public class RCTCameraModule extends ReactContextBaseJavaModule implements MediaRecorder.OnInfoListener, MediaRecorder.OnErrorListener, LifecycleEventListener {
    public static final int MEDIA_TYPE_IMAGE = 1;
    public static final int MEDIA_TYPE_VIDEO = 2;
    public static final int RCT_CAMERA_ASPECT_FILL = 0;
    public static final int RCT_CAMERA_ASPECT_FIT = 1;
    public static final int RCT_CAMERA_ASPECT_STRETCH = 2;
    public static final int RCT_CAMERA_CAPTURE_MODE_STILL = 0;
    public static final int RCT_CAMERA_CAPTURE_MODE_VIDEO = 1;
    public static final String RCT_CAMERA_CAPTURE_QUALITY_1080P = "1080p";
    public static final String RCT_CAMERA_CAPTURE_QUALITY_480P = "480p";
    public static final String RCT_CAMERA_CAPTURE_QUALITY_720P = "720p";
    public static final String RCT_CAMERA_CAPTURE_QUALITY_HIGH = "high";
    public static final String RCT_CAMERA_CAPTURE_QUALITY_LOW = "low";
    public static final String RCT_CAMERA_CAPTURE_QUALITY_MEDIUM = "medium";
    public static final String RCT_CAMERA_CAPTURE_QUALITY_PREVIEW = "preview";
    public static final int RCT_CAMERA_CAPTURE_TARGET_CAMERA_ROLL = 2;
    public static final int RCT_CAMERA_CAPTURE_TARGET_DISK = 1;
    public static final int RCT_CAMERA_CAPTURE_TARGET_MEMORY = 0;
    public static final int RCT_CAMERA_CAPTURE_TARGET_TEMP = 3;
    public static final int RCT_CAMERA_FLASH_MODE_AUTO = 2;
    public static final int RCT_CAMERA_FLASH_MODE_OFF = 0;
    public static final int RCT_CAMERA_FLASH_MODE_ON = 1;
    public static final int RCT_CAMERA_ORIENTATION_AUTO = Integer.MAX_VALUE;
    public static final int RCT_CAMERA_ORIENTATION_LANDSCAPE_LEFT = 1;
    public static final int RCT_CAMERA_ORIENTATION_LANDSCAPE_RIGHT = 3;
    public static final int RCT_CAMERA_ORIENTATION_PORTRAIT = 0;
    public static final int RCT_CAMERA_ORIENTATION_PORTRAIT_UPSIDE_DOWN = 2;
    public static final int RCT_CAMERA_TORCH_MODE_AUTO = 2;
    public static final int RCT_CAMERA_TORCH_MODE_OFF = 0;
    public static final int RCT_CAMERA_TORCH_MODE_ON = 1;
    public static final int RCT_CAMERA_TYPE_BACK = 2;
    public static final int RCT_CAMERA_TYPE_FRONT = 1;
    private static final String TAG = "RCTCameraModule";
    private static ReactApplicationContext _reactContext;
    private long MRStartTime;
    private RCTSensorOrientationChecker _sensorOrientationChecker;
    private Camera mCamera;
    private MediaRecorder mMediaRecorder;
    private ReadableMap mRecordingOptions;
    private Promise mRecordingPromise;
    private Boolean mSafeToCapture;
    private File mVideoFile;

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return TAG;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
    }

    public RCTCameraModule(ReactApplicationContext reactContext) {
        super(reactContext);
        this.mCamera = null;
        this.mRecordingPromise = null;
        this.mSafeToCapture = true;
        _reactContext = reactContext;
        this._sensorOrientationChecker = new RCTSensorOrientationChecker(reactContext);
        _reactContext.addLifecycleEventListener(this);
    }

    public static ReactApplicationContext getReactContextSingleton() {
        return _reactContext;
    }

    @Override // android.media.MediaRecorder.OnInfoListener
    public void onInfo(MediaRecorder mr, int what, int extra) {
        if ((what == 800 || what == 801) && this.mRecordingPromise != null) {
            releaseMediaRecorder();
        }
    }

    @Override // android.media.MediaRecorder.OnErrorListener
    public void onError(MediaRecorder mr, int what, int extra) {
        if (this.mRecordingPromise != null) {
            releaseMediaRecorder();
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    @Nullable
    public Map<String, Object> getConstants() {
        return Collections.unmodifiableMap(new HashMap<String, Object>() { // from class: com.lwansbrough.RCTCamera.RCTCameraModule.1
            {
                put("Aspect", getAspectConstants());
                put("BarCodeType", getBarCodeConstants());
                put("Type", getTypeConstants());
                put("CaptureQuality", getCaptureQualityConstants());
                put("CaptureMode", getCaptureModeConstants());
                put("CaptureTarget", getCaptureTargetConstants());
                put(ExifInterface.TAG_ORIENTATION, getOrientationConstants());
                put("FlashMode", getFlashModeConstants());
                put("TorchMode", getTorchModeConstants());
            }

            private Map<String, Object> getAspectConstants() {
                return Collections.unmodifiableMap(new HashMap<String, Object>() { // from class: com.lwansbrough.RCTCamera.RCTCameraModule.1.1
                    {
                        put("stretch", 2);
                        put("fit", 1);
                        put("fill", 0);
                    }
                });
            }

            private Map<String, Object> getBarCodeConstants() {
                return Collections.unmodifiableMap(new HashMap<String, Object>() { // from class: com.lwansbrough.RCTCamera.RCTCameraModule.1.2
                });
            }

            private Map<String, Object> getTypeConstants() {
                return Collections.unmodifiableMap(new HashMap<String, Object>() { // from class: com.lwansbrough.RCTCamera.RCTCameraModule.1.3
                    {
                        put("front", 1);
                        put("back", 2);
                    }
                });
            }

            private Map<String, Object> getCaptureQualityConstants() {
                return Collections.unmodifiableMap(new HashMap<String, Object>() { // from class: com.lwansbrough.RCTCamera.RCTCameraModule.1.4
                    {
                        put(RCTCameraModule.RCT_CAMERA_CAPTURE_QUALITY_LOW, RCTCameraModule.RCT_CAMERA_CAPTURE_QUALITY_LOW);
                        put("medium", "medium");
                        put(RCTCameraModule.RCT_CAMERA_CAPTURE_QUALITY_HIGH, RCTCameraModule.RCT_CAMERA_CAPTURE_QUALITY_HIGH);
                        put("photo", RCTCameraModule.RCT_CAMERA_CAPTURE_QUALITY_HIGH);
                        put(RCTCameraModule.RCT_CAMERA_CAPTURE_QUALITY_PREVIEW, RCTCameraModule.RCT_CAMERA_CAPTURE_QUALITY_PREVIEW);
                        put(RCTCameraModule.RCT_CAMERA_CAPTURE_QUALITY_480P, RCTCameraModule.RCT_CAMERA_CAPTURE_QUALITY_480P);
                        put(RCTCameraModule.RCT_CAMERA_CAPTURE_QUALITY_720P, RCTCameraModule.RCT_CAMERA_CAPTURE_QUALITY_720P);
                        put(RCTCameraModule.RCT_CAMERA_CAPTURE_QUALITY_1080P, RCTCameraModule.RCT_CAMERA_CAPTURE_QUALITY_1080P);
                    }
                });
            }

            private Map<String, Object> getCaptureModeConstants() {
                return Collections.unmodifiableMap(new HashMap<String, Object>() { // from class: com.lwansbrough.RCTCamera.RCTCameraModule.1.5
                    {
                        put("still", 0);
                        put("video", 1);
                    }
                });
            }

            private Map<String, Object> getCaptureTargetConstants() {
                return Collections.unmodifiableMap(new HashMap<String, Object>() { // from class: com.lwansbrough.RCTCamera.RCTCameraModule.1.6
                    {
                        put("memory", 0);
                        put("disk", 1);
                        put("cameraRoll", 2);
                        put("temp", 3);
                    }
                });
            }

            private Map<String, Object> getOrientationConstants() {
                return Collections.unmodifiableMap(new HashMap<String, Object>() { // from class: com.lwansbrough.RCTCamera.RCTCameraModule.1.7
                    {
                        put("auto", Integer.MAX_VALUE);
                        put("landscapeLeft", 1);
                        put("landscapeRight", 3);
                        put("portrait", 0);
                        put("portraitUpsideDown", 2);
                    }
                });
            }

            private Map<String, Object> getFlashModeConstants() {
                return Collections.unmodifiableMap(new HashMap<String, Object>() { // from class: com.lwansbrough.RCTCamera.RCTCameraModule.1.8
                    {
                        put("off", 0);
                        put(ViewProps.ON, 1);
                        put("auto", 2);
                    }
                });
            }

            private Map<String, Object> getTorchModeConstants() {
                return Collections.unmodifiableMap(new HashMap<String, Object>() { // from class: com.lwansbrough.RCTCamera.RCTCameraModule.1.9
                    {
                        put("off", 0);
                        put(ViewProps.ON, 1);
                        put("auto", 2);
                    }
                });
            }
        });
    }

    private Throwable prepareMediaRecorder(ReadableMap options, int deviceOrientation) {
        CamcorderProfile captureVideoQuality = RCTCamera.getInstance().setCaptureVideoQuality(options.getInt("type"), options.getString("quality"));
        if (captureVideoQuality == null) {
            return new RuntimeException("CamcorderProfile not found in prepareMediaRecorder.");
        }
        this.mCamera.unlock();
        MediaRecorder mediaRecorder = new MediaRecorder();
        this.mMediaRecorder = mediaRecorder;
        mediaRecorder.setOnInfoListener(this);
        this.mMediaRecorder.setOnErrorListener(this);
        this.mMediaRecorder.setCamera(this.mCamera);
        this.mMediaRecorder.setAudioSource(5);
        this.mMediaRecorder.setVideoSource(1);
        if (deviceOrientation == 0) {
            this.mMediaRecorder.setOrientationHint(90);
        } else if (deviceOrientation == 1) {
            this.mMediaRecorder.setOrientationHint(0);
        } else if (deviceOrientation == 2) {
            this.mMediaRecorder.setOrientationHint(270);
        } else if (deviceOrientation == 3) {
            this.mMediaRecorder.setOrientationHint(180);
        }
        captureVideoQuality.fileFormat = 2;
        this.mMediaRecorder.setProfile(captureVideoQuality);
        this.mVideoFile = null;
        int i = options.getInt(TouchesHelper.TARGET_KEY);
        if (i == 0) {
            this.mVideoFile = getTempMediaFile(2);
        } else if (i == 2) {
            this.mVideoFile = getOutputCameraRollFile(2);
        } else if (i == 3) {
            this.mVideoFile = getTempMediaFile(2);
        } else {
            this.mVideoFile = getOutputMediaFile(2);
        }
        File file = this.mVideoFile;
        if (file == null) {
            return new RuntimeException("Error while preparing output file in prepareMediaRecorder.");
        }
        this.mMediaRecorder.setOutputFile(file.getPath());
        if (options.hasKey("totalSeconds")) {
            this.mMediaRecorder.setMaxDuration(options.getInt("totalSeconds") * 1000);
        }
        if (options.hasKey("maxFileSize")) {
            this.mMediaRecorder.setMaxFileSize(options.getInt("maxFileSize"));
        }
        try {
            this.mMediaRecorder.prepare();
            return null;
        } catch (Exception e) {
            Log.e(TAG, "Media recorder prepare error.", e);
            releaseMediaRecorder();
            return e;
        }
    }

    private void record(final ReadableMap options, final Promise promise, final int deviceOrientation) {
        if (this.mRecordingPromise != null) {
            return;
        }
        Camera acquireCameraInstance = RCTCamera.getInstance().acquireCameraInstance(options.getInt("type"));
        this.mCamera = acquireCameraInstance;
        if (acquireCameraInstance == null) {
            promise.reject(new RuntimeException("No camera found."));
            return;
        }
        Throwable prepareMediaRecorder = prepareMediaRecorder(options, deviceOrientation);
        if (prepareMediaRecorder != null) {
            promise.reject(prepareMediaRecorder);
            return;
        }
        try {
            this.mMediaRecorder.start();
            this.MRStartTime = System.currentTimeMillis();
            this.mRecordingOptions = options;
            this.mRecordingPromise = promise;
        } catch (Exception e) {
            Log.e(TAG, "Media recorder start error.", e);
            promise.reject(e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0080, code lost:
    
        if (r4 != 3) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void releaseMediaRecorder() {
        long currentTimeMillis = System.currentTimeMillis() - this.MRStartTime;
        if (currentTimeMillis < 1500) {
            try {
                Thread.sleep(1500 - currentTimeMillis);
            } catch (InterruptedException e) {
                Log.e(TAG, "releaseMediaRecorder thread sleep error.", e);
            }
        }
        MediaRecorder mediaRecorder = this.mMediaRecorder;
        if (mediaRecorder != null) {
            try {
                mediaRecorder.stop();
            } catch (RuntimeException e2) {
                Log.e(TAG, "Media recorder stop error.", e2);
            }
            this.mMediaRecorder.reset();
            this.mMediaRecorder.release();
            this.mMediaRecorder = null;
        }
        Camera camera = this.mCamera;
        if (camera != null) {
            camera.lock();
        }
        if (this.mRecordingPromise == null) {
            return;
        }
        File file = new File(this.mVideoFile.getPath());
        if (!file.exists()) {
            this.mRecordingPromise.reject(new RuntimeException("There is nothing recorded."));
            this.mRecordingPromise = null;
            return;
        }
        file.setReadable(true, false);
        file.setWritable(true, false);
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        int i = this.mRecordingOptions.getInt(TouchesHelper.TARGET_KEY);
        if (i == 0) {
            writableNativeMap.putString("data", new String(convertFileToByteArray(this.mVideoFile), 2));
            this.mRecordingPromise.resolve(writableNativeMap);
            file.delete();
        } else {
            if (i != 1) {
                if (i == 2) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("_data", this.mVideoFile.getPath());
                    contentValues.put("title", this.mRecordingOptions.hasKey("title") ? this.mRecordingOptions.getString("title") : "video");
                    if (this.mRecordingOptions.hasKey("description")) {
                        contentValues.put("description", Boolean.valueOf(this.mRecordingOptions.hasKey("description")));
                    }
                    if (this.mRecordingOptions.hasKey("latitude")) {
                        contentValues.put("latitude", this.mRecordingOptions.getString("latitude"));
                    }
                    if (this.mRecordingOptions.hasKey("longitude")) {
                        contentValues.put("longitude", this.mRecordingOptions.getString("longitude"));
                    }
                    contentValues.put("mime_type", "video/mp4");
                    _reactContext.getContentResolver().insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValues);
                    addToMediaStore(this.mVideoFile.getAbsolutePath());
                    writableNativeMap.putString("path", Uri.fromFile(this.mVideoFile).toString());
                    this.mRecordingPromise.resolve(writableNativeMap);
                }
            }
            writableNativeMap.putString("path", Uri.fromFile(this.mVideoFile).toString());
            this.mRecordingPromise.resolve(writableNativeMap);
        }
        this.mRecordingPromise = null;
    }

    public static byte[] convertFileToByteArray(File f) {
        try {
            FileInputStream fileInputStream = new FileInputStream(f);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[8192];
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    return byteArrayOutputStream.toByteArray();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    @ReactMethod
    public void capture(final ReadableMap options, final Promise promise) {
        if (RCTCamera.getInstance() == null) {
            promise.reject("Camera is not ready yet.");
            return;
        }
        int i = options.hasKey("orientation") ? options.getInt("orientation") : RCTCamera.getInstance().getOrientation();
        if (i == Integer.MAX_VALUE) {
            this._sensorOrientationChecker.onResume();
            this._sensorOrientationChecker.registerOrientationListener(new RCTSensorOrientationListener() { // from class: com.lwansbrough.RCTCamera.RCTCameraModule.2
                @Override // com.lwansbrough.RCTCamera.RCTSensorOrientationListener
                public void orientationEvent() {
                    int orientation = RCTCameraModule.this._sensorOrientationChecker.getOrientation();
                    RCTCameraModule.this._sensorOrientationChecker.unregisterOrientationListener();
                    RCTCameraModule.this._sensorOrientationChecker.onPause();
                    RCTCameraModule.this.captureWithOrientation(options, promise, orientation);
                }
            });
        } else {
            captureWithOrientation(options, promise, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void captureWithOrientation(final ReadableMap options, final Promise promise, int deviceOrientation) {
        final Camera acquireCameraInstance = RCTCamera.getInstance().acquireCameraInstance(options.getInt("type"));
        if (acquireCameraInstance == null) {
            promise.reject("No camera found.");
            return;
        }
        if (options.getInt("mode") == 1) {
            record(options, promise, deviceOrientation);
            return;
        }
        RCTCamera.getInstance().setCaptureQuality(options.getInt("type"), options.getString("quality"));
        if (options.hasKey("playSoundOnCapture") && options.getBoolean("playSoundOnCapture")) {
            new MediaActionSound().play(0);
        }
        if (options.hasKey("quality")) {
            RCTCamera.getInstance().setCaptureQuality(options.getInt("type"), options.getString("quality"));
        }
        RCTCamera.getInstance().adjustCameraRotationToDeviceOrientation(options.getInt("type"), deviceOrientation);
        acquireCameraInstance.setPreviewCallback(null);
        Camera.PictureCallback pictureCallback = new Camera.PictureCallback() { // from class: com.lwansbrough.RCTCamera.RCTCameraModule.3
            @Override // android.hardware.Camera.PictureCallback
            public void onPictureTaken(final byte[] data, Camera camera) {
                camera.stopPreview();
                camera.startPreview();
                AsyncTask.execute(new Runnable() { // from class: com.lwansbrough.RCTCamera.RCTCameraModule.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        RCTCameraModule.this.processImage(new MutableImage(data), options, promise);
                    }
                });
                RCTCameraModule.this.mSafeToCapture = true;
            }
        };
        Camera.ShutterCallback shutterCallback = new Camera.ShutterCallback() { // from class: com.lwansbrough.RCTCamera.RCTCameraModule.4
            @Override // android.hardware.Camera.ShutterCallback
            public void onShutter() {
                try {
                    acquireCameraInstance.setPreviewCallback(null);
                    acquireCameraInstance.setPreviewTexture(null);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        };
        if (this.mSafeToCapture.booleanValue()) {
            try {
                acquireCameraInstance.takePicture(shutterCallback, null, pictureCallback);
                this.mSafeToCapture = false;
            } catch (RuntimeException e) {
                Log.e(TAG, "Couldn't capture photo.", e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void processImage(MutableImage mutableImage, ReadableMap options, Promise promise) {
        boolean z;
        boolean z2 = false;
        if (options.hasKey("fixOrientation") && options.getBoolean("fixOrientation")) {
            try {
                mutableImage.fixOrientation();
            } catch (MutableImage.ImageMutationFailedException e) {
                promise.reject("Error fixing orientation image", e);
            }
        }
        double width = mutableImage.getWidth() / mutableImage.getHeight();
        try {
            int i = options.getInt("type");
            double previewVisibleWidth = RCTCamera.getInstance().getPreviewVisibleWidth(i) / RCTCamera.getInstance().getPreviewVisibleHeight(i);
            z = ((previewVisibleWidth > 1.0d ? 1 : (previewVisibleWidth == 1.0d ? 0 : -1)) > 0) != ((width > 1.0d ? 1 : (width == 1.0d ? 0 : -1)) > 0);
            width = previewVisibleWidth;
        } catch (IllegalArgumentException unused) {
            z = false;
        }
        if (options.hasKey("cropToPreview") && options.getBoolean("cropToPreview")) {
            if (z) {
                width = 1.0d / width;
            }
            try {
                mutableImage.cropToPreview(width);
            } catch (IllegalArgumentException e2) {
                promise.reject("Error cropping image to preview", e2);
            }
        }
        if (options.hasKey("mirrorImage") && options.getBoolean("mirrorImage")) {
            z2 = true;
        }
        if (z2) {
            try {
                mutableImage.mirrorImage();
            } catch (MutableImage.ImageMutationFailedException e3) {
                promise.reject("Error mirroring image", e3);
            }
        }
        int i2 = options.hasKey("jpegQuality") ? options.getInt("jpegQuality") : 80;
        int height = z ? mutableImage.getHeight() : mutableImage.getWidth();
        int width2 = z ? mutableImage.getWidth() : mutableImage.getHeight();
        int i3 = options.getInt(TouchesHelper.TARGET_KEY);
        if (i3 == 0) {
            String base64 = mutableImage.toBase64(i2);
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putString("data", base64);
            writableNativeMap.putInt("width", height);
            writableNativeMap.putInt("height", width2);
            promise.resolve(writableNativeMap);
        } else if (i3 == 1) {
            File outputMediaFile = getOutputMediaFile(1);
            if (outputMediaFile == null) {
                promise.reject("Error creating media file.");
                return;
            }
            try {
                mutableImage.writeDataToFile(outputMediaFile, options, i2);
                resolveImage(outputMediaFile, height, width2, promise, false);
            } catch (IOException e4) {
                promise.reject("failed to save image file", e4);
            }
        } else if (i3 == 2) {
            File outputCameraRollFile = getOutputCameraRollFile(1);
            if (outputCameraRollFile == null) {
                promise.reject("Error creating media file.");
                return;
            }
            try {
                mutableImage.writeDataToFile(outputCameraRollFile, options, i2);
                addToMediaStore(outputCameraRollFile.getAbsolutePath());
                resolveImage(outputCameraRollFile, height, width2, promise, true);
            } catch (IOException e5) {
                e = e5;
                promise.reject("failed to save image file", e);
            } catch (NullPointerException e6) {
                e = e6;
                promise.reject("failed to save image file", e);
            }
        } else if (i3 == 3) {
            File tempMediaFile = getTempMediaFile(1);
            if (tempMediaFile == null) {
                promise.reject("Error creating media file.");
                return;
            }
            try {
                mutableImage.writeDataToFile(tempMediaFile, options, i2);
                resolveImage(tempMediaFile, height, width2, promise, false);
            } catch (IOException e7) {
                promise.reject("failed to save image file", e7);
            }
        }
    }

    @ReactMethod
    public void stopCapture(final Promise promise) {
        if (this.mRecordingPromise != null) {
            releaseMediaRecorder();
            promise.resolve("Finished recording.");
        } else {
            promise.resolve("Not recording.");
        }
    }

    @ReactMethod
    public void hasFlash(ReadableMap options, final Promise promise) {
        Camera acquireCameraInstance = RCTCamera.getInstance().acquireCameraInstance(options.getInt("type"));
        if (acquireCameraInstance == null) {
            promise.reject("No camera found.");
        } else {
            List<String> supportedFlashModes = acquireCameraInstance.getParameters().getSupportedFlashModes();
            promise.resolve(Boolean.valueOf((supportedFlashModes == null || supportedFlashModes.isEmpty()) ? false : true));
        }
    }

    @ReactMethod
    public void setZoom(ReadableMap options, int zoom) {
        Camera acquireCameraInstance;
        RCTCamera rCTCamera = RCTCamera.getInstance();
        if (rCTCamera == null || (acquireCameraInstance = rCTCamera.acquireCameraInstance(options.getInt("type"))) == null) {
            return;
        }
        Camera.Parameters parameters = acquireCameraInstance.getParameters();
        int maxZoom = parameters.getMaxZoom();
        if (!parameters.isZoomSupported() || zoom < 0 || zoom >= maxZoom) {
            return;
        }
        parameters.setZoom(zoom);
        try {
            acquireCameraInstance.setParameters(parameters);
        } catch (RuntimeException e) {
            Log.e(TAG, "setParameters failed", e);
        }
    }

    private File getOutputMediaFile(int type) {
        String str;
        if (type == 1) {
            str = Environment.DIRECTORY_PICTURES;
        } else if (type == 2) {
            str = Environment.DIRECTORY_MOVIES;
        } else {
            Log.e(TAG, "Unsupported media type:" + type);
            return null;
        }
        return getOutputFile(type, Environment.getExternalStoragePublicDirectory(str));
    }

    private File getOutputCameraRollFile(int type) {
        return getOutputFile(type, Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM));
    }

    private File getOutputFile(int type, File storageDir) {
        String format;
        if (!storageDir.exists() && !storageDir.mkdirs()) {
            Log.e(TAG, "failed to create directory:" + storageDir.getAbsolutePath());
            return null;
        }
        String format2 = String.format("%s", new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()));
        if (type == 1) {
            format = String.format("IMG_%s.jpg", format2);
        } else if (type == 2) {
            format = String.format("VID_%s.mp4", format2);
        } else {
            Log.e(TAG, "Unsupported media type:" + type);
            return null;
        }
        return new File(String.format("%s%s%s", storageDir.getPath(), File.separator, format));
    }

    private File getTempMediaFile(int type) {
        try {
            String format = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            File cacheDir = _reactContext.getCacheDir();
            if (type == 1) {
                return File.createTempFile("IMG_" + format, ".jpg", cacheDir);
            }
            if (type == 2) {
                return File.createTempFile("VID_" + format, ".mp4", cacheDir);
            }
            Log.e(TAG, "Unsupported media type:" + type);
            return null;
        } catch (Exception e) {
            Log.e(TAG, e.getMessage());
            return null;
        }
    }

    private void addToMediaStore(String path) {
        MediaScannerConnection.scanFile(_reactContext, new String[]{path}, null, null);
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        this.mSafeToCapture = true;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
        if (this.mRecordingPromise != null) {
            releaseMediaRecorder();
        }
    }

    private void resolveImage(final File imageFile, final int imgWidth, final int imgHeight, final Promise promise, boolean addToMediaStore) {
        final WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putString("path", Uri.fromFile(imageFile).toString());
        writableNativeMap.putInt("width", imgWidth);
        writableNativeMap.putInt("height", imgHeight);
        if (addToMediaStore) {
            MediaScannerConnection.scanFile(_reactContext, new String[]{imageFile.getAbsolutePath()}, null, new MediaScannerConnection.OnScanCompletedListener() { // from class: com.lwansbrough.RCTCamera.RCTCameraModule.5
                @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                public void onScanCompleted(String path, Uri uri) {
                    if (uri != null) {
                        writableNativeMap.putString("mediaUri", uri.toString());
                    }
                    promise.resolve(writableNativeMap);
                }
            });
        } else {
            promise.resolve(writableNativeMap);
        }
    }
}
