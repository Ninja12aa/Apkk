package com.google.android.gms.internal.tflite_java;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tflite.client.TfLiteInitializationOptions;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-tflite-java@@16.3.0 */
/* loaded from: classes2.dex */
public final class zzg {
    private final Task zza;
    private final TfLiteInitializationOptions zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzg(Task task, TfLiteInitializationOptions tfLiteInitializationOptions, zzh zzhVar) {
        this.zza = task;
        this.zzb = tfLiteInitializationOptions;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Task zza(TfLiteInitializationOptions tfLiteInitializationOptions) {
        if (!tfLiteInitializationOptions.enableGpuDelegateSupport() || this.zzb.enableGpuDelegateSupport()) {
            return this.zza;
        }
        throw new IllegalStateException("TFLite has already been initialized without GPU delegate support");
    }
}
