package org.reactnative.camera.tasks;

import android.os.AsyncTask;
import android.util.Log;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.face.Face;
import java.util.Iterator;
import java.util.List;
import org.reactnative.camera.utils.ImageDimensions;
import org.reactnative.facedetector.FaceDetectorUtils;
import org.reactnative.facedetector.RNFaceDetector;

/* loaded from: classes3.dex */
public class FaceDetectorAsyncTask extends AsyncTask<Void, Void, Void> {
    private String TAG = "RNCamera";
    private FaceDetectorAsyncTaskDelegate mDelegate;
    private RNFaceDetector mFaceDetector;
    private int mHeight;
    private byte[] mImageData;
    private ImageDimensions mImageDimensions;
    private int mPaddingLeft;
    private int mPaddingTop;
    private int mRotation;
    private double mScaleX;
    private double mScaleY;
    private int mWidth;

    public FaceDetectorAsyncTask(FaceDetectorAsyncTaskDelegate delegate, RNFaceDetector faceDetector, byte[] imageData, int width, int height, int rotation, float density, int facing, int viewWidth, int viewHeight, int viewPaddingLeft, int viewPaddingTop) {
        this.mImageData = imageData;
        this.mWidth = width;
        this.mHeight = height;
        this.mRotation = rotation;
        this.mDelegate = delegate;
        this.mFaceDetector = faceDetector;
        this.mImageDimensions = new ImageDimensions(width, height, rotation, facing);
        this.mScaleX = viewWidth / (r2.getWidth() * density);
        this.mScaleY = viewHeight / (this.mImageDimensions.getHeight() * density);
        this.mPaddingLeft = viewPaddingLeft;
        this.mPaddingTop = viewPaddingTop;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public Void doInBackground(Void... ignored) {
        if (!isCancelled() && this.mDelegate != null && this.mFaceDetector != null) {
            this.mFaceDetector.getDetector().process(InputImage.fromByteArray(this.mImageData, this.mWidth, this.mHeight, getFirebaseRotation(), InputImage.IMAGE_FORMAT_YV12)).addOnSuccessListener(new OnSuccessListener<List<Face>>() { // from class: org.reactnative.camera.tasks.FaceDetectorAsyncTask.2
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public void onSuccess(List<Face> faces) {
                    FaceDetectorAsyncTask.this.mDelegate.onFacesDetected(FaceDetectorAsyncTask.this.serializeEventData(faces));
                    FaceDetectorAsyncTask.this.mDelegate.onFaceDetectingTaskCompleted();
                }
            }).addOnFailureListener(new OnFailureListener() { // from class: org.reactnative.camera.tasks.FaceDetectorAsyncTask.1
                @Override // com.google.android.gms.tasks.OnFailureListener
                public void onFailure(Exception e) {
                    Log.e(FaceDetectorAsyncTask.this.TAG, "Text recognition task failed" + e);
                    FaceDetectorAsyncTask.this.mDelegate.onFaceDetectingTaskCompleted();
                }
            });
        }
        return null;
    }

    private int getFirebaseRotation() {
        int i = this.mRotation;
        if (i != -90) {
            if (i == 0) {
                return 0;
            }
            if (i == 90) {
                return 90;
            }
            if (i == 180) {
                return 180;
            }
            if (i != 270) {
                Log.e(this.TAG, "Bad rotation value: " + this.mRotation);
                return 0;
            }
        }
        return 270;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public WritableArray serializeEventData(List<Face> faces) {
        WritableMap changeAnglesDirection;
        WritableArray createArray = Arguments.createArray();
        Iterator<Face> it = faces.iterator();
        while (it.hasNext()) {
            WritableMap serializeFace = FaceDetectorUtils.serializeFace(it.next(), this.mScaleX, this.mScaleY, this.mWidth, this.mHeight, this.mPaddingLeft, this.mPaddingTop);
            if (this.mImageDimensions.getFacing() == 1) {
                changeAnglesDirection = FaceDetectorUtils.rotateFaceX(serializeFace, this.mImageDimensions.getWidth(), this.mScaleX);
            } else {
                changeAnglesDirection = FaceDetectorUtils.changeAnglesDirection(serializeFace);
            }
            createArray.pushMap(changeAnglesDirection);
        }
        return createArray;
    }
}
