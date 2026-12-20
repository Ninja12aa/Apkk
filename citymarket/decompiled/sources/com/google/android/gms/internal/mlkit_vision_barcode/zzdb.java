package com.google.android.gms.internal.mlkit_vision_barcode;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
final class zzdb extends WeakReference<Throwable> {
    private final int zza;

    public zzdb(Throwable th, ReferenceQueue<Throwable> referenceQueue) {
        super(th, referenceQueue);
        this.zza = System.identityHashCode(th);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == zzdb.class) {
            if (this == obj) {
                return true;
            }
            zzdb zzdbVar = (zzdb) obj;
            if (this.zza == zzdbVar.zza && get() == zzdbVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.zza;
    }
}
