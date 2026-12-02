package org.reactnative.camera.tasks;

import android.graphics.Rect;
import android.os.AsyncTask;
import android.util.Log;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.ThemedReactContext;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.text.Text;
import com.google.mlkit.vision.text.TextRecognition;
import com.google.mlkit.vision.text.TextRecognizerOptions;
import java.util.Iterator;
import java.util.List;
import org.reactnative.camera.utils.ImageDimensions;

/* loaded from: classes3.dex */
public class TextRecognizerAsyncTask extends AsyncTask<Void, Void, Void> {
    private String TAG = "RNCamera";
    private TextRecognizerAsyncTaskDelegate mDelegate;
    private int mHeight;
    private byte[] mImageData;
    private ImageDimensions mImageDimensions;
    private int mPaddingLeft;
    private int mPaddingTop;
    private int mRotation;
    private double mScaleX;
    private double mScaleY;
    private ThemedReactContext mThemedReactContext;
    private int mWidth;

    public static double valueMirroredHorizontally(double elementX, int containerWidth, double scaleX) {
        return (containerWidth - (elementX / scaleX)) * scaleX;
    }

    public TextRecognizerAsyncTask(TextRecognizerAsyncTaskDelegate delegate, ThemedReactContext themedReactContext, byte[] imageData, int width, int height, int rotation, float density, int facing, int viewWidth, int viewHeight, int viewPaddingLeft, int viewPaddingTop) {
        this.mDelegate = delegate;
        this.mImageData = imageData;
        this.mWidth = width;
        this.mHeight = height;
        this.mRotation = rotation;
        this.mImageDimensions = new ImageDimensions(width, height, rotation, facing);
        this.mScaleX = viewWidth / (r1.getWidth() * density);
        this.mScaleY = viewHeight / (this.mImageDimensions.getHeight() * density);
        this.mPaddingLeft = viewPaddingLeft;
        this.mPaddingTop = viewPaddingTop;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public Void doInBackground(Void... ignored) {
        if (!isCancelled() && this.mDelegate != null) {
            TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS).process(InputImage.fromByteArray(this.mImageData, this.mWidth, this.mHeight, getFirebaseRotation(), InputImage.IMAGE_FORMAT_YV12)).addOnSuccessListener(new OnSuccessListener<Text>() { // from class: org.reactnative.camera.tasks.TextRecognizerAsyncTask.2
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public void onSuccess(Text firebaseVisionText) {
                    TextRecognizerAsyncTask.this.mDelegate.onTextRecognized(TextRecognizerAsyncTask.this.serializeEventData(firebaseVisionText.getTextBlocks()));
                    TextRecognizerAsyncTask.this.mDelegate.onTextRecognizerTaskCompleted();
                }
            }).addOnFailureListener(new OnFailureListener() { // from class: org.reactnative.camera.tasks.TextRecognizerAsyncTask.1
                @Override // com.google.android.gms.tasks.OnFailureListener
                public void onFailure(Exception e) {
                    Log.e(TextRecognizerAsyncTask.this.TAG, "Text recognition task failed" + e);
                    TextRecognizerAsyncTask.this.mDelegate.onTextRecognizerTaskCompleted();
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
    public WritableArray serializeEventData(List<Text.TextBlock> textBlocks) {
        WritableArray createArray = Arguments.createArray();
        Iterator<Text.TextBlock> it = textBlocks.iterator();
        while (it.hasNext()) {
            WritableMap serializeBloc = serializeBloc(it.next());
            if (this.mImageDimensions.getFacing() == 1) {
                serializeBloc = rotateTextX(serializeBloc);
            }
            createArray.pushMap(serializeBloc);
        }
        return createArray;
    }

    private WritableMap serializeBloc(Text.TextBlock block) {
        WritableMap createMap = Arguments.createMap();
        WritableArray createArray = Arguments.createArray();
        Iterator<Text.Line> it = block.getLines().iterator();
        while (it.hasNext()) {
            createArray.pushMap(serializeLine(it.next()));
        }
        createMap.putArray("components", createArray);
        createMap.putString("value", block.getText());
        createMap.putMap("bounds", processBounds(block.getBoundingBox()));
        createMap.putString("type", "block");
        return createMap;
    }

    private WritableMap serializeLine(Text.Line line) {
        WritableMap createMap = Arguments.createMap();
        WritableArray createArray = Arguments.createArray();
        Iterator<Text.Element> it = line.getElements().iterator();
        while (it.hasNext()) {
            createArray.pushMap(serializeElement(it.next()));
        }
        createMap.putArray("components", createArray);
        createMap.putString("value", line.getText());
        createMap.putMap("bounds", processBounds(line.getBoundingBox()));
        createMap.putString("type", "line");
        return createMap;
    }

    private WritableMap serializeElement(Text.Element element) {
        WritableMap createMap = Arguments.createMap();
        createMap.putString("value", element.getText());
        createMap.putMap("bounds", processBounds(element.getBoundingBox()));
        createMap.putString("type", "element");
        return createMap;
    }

    private WritableMap processBounds(Rect frame) {
        WritableMap createMap = Arguments.createMap();
        int i = frame.left;
        int i2 = frame.top;
        if (frame.left < this.mWidth / 2) {
            i += this.mPaddingLeft / 2;
        } else if (frame.left > this.mWidth / 2) {
            i -= this.mPaddingLeft / 2;
        }
        if (frame.top < this.mHeight / 2) {
            i2 += this.mPaddingTop / 2;
        } else if (frame.top > this.mHeight / 2) {
            i2 -= this.mPaddingTop / 2;
        }
        createMap.putDouble("x", i * this.mScaleX);
        createMap.putDouble("y", i2 * this.mScaleY);
        WritableMap createMap2 = Arguments.createMap();
        createMap2.putDouble("width", frame.width() * this.mScaleX);
        createMap2.putDouble("height", frame.height() * this.mScaleY);
        WritableMap createMap3 = Arguments.createMap();
        createMap3.putMap("origin", createMap);
        createMap3.putMap("size", createMap2);
        return createMap3;
    }

    private WritableMap rotateTextX(WritableMap text) {
        ReadableMap map = text.getMap("bounds");
        WritableMap positionTranslatedHorizontally = positionTranslatedHorizontally(positionMirroredHorizontally(map.getMap("origin"), this.mImageDimensions.getWidth(), this.mScaleX), -map.getMap("size").getDouble("width"));
        WritableMap createMap = Arguments.createMap();
        createMap.merge(map);
        createMap.putMap("origin", positionTranslatedHorizontally);
        text.putMap("bounds", createMap);
        ReadableArray array = text.getArray("components");
        WritableArray createArray = Arguments.createArray();
        for (int i = 0; i < array.size(); i++) {
            WritableMap createMap2 = Arguments.createMap();
            createMap2.merge(array.getMap(i));
            rotateTextX(createMap2);
            createArray.pushMap(createMap2);
        }
        text.putArray("components", createArray);
        return text;
    }

    public static WritableMap positionTranslatedHorizontally(ReadableMap position, double translateX) {
        WritableMap createMap = Arguments.createMap();
        createMap.merge(position);
        createMap.putDouble("x", position.getDouble("x") + translateX);
        return createMap;
    }

    public static WritableMap positionMirroredHorizontally(ReadableMap position, int containerWidth, double scaleX) {
        WritableMap createMap = Arguments.createMap();
        createMap.merge(position);
        createMap.putDouble("x", valueMirroredHorizontally(position.getDouble("x"), containerWidth, scaleX));
        return createMap;
    }
}
