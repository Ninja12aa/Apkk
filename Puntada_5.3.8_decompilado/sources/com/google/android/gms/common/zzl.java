package com.google.android.gms.common;

import java.util.Arrays;

/* loaded from: classes.dex */
final class zzl extends zzk {
    private final byte[] zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzl(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.zza = bArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.common.zzk
    public final byte[] zzc() {
        return this.zza;
    }
}
