package com.google.android.gms.internal.play_billing;

import com.google.common.base.Ascii;
import java.io.IOException;
import kotlinx.coroutines.scheduling.WorkQueueKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.android.billingclient:billing@@9.0.0 */
/* loaded from: classes3.dex */
public final class zzev {
    public static final /* synthetic */ int zza = 0;
    private static volatile int zzb = 100;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zza(byte[] bArr, int i, zzeu zzeuVar) throws zzgs {
        int zzi = zzi(bArr, i, zzeuVar);
        int i2 = zzeuVar.zza;
        if (i2 < 0) {
            throw new zzgs("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i2 > bArr.length - zzi) {
            throw new zzgs("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i2 == 0) {
            zzeuVar.zzc = zzfg.zza;
            return zzi;
        }
        zzeuVar.zzc = zzfg.zzk(bArr, zzi, i2);
        return zzi + i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzb(byte[] bArr, int i) {
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzc(zzhw zzhwVar, byte[] bArr, int i, int i2, int i3, zzeu zzeuVar) throws IOException {
        Object zze = zzhwVar.zze();
        int zzm = zzm(zze, zzhwVar, bArr, i, i2, i3, zzeuVar);
        zzhwVar.zzf(zze);
        zzeuVar.zzc = zze;
        return zzm;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzd(zzhw zzhwVar, byte[] bArr, int i, int i2, zzeu zzeuVar) throws IOException {
        Object zze = zzhwVar.zze();
        int zzn = zzn(zze, zzhwVar, bArr, i, i2, zzeuVar);
        zzhwVar.zzf(zze);
        zzeuVar.zzc = zze;
        return zzn;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zze(zzhw zzhwVar, int i, byte[] bArr, int i2, int i3, zzgl zzglVar, zzeu zzeuVar) throws IOException {
        int zzd = zzd(zzhwVar, bArr, i2, i3, zzeuVar);
        zzglVar.add(zzeuVar.zzc);
        while (zzd < i3) {
            int zzi = zzi(bArr, zzd, zzeuVar);
            if (i != zzeuVar.zza) {
                break;
            }
            zzd = zzd(zzhwVar, bArr, zzi, i3, zzeuVar);
            zzglVar.add(zzeuVar.zzc);
        }
        return zzd;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzf(byte[] bArr, int i, zzgl zzglVar, zzeu zzeuVar) throws IOException {
        zzgh zzghVar = (zzgh) zzglVar;
        int zzi = zzi(bArr, i, zzeuVar);
        int i2 = zzeuVar.zza;
        if (i2 < 0) {
            throw new zzgs("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i2 > bArr.length - zzi) {
            throw new zzgs("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i3 = i2 + zzi;
        while (zzi < i3) {
            zzi = zzi(bArr, zzi, zzeuVar);
            zzghVar.zzh(zzeuVar.zza);
        }
        if (zzi == i3) {
            return zzi;
        }
        throw new zzgs("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzg(byte[] bArr, int i, zzeu zzeuVar) throws zzgs {
        int i2;
        int zzi = zzi(bArr, i, zzeuVar);
        int i3 = zzeuVar.zza;
        if (i3 < 0) {
            throw new zzgs("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i3 == 0) {
            zzeuVar.zzc = "";
            return zzi;
        }
        int i4 = zzix.zza;
        int length = bArr.length;
        if ((((length - zzi) - i3) | zzi | i3) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(zzi), Integer.valueOf(i3)));
        }
        int i5 = zzi + i3;
        char[] cArr = new char[i3];
        int i6 = 0;
        while (zzi < i5) {
            byte b = bArr[zzi];
            if (!zzit.zzd(b)) {
                break;
            }
            zzi++;
            cArr[i6] = (char) b;
            i6++;
        }
        while (zzi < i5) {
            int i7 = zzi + 1;
            byte b2 = bArr[zzi];
            if (zzit.zzd(b2)) {
                cArr[i6] = (char) b2;
                i6++;
                zzi = i7;
                while (zzi < i5) {
                    byte b3 = bArr[zzi];
                    if (zzit.zzd(b3)) {
                        zzi++;
                        cArr[i6] = (char) b3;
                        i6++;
                    }
                }
            } else {
                if (b2 < -32) {
                    if (i7 < i5) {
                        i2 = i6 + 1;
                        zzi += 2;
                        zzit.zzc(b2, bArr[i7], cArr, i6);
                    } else {
                        throw new zzgs("Protocol message had invalid UTF-8.");
                    }
                } else if (b2 < -16) {
                    if (i7 < i5 - 1) {
                        i2 = i6 + 1;
                        int i8 = zzi + 2;
                        zzi += 3;
                        zzit.zzb(b2, bArr[i7], bArr[i8], cArr, i6);
                    } else {
                        throw new zzgs("Protocol message had invalid UTF-8.");
                    }
                } else if (i7 < i5 - 2) {
                    byte b4 = bArr[i7];
                    int i9 = zzi + 3;
                    byte b5 = bArr[zzi + 2];
                    zzi += 4;
                    zzit.zza(b2, b4, b5, bArr[i9], cArr, i6);
                    i6 += 2;
                } else {
                    throw new zzgs("Protocol message had invalid UTF-8.");
                }
                i6 = i2;
            }
        }
        zzeuVar.zzc = new String(cArr, 0, i6);
        return i5;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzh(int i, byte[] bArr, int i2, int i3, zzim zzimVar, zzeu zzeuVar) throws zzgs {
        if ((i >>> 3) == 0) {
            throw new zzgs("Protocol message contained an invalid tag (zero).");
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int zzl = zzl(bArr, i2, zzeuVar);
            zzimVar.zzj(i, Long.valueOf(zzeuVar.zzb));
            return zzl;
        }
        if (i4 == 1) {
            zzimVar.zzj(i, Long.valueOf(zzp(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int zzi = zzi(bArr, i2, zzeuVar);
            int i5 = zzeuVar.zza;
            if (i5 < 0) {
                throw new zzgs("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i5 > bArr.length - zzi) {
                throw new zzgs("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i5 == 0) {
                zzimVar.zzj(i, zzfg.zza);
            } else {
                zzimVar.zzj(i, zzfg.zzk(bArr, zzi, i5));
            }
            return zzi + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw new zzgs("Protocol message contained an invalid tag (zero).");
            }
            zzimVar.zzj(i, Integer.valueOf(zzb(bArr, i2)));
            return i2 + 4;
        }
        int i6 = (i & (-8)) | 4;
        zzim zzf = zzim.zzf();
        int i7 = zzeuVar.zze + 1;
        zzeuVar.zze = i7;
        zzq(i7);
        int i8 = 0;
        while (true) {
            if (i2 >= i3) {
                break;
            }
            int zzi2 = zzi(bArr, i2, zzeuVar);
            i8 = zzeuVar.zza;
            if (i8 == i6) {
                i2 = zzi2;
                break;
            }
            i2 = zzh(i8, bArr, zzi2, i3, zzf, zzeuVar);
        }
        zzeuVar.zze--;
        if (i2 > i3 || i8 != i6) {
            throw new zzgs("Failed to parse the message.");
        }
        zzimVar.zzj(i, zzf);
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzi(byte[] bArr, int i, zzeu zzeuVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return zzj(b, bArr, i2, zzeuVar);
        }
        zzeuVar.zza = b;
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzj(int i, byte[] bArr, int i2, zzeu zzeuVar) {
        byte b = bArr[i2];
        int i3 = i2 + 1;
        int i4 = i & WorkQueueKt.MASK;
        if (b >= 0) {
            zzeuVar.zza = i4 | (b << 7);
            return i3;
        }
        int i5 = i4 | ((b & Byte.MAX_VALUE) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            zzeuVar.zza = i5 | (b2 << Ascii.SO);
            return i6;
        }
        int i7 = i5 | ((b2 & Byte.MAX_VALUE) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            zzeuVar.zza = i7 | (b3 << Ascii.NAK);
            return i8;
        }
        int i9 = i7 | ((b3 & Byte.MAX_VALUE) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            zzeuVar.zza = i9 | (b4 << Ascii.FS);
            return i10;
        }
        int i11 = i9 | ((b4 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                zzeuVar.zza = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzk(int i, byte[] bArr, int i2, int i3, zzgl zzglVar, zzeu zzeuVar) {
        zzgh zzghVar = (zzgh) zzglVar;
        int zzi = zzi(bArr, i2, zzeuVar);
        zzghVar.zzh(zzeuVar.zza);
        while (zzi < i3) {
            int zzi2 = zzi(bArr, zzi, zzeuVar);
            if (i != zzeuVar.zza) {
                break;
            }
            zzi = zzi(bArr, zzi2, zzeuVar);
            zzghVar.zzh(zzeuVar.zza);
        }
        return zzi;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzl(byte[] bArr, int i, zzeu zzeuVar) {
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            zzeuVar.zzb = j;
            return i2;
        }
        int i3 = i + 2;
        byte b = bArr[i2];
        long j2 = (j & 127) | ((b & Byte.MAX_VALUE) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            i4 += 7;
            j2 |= (r10 & Byte.MAX_VALUE) << i4;
            b = bArr[i3];
            i3 = i5;
        }
        zzeuVar.zzb = j2;
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzm(Object obj, zzhw zzhwVar, byte[] bArr, int i, int i2, int i3, zzeu zzeuVar) throws IOException {
        zzhp zzhpVar = (zzhp) zzhwVar;
        int i4 = zzeuVar.zze + 1;
        zzeuVar.zze = i4;
        zzq(i4);
        int zzc = zzhpVar.zzc(obj, bArr, i, i2, i3, zzeuVar);
        zzeuVar.zze--;
        zzeuVar.zzc = obj;
        return zzc;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzn(Object obj, zzhw zzhwVar, byte[] bArr, int i, int i2, zzeu zzeuVar) throws IOException {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = zzj(i4, bArr, i3, zzeuVar);
            i4 = zzeuVar.zza;
        }
        int i5 = i3;
        if (i4 < 0 || i4 > i2 - i5) {
            throw new zzgs("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i6 = zzeuVar.zze + 1;
        zzeuVar.zze = i6;
        zzq(i6);
        int i7 = i4 + i5;
        zzhwVar.zzh(obj, bArr, i5, i7, zzeuVar);
        zzeuVar.zze--;
        zzeuVar.zzc = obj;
        return i7;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzo(int i, byte[] bArr, int i2, int i3, zzeu zzeuVar) throws zzgs {
        if ((i >>> 3) == 0) {
            throw new zzgs("Protocol message contained an invalid tag (zero).");
        }
        int i4 = i & 7;
        if (i4 == 0) {
            return zzl(bArr, i2, zzeuVar);
        }
        if (i4 == 1) {
            return i2 + 8;
        }
        if (i4 == 2) {
            return zzi(bArr, i2, zzeuVar) + zzeuVar.zza;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                return i2 + 4;
            }
            throw new zzgs("Protocol message contained an invalid tag (zero).");
        }
        int i5 = (i & (-8)) | 4;
        int i6 = zzeuVar.zze + 1;
        zzeuVar.zze = i6;
        zzq(i6);
        int i7 = 0;
        while (i2 < i3) {
            i2 = zzi(bArr, i2, zzeuVar);
            i7 = zzeuVar.zza;
            if (i7 == i5) {
                break;
            }
            i2 = zzo(i7, bArr, i2, i3, zzeuVar);
        }
        zzeuVar.zze--;
        if (i2 > i3 || i7 != i5) {
            throw new zzgs("Failed to parse the message.");
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long zzp(byte[] bArr, int i) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48) | ((bArr[i + 7] & 255) << 56);
    }

    private static void zzq(int i) throws zzgs {
        if (i >= zzb) {
            throw new zzgs("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }
}
