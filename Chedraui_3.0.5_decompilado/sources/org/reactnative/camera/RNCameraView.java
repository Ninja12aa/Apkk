package org.reactnative.camera;

import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.media.CamcorderProfile;
import android.os.AsyncTask;
import android.os.Build;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.ThemedReactContext;
import com.google.android.cameraview.CameraView;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.MultiFormatReader;
import com.google.zxing.Result;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.reactnative.barcodedetector.RNBarcodeDetector;
import org.reactnative.camera.tasks.BarCodeScannerAsyncTask;
import org.reactnative.camera.tasks.BarCodeScannerAsyncTaskDelegate;
import org.reactnative.camera.tasks.BarcodeDetectorAsyncTask;
import org.reactnative.camera.tasks.BarcodeDetectorAsyncTaskDelegate;
import org.reactnative.camera.tasks.FaceDetectorAsyncTask;
import org.reactnative.camera.tasks.FaceDetectorAsyncTaskDelegate;
import org.reactnative.camera.tasks.PictureSavedDelegate;
import org.reactnative.camera.tasks.ResolveTakenPictureAsyncTask;
import org.reactnative.camera.tasks.TextRecognizerAsyncTask;
import org.reactnative.camera.tasks.TextRecognizerAsyncTaskDelegate;
import org.reactnative.camera.utils.RNFileUtils;
import org.reactnative.facedetector.RNFaceDetector;

