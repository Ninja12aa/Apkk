package com.google.android.libraries.places.internal;

import com.google.common.primitives.UnsignedBytes;

/* loaded from: classes2.dex */
final class zzkz extends zzlb {
    final char[] zza;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    zzkz(String str, String str2) {
        super(r4, null);
        char[] cArr;
        zzky zzkyVar = new zzky("base16()", "0123456789ABCDEF".toCharArray());
        this.zza = new char[512];
        cArr = zzkyVar.zzf;
        zzha.zzd(cArr.length == 16);
        for (int i10 = 0; i10 < 256; i10++) {
            this.zza[i10] = zzkyVar.zza(i10 >>> 4);
            this.zza[i10 | 256] = zzkyVar.zza(i10 & 15);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzlb, com.google.android.libraries.places.internal.zzlc
    final void zza(Appendable appendable, byte[] bArr, int i10, int i11) {
        zzha.zzg(0, i11, bArr.length);
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = bArr[i12] & UnsignedBytes.MAX_VALUE;
            appendable.append(this.zza[i13]);
            appendable.append(this.zza[i13 | 256]);
        }
    }
}
