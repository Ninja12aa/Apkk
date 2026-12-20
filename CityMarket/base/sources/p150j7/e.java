package p150j7;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: Base64.java */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f30595a = Charset.forName("UTF-8");

    /* JADX INFO: compiled from: Base64.java */
    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public byte[] f30596a;
    }

    /* JADX INFO: compiled from: Base64.java */
    public static class b extends a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int[] f30597e = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int[] f30598f = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f30599b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f30600c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int[] f30601d;

        public b(int i10, byte[] bArr) {
            this.f30596a = bArr;
            this.f30601d = (i10 & 8) == 0 ? f30597e : f30598f;
            this.f30599b = 0;
            this.f30600c = 0;
        }
    }

    /* JADX INFO: compiled from: Base64.java */
    public static class c extends a {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final byte[] f30602i = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final byte[] f30603j = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f30604b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f30605c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f30606d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f30607e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f30608f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f30609g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final byte[] f30610h;

        public c(int i10, byte[] bArr) {
            this.f30596a = bArr;
            this.f30607e = (i10 & 1) == 0;
            boolean z10 = (i10 & 2) == 0;
            this.f30608f = z10;
            this.f30609g = (i10 & 4) != 0;
            this.f30610h = (i10 & 8) == 0 ? f30602i : f30603j;
            this.f30604b = new byte[2];
            this.f30605c = 0;
            this.f30606d = z10 ? 19 : -1;
        }
    }

    private e() {
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00d4  */
    public static byte[] a(String str) {
        byte[] bytes = str.getBytes(f30595a);
        int length = bytes.length;
        b bVar = new b(0, new byte[(length * 3) / 4]);
        int i10 = bVar.f30599b;
        if (i10 != 6) {
            int i11 = bVar.f30600c;
            byte[] bArr = bVar.f30596a;
            int i12 = 0;
            int i13 = 0;
            while (i12 < length) {
                int[] iArr = bVar.f30601d;
                if (i10 == 0) {
                    while (true) {
                        int i14 = i12 + 4;
                        if (i14 > length) {
                            break;
                        }
                        i11 = iArr[bytes[i12 + 3] & 255] | (iArr[bytes[i12 + 1] & 255] << 12) | (iArr[bytes[i12] & 255] << 18) | (iArr[bytes[i12 + 2] & 255] << 6);
                        if (i11 < 0) {
                            break;
                        }
                        bArr[i13 + 2] = (byte) i11;
                        bArr[i13 + 1] = (byte) (i11 >> 8);
                        bArr[i13] = (byte) (i11 >> 16);
                        i13 += 3;
                        i12 = i14;
                    }
                    if (i12 >= length) {
                        break;
                    }
                }
                int i15 = i12 + 1;
                int i16 = iArr[bytes[i12] & 255];
                if (i10 != 0) {
                    if (i10 == 1) {
                        if (i16 >= 0) {
                            i11 = (i11 << 6) | i16;
                        } else if (i16 != -1) {
                            bVar.f30599b = 6;
                        }
                        i12 = i15;
                    } else if (i10 == 2) {
                        if (i16 >= 0) {
                            i11 = (i11 << 6) | i16;
                        } else if (i16 == -2) {
                            bArr[i13] = (byte) (i11 >> 4);
                            i13++;
                            i10 = 4;
                        } else if (i16 != -1) {
                            bVar.f30599b = 6;
                        }
                        i12 = i15;
                    } else if (i10 == 3) {
                        if (i16 >= 0) {
                            int i17 = (i11 << 6) | i16;
                            bArr[i13 + 2] = (byte) i17;
                            bArr[i13 + 1] = (byte) (i17 >> 8);
                            bArr[i13] = (byte) (i17 >> 16);
                            i13 += 3;
                            i11 = i17;
                            i10 = 0;
                        } else if (i16 == -2) {
                            bArr[i13 + 1] = (byte) (i11 >> 2);
                            bArr[i13] = (byte) (i11 >> 10);
                            i13 += 2;
                            i10 = 5;
                        } else if (i16 != -1) {
                            bVar.f30599b = 6;
                        }
                        i12 = i15;
                    } else if (i10 == 4) {
                        if (i16 != -2) {
                            if (i16 != -1) {
                                bVar.f30599b = 6;
                            }
                        }
                        i12 = i15;
                    } else if (i10 == 5 && i16 != -1) {
                        bVar.f30599b = 6;
                    } else {
                        i12 = i15;
                    }
                    i10++;
                    i12 = i15;
                } else {
                    if (i16 >= 0) {
                        i10++;
                        i11 = i16;
                    } else if (i16 != -1) {
                        bVar.f30599b = 6;
                    }
                    i12 = i15;
                }
            }
            if (i10 != 1) {
                if (i10 == 2) {
                    bArr[i13] = (byte) (i11 >> 4);
                    i13++;
                } else if (i10 == 3) {
                    int i18 = i13 + 1;
                    bArr[i13] = (byte) (i11 >> 10);
                    i13 += 2;
                    bArr[i18] = (byte) (i11 >> 2);
                } else if (i10 == 4) {
                    bVar.f30599b = 6;
                }
                bVar.f30599b = i10;
                byte[] bArr2 = bVar.f30596a;
                if (i13 == bArr2.length) {
                    return bArr2;
                }
                byte[] bArr3 = new byte[i13];
                System.arraycopy(bArr2, 0, bArr3, 0, i13);
                return bArr3;
            }
            bVar.f30599b = 6;
        }
        throw new IllegalArgumentException("bad base-64");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007d  */
    public static String b(byte[] bArr) {
        int i10;
        int i11;
        int i12;
        byte b10;
        byte b11;
        int i13;
        byte b12;
        int i14;
        int length = bArr.length;
        c cVar = new c(2, null);
        int i15 = (length / 3) * 4;
        boolean z10 = cVar.f30607e;
        if (!z10) {
            int i16 = length % 3;
            if (i16 == 1) {
                i15 += 2;
            } else if (i16 == 2) {
                i15 += 3;
            }
        } else if (length % 3 > 0) {
            i15 += 4;
        }
        boolean z11 = cVar.f30609g;
        boolean z12 = cVar.f30608f;
        if (z12 && length > 0) {
            i15 += (((length - 1) / 57) + 1) * (z11 ? 2 : 1);
        }
        byte[] bArr2 = new byte[i15];
        cVar.f30596a = bArr2;
        int i17 = cVar.f30606d;
        int i18 = cVar.f30605c;
        byte[] bArr3 = cVar.f30604b;
        if (i18 != 1) {
            if (i18 == 2 && 1 <= length) {
                i10 = ((bArr3[1] & 255) << 8) | ((bArr3[0] & 255) << 16) | (bArr[0] & 255);
                cVar.f30605c = 0;
                i11 = 1;
            } else {
                i10 = -1;
                i11 = 0;
            }
        } else if (2 <= length) {
            i10 = ((bArr3[0] & 255) << 16) | ((bArr[0] & 255) << 8) | (bArr[1] & 255);
            cVar.f30605c = 0;
            i11 = 2;
        } else {
            i10 = -1;
            i11 = 0;
        }
        byte[] bArr4 = cVar.f30610h;
        if (i10 != -1) {
            bArr2[0] = bArr4[(i10 >> 18) & 63];
            bArr2[1] = bArr4[(i10 >> 12) & 63];
            bArr2[2] = bArr4[(i10 >> 6) & 63];
            bArr2[3] = bArr4[i10 & 63];
            i17--;
            i12 = 4;
            if (i17 == 0) {
                if (z11) {
                    bArr2[4] = 13;
                    i12 = 5;
                }
                bArr2[i12] = 10;
                i12++;
                i17 = 19;
            }
        } else {
            i12 = 0;
        }
        while (true) {
            i11 += 3;
            if (i11 > length) {
                break;
            }
            int i19 = ((bArr[i11] & 255) << 16) | ((bArr[i11 + 1] & 255) << 8) | (bArr[i11 + 2] & 255);
            bArr2[i12] = bArr4[(i19 >> 18) & 63];
            bArr2[i12 + 1] = bArr4[(i19 >> 12) & 63];
            bArr2[i12 + 2] = bArr4[(i19 >> 6) & 63];
            bArr2[i12 + 3] = bArr4[i19 & 63];
            int i20 = i12 + 4;
            i17--;
            if (i17 == 0) {
                if (z11) {
                    bArr2[i20] = 13;
                    i20 = i12 + 5;
                }
                i12 = i20 + 1;
                bArr2[i20] = 10;
                i17 = 19;
            } else {
                i12 = i20;
            }
        }
        int i21 = cVar.f30605c;
        int i22 = i11 - i21;
        if (i22 == length - 1) {
            if (i21 > 0) {
                b12 = bArr3[0];
                i14 = 1;
            } else {
                b12 = bArr[i11];
                i14 = 0;
            }
            int i23 = (b12 & 255) << 4;
            cVar.f30605c = i21 - i14;
            bArr2[i12] = bArr4[(i23 >> 6) & 63];
            int i24 = i12 + 2;
            bArr2[i12 + 1] = bArr4[i23 & 63];
            if (z10) {
                bArr2[i24] = 61;
                i24 = i12 + 4;
                bArr2[i12 + 3] = 61;
            }
            if (z12) {
                if (z11) {
                    bArr2[i24] = 13;
                    i24++;
                }
                bArr2[i24] = 10;
            }
        } else if (i22 == length - 2) {
            int i25 = 1;
            if (i21 > 1) {
                b10 = bArr3[0];
            } else {
                int i26 = i11 + 1;
                byte b13 = bArr[i11];
                i11 = i26;
                i25 = 0;
                b10 = b13;
            }
            int i27 = (b10 & 255) << 10;
            if (i21 > 0) {
                i13 = i25 + 1;
                b11 = bArr3[i25];
            } else {
                int i28 = i25;
                b11 = bArr[i11];
                i13 = i28;
            }
            int i29 = ((b11 & 255) << 2) | i27;
            cVar.f30605c = i21 - i13;
            bArr2[i12] = bArr4[(i29 >> 12) & 63];
            bArr2[i12 + 1] = bArr4[(i29 >> 6) & 63];
            int i30 = i12 + 3;
            bArr2[i12 + 2] = bArr4[i29 & 63];
            if (z10) {
                bArr2[i30] = 61;
                i30 = i12 + 4;
            }
            if (z12) {
                if (z11) {
                    bArr2[i30] = 13;
                    i30++;
                }
                bArr2[i30] = 10;
            }
        } else if (z12 && i12 > 0 && i17 != 19) {
            if (z11) {
                bArr2[i12] = 13;
                i12++;
            }
            bArr2[i12] = 10;
        }
        cVar.f30606d = i17;
        return new String(cVar.f30596a, StandardCharsets.US_ASCII);
    }
}
