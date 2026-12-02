package org.reactnative.camera.tasks;

import com.facebook.react.bridge.WritableArray;

/* loaded from: classes3.dex */
public interface TextRecognizerAsyncTaskDelegate {
    void onTextRecognized(WritableArray serializedData);

    void onTextRecognizerTaskCompleted();
}
