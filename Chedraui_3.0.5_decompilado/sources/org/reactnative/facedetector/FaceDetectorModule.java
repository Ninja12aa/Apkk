package org.reactnative.facedetector;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ViewProps;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;
import org.reactnative.facedetector.tasks.FileFaceDetectionAsyncTask;

/* loaded from: classes3.dex */
public class FaceDetectorModule extends ReactContextBaseJavaModule {
    private static final String TAG = "RNFaceDetector";
    private static ReactApplicationContext mScopedContext;

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return TAG;
    }

    public FaceDetectorModule(ReactApplicationContext reactContext) {
        super(reactContext);
        mScopedContext = reactContext;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    @Nullable
    public Map<String, Object> getConstants() {
        return Collections.unmodifiableMap(new HashMap<String, Object>() { // from class: org.reactnative.facedetector.FaceDetectorModule.1
            {
                put("Mode", getFaceDetectionModeConstants());
                put("Landmarks", getFaceDetectionLandmarksConstants());
                put("Classifications", getFaceDetectionClassificationsConstants());
            }

            private Map<String, Object> getFaceDetectionModeConstants() {
                return Collections.unmodifiableMap(new HashMap<String, Object>() { // from class: org.reactnative.facedetector.FaceDetectorModule.1.1
                    {
                        put("fast", Integer.valueOf(RNFaceDetector.FAST_MODE));
                        put("accurate", Integer.valueOf(RNFaceDetector.ACCURATE_MODE));
                    }
                });
            }

            private Map<String, Object> getFaceDetectionClassificationsConstants() {
                return Collections.unmodifiableMap(new HashMap<String, Object>() { // from class: org.reactnative.facedetector.FaceDetectorModule.1.2
                    {
                        put("all", Integer.valueOf(RNFaceDetector.ALL_CLASSIFICATIONS));
                        put(ViewProps.NONE, Integer.valueOf(RNFaceDetector.NO_CLASSIFICATIONS));
                    }
                });
            }

            private Map<String, Object> getFaceDetectionLandmarksConstants() {
                return Collections.unmodifiableMap(new HashMap<String, Object>() { // from class: org.reactnative.facedetector.FaceDetectorModule.1.3
                    {
                        put("all", Integer.valueOf(RNFaceDetector.ALL_LANDMARKS));
                        put(ViewProps.NONE, Integer.valueOf(RNFaceDetector.NO_LANDMARKS));
                    }
                });
            }
        });
    }

    @ReactMethod
    public void detectFaces(ReadableMap options, final Promise promise) {
        new FileFaceDetectionAsyncTask(mScopedContext, options, promise).execute(new Void[0]);
    }
}
