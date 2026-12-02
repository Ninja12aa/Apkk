package com.google.android.gms.internal.p002firebaseauthapi;

import java.io.IOException;
import java.util.Arrays;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzyw extends zzyx {
    private final byte[] zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzyw(byte[] bArr, int i, int i2, boolean z, zzyv zzyvVar) {
        super(null);
        this.zzh = Integer.MAX_VALUE;
        this.zzc = bArr;
        this.zzd = i2;
        this.zzf = 0;
    }

    private final void zzv() {
        int i = this.zzd + this.zze;
        this.zzd = i;
        int i2 = this.zzh;
        if (i <= i2) {
            this.zze = 0;
            return;
        }
        int i3 = i - i2;
        this.zze = i3;
        this.zzd = i - i3;
    }

    public final byte zza() throws IOException {
        int i = this.zzf;
        if (i != this.zzd) {
            byte[] bArr = this.zzc;
            this.zzf = i + 1;
            return bArr[i];
        }
        throw zzaae.zzi();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzyx
    public final int zzb() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzyx
    public final int zzc(int i) throws zzaae {
        if (i >= 0) {
            int i2 = i + this.zzf;
            if (i2 >= 0) {
                int i3 = this.zzh;
                if (i2 <= i3) {
                    this.zzh = i2;
                    zzv();
                    return i3;
                }
                throw zzaae.zzi();
            }
            throw zzaae.zzg();
        }
        throw zzaae.zzf();
    }

    public final int zzd() throws IOException {
        int i = this.zzf;
        if (this.zzd - i >= 4) {
            byte[] bArr = this.zzc;
            this.zzf = i + 4;
            return ((bArr[i + 3] & UByte.MAX_VALUE) << 24) | (bArr[i] & UByte.MAX_VALUE) | ((bArr[i + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i + 2] & UByte.MAX_VALUE) << 16);
        }
        throw zzaae.zzi();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzyx
    public final int zzf() throws IOException {
        if (zzp()) {
            this.zzg = 0;
            return 0;
        }
        int zze = zze();
        this.zzg = zze;
        if ((zze >>> 3) != 0) {
            return zze;
        }
        throw zzaae.zzc();
    }

    public final long zzg() throws IOException {
        int i = this.zzf;
        if (this.zzd - i >= 8) {
            byte[] bArr = this.zzc;
            this.zzf = i + 8;
            return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
        }
        throw zzaae.zzi();
    }

    final long zzi() throws IOException {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            j |= (r3 & ByteCompanionObject.MAX_VALUE) << i;
            if ((zza() & ByteCompanionObject.MIN_VALUE) == 0) {
                return j;
            }
        }
        throw zzaae.zze();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzyx
    public final zzyu zzj() throws IOException {
        int zze = zze();
        if (zze > 0) {
            int i = this.zzd;
            int i2 = this.zzf;
            if (zze <= i - i2) {
                zzyu zzo = zzyu.zzo(this.zzc, i2, zze);
                this.zzf += zze;
                return zzo;
            }
        }
        if (zze == 0) {
            return zzyu.zzb;
        }
        if (zze > 0) {
            int i3 = this.zzd;
            int i4 = this.zzf;
            if (zze <= i3 - i4) {
                int i5 = zze + i4;
                this.zzf = i5;
                return zzyu.zzq(Arrays.copyOfRange(this.zzc, i4, i5));
            }
        }
        if (zze <= 0) {
            throw zzaae.zzf();
        }
        throw zzaae.zzi();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzyx
    public final String zzk() throws IOException {
        int zze = zze();
        if (zze > 0) {
            int i = this.zzd;
            int i2 = this.zzf;
            if (zze <= i - i2) {
                String str = new String(this.zzc, i2, zze, zzaac.zza);
                this.zzf += zze;
                return str;
            }
        }
        if (zze == 0) {
            return "";
        }
        if (zze < 0) {
            throw zzaae.zzf();
        }
        throw zzaae.zzi();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzyx
    public final String zzl() throws IOException {
        int zze = zze();
        if (zze > 0) {
            int i = this.zzd;
            int i2 = this.zzf;
            if (zze <= i - i2) {
                String zzd = zzaco.zzd(this.zzc, i2, zze);
                this.zzf += zze;
                return zzd;
            }
        }
        if (zze == 0) {
            return "";
        }
        if (zze <= 0) {
            throw zzaae.zzf();
        }
        throw zzaae.zzi();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzyx
    public final void zzm(int i) throws zzaae {
        if (this.zzg != i) {
            throw zzaae.zzb();
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzyx
    public final void zzn(int i) {
        this.zzh = i;
        zzv();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzyx
    public final boolean zzp() throws IOException {
        return this.zzf == this.zzd;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzyx
    public final boolean zzq() throws IOException {
        return zzh() != 0;
    }

    public final void zzo(int i) throws IOException {
        if (i >= 0) {
            int i2 = this.zzd;
            int i3 = this.zzf;
            if (i <= i2 - i3) {
                this.zzf = i3 + i;
                return;
            }
        }
        if (i < 0) {
            throw zzaae.zzf();
        }
        throw zzaae.zzi();
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0067, code lost:
    
        if (r2[r3] >= 0) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int zze() throws IOException {
        int i;
        int i2 = this.zzf;
        int i3 = this.zzd;
        if (i3 != i2) {
            byte[] bArr = this.zzc;
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b >= 0) {
                this.zzf = i4;
                return b;
            }
            if (i3 - i4 >= 9) {
                int i5 = i4 + 1;
                int i6 = b ^ (bArr[i4] << 7);
                if (i6 < 0) {
                    i = i6 ^ (-128);
                } else {
                    int i7 = i5 + 1;
                    int i8 = i6 ^ (bArr[i5] << 14);
                    if (i8 >= 0) {
                        i = i8 ^ 16256;
                    } else {
                        i5 = i7 + 1;
                        int i9 = i8 ^ (bArr[i7] << 21);
                        if (i9 < 0) {
                            i = i9 ^ (-2080896);
                        } else {
                            i7 = i5 + 1;
                            byte b2 = bArr[i5];
                            i = (i9 ^ (b2 << 28)) ^ 266354560;
                            if (b2 < 0) {
                                i5 = i7 + 1;
                                if (bArr[i7] < 0) {
                                    i7 = i5 + 1;
                                    if (bArr[i5] < 0) {
                                        i5 = i7 + 1;
                                        if (bArr[i7] < 0) {
                                            i7 = i5 + 1;
                                            if (bArr[i5] < 0) {
                                                i5 = i7 + 1;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    i5 = i7;
                }
                this.zzf = i5;
                return i;
            }
        }
        return (int) zzi();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzyx
    public final boolean zzr(int i) throws IOException {
        int zzf;
        int i2 = i & 7;
        int i3 = 0;
        if (i2 == 0) {
            if (this.zzd - this.zzf < 10) {
                while (i3 < 10) {
                    if (zza() < 0) {
                        i3++;
                    }
                }
                throw zzaae.zze();
            }
            while (i3 < 10) {
                byte[] bArr = this.zzc;
                int i4 = this.zzf;
                this.zzf = i4 + 1;
                if (bArr[i4] < 0) {
                    i3++;
                }
            }
            throw zzaae.zze();
            return true;
        }
        if (i2 == 1) {
            zzo(8);
            return true;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                if (i2 == 4) {
                    return false;
                }
                if (i2 == 5) {
                    zzo(4);
                    return true;
                }
                throw zzaae.zza();
            }
            do {
                zzf = zzf();
                if (zzf == 0) {
                    break;
                }
            } while (zzr(zzf));
            zzm(((i >>> 3) << 3) | 4);
            return true;
        }
        zzo(zze());
        return true;
    }

    public final long zzh() throws IOException {
        long j;
        long j2;
        long j3;
        long j4;
        int i;
        int i2 = this.zzf;
        int i3 = this.zzd;
        if (i3 != i2) {
            byte[] bArr = this.zzc;
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b >= 0) {
                this.zzf = i4;
                return b;
            }
            if (i3 - i4 >= 9) {
                int i5 = i4 + 1;
                int i6 = b ^ (bArr[i4] << 7);
                if (i6 >= 0) {
                    int i7 = i5 + 1;
                    int i8 = i6 ^ (bArr[i5] << 14);
                    if (i8 >= 0) {
                        j = i8 ^ 16256;
                    } else {
                        i5 = i7 + 1;
                        int i9 = i8 ^ (bArr[i7] << 21);
                        if (i9 < 0) {
                            i = i9 ^ (-2080896);
                        } else {
                            i7 = i5 + 1;
                            long j5 = (bArr[i5] << 28) ^ i9;
                            if (j5 < 0) {
                                int i10 = i7 + 1;
                                long j6 = j5 ^ (bArr[i7] << 35);
                                if (j6 < 0) {
                                    j3 = -34093383808L;
                                } else {
                                    i7 = i10 + 1;
                                    j5 = j6 ^ (bArr[i10] << 42);
                                    if (j5 >= 0) {
                                        j4 = 4363953127296L;
                                    } else {
                                        i10 = i7 + 1;
                                        j6 = j5 ^ (bArr[i7] << 49);
                                        if (j6 < 0) {
                                            j3 = -558586000294016L;
                                        } else {
                                            i7 = i10 + 1;
                                            j = (j6 ^ (bArr[i10] << 56)) ^ 71499008037633920L;
                                            if (j < 0) {
                                                i10 = i7 + 1;
                                                if (bArr[i7] >= 0) {
                                                    j2 = j;
                                                    i5 = i10;
                                                    this.zzf = i5;
                                                    return j2;
                                                }
                                            }
                                        }
                                    }
                                }
                                j2 = j3 ^ j6;
                                i5 = i10;
                                this.zzf = i5;
                                return j2;
                            }
                            j4 = 266354560;
                            j = j5 ^ j4;
                        }
                    }
                    i5 = i7;
                    j2 = j;
                    this.zzf = i5;
                    return j2;
                }
                i = i6 ^ (-128);
                j2 = i;
                this.zzf = i5;
                return j2;
            }
        }
        return zzi();
    }
}
