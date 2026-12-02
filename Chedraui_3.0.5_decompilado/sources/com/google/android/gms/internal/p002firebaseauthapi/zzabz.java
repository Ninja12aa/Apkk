package com.google.android.gms.internal.p002firebaseauthapi;

import java.io.IOException;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
abstract class zzabz<T, B> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract int zza(T t);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract int zzb(T t);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract B zzc(Object obj);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract T zzd(Object obj);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract T zze(T t, T t2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract B zzf();

    abstract T zzg(B b);

    abstract void zzh(B b, int i, int i2);

    abstract void zzi(B b, int i, long j);

    abstract void zzj(B b, int i, T t);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void zzk(B b, int i, zzyu zzyuVar);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void zzl(B b, int i, long j);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void zzm(Object obj);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void zzn(Object obj, B b);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void zzo(Object obj, T t);

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zzp(B b, zzabk zzabkVar) throws IOException {
        int zzd = zzabkVar.zzd();
        int i = zzd >>> 3;
        int i2 = zzd & 7;
        if (i2 == 0) {
            zzl(b, i, zzabkVar.zzl());
            return true;
        }
        if (i2 == 1) {
            zzi(b, i, zzabkVar.zzk());
            return true;
        }
        if (i2 == 2) {
            zzk(b, i, zzabkVar.zzp());
            return true;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                return false;
            }
            if (i2 == 5) {
                zzh(b, i, zzabkVar.zzf());
                return true;
            }
            throw zzaae.zza();
        }
        B zzf = zzf();
        int i3 = 4 | (i << 3);
        while (zzabkVar.zzc() != Integer.MAX_VALUE && zzp(zzf, zzabkVar)) {
        }
        if (i3 != zzabkVar.zzd()) {
            throw zzaae.zzb();
        }
        zzg(zzf);
        zzj(b, i, zzf);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract boolean zzq(zzabk zzabkVar);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void zzr(T t, zzzf zzzfVar) throws IOException;
}
