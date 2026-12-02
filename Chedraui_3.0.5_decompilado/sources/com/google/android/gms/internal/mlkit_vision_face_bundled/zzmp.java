package com.google.android.gms.internal.mlkit_vision_face_bundled;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Objects;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public class zzmp extends zzmo {
    protected final byte[] zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzmp(byte[] bArr) {
        Objects.requireNonNull(bArr);
        this.zza = bArr;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzmr
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzmr) || zzd() != ((zzmr) obj).zzd()) {
            return false;
        }
        if (zzd() == 0) {
            return true;
        }
        if (obj instanceof zzmp) {
            zzmp zzmpVar = (zzmp) obj;
            int zzk = zzk();
            int zzk2 = zzmpVar.zzk();
            if (zzk != 0 && zzk2 != 0 && zzk != zzk2) {
                return false;
            }
            int zzd = zzd();
            if (zzd > zzmpVar.zzd()) {
                int zzd2 = zzd();
                StringBuilder sb = new StringBuilder(40);
                sb.append("Length too large: ");
                sb.append(zzd);
                sb.append(zzd2);
                throw new IllegalArgumentException(sb.toString());
            }
            if (zzd > zzmpVar.zzd()) {
                int zzd3 = zzmpVar.zzd();
                StringBuilder sb2 = new StringBuilder(59);
                sb2.append("Ran off end of other: 0, ");
                sb2.append(zzd);
                sb2.append(", ");
                sb2.append(zzd3);
                throw new IllegalArgumentException(sb2.toString());
            }
            if (zzmpVar instanceof zzmp) {
                byte[] bArr = this.zza;
                byte[] bArr2 = zzmpVar.zza;
                zzmpVar.zzc();
                int i = 0;
                int i2 = 0;
                while (i < zzd) {
                    if (bArr[i] != bArr2[i2]) {
                        return false;
                    }
                    i++;
                    i2++;
                }
                return true;
            }
            return zzmpVar.zzf(0, zzd).equals(zzf(0, zzd));
        }
        return obj.equals(this);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzmr
    public byte zza(int i) {
        return this.zza[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzmr
    public byte zzb(int i) {
        return this.zza[i];
    }

    protected int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzmr
    public int zzd() {
        return this.zza.length;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzmr
    protected final int zze(int i, int i2, int i3) {
        return zzny.zzd(i, this.zza, 0, i3);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzmr
    public final zzmr zzf(int i, int i2) {
        int zzj = zzj(0, i2, zzd());
        return zzj == 0 ? zzmr.zzb : new zzmm(this.zza, 0, zzj);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzmr
    protected final String zzg(Charset charset) {
        return new String(this.zza, 0, zzd(), charset);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzmr
    public final void zzh(zzmh zzmhVar) throws IOException {
        ((zzmw) zzmhVar).zzc(this.zza, 0, zzd());
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzmr
    public final boolean zzi() {
        return zzqk.zzf(this.zza, 0, zzd());
    }
}
