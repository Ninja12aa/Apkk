package com.google.android.gms.internal.tflite_java;

import android.content.Context;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.gms.tflite.client.TfLiteClient;
import com.google.android.gms.tflite.client.TfLiteInitializationOptions;
import com.google.android.gms.tflite.dynamite.NativeInitializationHandle;
import com.google.android.gms.tflite.dynamite.TfLiteDynamite;
import j$.util.DesugarCollections;
import java.util.EnumMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: com.google.android.gms:play-services-tflite-java@@16.3.0 */
/* loaded from: classes2.dex */
public abstract class zzi {
    private static final Map zza = DesugarCollections.synchronizedMap(new EnumMap(zzo.class));
    private final Executor zzb;
    private final zzo zzc;
    private final TfLiteClient zzd;

    /* JADX INFO: Access modifiers changed from: protected */
    public zzi(Context context, Executor executor, zzo zzoVar) {
        TfLiteClient client = TfLiteDynamite.getClient(context, zzoVar.zza(), executor);
        this.zzb = executor;
        this.zzc = zzoVar;
        this.zzd = client;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final /* synthetic */ Task zza(NativeInitializationHandle nativeInitializationHandle) throws Exception {
        try {
            zzc();
            initializeNative(nativeInitializationHandle.getInternal());
            return Tasks.forResult(null);
        } catch (UnsatisfiedLinkError e) {
            return Tasks.forException(new Exception("Native initialization method not found", e));
        }
    }

    protected abstract void initializeNative(Object obj);

    public Task zzb(TfLiteInitializationOptions tfLiteInitializationOptions) {
        Map map = zza;
        synchronized (map) {
            zzg zzgVar = (zzg) map.get(this.zzc);
            if (zzgVar == null) {
                Task<TContinuationResult> onSuccessTask = this.zzd.getTfLiteNativeInitializationHandle(tfLiteInitializationOptions).onSuccessTask(this.zzb, new SuccessContinuation() { // from class: com.google.android.gms.internal.tflite_java.zzf
                    @Override // com.google.android.gms.tasks.SuccessContinuation
                    public final Task then(Object obj) {
                        Task zza2;
                        zza2 = zzi.this.zza((NativeInitializationHandle) obj);
                        return zza2;
                    }
                });
                map.put(this.zzc, new zzg(onSuccessTask, tfLiteInitializationOptions, null));
                onSuccessTask.addOnFailureListener(zzn.zza(), new OnFailureListener() { // from class: com.google.android.gms.internal.tflite_java.zze
                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final void onFailure(Exception exc) {
                        zzi.zza.remove(zzi.this.zzc);
                    }
                });
                return onSuccessTask;
            }
            return zzgVar.zza(tfLiteInitializationOptions);
        }
    }

    protected void zzc() throws UnsatisfiedLinkError {
    }

    public final TfLiteClient zze() {
        return this.zzd;
    }
}