/* loaded from: classes3.dex */
public class RNCameraView extends CameraView implements LifecycleEventListener, BarCodeScannerAsyncTaskDelegate, FaceDetectorAsyncTaskDelegate, BarcodeDetectorAsyncTaskDelegate, TextRecognizerAsyncTaskDelegate, PictureSavedDelegate {
    public volatile boolean barCodeScannerTaskLock;
    public volatile boolean faceDetectorTaskLock;
    public volatile boolean googleBarcodeDetectorTaskLock;
    private boolean invertImageData;
    private List<String> mBarCodeTypes;
    private int mCameraViewHeight;
    private int mCameraViewWidth;
    private boolean mDetectedImageInEvent;
    private int mFaceDetectionClassifications;
    private int mFaceDetectionLandmarks;
    private RNFaceDetector mFaceDetector;
    private int mFaceDetectorMode;
    private GestureDetector mGestureDetector;
    private RNBarcodeDetector mGoogleBarcodeDetector;
    private int mGoogleVisionBarCodeMode;
    private int mGoogleVisionBarCodeType;
    private boolean mIsNew;
    private boolean mIsPaused;
    private Boolean mIsRecording;
    private Boolean mIsRecordingInterrupted;
    private boolean mLimitScanArea;
    private MultiFormatReader mMultiFormatReader;
    private int mPaddingX;
    private int mPaddingY;
    private Map<Promise, File> mPictureTakenDirectories;
    private Map<Promise, ReadableMap> mPictureTakenOptions;
    private Queue<Promise> mPictureTakenPromises;
    private ScaleGestureDetector mScaleGestureDetector;
    private float mScanAreaHeight;
    private float mScanAreaWidth;
    private float mScanAreaX;
    private float mScanAreaY;
    private boolean mShouldDetectFaces;
    private boolean mShouldDetectTouches;
    private boolean mShouldGoogleDetectBarcodes;
    private boolean mShouldRecognizeText;
    private boolean mShouldScanBarCodes;
    private ThemedReactContext mThemedReactContext;
    private boolean mTrackingEnabled;
    private boolean mUseNativeZoom;
    private Promise mVideoRecordedPromise;
    private GestureDetector.SimpleOnGestureListener onGestureListener;
    private ScaleGestureDetector.OnScaleGestureListener onScaleGestureListener;
    public volatile boolean textRecognizerTaskLock;

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
    }

    public RNCameraView(ThemedReactContext themedReactContext) {
        super(themedReactContext, true);
        this.mPictureTakenPromises = new ConcurrentLinkedQueue();
        this.mPictureTakenOptions = new ConcurrentHashMap();
        this.mPictureTakenDirectories = new ConcurrentHashMap();
        this.mBarCodeTypes = null;
        this.mDetectedImageInEvent = false;
        this.mIsPaused = false;
        this.mIsNew = true;
        this.invertImageData = false;
        this.mIsRecording = false;
        this.mIsRecordingInterrupted = false;
        this.mUseNativeZoom = false;
        this.barCodeScannerTaskLock = false;
        this.faceDetectorTaskLock = false;
        this.googleBarcodeDetectorTaskLock = false;
        this.textRecognizerTaskLock = false;
        this.mShouldDetectFaces = false;
        this.mShouldGoogleDetectBarcodes = false;
        this.mShouldScanBarCodes = false;
        this.mShouldRecognizeText = false;
        this.mShouldDetectTouches = false;
        this.mFaceDetectorMode = RNFaceDetector.FAST_MODE;
        this.mFaceDetectionLandmarks = RNFaceDetector.NO_LANDMARKS;
        this.mFaceDetectionClassifications = RNFaceDetector.NO_CLASSIFICATIONS;
        this.mGoogleVisionBarCodeType = RNBarcodeDetector.ALL_FORMATS;
        this.mGoogleVisionBarCodeMode = RNBarcodeDetector.NORMAL_MODE;
        this.mTrackingEnabled = true;
        this.mLimitScanArea = false;
        this.mScanAreaX = 0.0f;
        this.mScanAreaY = 0.0f;
        this.mScanAreaWidth = 0.0f;
        this.mScanAreaHeight = 0.0f;
        this.mCameraViewWidth = 0;
        this.mCameraViewHeight = 0;
        this.onGestureListener = new GestureDetector.SimpleOnGestureListener() { // from class: org.reactnative.camera.RNCameraView.6
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onSingleTapUp(MotionEvent e) {
                RNCameraView rNCameraView = RNCameraView.this;
                RNCameraViewHelper.emitTouchEvent(rNCameraView, false, rNCameraView.scalePosition(e.getX()), RNCameraView.this.scalePosition(e.getY()));
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent e) {
                RNCameraView rNCameraView = RNCameraView.this;
                RNCameraViewHelper.emitTouchEvent(rNCameraView, true, rNCameraView.scalePosition(e.getX()), RNCameraView.this.scalePosition(e.getY()));
                return true;
            }
        };
        this.onScaleGestureListener = new ScaleGestureDetector.OnScaleGestureListener() { // from class: org.reactnative.camera.RNCameraView.7
            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
                RNCameraView.this.onZoom(scaleGestureDetector.getScaleFactor());
                return true;
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
                RNCameraView.this.onZoom(scaleGestureDetector.getScaleFactor());
                return true;
            }
        };
        this.mThemedReactContext = themedReactContext;
        themedReactContext.addLifecycleEventListener(this);
        addCallback(new CameraView.Callback() { // from class: org.reactnative.camera.RNCameraView.1
            @Override // com.google.android.cameraview.CameraView.Callback
            public void onCameraOpened(CameraView cameraView) {
                RNCameraViewHelper.emitCameraReadyEvent(cameraView);
            }

            @Override // com.google.android.cameraview.CameraView.Callback
            public void onMountError(CameraView cameraView) {
                RNCameraViewHelper.emitMountErrorEvent(cameraView, "Camera view threw an error - component could not be rendered.");
            }

            @Override // com.google.android.cameraview.CameraView.Callback
            public void onPictureTaken(CameraView cameraView, final byte[] data, int deviceOrientation, int softwareRotation) {
                Promise promise = (Promise) RNCameraView.this.mPictureTakenPromises.poll();
                ReadableMap readableMap = (ReadableMap) RNCameraView.this.mPictureTakenOptions.remove(promise);
                if (readableMap.hasKey("fastMode") && readableMap.getBoolean("fastMode")) {
                    promise.resolve(null);
                }
                File file = (File) RNCameraView.this.mPictureTakenDirectories.remove(promise);
                if (Build.VERSION.SDK_INT >= 11) {
                    new ResolveTakenPictureAsyncTask(data, promise, readableMap, file, deviceOrientation, softwareRotation, RNCameraView.this).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
                } else {
                    new ResolveTakenPictureAsyncTask(data, promise, readableMap, file, deviceOrientation, softwareRotation, RNCameraView.this).execute(new Void[0]);
                }
                RNCameraViewHelper.emitPictureTakenEvent(cameraView);
            }

            @Override // com.google.android.cameraview.CameraView.Callback
            public void onRecordingStart(CameraView cameraView, String path, int videoOrientation, int deviceOrientation) {
                WritableMap createMap = Arguments.createMap();
                createMap.putInt("videoOrientation", videoOrientation);
                createMap.putInt("deviceOrientation", deviceOrientation);
                createMap.putString("uri", RNFileUtils.uriFromFile(new File(path)).toString());
                RNCameraViewHelper.emitRecordingStartEvent(cameraView, createMap);
            }

            @Override // com.google.android.cameraview.CameraView.Callback
            public void onRecordingEnd(CameraView cameraView) {
                RNCameraViewHelper.emitRecordingEndEvent(cameraView);
            }

            @Override // com.google.android.cameraview.CameraView.Callback
            public void onVideoRecorded(CameraView cameraView, String path, int videoOrientation, int deviceOrientation) {
                if (RNCameraView.this.mVideoRecordedPromise != null) {
                    if (path == null) {
                        RNCameraView.this.mVideoRecordedPromise.reject("E_RECORDING", "Couldn't stop recording - there is none in progress");
                    } else {
                        WritableMap createMap = Arguments.createMap();
                        createMap.putBoolean("isRecordingInterrupted", RNCameraView.this.mIsRecordingInterrupted.booleanValue());
                        createMap.putInt("videoOrientation", videoOrientation);
                        createMap.putInt("deviceOrientation", deviceOrientation);
                        createMap.putString("uri", RNFileUtils.uriFromFile(new File(path)).toString());
                        RNCameraView.this.mVideoRecordedPromise.resolve(createMap);
                    }
                    RNCameraView.this.mIsRecording = false;
                    RNCameraView.this.mIsRecordingInterrupted = false;
                    RNCameraView.this.mVideoRecordedPromise = null;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.cameraview.CameraView.Callback
            public void onFramePreview(CameraView cameraView, byte[] data, int width, int height, int rotation) {
                int correctCameraRotation = RNCameraViewHelper.getCorrectCameraRotation(rotation, RNCameraView.this.getFacing(), RNCameraView.this.getCameraOrientation());
                boolean z = RNCameraView.this.mShouldScanBarCodes && !RNCameraView.this.barCodeScannerTaskLock && (cameraView instanceof BarCodeScannerAsyncTaskDelegate);
                boolean z2 = RNCameraView.this.mShouldDetectFaces && !RNCameraView.this.faceDetectorTaskLock && (cameraView instanceof FaceDetectorAsyncTaskDelegate);
                boolean z3 = RNCameraView.this.mShouldGoogleDetectBarcodes && !RNCameraView.this.googleBarcodeDetectorTaskLock && (cameraView instanceof BarcodeDetectorAsyncTaskDelegate);
                boolean z4 = RNCameraView.this.mShouldRecognizeText && !RNCameraView.this.textRecognizerTaskLock && (cameraView instanceof TextRecognizerAsyncTaskDelegate);
                if ((z || z2 || z3 || z4) && data.length >= width * 1.5d * height) {
                    if (z) {
                        RNCameraView.this.barCodeScannerTaskLock = true;
                        new BarCodeScannerAsyncTask((BarCodeScannerAsyncTaskDelegate) cameraView, RNCameraView.this.mMultiFormatReader, data, width, height, RNCameraView.this.mLimitScanArea, RNCameraView.this.mScanAreaX, RNCameraView.this.mScanAreaY, RNCameraView.this.mScanAreaWidth, RNCameraView.this.mScanAreaHeight, RNCameraView.this.mCameraViewWidth, RNCameraView.this.mCameraViewHeight, RNCameraView.this.getAspectRatio().toFloat()).execute(new Void[0]);
                    }
                    if (z2) {
                        RNCameraView.this.faceDetectorTaskLock = true;
                        new FaceDetectorAsyncTask((FaceDetectorAsyncTaskDelegate) cameraView, RNCameraView.this.mFaceDetector, data, width, height, correctCameraRotation, RNCameraView.this.getResources().getDisplayMetrics().density, RNCameraView.this.getFacing(), RNCameraView.this.getWidth(), RNCameraView.this.getHeight(), RNCameraView.this.mPaddingX, RNCameraView.this.mPaddingY).execute(new Void[0]);
                    }
                    if (z3) {
                        RNCameraView.this.googleBarcodeDetectorTaskLock = true;
                        if (RNCameraView.this.mGoogleVisionBarCodeMode == RNBarcodeDetector.NORMAL_MODE) {
                            RNCameraView.this.invertImageData = false;
                        } else if (RNCameraView.this.mGoogleVisionBarCodeMode != RNBarcodeDetector.ALTERNATE_MODE) {
                            if (RNCameraView.this.mGoogleVisionBarCodeMode == RNBarcodeDetector.INVERTED_MODE) {
                                RNCameraView.this.invertImageData = true;
                            }
                        } else {
                            RNCameraView.this.invertImageData = !r1.invertImageData;
                        }
                        if (RNCameraView.this.invertImageData) {
                            for (int i = 0; i < data.length; i++) {
                                data[i] = (byte) (~data[i]);
                            }
                        }
                        new BarcodeDetectorAsyncTask((BarcodeDetectorAsyncTaskDelegate) cameraView, RNCameraView.this.mGoogleBarcodeDetector, data, width, height, correctCameraRotation, RNCameraView.this.getResources().getDisplayMetrics().density, RNCameraView.this.getFacing(), RNCameraView.this.getWidth(), RNCameraView.this.getHeight(), RNCameraView.this.mPaddingX, RNCameraView.this.mPaddingY).execute(new Void[0]);
                    }
                    if (z4) {
                        RNCameraView.this.textRecognizerTaskLock = true;
                        new TextRecognizerAsyncTask((TextRecognizerAsyncTaskDelegate) cameraView, RNCameraView.this.mThemedReactContext, data, width, height, correctCameraRotation, RNCameraView.this.getResources().getDisplayMetrics().density, RNCameraView.this.getFacing(), RNCameraView.this.getWidth(), RNCameraView.this.getHeight(), RNCameraView.this.mPaddingX, RNCameraView.this.mPaddingY).execute(new Void[0]);
                    }
                }
            }
        });
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        int i;
        int i2;
        View view = getView();
        if (view == null) {
            return;
        }
        float f = right - left;
        float f2 = bottom - top;
        float f3 = getAspectRatio().toFloat();
        int i3 = getResources().getConfiguration().orientation;
        setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        if (i3 == 2) {
            float f4 = f3 * f2;
            if (f4 < f) {
                i2 = (int) (f / f3);
                i = (int) f;
            } else {
                i = (int) f4;
                i2 = (int) f2;
            }
        } else {
            float f5 = f3 * f;
            if (f5 > f2) {
                i2 = (int) f5;
                i = (int) f;
            } else {
                i = (int) (f2 / f3);
                i2 = (int) f2;
            }
        }
        int i4 = (int) ((f - i) / 2.0f);
        int i5 = (int) ((f2 - i2) / 2.0f);
        this.mPaddingX = i4;
        this.mPaddingY = i5;
        view.layout(i4, i5, i + i4, i2 + i5);
    }

    public void setBarCodeTypes(List<String> barCodeTypes) {
        this.mBarCodeTypes = barCodeTypes;
        initBarcodeReader();
    }

    public void setDetectedImageInEvent(boolean detectedImageInEvent) {
        this.mDetectedImageInEvent = detectedImageInEvent;
    }

    public void takePicture(final ReadableMap options, final Promise promise, final File cacheDirectory) {
        this.mBgHandler.post(new Runnable() { // from class: org.reactnative.camera.RNCameraView.2
            @Override // java.lang.Runnable
            public void run() {
                RNCameraView.this.mPictureTakenPromises.add(promise);
                RNCameraView.this.mPictureTakenOptions.put(promise, options);
                RNCameraView.this.mPictureTakenDirectories.put(promise, cacheDirectory);
                try {
                    RNCameraView.super.takePicture(options);
                } catch (Exception e) {
                    RNCameraView.this.mPictureTakenPromises.remove(promise);
                    RNCameraView.this.mPictureTakenOptions.remove(promise);
                    RNCameraView.this.mPictureTakenDirectories.remove(promise);
                    promise.reject("E_TAKE_PICTURE_FAILED", e.getMessage());
                }
            }
        });
    }

    @Override // org.reactnative.camera.tasks.PictureSavedDelegate
    public void onPictureSaved(WritableMap response) {
        RNCameraViewHelper.emitPictureSavedEvent(this, response);
    }

    public void record(final ReadableMap options, final Promise promise, final File cacheDirectory) {
        this.mBgHandler.post(new Runnable() { // from class: org.reactnative.camera.RNCameraView.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    String string = options.hasKey("path") ? options.getString("path") : RNFileUtils.getOutputFilePath(cacheDirectory, ".mp4");
                    int i = options.hasKey("maxDuration") ? options.getInt("maxDuration") : -1;
                    int i2 = options.hasKey("maxFileSize") ? options.getInt("maxFileSize") : -1;
                    int i3 = options.hasKey("fps") ? options.getInt("fps") : -1;
                    CamcorderProfile camcorderProfile = options.hasKey("quality") ? RNCameraViewHelper.getCamcorderProfile(options.getInt("quality")) : CamcorderProfile.get(1);
                    if (options.hasKey("videoBitrate")) {
                        camcorderProfile.videoBitRate = options.getInt("videoBitrate");
                    }
                    if (RNCameraView.super.record(string, i * 1000, i2, options.hasKey("mute") ? !options.getBoolean("mute") : true, camcorderProfile, options.hasKey("orientation") ? options.getInt("orientation") : 0, i3)) {
                        RNCameraView.this.mIsRecording = true;
                        RNCameraView.this.mVideoRecordedPromise = promise;
                    } else {
                        promise.reject("E_RECORDING_FAILED", "Starting video recording failed. Another recording might be in progress.");
                    }
                } catch (IOException unused) {
                    promise.reject("E_RECORDING_FAILED", "Starting video recording failed - could not create video file.");
                }
            }
        });
    }

    private void initBarcodeReader() {
        this.mMultiFormatReader = new MultiFormatReader();
        EnumMap enumMap = new EnumMap(DecodeHintType.class);
        EnumSet noneOf = EnumSet.noneOf(BarcodeFormat.class);
        List<String> list = this.mBarCodeTypes;
        if (list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                String str = (String) CameraModule.VALID_BARCODE_TYPES.get(it.next());
                if (str != null) {
                    noneOf.add(BarcodeFormat.valueOf(str));
                }
            }
        }
        enumMap.put((EnumMap) DecodeHintType.POSSIBLE_FORMATS, (DecodeHintType) noneOf);
        this.mMultiFormatReader.setHints(enumMap);
    }

    public void setShouldScanBarCodes(boolean shouldScanBarCodes) {
        if (shouldScanBarCodes && this.mMultiFormatReader == null) {
            initBarcodeReader();
        }
        this.mShouldScanBarCodes = shouldScanBarCodes;
        setScanning(this.mShouldDetectFaces || this.mShouldGoogleDetectBarcodes || shouldScanBarCodes || this.mShouldRecognizeText);
    }

    @Override // org.reactnative.camera.tasks.BarCodeScannerAsyncTaskDelegate
    public void onBarCodeRead(Result barCode, int width, int height, byte[] imageData) {
        byte[] bArr;
        String barcodeFormat = barCode.getBarcodeFormat().toString();
        if (this.mShouldScanBarCodes && this.mBarCodeTypes.contains(barcodeFormat)) {
            if (this.mDetectedImageInEvent) {
                try {
                    YuvImage yuvImage = new YuvImage(imageData, 17, width, height, null);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    yuvImage.compressToJpeg(new Rect(0, 0, width, height), 100, byteArrayOutputStream);
                    bArr = byteArrayOutputStream.toByteArray();
                } catch (Exception e) {
                    throw new RuntimeException(String.format("Error decoding imageData from NV21 format (%d bytes)", Integer.valueOf(imageData.length)), e);
                }
            } else {
                bArr = null;
            }
            RNCameraViewHelper.emitBarCodeReadEvent(this, barCode, width, height, bArr);
        }
    }

    @Override // org.reactnative.camera.tasks.BarCodeScannerAsyncTaskDelegate
    public void onBarCodeScanningTaskCompleted() {
        this.barCodeScannerTaskLock = false;
        MultiFormatReader multiFormatReader = this.mMultiFormatReader;
        if (multiFormatReader != null) {
            multiFormatReader.reset();
        }
    }

    public void setRectOfInterest(float x, float y, float width, float height) {
        this.mLimitScanArea = true;
        this.mScanAreaX = x;
        this.mScanAreaY = y;
        this.mScanAreaWidth = width;
        this.mScanAreaHeight = height;
    }

    public void setCameraViewDimensions(int width, int height) {
        this.mCameraViewWidth = width;
        this.mCameraViewHeight = height;
    }

    public void setShouldDetectTouches(boolean shouldDetectTouches) {
        if (!this.mShouldDetectTouches && shouldDetectTouches) {
            this.mGestureDetector = new GestureDetector(this.mThemedReactContext, this.onGestureListener);
        } else {
            this.mGestureDetector = null;
        }
        this.mShouldDetectTouches = shouldDetectTouches;
    }

    public void setUseNativeZoom(boolean useNativeZoom) {
        if (!this.mUseNativeZoom && useNativeZoom) {
            this.mScaleGestureDetector = new ScaleGestureDetector(this.mThemedReactContext, this.onScaleGestureListener);
        } else {
            this.mScaleGestureDetector = null;
        }
        this.mUseNativeZoom = useNativeZoom;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (this.mUseNativeZoom) {
            this.mScaleGestureDetector.onTouchEvent(event);
        }
        if (!this.mShouldDetectTouches) {
            return true;
        }
        this.mGestureDetector.onTouchEvent(event);
        return true;
    }

    private void setupFaceDetector() {
        RNFaceDetector rNFaceDetector = new RNFaceDetector(this.mThemedReactContext);
        this.mFaceDetector = rNFaceDetector;
        rNFaceDetector.setMode(this.mFaceDetectorMode);
        this.mFaceDetector.setLandmarkType(this.mFaceDetectionLandmarks);
        this.mFaceDetector.setClassificationType(this.mFaceDetectionClassifications);
        this.mFaceDetector.setTracking(this.mTrackingEnabled);
    }

    public void setFaceDetectionLandmarks(int landmarks) {
        this.mFaceDetectionLandmarks = landmarks;
        RNFaceDetector rNFaceDetector = this.mFaceDetector;
        if (rNFaceDetector != null) {
            rNFaceDetector.setLandmarkType(landmarks);
        }
    }

    public void setFaceDetectionClassifications(int classifications) {
        this.mFaceDetectionClassifications = classifications;
        RNFaceDetector rNFaceDetector = this.mFaceDetector;
        if (rNFaceDetector != null) {
            rNFaceDetector.setClassificationType(classifications);
        }
    }

    public void setFaceDetectionMode(int mode) {
        this.mFaceDetectorMode = mode;
        RNFaceDetector rNFaceDetector = this.mFaceDetector;
        if (rNFaceDetector != null) {
            rNFaceDetector.setMode(mode);
        }
    }

    public void setTracking(boolean trackingEnabled) {
        this.mTrackingEnabled = trackingEnabled;
        RNFaceDetector rNFaceDetector = this.mFaceDetector;
        if (rNFaceDetector != null) {
            rNFaceDetector.setTracking(trackingEnabled);
        }
    }

    public void setShouldDetectFaces(boolean shouldDetectFaces) {
        if (shouldDetectFaces && this.mFaceDetector == null) {
            setupFaceDetector();
        }
        this.mShouldDetectFaces = shouldDetectFaces;
        setScanning(shouldDetectFaces || this.mShouldGoogleDetectBarcodes || this.mShouldScanBarCodes || this.mShouldRecognizeText);
    }

    @Override // org.reactnative.camera.tasks.FaceDetectorAsyncTaskDelegate
    public void onFacesDetected(WritableArray data) {
        if (this.mShouldDetectFaces) {
            RNCameraViewHelper.emitFacesDetectedEvent(this, data);
        }
    }

    @Override // org.reactnative.camera.tasks.FaceDetectorAsyncTaskDelegate
    public void onFaceDetectionError(RNFaceDetector faceDetector) {
        if (this.mShouldDetectFaces) {
            RNCameraViewHelper.emitFaceDetectionErrorEvent(this, faceDetector);
        }
    }

    @Override // org.reactnative.camera.tasks.FaceDetectorAsyncTaskDelegate
    public void onFaceDetectingTaskCompleted() {
        this.faceDetectorTaskLock = false;
    }

    private void setupBarcodeDetector() {
        RNBarcodeDetector rNBarcodeDetector = new RNBarcodeDetector(this.mThemedReactContext);
        this.mGoogleBarcodeDetector = rNBarcodeDetector;
        rNBarcodeDetector.setBarcodeType(this.mGoogleVisionBarCodeType);
    }

    public void setShouldGoogleDetectBarcodes(boolean shouldDetectBarcodes) {
        if (shouldDetectBarcodes && this.mGoogleBarcodeDetector == null) {
            setupBarcodeDetector();
        }
        this.mShouldGoogleDetectBarcodes = shouldDetectBarcodes;
        setScanning(this.mShouldDetectFaces || shouldDetectBarcodes || this.mShouldScanBarCodes || this.mShouldRecognizeText);
    }

    public void setGoogleVisionBarcodeType(int barcodeType) {
        this.mGoogleVisionBarCodeType = barcodeType;
        RNBarcodeDetector rNBarcodeDetector = this.mGoogleBarcodeDetector;
        if (rNBarcodeDetector != null) {
            rNBarcodeDetector.setBarcodeType(barcodeType);
        }
    }

    public void setGoogleVisionBarcodeMode(int barcodeMode) {
        this.mGoogleVisionBarCodeMode = barcodeMode;
    }

    @Override // org.reactnative.camera.tasks.BarcodeDetectorAsyncTaskDelegate
    public void onBarcodesDetected(WritableArray barcodesDetected, int width, int height, byte[] imageData) {
        byte[] bArr;
        if (this.mShouldGoogleDetectBarcodes) {
            if (this.mDetectedImageInEvent) {
                try {
                    YuvImage yuvImage = new YuvImage(imageData, 17, width, height, null);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    yuvImage.compressToJpeg(new Rect(0, 0, width, height), 100, byteArrayOutputStream);
                    bArr = byteArrayOutputStream.toByteArray();
                } catch (Exception e) {
                    throw new RuntimeException(String.format("Error decoding imageData from NV21 format (%d bytes)", Integer.valueOf(imageData.length)), e);
                }
            } else {
                bArr = null;
            }
            RNCameraViewHelper.emitBarcodesDetectedEvent(this, barcodesDetected, bArr);
        }
    }

    @Override // org.reactnative.camera.tasks.BarcodeDetectorAsyncTaskDelegate
    public void onBarcodeDetectionError(RNBarcodeDetector barcodeDetector) {
        if (this.mShouldGoogleDetectBarcodes) {
            RNCameraViewHelper.emitBarcodeDetectionErrorEvent(this, barcodeDetector);
        }
    }

    @Override // org.reactnative.camera.tasks.BarcodeDetectorAsyncTaskDelegate
    public void onBarcodeDetectingTaskCompleted() {
        this.googleBarcodeDetectorTaskLock = false;
    }

    public void setShouldRecognizeText(boolean shouldRecognizeText) {
        this.mShouldRecognizeText = shouldRecognizeText;
        setScanning(this.mShouldDetectFaces || this.mShouldGoogleDetectBarcodes || this.mShouldScanBarCodes || shouldRecognizeText);
    }

    @Override // org.reactnative.camera.tasks.TextRecognizerAsyncTaskDelegate
    public void onTextRecognized(WritableArray serializedData) {
        if (this.mShouldRecognizeText) {
            RNCameraViewHelper.emitTextRecognizedEvent(this, serializedData);
        }
    }

    @Override // org.reactnative.camera.tasks.TextRecognizerAsyncTaskDelegate
    public void onTextRecognizerTaskCompleted() {
        this.textRecognizerTaskLock = false;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        if (hasCameraPermissions()) {
            this.mBgHandler.post(new Runnable() { // from class: org.reactnative.camera.RNCameraView.4
                @Override // java.lang.Runnable
                public void run() {
                    if ((!RNCameraView.this.mIsPaused || RNCameraView.this.isCameraOpened()) && !RNCameraView.this.mIsNew) {
                        return;
                    }
                    RNCameraView.this.mIsPaused = false;
                    RNCameraView.this.mIsNew = false;
                    RNCameraView.this.start();
                }
            });
        } else {
            RNCameraViewHelper.emitMountErrorEvent(this, "Camera permissions not granted - component could not be rendered.");
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
        if (this.mIsRecording.booleanValue()) {
            this.mIsRecordingInterrupted = true;
        }
        if (this.mIsPaused || !isCameraOpened()) {
            return;
        }
        this.mIsPaused = true;
        stop();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        RNFaceDetector rNFaceDetector = this.mFaceDetector;
        if (rNFaceDetector != null) {
            rNFaceDetector.release();
        }
        RNBarcodeDetector rNBarcodeDetector = this.mGoogleBarcodeDetector;
        if (rNBarcodeDetector != null) {
            rNBarcodeDetector.release();
        }
        this.mMultiFormatReader = null;
        this.mThemedReactContext.removeLifecycleEventListener(this);
        this.mBgHandler.post(new Runnable() { // from class: org.reactnative.camera.RNCameraView.5
            @Override // java.lang.Runnable
            public void run() {
                RNCameraView.this.stop();
                RNCameraView.this.cleanup();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onZoom(float scale) {
        float zoom = getZoom();
        float f = (scale - 1.0f) + zoom;
        if (f > zoom) {
            setZoom(Math.min(f, 1.0f));
        } else {
            setZoom(Math.max(f, 0.0f));
        }
    }

    private boolean hasCameraPermissions() {
        return Build.VERSION.SDK_INT < 23 || ContextCompat.checkSelfPermission(getContext(), "android.permission.CAMERA") == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int scalePosition(float raw) {
        Resources resources = getResources();
        resources.getConfiguration();
        return (int) (raw / resources.getDisplayMetrics().density);
    }
}
