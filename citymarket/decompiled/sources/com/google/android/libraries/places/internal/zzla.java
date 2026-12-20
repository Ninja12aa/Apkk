package com.google.android.libraries.places.internal;

import com.google.common.primitives.UnsignedBytes;

/* loaded from: classes2.dex */
final class zzla extends zzlb {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    zzla(String str, String str2, Character ch) {
        super(r0, ch);
        char[] cArr;
        zzky zzkyVar = new zzky(str, str2.toCharArray());
        cArr = zzkyVar.zzf;
        zzha.zzd(cArr.length == 64);
    }

    @Override // com.google.android.libraries.places.internal.zzlb, com.google.android.libraries.places.internal.zzlc
    final void zza(Appendable appendable, byte[] bArr, int i10, int i11) {
        int i12 = 0;
        zzha.zzg(0, i11, bArr.length);
        int i13 = i11;
        while (i13 >= 3) {
            int i14 = i12 + 3;
            int i15 = ((bArr[i12] & UnsignedBytes.MAX_VALUE) << 16) | ((bArr[i12 + 1] & UnsignedBytes.MAX_VALUE) << 8) | (bArr[i12 + 2] & UnsignedBytes.MAX_VALUE);
            appendable.append(this.zzb.zza(i15 >>> 18));
            appendable.append(this.zzb.zza((i15 >>> 12) & 63));
            appendable.append(this.zzb.zza((i15 >>> 6) & 63));
            appendable.append(this.zzb.zza(i15 & 63));
            i13 -= 3;
            i12 = i14;
        }
        if (i12 < i11) {
            zzc(appendable, bArr, i12, i11 - i12);
        }
    }
}
