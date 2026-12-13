package io.capawesome.capacitorjs.plugins.mlkit.barcodescanning.interfaces;

import io.capawesome.capacitorjs.plugins.mlkit.barcodescanning.interfaces.Result;

/* loaded from: classes2.dex */
public interface NonEmptyResultCallback<T extends Result> extends ResultCallback {
    void success(T t);
}
