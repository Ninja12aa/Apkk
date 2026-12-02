package com.lwansbrough.RCTCamera;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.os.AsyncTask;
import android.util.Log;
import android.view.MotionEvent;
import android.view.TextureView;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.DecodeHintType;
import com.google.zxing.MultiFormatReader;
import com.google.zxing.PlanarYUVLuminanceSource;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.HybridBinarizer;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class RCTCameraViewFinder extends TextureView implements TextureView.SurfaceTextureListener, Camera.PreviewCallback {
    public static volatile boolean barcodeScannerTaskLock = false;
    private Camera _camera;
    private int _cameraType;
    private int _captureMode;
    private boolean _clearWindowBackground;
    private boolean _isStarting;
    private boolean _isStopping;
    private final MultiFormatReader _multiFormatReader;
    private SurfaceTexture _surfaceTexture;
    private int _surfaceTextureHeight;
    private int _surfaceTextureWidth;
    private float mFingerSpacing;

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
    }

    public RCTCameraViewFinder(Context context, int type) {
        super(context);
        this._clearWindowBackground = false;
        this._multiFormatReader = new MultiFormatReader();
        setSurfaceTextureListener(this);
        this._cameraType = type;
        initBarcodeReader(RCTCamera.getInstance().getBarCodeTypes());
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surface, int width, int height) {
        this._surfaceTexture = surface;
        this._surfaceTextureWidth = width;
        this._surfaceTextureHeight = height;
        startCamera();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int width, int height) {
        this._surfaceTextureWidth = width;
        this._surfaceTextureHeight = height;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        this._surfaceTexture = null;
        this._surfaceTextureWidth = 0;
        this._surfaceTextureHeight = 0;
        stopCamera();
        return true;
    }

    public int getCameraType() {
        return this._cameraType;
    }

    public double getRatio() {
        return RCTCamera.getInstance().getPreviewWidth(this._cameraType) / RCTCamera.getInstance().getPreviewHeight(this._cameraType);
    }

    public void setCameraType(final int type) {
        if (this._cameraType == type) {
            return;
        }
        new Thread(new Runnable() { // from class: com.lwansbrough.RCTCamera.RCTCameraViewFinder.1
            @Override // java.lang.Runnable
            public void run() {
                RCTCameraViewFinder.this.stopPreview();
                RCTCameraViewFinder.this._cameraType = type;
                RCTCameraViewFinder.this.startPreview();
            }
        }).start();
    }

    public void setCaptureMode(final int captureMode) {
        RCTCamera.getInstance().setCaptureMode(this._cameraType, captureMode);
        this._captureMode = captureMode;
    }

    public void setCaptureQuality(String captureQuality) {
        RCTCamera.getInstance().setCaptureQuality(this._cameraType, captureQuality);
    }

    public void setTorchMode(int torchMode) {
        RCTCamera.getInstance().setTorchMode(this._cameraType, torchMode);
    }

    public void setFlashMode(int flashMode) {
        RCTCamera.getInstance().setFlashMode(this._cameraType, flashMode);
    }

    public void setClearWindowBackground(boolean clearWindowBackground) {
        this._clearWindowBackground = clearWindowBackground;
    }

    public void setZoom(int zoom) {
        RCTCamera.getInstance().setZoom(this._cameraType, zoom);
    }

    public void startPreview() {
        if (this._surfaceTexture != null) {
            startCamera();
        }
    }

    public void stopPreview() {
        if (this._camera != null) {
            stopCamera();
        }
    }

    private synchronized void startCamera() {
        List<Camera.Size> supportedVideoSizes;
        Activity activity;
        if (!this._isStarting) {
            boolean z = true;
            this._isStarting = true;
            try {
                try {
                    try {
                        Camera acquireCameraInstance = RCTCamera.getInstance().acquireCameraInstance(this._cameraType);
                        this._camera = acquireCameraInstance;
                        Camera.Parameters parameters = acquireCameraInstance.getParameters();
                        int i = this._captureMode;
                        boolean z2 = i == 0;
                        if (i != 1) {
                            z = false;
                        }
                        if (!z2 && !z) {
                            throw new RuntimeException("Unsupported capture mode:" + this._captureMode);
                        }
                        List<String> supportedFocusModes = parameters.getSupportedFocusModes();
                        if (z2 && supportedFocusModes.contains("continuous-picture")) {
                            parameters.setFocusMode("continuous-picture");
                        } else if (z && supportedFocusModes.contains("continuous-video")) {
                            parameters.setFocusMode("continuous-video");
                        } else if (supportedFocusModes.contains("auto")) {
                            parameters.setFocusMode("auto");
                        }
                        if (z2) {
                            supportedVideoSizes = parameters.getSupportedPictureSizes();
                        } else if (z) {
                            supportedVideoSizes = RCTCamera.getInstance().getSupportedVideoSizes(this._camera);
                        } else {
                            throw new RuntimeException("Unsupported capture mode:" + this._captureMode);
                        }
                        Camera.Size bestSize = RCTCamera.getInstance().getBestSize(supportedVideoSizes, Integer.MAX_VALUE, Integer.MAX_VALUE);
                        parameters.setPictureSize(bestSize.width, bestSize.height);
                        try {
                            this._camera.setParameters(parameters);
                        } catch (RuntimeException e) {
                            Log.e("RCTCameraViewFinder", "setParameters failed", e);
                        }
                        this._camera.setPreviewTexture(this._surfaceTexture);
                        this._camera.startPreview();
                        if (this._clearWindowBackground && (activity = getActivity()) != null) {
                            activity.getWindow().setBackgroundDrawable(null);
                        }
                        this._camera.setPreviewCallback(this);
                    } catch (NullPointerException e2) {
                        e2.printStackTrace();
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                    stopCamera();
                }
            } finally {
                this._isStarting = false;
            }
        }
    }

    private synchronized void stopCamera() {
        if (!this._isStopping) {
            this._isStopping = true;
            try {
                try {
                    Camera camera = this._camera;
                    if (camera != null) {
                        camera.stopPreview();
                        this._camera.setPreviewCallback(null);
                        RCTCamera.getInstance().releaseCameraInstance(this._cameraType);
                        this._camera = null;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } finally {
                this._isStopping = false;
            }
        }
    }

    private Activity getActivity() {
        for (Context context = getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }

    private BarcodeFormat parseBarCodeString(String c) {
        if ("aztec".equals(c)) {
            return BarcodeFormat.AZTEC;
        }
        if ("ean13".equals(c)) {
            return BarcodeFormat.EAN_13;
        }
        if ("ean8".equals(c)) {
            return BarcodeFormat.EAN_8;
        }
        if ("qr".equals(c)) {
            return BarcodeFormat.QR_CODE;
        }
        if ("pdf417".equals(c)) {
            return BarcodeFormat.PDF_417;
        }
        if ("upce".equals(c)) {
            return BarcodeFormat.UPC_E;
        }
        if ("datamatrix".equals(c)) {
            return BarcodeFormat.DATA_MATRIX;
        }
        if ("code39".equals(c)) {
            return BarcodeFormat.CODE_39;
        }
        if ("code93".equals(c)) {
            return BarcodeFormat.CODE_93;
        }
        if ("interleaved2of5".equals(c)) {
            return BarcodeFormat.ITF;
        }
        if ("codabar".equals(c)) {
            return BarcodeFormat.CODABAR;
        }
        if ("code128".equals(c)) {
            return BarcodeFormat.CODE_128;
        }
        if ("maxicode".equals(c)) {
            return BarcodeFormat.MAXICODE;
        }
        if ("rss14".equals(c)) {
            return BarcodeFormat.RSS_14;
        }
        if ("rssexpanded".equals(c)) {
            return BarcodeFormat.RSS_EXPANDED;
        }
        if ("upca".equals(c)) {
            return BarcodeFormat.UPC_A;
        }
        if ("upceanextension".equals(c)) {
            return BarcodeFormat.UPC_EAN_EXTENSION;
        }
        Log.v("RCTCamera", "Unsupported code.. [" + c + "]");
        return null;
    }

    private void initBarcodeReader(List<String> barCodeTypes) {
        EnumMap enumMap = new EnumMap(DecodeHintType.class);
        EnumSet noneOf = EnumSet.noneOf(BarcodeFormat.class);
        if (barCodeTypes != null) {
            Iterator<String> it = barCodeTypes.iterator();
            while (it.hasNext()) {
                BarcodeFormat parseBarCodeString = parseBarCodeString(it.next());
                if (parseBarCodeString != null) {
                    noneOf.add(parseBarCodeString);
                }
            }
        }
        enumMap.put((EnumMap) DecodeHintType.POSSIBLE_FORMATS, (DecodeHintType) noneOf);
        this._multiFormatReader.setHints(enumMap);
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] data, Camera camera) {
        if (!RCTCamera.getInstance().isBarcodeScannerEnabled() || barcodeScannerTaskLock) {
            return;
        }
        barcodeScannerTaskLock = true;
        new ReaderAsyncTask(camera, data).execute(new Void[0]);
    }

    /* loaded from: classes2.dex */
    private class ReaderAsyncTask extends AsyncTask<Void, Void, Void> {
        private final Camera camera;
        private byte[] imageData;

        ReaderAsyncTask(Camera camera, byte[] imageData) {
            this.camera = camera;
            this.imageData = imageData;
        }

        private Result getBarcode(int width, int height, boolean inverse) {
            BinaryBitmap binaryBitmap;
            try {
                PlanarYUVLuminanceSource planarYUVLuminanceSource = new PlanarYUVLuminanceSource(this.imageData, width, height, 0, 0, width, height, false);
                if (inverse) {
                    binaryBitmap = new BinaryBitmap(new HybridBinarizer(planarYUVLuminanceSource.invert()));
                } else {
                    binaryBitmap = new BinaryBitmap(new HybridBinarizer(planarYUVLuminanceSource));
                }
                Result decodeWithState = RCTCameraViewFinder.this._multiFormatReader.decodeWithState(binaryBitmap);
                RCTCameraViewFinder.this._multiFormatReader.reset();
                return decodeWithState;
            } catch (Throwable unused) {
                RCTCameraViewFinder.this._multiFormatReader.reset();
                return null;
            }
        }

        private Result getBarcodeAnyOrientation() {
            Camera.Size previewSize = this.camera.getParameters().getPreviewSize();
            int i = previewSize.width;
            int i2 = previewSize.height;
            Result barcode = getBarcode(i, i2, false);
            if (barcode != null) {
                return barcode;
            }
            Result barcode2 = getBarcode(i, i2, true);
            if (barcode2 != null) {
                return barcode2;
            }
            rotateImage(i, i2);
            int i3 = previewSize.height;
            int i4 = previewSize.width;
            Result barcode3 = getBarcode(i3, i4, false);
            return barcode3 != null ? barcode3 : getBarcode(i3, i4, true);
        }

        private void rotateImage(int width, int height) {
            byte[] bArr = new byte[this.imageData.length];
            for (int i = 0; i < width; i++) {
                for (int i2 = 0; i2 < height; i2++) {
                    int i3 = (i * height) + i2;
                    int i4 = (((i2 * width) + width) - i) - 1;
                    if (i3 >= 0) {
                        byte[] bArr2 = this.imageData;
                        if (i3 < bArr2.length && i4 >= 0 && i4 < bArr2.length) {
                            bArr[i4] = bArr2[i3];
                        }
                    }
                }
            }
            this.imageData = bArr;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Void doInBackground(Void... ignored) {
            Result barcodeAnyOrientation;
            if (isCancelled()) {
                return null;
            }
            try {
                barcodeAnyOrientation = getBarcodeAnyOrientation();
            } catch (Throwable unused) {
            }
            if (barcodeAnyOrientation == null) {
                throw new Exception();
            }
            ReactApplicationContext reactContextSingleton = RCTCameraModule.getReactContextSingleton();
            WritableMap createMap = Arguments.createMap();
            WritableArray createArray = Arguments.createArray();
            ResultPoint[] resultPoints = barcodeAnyOrientation.getResultPoints();
            if (resultPoints != null) {
                for (ResultPoint resultPoint : resultPoints) {
                    WritableMap createMap2 = Arguments.createMap();
                    createMap2.putString("x", String.valueOf(resultPoint.getX()));
                    createMap2.putString("y", String.valueOf(resultPoint.getY()));
                    createArray.pushMap(createMap2);
                }
            }
            createMap.putArray("bounds", createArray);
            createMap.putString("data", barcodeAnyOrientation.getText());
            createMap.putString("type", barcodeAnyOrientation.getBarcodeFormat().toString());
            ((DeviceEventManagerModule.RCTDeviceEventEmitter) reactContextSingleton.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("CameraBarCodeReadAndroid", createMap);
            RCTCameraViewFinder.this._multiFormatReader.reset();
            RCTCameraViewFinder.barcodeScannerTaskLock = false;
            return null;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Camera camera = this._camera;
        if (camera == null) {
            return false;
        }
        Camera.Parameters parameters = camera.getParameters();
        int action = event.getAction();
        if (event.getPointerCount() > 1) {
            if (action == 5) {
                this.mFingerSpacing = getFingerSpacing(event);
            } else if (action == 2 && parameters.isZoomSupported()) {
                this._camera.cancelAutoFocus();
                handleZoom(event, parameters);
            }
        } else if (action == 1) {
            handleFocus(event, parameters);
        }
        return true;
    }

    private void handleZoom(MotionEvent event, Camera.Parameters params) {
        int maxZoom = params.getMaxZoom();
        int zoom = params.getZoom();
        float fingerSpacing = getFingerSpacing(event);
        float f = this.mFingerSpacing;
        if (fingerSpacing > f) {
            if (zoom < maxZoom) {
                zoom++;
            }
        } else if (fingerSpacing < f && zoom > 0) {
            zoom--;
        }
        this.mFingerSpacing = fingerSpacing;
        params.setZoom(zoom);
        try {
            this._camera.setParameters(params);
        } catch (RuntimeException e) {
            Log.e("RCTCameraViewFinder", "setParameters failed", e);
        }
    }

    public void handleFocus(MotionEvent event, Camera.Parameters params) {
        List<String> supportedFocusModes = params.getSupportedFocusModes();
        if (supportedFocusModes == null || !supportedFocusModes.contains("auto") || params.getMaxNumFocusAreas() == 0) {
            return;
        }
        this._camera.cancelAutoFocus();
        try {
            Camera.Area computeFocusAreaFromMotionEvent = RCTCameraUtils.computeFocusAreaFromMotionEvent(event, this._surfaceTextureWidth, this._surfaceTextureHeight);
            params.setFocusMode("auto");
            ArrayList arrayList = new ArrayList();
            arrayList.add(computeFocusAreaFromMotionEvent);
            params.setFocusAreas(arrayList);
            if (params.getMaxNumMeteringAreas() > 0) {
                params.setMeteringAreas(arrayList);
            }
            try {
                this._camera.setParameters(params);
            } catch (RuntimeException e) {
                Log.e("RCTCameraViewFinder", "setParameters failed", e);
            }
            try {
                this._camera.autoFocus(new Camera.AutoFocusCallback() { // from class: com.lwansbrough.RCTCamera.RCTCameraViewFinder.2
                    @Override // android.hardware.Camera.AutoFocusCallback
                    public void onAutoFocus(boolean success, Camera camera) {
                        if (success) {
                            camera.cancelAutoFocus();
                        }
                    }
                });
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } catch (RuntimeException e3) {
            e3.printStackTrace();
        }
    }

    private float getFingerSpacing(MotionEvent event) {
        float x = event.getX(0) - event.getX(1);
        float y = event.getY(0) - event.getY(1);
        return (float) Math.sqrt((x * x) + (y * y));
    }
}
