package com.google.android.libraries.places.internal;

import com.google.common.primitives.UnsignedBytes;
import java.math.RoundingMode;
import java.util.Arrays;

/* loaded from: classes2.dex */
class zzlb extends zzlc {
    final zzky zzb;
    final Character zzc;

    zzlb(zzky zzkyVar, Character ch) {
        this.zzb = zzkyVar;
        if (ch != null && zzkyVar.zzb(ch.charValue())) {
            throw new IllegalArgumentException(zzhf.zza("Padding character %s was already in alphabet", ch));
        }
        this.zzc = ch;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzlb) {
            zzlb zzlbVar = (zzlb) obj;
            if (this.zzb.equals(zzlbVar.zzb) && zzgw.zza(this.zzc, zzlbVar.zzc)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.zzb.hashCode() ^ Arrays.hashCode(new Object[]{this.zzc});
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("BaseEncoding.");
        sb2.append(this.zzb.toString());
        if (8 % this.zzb.zzb != 0) {
            if (this.zzc == null) {
                str = ".omitPadding()";
            } else {
                sb2.append(".withPadChar('");
                sb2.append(this.zzc);
                str = "')";
            }
            sb2.append(str);
        }
        return sb2.toString();
    }

    @Override // com.google.android.libraries.places.internal.zzlc
    void zza(Appendable appendable, byte[] bArr, int i10, int i11) {
        int i12 = 0;
        zzha.zzg(0, i11, bArr.length);
        while (i12 < i11) {
            zzc(appendable, bArr, i12, Math.min(this.zzb.zzd, i11 - i12));
            i12 += this.zzb.zzd;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzlc
    final int zzb(int i10) {
        zzky zzkyVar = this.zzb;
        return zzkyVar.zzc * zzaax.zza(i10, zzkyVar.zzd, RoundingMode.CEILING);
    }

    final void zzc(Appendable appendable, byte[] bArr, int i10, int i11) {
        zzha.zzg(i10, i10 + i11, bArr.length);
        int i12 = 0;
        zzha.zzd(i11 <= this.zzb.zzd);
        long j10 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            j10 = (j10 | (bArr[i10 + i13] & UnsignedBytes.MAX_VALUE)) << 8;
        }
        int i14 = ((i11 + 1) * 8) - this.zzb.zzb;
        while (i12 < i11 * 8) {
            zzky zzkyVar = this.zzb;
            appendable.append(zzkyVar.zza(((int) (j10 >>> (i14 - i12))) & zzkyVar.zza));
            i12 += this.zzb.zzb;
        }
        if (this.zzc != null) {
            while (i12 < this.zzb.zzd * 8) {
                appendable.append(this.zzc.charValue());
                i12 += this.zzb.zzb;
            }
        }
    }

    zzlb(String str, String str2, Character ch) {
        this(new zzky(str, str2.toCharArray()), ch);
    }
}
