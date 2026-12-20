package com.google.mlkit.common.sdkinternal;

import androidx.annotation.NonNull;
import com.google.mlkit.common.sdkinternal.MLTaskInput;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class MLTask<T, S extends MLTaskInput> extends ModelResource {
    public MLTask() {
    }

    public MLTask(@NonNull TaskQueue taskQueue) {
        super(taskQueue);
    }

    @NonNull
    public abstract T run(@NonNull S s10);
}
