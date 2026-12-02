package com.google.android.gms.internal.tflite;

/* compiled from: com.google.android.gms:play-services-tflite-impl@@16.3.0 */
/* loaded from: classes2.dex */
final class zzw implements zzu {
    private static final zzu zza = new zzu() { // from class: com.google.android.gms.internal.tflite.zzv
    };
    private volatile zzu zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzw(zzu zzuVar) {
        this.zzb = zzuVar;
    }

    public final String toString() {
        Object obj = this.zzb;
        if (obj == zza) {
            obj = "<supplier that returned null>";
        }
        return "Suppliers.memoize(" + String.valueOf(obj) + ")";
    }
}
