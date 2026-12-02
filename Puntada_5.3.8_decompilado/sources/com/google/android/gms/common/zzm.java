package com.google.android.gms.common;

import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
abstract class zzm extends zzk {
    private static final WeakReference zzb = new WeakReference(null);
    private WeakReference zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzm(byte[] bArr) {
        super(bArr);
        this.zza = zzb;
    }

    protected abstract byte[] zzb();

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.common.zzk
    public final byte[] zzc() {
        byte[] bArr;
        synchronized (this) {
            try {
                bArr = (byte[]) this.zza.get();
                if (bArr == null) {
                    bArr = zzb();
                    this.zza = new WeakReference(bArr);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bArr;
    }
}
