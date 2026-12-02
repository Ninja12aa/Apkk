package org.reactnative.facedetector.tasks;

import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.face.Face;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import org.reactnative.facedetector.FaceDetectorUtils;
import org.reactnative.facedetector.RNFaceDetector;

/* loaded from: classes3.dex */
public class FileFaceDetectionAsyncTask extends AsyncTask<Void, Void, Void> {
    private static final String DETECT_LANDMARKS_OPTION_KEY = "detectLandmarks";
    private static final String ERROR_TAG = "E_FACE_DETECTION_FAILED";
    private static final String MODE_OPTION_KEY = "mode";
    private static final String RUN_CLASSIFICATIONS_OPTION_KEY = "runClassifications";
    private Context mContext;
    private ReadableMap mOptions;
    private String mPath;
    private Promise mPromise;
    private RNFaceDetector mRNFaceDetector;
    private String mUri;
    private int mWidth = 0;
    private int mHeight = 0;
    private int mOrientation = 0;

    public FileFaceDetectionAsyncTask(Context context, ReadableMap options, Promise promise) {
        this.mUri = options.getString("uri");
        this.mPromise = promise;
        this.mOptions = options;
        this.mContext = context;
    }

    @Override // android.os.AsyncTask
    protected void onPreExecute() {
        String str = this.mUri;
        if (str == null) {
            this.mPromise.reject(ERROR_TAG, "You have to provide an URI of an image.");
            cancel(true);
            return;
        }
        String path = Uri.parse(str).getPath();
        this.mPath = path;
        if (path == null) {
            this.mPromise.reject(ERROR_TAG, "Invalid URI provided: `" + this.mUri + "`.");
            cancel(true);
            return;
        }
        if (!(path.startsWith(this.mContext.getCacheDir().getPath()) || this.mPath.startsWith(this.mContext.getFilesDir().getPath()))) {
            this.mPromise.reject(ERROR_TAG, "The image has to be in the local app's directories.");
            cancel(true);
        } else {
            if (new File(this.mPath).exists()) {
                return;
            }
            this.mPromise.reject(ERROR_TAG, "The file does not exist. Given path: `" + this.mPath + "`.");
            cancel(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public Void doInBackground(Void... voids) {
        if (isCancelled()) {
            return null;
        }
        this.mRNFaceDetector = detectorForOptions(this.mOptions, this.mContext);
        try {
            this.mOrientation = new ExifInterface(this.mPath).getAttributeInt(ExifInterface.TAG_ORIENTATION, 0);
        } catch (IOException e) {
            Log.e(ERROR_TAG, "Reading orientation from file `" + this.mPath + "` failed.", e);
        }
        try {
            this.mRNFaceDetector.getDetector().process(InputImage.fromFilePath(this.mContext, Uri.parse(this.mUri))).addOnSuccessListener(new OnSuccessListener<List<Face>>() { // from class: org.reactnative.facedetector.tasks.FileFaceDetectionAsyncTask.2
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public void onSuccess(List<Face> faces) {
                    FileFaceDetectionAsyncTask.this.serializeEventData(faces);
                }
            }).addOnFailureListener(new OnFailureListener() { // from class: org.reactnative.facedetector.tasks.FileFaceDetectionAsyncTask.1
                @Override // com.google.android.gms.tasks.OnFailureListener
                public void onFailure(Exception e2) {
                    Log.e(FileFaceDetectionAsyncTask.ERROR_TAG, "Text recognition task failed", e2);
                    FileFaceDetectionAsyncTask.this.mPromise.reject(FileFaceDetectionAsyncTask.ERROR_TAG, "Text recognition task failed", e2);
                }
            });
        } catch (IOException e2) {
            e2.printStackTrace();
            Log.e(ERROR_TAG, "Creating Firebase Image from uri" + this.mUri + "failed", e2);
            this.mPromise.reject(ERROR_TAG, "Creating Firebase Image from uri" + this.mUri + "failed", e2);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void serializeEventData(List<Face> faces) {
        WritableMap createMap = Arguments.createMap();
        WritableArray createArray = Arguments.createArray();
        Iterator<Face> it = faces.iterator();
        while (it.hasNext()) {
            WritableMap serializeFace = FaceDetectorUtils.serializeFace(it.next());
            serializeFace.putDouble("yawAngle", ((-serializeFace.getDouble("yawAngle")) + 360.0d) % 360.0d);
            serializeFace.putDouble("rollAngle", ((-serializeFace.getDouble("rollAngle")) + 360.0d) % 360.0d);
            createArray.pushMap(serializeFace);
        }
        createMap.putArray("faces", createArray);
        WritableMap createMap2 = Arguments.createMap();
        createMap2.putInt("width", this.mWidth);
        createMap2.putInt("height", this.mHeight);
        createMap2.putInt("orientation", this.mOrientation);
        createMap2.putString("uri", this.mUri);
        createMap.putMap("image", createMap2);
        this.mRNFaceDetector.release();
        this.mPromise.resolve(createMap);
    }

    private static RNFaceDetector detectorForOptions(ReadableMap options, Context context) {
        RNFaceDetector rNFaceDetector = new RNFaceDetector(context);
        rNFaceDetector.setTracking(false);
        if (options.hasKey(MODE_OPTION_KEY)) {
            rNFaceDetector.setMode(options.getInt(MODE_OPTION_KEY));
        }
        if (options.hasKey(RUN_CLASSIFICATIONS_OPTION_KEY)) {
            rNFaceDetector.setClassificationType(options.getInt(RUN_CLASSIFICATIONS_OPTION_KEY));
        }
        if (options.hasKey(DETECT_LANDMARKS_OPTION_KEY)) {
            rNFaceDetector.setLandmarkType(options.getInt(DETECT_LANDMARKS_OPTION_KEY));
        }
        return rNFaceDetector;
    }
}
