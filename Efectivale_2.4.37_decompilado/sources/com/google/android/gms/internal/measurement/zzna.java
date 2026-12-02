package com.google.android.gms.internal.measurement;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class zzna extends zzmz {
    @Override // com.google.android.gms.internal.measurement.zzmz
    final int zza(int i6, byte[] bArr, int i7, int i8) {
        while (i7 < i8 && bArr[i7] >= 0) {
            i7++;
        }
        if (i7 >= i8) {
            return 0;
        }
        while (i7 < i8) {
            int i9 = i7 + 1;
            byte b7 = bArr[i7];
            if (b7 < 0) {
                if (b7 < -32) {
                    if (i9 < i8) {
                        if (b7 >= -62) {
                            i7 += 2;
                            if (bArr[i9] > -65) {
                            }
                        }
                        return -1;
                    }
                    return b7;
                }
                if (b7 < -16) {
                    if (i9 >= i8 - 1) {
                        return zznc.zza(bArr, i9, i8);
                    }
                    int i10 = i7 + 2;
                    byte b8 = bArr[i9];
                    if (b8 > -65 || (b7 == -32 && b8 < -96)) {
                        return -1;
                    }
                    if (b7 == -19 && b8 >= -96) {
                        return -1;
                    }
                    i7 += 3;
                    if (bArr[i10] > -65) {
                        return -1;
                    }
                } else {
                    if (i9 >= i8 - 2) {
                        return zznc.zza(bArr, i9, i8);
                    }
                    int i11 = i7 + 2;
                    byte b9 = bArr[i9];
                    if (b9 <= -65 && (((b7 << 28) + (b9 + 112)) >> 30) == 0) {
                        int i12 = i7 + 3;
                        if (bArr[i11] <= -65) {
                            i7 += 4;
                            if (bArr[i12] > -65) {
                            }
                        }
                    }
                    return -1;
                }
            } else {
                i7 = i9;
            }
        }
        return 0;
    }
}
