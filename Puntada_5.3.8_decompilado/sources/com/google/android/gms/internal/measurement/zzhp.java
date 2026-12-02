package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public abstract class zzhp implements zzks {
    public abstract /* synthetic */ Object clone();

    public abstract zzhp zza(byte[] bArr, int i, int i2);

    public abstract zzhp zza(byte[] bArr, int i, int i2, zzix zzixVar);

    @Override // com.google.android.gms.internal.measurement.zzks
    public final /* synthetic */ zzks zza(byte[] bArr) {
        return zza(bArr, 0, bArr.length);
    }

    @Override // com.google.android.gms.internal.measurement.zzks
    public final /* synthetic */ zzks zza(byte[] bArr, zzix zzixVar) {
        return zza(bArr, 0, bArr.length, zzixVar);
    }
}
