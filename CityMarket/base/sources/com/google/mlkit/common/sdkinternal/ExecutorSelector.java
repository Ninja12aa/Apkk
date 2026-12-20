package com.google.mlkit.common.sdkinternal;

import N7.b;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public class ExecutorSelector {
    private final b zza;

    public ExecutorSelector(@NonNull b bVar) {
        this.zza = bVar;
    }

    @NonNull
    public Executor getExecutorToUse(Executor executor) {
        return executor != null ? executor : (Executor) this.zza.get();
    }
}
