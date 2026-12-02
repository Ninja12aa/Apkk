package com.lwansbrough.RCTCamera;

import android.hardware.Camera;
import android.media.CamcorderProfile;
import android.util.Log;
import com.drew.metadata.exif.makernotes.OlympusCameraSettingsMakernoteDirectory;
import com.drew.metadata.photoshop.PhotoshopDirectory;
import com.facebook.react.uimanager.ViewProps;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class RCTCamera {
    private static RCTCamera ourInstance;
    private int _actualDeviceOrientation;
    private static final Resolution RESOLUTION_480P = new Resolution(853, 480);
    private static final Resolution RESOLUTION_720P = new Resolution(OlympusCameraSettingsMakernoteDirectory.TagWhiteBalance2, 720);
    private static final Resolution RESOLUTION_1080P = new Resolution(1920, PhotoshopDirectory.TAG_COUNT_INFORMATION);
    private boolean _barcodeScannerEnabled = false;
    private List<String> _barCodeTypes = null;
    private int _orientation = -1;
    private int _adjustedDeviceOrientation = 0;
    private final Map<Number, Camera> _cameras = new HashMap();
    private final HashMap<Integer, CameraInfoWrapper> _cameraInfos = new HashMap<>();
    private final HashMap<Integer, Integer> _cameraTypeToIndex = new HashMap<>();

    public static RCTCamera getInstance() {
        return ourInstance;
    }

    public static void createInstance(int deviceOrientation) {
        ourInstance = new RCTCamera(deviceOrientation);
    }

    public synchronized Camera acquireCameraInstance(int type) {
        if (this._cameras.get(Integer.valueOf(type)) == null && this._cameraTypeToIndex.get(Integer.valueOf(type)) != null) {
            try {
                this._cameras.put(Integer.valueOf(type), Camera.open(this._cameraTypeToIndex.get(Integer.valueOf(type)).intValue()));
                adjustPreviewLayout(type);
            } catch (Exception e) {
                Log.e("RCTCamera", "acquireCameraInstance failed", e);
            }
        }
        return this._cameras.get(Integer.valueOf(type));
    }

    public void releaseCameraInstance(int type) {
        Camera camera = this._cameras.get(Integer.valueOf(type));
        if (camera != null) {
            this._cameras.remove(Integer.valueOf(type));
            camera.release();
        }
    }

    public int getPreviewWidth(int type) {
        CameraInfoWrapper cameraInfoWrapper = this._cameraInfos.get(Integer.valueOf(type));
        if (cameraInfoWrapper == null) {
            return 0;
        }
        return cameraInfoWrapper.previewWidth;
    }

    public int getPreviewHeight(int type) {
        CameraInfoWrapper cameraInfoWrapper = this._cameraInfos.get(Integer.valueOf(type));
        if (cameraInfoWrapper == null) {
            return 0;
        }
        return cameraInfoWrapper.previewHeight;
    }

    public int getPreviewVisibleHeight(int type) {
        CameraInfoWrapper cameraInfoWrapper = this._cameraInfos.get(Integer.valueOf(type));
        if (cameraInfoWrapper == null) {
            return 0;
        }
        return cameraInfoWrapper.previewVisibleHeight;
    }

    public int getPreviewVisibleWidth(int type) {
        CameraInfoWrapper cameraInfoWrapper = this._cameraInfos.get(Integer.valueOf(type));
        if (cameraInfoWrapper == null) {
            return 0;
        }
        return cameraInfoWrapper.previewVisibleWidth;
    }

    public Camera.Size getBestSize(List<Camera.Size> supportedSizes, int maxWidth, int maxHeight) {
        Camera.Size size = null;
        for (Camera.Size size2 : supportedSizes) {
            if (size2.width <= maxWidth && size2.height <= maxHeight) {
                if (size != null) {
                    if (size2.width * size2.height > size.width * size.height) {
                    }
                }
                size = size2;
            }
        }
        return size;
    }

    private Camera.Size getSmallestSize(List<Camera.Size> supportedSizes) {
        Camera.Size size = null;
        for (Camera.Size size2 : supportedSizes) {
            if (size != null) {
                if (size2.width * size2.height < size.width * size.height) {
                }
            }
            size = size2;
        }
        return size;
    }

    private Camera.Size getClosestSize(List<Camera.Size> supportedSizes, int matchWidth, int matchHeight) {
        Camera.Size size = null;
        for (Camera.Size size2 : supportedSizes) {
            if (size != null) {
                if (Math.sqrt(Math.pow(size2.width - matchWidth, 2.0d) + Math.pow(size2.height - matchHeight, 2.0d)) < Math.sqrt(Math.pow(size.width - matchWidth, 2.0d) + Math.pow(size.height - matchHeight, 2.0d))) {
                }
            }
            size = size2;
        }
        return size;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public List<Camera.Size> getSupportedVideoSizes(Camera camera) {
        Camera.Parameters parameters = camera.getParameters();
        List<Camera.Size> supportedVideoSizes = parameters.getSupportedVideoSizes();
        return supportedVideoSizes != null ? supportedVideoSizes : parameters.getSupportedPreviewSizes();
    }

    public int getOrientation() {
        return this._orientation;
    }

    public void setOrientation(int orientation) {
        if (this._orientation == orientation) {
            return;
        }
        this._orientation = orientation;
        adjustPreviewLayout(1);
        adjustPreviewLayout(2);
    }

    public boolean isBarcodeScannerEnabled() {
        return this._barcodeScannerEnabled;
    }

    public void setBarcodeScannerEnabled(boolean barcodeScannerEnabled) {
        this._barcodeScannerEnabled = barcodeScannerEnabled;
    }

    public List<String> getBarCodeTypes() {
        return this._barCodeTypes;
    }

    public void setBarCodeTypes(List<String> barCodeTypes) {
        this._barCodeTypes = barCodeTypes;
    }

    public int getActualDeviceOrientation() {
        return this._actualDeviceOrientation;
    }

    public void setAdjustedDeviceOrientation(int orientation) {
        this._adjustedDeviceOrientation = orientation;
    }

    public int getAdjustedDeviceOrientation() {
        return this._adjustedDeviceOrientation;
    }

    public void setActualDeviceOrientation(int actualDeviceOrientation) {
        this._actualDeviceOrientation = actualDeviceOrientation;
        adjustPreviewLayout(1);
        adjustPreviewLayout(2);
    }

    public void setCaptureMode(final int cameraType, final int captureMode) {
        Camera camera = this._cameras.get(Integer.valueOf(cameraType));
        if (camera == null) {
            return;
        }
        Camera.Parameters parameters = camera.getParameters();
        parameters.setRecordingHint(captureMode == 1);
        try {
            camera.setParameters(parameters);
        } catch (RuntimeException e) {
            Log.e("RCTCamera", "setParameters failed", e);
        }
    }

    public void setCaptureQuality(int cameraType, String captureQuality) {
        Camera acquireCameraInstance = acquireCameraInstance(cameraType);
        if (acquireCameraInstance == null) {
            return;
        }
        Camera.Parameters parameters = acquireCameraInstance.getParameters();
        Camera.Size size = null;
        List<Camera.Size> supportedPictureSizes = parameters.getSupportedPictureSizes();
        captureQuality.hashCode();
        char c = 65535;
        switch (captureQuality.hashCode()) {
            case -1078030475:
                if (captureQuality.equals("medium")) {
                    c = 0;
                    break;
                }
                break;
            case -318184504:
                if (captureQuality.equals(RCTCameraModule.RCT_CAMERA_CAPTURE_QUALITY_PREVIEW)) {
                    c = 1;
                    break;
                }
                break;
            case 107348:
                if (captureQuality.equals(RCTCameraModule.RCT_CAMERA_CAPTURE_QUALITY_LOW)) {
                    c = 2;
                    break;
                }
                break;
            case 1604548:
                if (captureQuality.equals(RCTCameraModule.RCT_CAMERA_CAPTURE_QUALITY_480P)) {
                    c = 3;
                    break;
                }
                break;
            case 1688155:
                if (captureQuality.equals(RCTCameraModule.RCT_CAMERA_CAPTURE_QUALITY_720P)) {
                    c = 4;
                    break;
                }
                break;
            case 3202466:
                if (captureQuality.equals(RCTCameraModule.RCT_CAMERA_CAPTURE_QUALITY_HIGH)) {
                    c = 5;
                    break;
                }
                break;
            case 46737913:
                if (captureQuality.equals(RCTCameraModule.RCT_CAMERA_CAPTURE_QUALITY_1080P)) {
                    c = 6;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                size = supportedPictureSizes.get(supportedPictureSizes.size() / 2);
                break;
            case 1:
                Camera.Size bestSize = getBestSize(parameters.getSupportedPreviewSizes(), Integer.MAX_VALUE, Integer.MAX_VALUE);
                size = getClosestSize(parameters.getSupportedPictureSizes(), bestSize.width, bestSize.height);
                break;
            case 2:
                size = getSmallestSize(supportedPictureSizes);
                break;
            case 3:
                Resolution resolution = RESOLUTION_480P;
                size = getBestSize(supportedPictureSizes, resolution.width, resolution.height);
                break;
            case 4:
                Resolution resolution2 = RESOLUTION_720P;
                size = getBestSize(supportedPictureSizes, resolution2.width, resolution2.height);
                break;
            case 5:
                size = getBestSize(parameters.getSupportedPictureSizes(), Integer.MAX_VALUE, Integer.MAX_VALUE);
                break;
            case 6:
                Resolution resolution3 = RESOLUTION_1080P;
                size = getBestSize(supportedPictureSizes, resolution3.width, resolution3.height);
                break;
        }
        if (size != null) {
            parameters.setPictureSize(size.width, size.height);
            try {
                acquireCameraInstance.setParameters(parameters);
            } catch (RuntimeException e) {
                Log.e("RCTCamera", "setParameters failed", e);
            }
        }
    }

    public CamcorderProfile setCaptureVideoQuality(int cameraType, String captureQuality) {
        Camera.Size size;
        CamcorderProfile camcorderProfile;
        Camera acquireCameraInstance = acquireCameraInstance(cameraType);
        if (acquireCameraInstance == null) {
            return null;
        }
        List<Camera.Size> supportedVideoSizes = getSupportedVideoSizes(acquireCameraInstance);
        captureQuality.hashCode();
        char c = 65535;
        switch (captureQuality.hashCode()) {
            case -1078030475:
                if (captureQuality.equals("medium")) {
                    c = 0;
                    break;
                }
                break;
            case 107348:
                if (captureQuality.equals(RCTCameraModule.RCT_CAMERA_CAPTURE_QUALITY_LOW)) {
                    c = 1;
                    break;
                }
                break;
            case 1604548:
                if (captureQuality.equals(RCTCameraModule.RCT_CAMERA_CAPTURE_QUALITY_480P)) {
                    c = 2;
                    break;
                }
                break;
            case 1688155:
                if (captureQuality.equals(RCTCameraModule.RCT_CAMERA_CAPTURE_QUALITY_720P)) {
                    c = 3;
                    break;
                }
                break;
            case 3202466:
                if (captureQuality.equals(RCTCameraModule.RCT_CAMERA_CAPTURE_QUALITY_HIGH)) {
                    c = 4;
                    break;
                }
                break;
            case 46737913:
                if (captureQuality.equals(RCTCameraModule.RCT_CAMERA_CAPTURE_QUALITY_1080P)) {
                    c = 5;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                size = supportedVideoSizes.get(supportedVideoSizes.size() / 2);
                camcorderProfile = CamcorderProfile.get(this._cameraTypeToIndex.get(Integer.valueOf(cameraType)).intValue(), 5);
                break;
            case 1:
                size = getSmallestSize(supportedVideoSizes);
                camcorderProfile = CamcorderProfile.get(this._cameraTypeToIndex.get(Integer.valueOf(cameraType)).intValue(), 4);
                break;
            case 2:
                Resolution resolution = RESOLUTION_480P;
                size = getBestSize(supportedVideoSizes, resolution.width, resolution.height);
                camcorderProfile = CamcorderProfile.get(this._cameraTypeToIndex.get(Integer.valueOf(cameraType)).intValue(), 4);
                break;
            case 3:
                Resolution resolution2 = RESOLUTION_720P;
                size = getBestSize(supportedVideoSizes, resolution2.width, resolution2.height);
                camcorderProfile = CamcorderProfile.get(this._cameraTypeToIndex.get(Integer.valueOf(cameraType)).intValue(), 5);
                break;
            case 4:
                size = getBestSize(supportedVideoSizes, Integer.MAX_VALUE, Integer.MAX_VALUE);
                camcorderProfile = CamcorderProfile.get(this._cameraTypeToIndex.get(Integer.valueOf(cameraType)).intValue(), 1);
                break;
            case 5:
                Resolution resolution3 = RESOLUTION_1080P;
                size = getBestSize(supportedVideoSizes, resolution3.width, resolution3.height);
                camcorderProfile = CamcorderProfile.get(this._cameraTypeToIndex.get(Integer.valueOf(cameraType)).intValue(), 6);
                break;
            default:
                camcorderProfile = null;
                size = null;
                break;
        }
        if (camcorderProfile == null) {
            return null;
        }
        if (size != null) {
            camcorderProfile.videoFrameHeight = size.height;
            camcorderProfile.videoFrameWidth = size.width;
        }
        return camcorderProfile;
    }

    public void setTorchMode(int cameraType, int torchMode) {
        Camera acquireCameraInstance = acquireCameraInstance(cameraType);
        if (acquireCameraInstance == null) {
            return;
        }
        Camera.Parameters parameters = acquireCameraInstance.getParameters();
        String flashMode = parameters.getFlashMode();
        if (torchMode == 0) {
            flashMode = "off";
        } else if (torchMode == 1) {
            flashMode = "torch";
        }
        List<String> supportedFlashModes = parameters.getSupportedFlashModes();
        if (supportedFlashModes == null || !supportedFlashModes.contains(flashMode)) {
            return;
        }
        parameters.setFlashMode(flashMode);
        try {
            acquireCameraInstance.setParameters(parameters);
        } catch (RuntimeException e) {
            Log.e("RCTCamera", "setParameters failed", e);
        }
    }

    public void setFlashMode(int cameraType, int flashMode) {
        Camera acquireCameraInstance = acquireCameraInstance(cameraType);
        if (acquireCameraInstance == null) {
            return;
        }
        Camera.Parameters parameters = acquireCameraInstance.getParameters();
        String flashMode2 = parameters.getFlashMode();
        if (flashMode == 0) {
            flashMode2 = "off";
        } else if (flashMode == 1) {
            flashMode2 = ViewProps.ON;
        } else if (flashMode == 2) {
            flashMode2 = "auto";
        }
        List<String> supportedFlashModes = parameters.getSupportedFlashModes();
        if (supportedFlashModes == null || !supportedFlashModes.contains(flashMode2)) {
            return;
        }
        parameters.setFlashMode(flashMode2);
        try {
            acquireCameraInstance.setParameters(parameters);
        } catch (RuntimeException e) {
            Log.e("RCTCamera", "setParameters failed", e);
        }
    }

    public void setZoom(int cameraType, int zoom) {
        Camera acquireCameraInstance = acquireCameraInstance(cameraType);
        if (acquireCameraInstance == null) {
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
            Log.e("RCTCamera", "setParameters failed", e);
        }
    }

    public void adjustCameraRotationToDeviceOrientation(int type, int deviceOrientation) {
        int i;
        Camera camera = this._cameras.get(Integer.valueOf(type));
        if (camera == null) {
            return;
        }
        CameraInfoWrapper cameraInfoWrapper = this._cameraInfos.get(Integer.valueOf(type));
        int i2 = cameraInfoWrapper.info.orientation;
        if (cameraInfoWrapper.info.facing == 1) {
            i = (i2 + (deviceOrientation * 90)) % 360;
        } else {
            i = ((i2 - (deviceOrientation * 90)) + 360) % 360;
        }
        cameraInfoWrapper.rotation = i;
        Camera.Parameters parameters = camera.getParameters();
        parameters.setRotation(cameraInfoWrapper.rotation);
        try {
            camera.setParameters(parameters);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void adjustPreviewLayout(int type) {
        int i;
        int i2;
        Camera camera = this._cameras.get(Integer.valueOf(type));
        if (camera == null) {
            return;
        }
        CameraInfoWrapper cameraInfoWrapper = this._cameraInfos.get(Integer.valueOf(type));
        int i3 = cameraInfoWrapper.info.orientation;
        if (cameraInfoWrapper.info.facing == 1) {
            int i4 = this._actualDeviceOrientation;
            i = ((i4 * 90) + i3) % 360;
            i2 = ((720 - i3) - (i4 * 90)) % 360;
        } else {
            i = ((i3 - (this._actualDeviceOrientation * 90)) + 360) % 360;
            i2 = i;
        }
        cameraInfoWrapper.rotation = i;
        setAdjustedDeviceOrientation(i);
        camera.setDisplayOrientation(i2);
        Camera.Parameters parameters = camera.getParameters();
        parameters.setRotation(cameraInfoWrapper.rotation);
        Camera.Size bestSize = getBestSize(parameters.getSupportedPreviewSizes(), Integer.MAX_VALUE, Integer.MAX_VALUE);
        int i5 = bestSize.width;
        int i6 = bestSize.height;
        parameters.setPreviewSize(i5, i6);
        try {
            camera.setParameters(parameters);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (cameraInfoWrapper.rotation == 0 || cameraInfoWrapper.rotation == 180) {
            cameraInfoWrapper.previewWidth = i5;
            cameraInfoWrapper.previewHeight = i6;
        } else {
            cameraInfoWrapper.previewWidth = i6;
            cameraInfoWrapper.previewHeight = i5;
        }
    }

    public void setPreviewVisibleSize(int type, int width, int height) {
        CameraInfoWrapper cameraInfoWrapper = this._cameraInfos.get(Integer.valueOf(type));
        if (cameraInfoWrapper == null) {
            return;
        }
        cameraInfoWrapper.previewVisibleWidth = width;
        cameraInfoWrapper.previewVisibleHeight = height;
    }

    private RCTCamera(int deviceOrientation) {
        this._actualDeviceOrientation = 0;
        this._actualDeviceOrientation = deviceOrientation;
        for (int i = 0; i < Camera.getNumberOfCameras(); i++) {
            Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
            Camera.getCameraInfo(i, cameraInfo);
            if (cameraInfo.facing == 1 && this._cameraInfos.get(1) == null) {
                this._cameraInfos.put(1, new CameraInfoWrapper(cameraInfo));
                this._cameraTypeToIndex.put(1, Integer.valueOf(i));
                acquireCameraInstance(1);
                releaseCameraInstance(1);
            } else if (cameraInfo.facing == 0 && this._cameraInfos.get(2) == null) {
                this._cameraInfos.put(2, new CameraInfoWrapper(cameraInfo));
                this._cameraTypeToIndex.put(2, Integer.valueOf(i));
                acquireCameraInstance(2);
                releaseCameraInstance(2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class CameraInfoWrapper {
        public final Camera.CameraInfo info;
        public int rotation = 0;
        public int previewWidth = -1;
        public int previewHeight = -1;
        public int previewVisibleWidth = -1;
        public int previewVisibleHeight = -1;

        public CameraInfoWrapper(Camera.CameraInfo info) {
            this.info = info;
        }
    }

    /* loaded from: classes2.dex */
    private static class Resolution {
        public int height;
        public int width;

        public Resolution(final int width, final int height) {
            this.width = width;
            this.height = height;
        }
    }
}
