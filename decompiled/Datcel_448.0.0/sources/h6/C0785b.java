package h6;

import V5.m;
import V5.o;
import java.util.ArrayList;
import java.util.EnumMap;

/* renamed from: h6.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0785b extends h {

    /* renamed from: a, reason: collision with root package name */
    public static final int[][] f12357a = {new int[]{2, 1, 2, 2, 2, 2}, new int[]{2, 2, 2, 1, 2, 2}, new int[]{2, 2, 2, 2, 2, 1}, new int[]{1, 2, 1, 2, 2, 3}, new int[]{1, 2, 1, 3, 2, 2}, new int[]{1, 3, 1, 2, 2, 2}, new int[]{1, 2, 2, 2, 1, 3}, new int[]{1, 2, 2, 3, 1, 2}, new int[]{1, 3, 2, 2, 1, 2}, new int[]{2, 2, 1, 2, 1, 3}, new int[]{2, 2, 1, 3, 1, 2}, new int[]{2, 3, 1, 2, 1, 2}, new int[]{1, 1, 2, 2, 3, 2}, new int[]{1, 2, 2, 1, 3, 2}, new int[]{1, 2, 2, 2, 3, 1}, new int[]{1, 1, 3, 2, 2, 2}, new int[]{1, 2, 3, 1, 2, 2}, new int[]{1, 2, 3, 2, 2, 1}, new int[]{2, 2, 3, 2, 1, 1}, new int[]{2, 2, 1, 1, 3, 2}, new int[]{2, 2, 1, 2, 3, 1}, new int[]{2, 1, 3, 2, 1, 2}, new int[]{2, 2, 3, 1, 1, 2}, new int[]{3, 1, 2, 1, 3, 1}, new int[]{3, 1, 1, 2, 2, 2}, new int[]{3, 2, 1, 1, 2, 2}, new int[]{3, 2, 1, 2, 2, 1}, new int[]{3, 1, 2, 2, 1, 2}, new int[]{3, 2, 2, 1, 1, 2}, new int[]{3, 2, 2, 2, 1, 1}, new int[]{2, 1, 2, 1, 2, 3}, new int[]{2, 1, 2, 3, 2, 1}, new int[]{2, 3, 2, 1, 2, 1}, new int[]{1, 1, 1, 3, 2, 3}, new int[]{1, 3, 1, 1, 2, 3}, new int[]{1, 3, 1, 3, 2, 1}, new int[]{1, 1, 2, 3, 1, 3}, new int[]{1, 3, 2, 1, 1, 3}, new int[]{1, 3, 2, 3, 1, 1}, new int[]{2, 1, 1, 3, 1, 3}, new int[]{2, 3, 1, 1, 1, 3}, new int[]{2, 3, 1, 3, 1, 1}, new int[]{1, 1, 2, 1, 3, 3}, new int[]{1, 1, 2, 3, 3, 1}, new int[]{1, 3, 2, 1, 3, 1}, new int[]{1, 1, 3, 1, 2, 3}, new int[]{1, 1, 3, 3, 2, 1}, new int[]{1, 3, 3, 1, 2, 1}, new int[]{3, 1, 3, 1, 2, 1}, new int[]{2, 1, 1, 3, 3, 1}, new int[]{2, 3, 1, 1, 3, 1}, new int[]{2, 1, 3, 1, 1, 3}, new int[]{2, 1, 3, 3, 1, 1}, new int[]{2, 1, 3, 1, 3, 1}, new int[]{3, 1, 1, 1, 2, 3}, new int[]{3, 1, 1, 3, 2, 1}, new int[]{3, 3, 1, 1, 2, 1}, new int[]{3, 1, 2, 1, 1, 3}, new int[]{3, 1, 2, 3, 1, 1}, new int[]{3, 3, 2, 1, 1, 1}, new int[]{3, 1, 4, 1, 1, 1}, new int[]{2, 2, 1, 4, 1, 1}, new int[]{4, 3, 1, 1, 1, 1}, new int[]{1, 1, 1, 2, 2, 4}, new int[]{1, 1, 1, 4, 2, 2}, new int[]{1, 2, 1, 1, 2, 4}, new int[]{1, 2, 1, 4, 2, 1}, new int[]{1, 4, 1, 1, 2, 2}, new int[]{1, 4, 1, 2, 2, 1}, new int[]{1, 1, 2, 2, 1, 4}, new int[]{1, 1, 2, 4, 1, 2}, new int[]{1, 2, 2, 1, 1, 4}, new int[]{1, 2, 2, 4, 1, 1}, new int[]{1, 4, 2, 1, 1, 2}, new int[]{1, 4, 2, 2, 1, 1}, new int[]{2, 4, 1, 2, 1, 1}, new int[]{2, 2, 1, 1, 1, 4}, new int[]{4, 1, 3, 1, 1, 1}, new int[]{2, 4, 1, 1, 1, 2}, new int[]{1, 3, 4, 1, 1, 1}, new int[]{1, 1, 1, 2, 4, 2}, new int[]{1, 2, 1, 1, 4, 2}, new int[]{1, 2, 1, 2, 4, 1}, new int[]{1, 1, 4, 2, 1, 2}, new int[]{1, 2, 4, 1, 1, 2}, new int[]{1, 2, 4, 2, 1, 1}, new int[]{4, 1, 1, 2, 1, 2}, new int[]{4, 2, 1, 1, 1, 2}, new int[]{4, 2, 1, 2, 1, 1}, new int[]{2, 1, 2, 1, 4, 1}, new int[]{2, 1, 4, 1, 2, 1}, new int[]{4, 1, 2, 1, 2, 1}, new int[]{1, 1, 1, 1, 4, 3}, new int[]{1, 1, 1, 3, 4, 1}, new int[]{1, 3, 1, 1, 4, 1}, new int[]{1, 1, 4, 1, 1, 3}, new int[]{1, 1, 4, 3, 1, 1}, new int[]{4, 1, 1, 1, 1, 3}, new int[]{4, 1, 1, 3, 1, 1}, new int[]{1, 1, 3, 1, 4, 1}, new int[]{1, 1, 4, 1, 3, 1}, new int[]{3, 1, 1, 1, 4, 1}, new int[]{4, 1, 1, 1, 3, 1}, new int[]{2, 1, 1, 4, 1, 2}, new int[]{2, 1, 1, 2, 1, 4}, new int[]{2, 1, 1, 2, 3, 2}, new int[]{2, 3, 3, 1, 1, 1, 2}};

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x01aa, code lost:
    
        if (r9 != 0) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0153, code lost:
    
        if (r9 != 0) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0155, code lost:
    
        r3 = r23;
        r9 = r3;
        r10 = r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x015c A[PHI: r9 r20 r25
      0x015c: PHI (r9v11 int) = (r9v7 int), (r9v7 int), (r9v7 int), (r9v7 int), (r9v7 int), (r9v12 int), (r9v7 int), (r9v7 int), (r9v7 int), (r9v7 int) binds: [B:113:0x0187, B:114:0x018b, B:118:0x0197, B:117:0x0193, B:105:0x016c, B:99:0x015a, B:87:0x0134, B:88:0x0138, B:92:0x0144, B:91:0x0140] A[DONT_GENERATE, DONT_INLINE]
      0x015c: PHI (r20v4 int) = 
      (r20v1 int)
      (r20v1 int)
      (r20v1 int)
      (r20v1 int)
      (r20v3 int)
      (r20v1 int)
      (r20v1 int)
      (r20v1 int)
      (r20v1 int)
      (r20v1 int)
     binds: [B:113:0x0187, B:114:0x018b, B:118:0x0197, B:117:0x0193, B:105:0x016c, B:99:0x015a, B:87:0x0134, B:88:0x0138, B:92:0x0144, B:91:0x0140] A[DONT_GENERATE, DONT_INLINE]
      0x015c: PHI (r25v9 int) = 
      (r25v5 int)
      (r25v5 int)
      (r25v5 int)
      (r25v5 int)
      (r25v7 int)
      (r25v10 int)
      (r25v15 int)
      (r25v15 int)
      (r25v15 int)
      (r25v15 int)
     binds: [B:113:0x0187, B:114:0x018b, B:118:0x0197, B:117:0x0193, B:105:0x016c, B:99:0x015a, B:87:0x0134, B:88:0x0138, B:92:0x0144, B:91:0x0140] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0164 A[PHI: r25
      0x0164: PHI (r25v8 int) = (r25v5 int), (r25v15 int) binds: [B:113:0x0187, B:87:0x0134] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b3  */
    @Override // h6.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final m c(int i9, Z5.a aVar, EnumMap enumMap) {
        int i10;
        int[][] iArr;
        float f9;
        char c3;
        char c9;
        int i11;
        int i12 = 1;
        int i13 = 0;
        boolean z8 = enumMap != null && enumMap.containsKey(V5.c.f7063t);
        int i14 = aVar.f8176b;
        int e9 = aVar.e(0);
        int i15 = 6;
        int[] iArr2 = new int[6];
        boolean z9 = false;
        int i16 = 0;
        int i17 = e9;
        while (e9 < i14) {
            if (aVar.d(e9) != z9) {
                iArr2[i16] = iArr2[i16] + i12;
                i10 = i12;
            } else {
                if (i16 == 5) {
                    int i18 = 103;
                    int i19 = -1;
                    float f10 = 0.25f;
                    while (true) {
                        iArr = f12357a;
                        i10 = i12;
                        f9 = 0.7f;
                        if (i18 > 105) {
                            break;
                        }
                        float e10 = h.e(iArr2, iArr[i18], 0.7f);
                        if (e10 < f10) {
                            f10 = e10;
                            i19 = i18;
                        }
                        i18++;
                        i12 = i10;
                    }
                    if (i19 >= 0 && aVar.h(Math.max(i13, i17 - ((e9 - i17) / 2)), i17)) {
                        int[] iArr3 = {i17, e9, i19};
                        int i20 = iArr3[2];
                        ArrayList arrayList = new ArrayList(20);
                        arrayList.add(Byte.valueOf((byte) i20));
                        switch (i20) {
                            case 103:
                                c3 = 'e';
                                break;
                            case 104:
                                c3 = 'd';
                                break;
                            case 105:
                                c3 = 'c';
                                break;
                            default:
                                throw V5.e.a();
                        }
                        StringBuilder sb = new StringBuilder(20);
                        int[] iArr4 = new int[i15];
                        char c10 = c3;
                        int i21 = iArr3[i13];
                        int i22 = iArr3[i10];
                        int i23 = i13;
                        int i24 = i23;
                        int i25 = i24;
                        int i26 = i25;
                        int i27 = i26;
                        int i28 = i27;
                        int i29 = i10;
                        while (i25 == 0) {
                            h.f(i22, aVar, iArr4);
                            int i30 = -1;
                            float f11 = 0.25f;
                            for (int i31 = i28; i31 < 107; i31++) {
                                float e11 = h.e(iArr4, iArr[i31], f9);
                                if (e11 < f11) {
                                    i30 = i31;
                                    f11 = e11;
                                }
                            }
                            if (i30 < 0) {
                                throw V5.i.f7080c;
                            }
                            arrayList.add(Byte.valueOf((byte) i30));
                            if (i30 != 106) {
                                i29 = i10;
                            }
                            if (i30 != 106) {
                                i28++;
                                i20 = (i28 * i30) + i20;
                            }
                            int i32 = i22;
                            for (int i33 = i28; i33 < i15; i33++) {
                                i32 += iArr4[i33];
                            }
                            switch (i30) {
                                case 103:
                                case 104:
                                case 105:
                                    throw V5.e.a();
                                default:
                                    switch (c10) {
                                        case 'c':
                                            c9 = 'd';
                                            if (i30 < 100) {
                                                if (i30 < 10) {
                                                    sb.append('0');
                                                }
                                                sb.append(i30);
                                            } else {
                                                if (i30 != 106) {
                                                    i29 = i28;
                                                }
                                                if (i30 != 106) {
                                                    switch (i30) {
                                                        case 100:
                                                            c10 = 'd';
                                                            break;
                                                        case 101:
                                                            i11 = i28;
                                                            c10 = 'e';
                                                            break;
                                                        case 102:
                                                            if (z8) {
                                                                if (sb.length() == 0) {
                                                                    sb.append("]C1");
                                                                    break;
                                                                } else {
                                                                    sb.append((char) 29);
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                    }
                                                } else {
                                                    i25 = i10;
                                                }
                                            }
                                            i11 = i28;
                                            break;
                                        case 'd':
                                            if (i30 < 96) {
                                                if (i23 == i24) {
                                                    sb.append((char) (i30 + 32));
                                                } else {
                                                    sb.append((char) (i30 + 160));
                                                }
                                                i11 = i28;
                                                i23 = i11;
                                                c9 = 'd';
                                                break;
                                            } else {
                                                if (i30 != 106) {
                                                    i29 = i28;
                                                }
                                                if (i30 != 106) {
                                                    switch (i30) {
                                                        case 96:
                                                        case 97:
                                                        default:
                                                            i11 = i28;
                                                            break;
                                                        case 98:
                                                            i11 = i10;
                                                            c10 = 'e';
                                                            break;
                                                        case 99:
                                                            i11 = i28;
                                                            c10 = 'c';
                                                            break;
                                                        case 100:
                                                            if (i24 != 0 || i23 == 0) {
                                                                if (i24 != 0) {
                                                                }
                                                                i23 = i10;
                                                                i11 = i28;
                                                                break;
                                                            }
                                                            i24 = i10;
                                                            i11 = i28;
                                                            i23 = i11;
                                                            break;
                                                        case 101:
                                                            i11 = i28;
                                                            c10 = 'e';
                                                            break;
                                                        case 102:
                                                            if (z8) {
                                                                if (sb.length() == 0) {
                                                                    sb.append("]C1");
                                                                } else {
                                                                    sb.append((char) 29);
                                                                }
                                                            }
                                                            i11 = i28;
                                                            break;
                                                    }
                                                    c9 = 'd';
                                                }
                                                i25 = i10;
                                                i11 = i28;
                                                c9 = 'd';
                                            }
                                            break;
                                        case 'e':
                                            if (i30 < 64) {
                                                if (i23 == i24) {
                                                    sb.append((char) (i30 + 32));
                                                } else {
                                                    sb.append((char) (i30 + 160));
                                                }
                                            } else if (i30 >= 96) {
                                                if (i30 != 106) {
                                                    i29 = i28;
                                                }
                                                if (i30 != 106) {
                                                    switch (i30) {
                                                        case 98:
                                                            i11 = i10;
                                                            c10 = 'd';
                                                            break;
                                                        case 100:
                                                            i11 = i28;
                                                            c10 = 'd';
                                                            break;
                                                        case 101:
                                                            if (i24 != 0 || i23 == 0) {
                                                                if (i24 != 0) {
                                                                }
                                                                i23 = i10;
                                                                i11 = i28;
                                                                break;
                                                            }
                                                            i24 = i10;
                                                            break;
                                                        case 102:
                                                            if (z8) {
                                                                if (sb.length() == 0) {
                                                                    sb.append("]C1");
                                                                } else {
                                                                    sb.append((char) 29);
                                                                }
                                                            }
                                                            i11 = i28;
                                                            break;
                                                    }
                                                    c9 = 'd';
                                                    break;
                                                }
                                                i25 = i10;
                                                i11 = i28;
                                                c9 = 'd';
                                            } else if (i23 == i24) {
                                                sb.append((char) (i30 - 64));
                                            } else {
                                                sb.append((char) (i30 + 64));
                                            }
                                            i11 = i28;
                                            i23 = i11;
                                            c9 = 'd';
                                            break;
                                        default:
                                            c9 = 'd';
                                            i11 = i28;
                                            break;
                                    }
                                    if (i26 != 0) {
                                        c10 = c10 == 'e' ? c9 : 'e';
                                    }
                                    i26 = i11;
                                    i13 = i27;
                                    i15 = 6;
                                    f9 = 0.7f;
                                    i27 = i30;
                                    i21 = i22;
                                    i22 = i32;
                                    break;
                            }
                            while (i25 == 0) {
                            }
                        }
                        int i34 = i22 - i21;
                        int f12 = aVar.f(i22);
                        if (!aVar.h(f12, Math.min(aVar.f8176b, ((f12 - i21) / 2) + f12))) {
                            throw V5.i.f7080c;
                        }
                        if ((i20 - (i28 * i13)) % 103 != i13) {
                            throw V5.b.a();
                        }
                        int length = sb.length();
                        if (length == 0) {
                            throw V5.i.f7080c;
                        }
                        if (length > 0 && i29 != 0) {
                            if (c10 == 'c') {
                                sb.delete(length - 2, length);
                            } else {
                                sb.delete(length - 1, length);
                            }
                        }
                        float f13 = (iArr3[i10] + iArr3[i28]) / 2.0f;
                        float f14 = (i34 / 2.0f) + i21;
                        int size = arrayList.size();
                        byte[] bArr = new byte[size];
                        for (int i35 = i28; i35 < size; i35++) {
                            bArr[i35] = ((Byte) arrayList.get(i35)).byteValue();
                        }
                        float f15 = i9;
                        return new m(sb.toString(), bArr, new o[]{new o(f13, f15), new o(f14, f15)}, V5.a.f7047e);
                    }
                    int i36 = i13;
                    i17 += iArr2[i36] + iArr2[i10];
                    int i37 = i16 - 1;
                    i13 = i36;
                    System.arraycopy(iArr2, 2, iArr2, i13, i37);
                    iArr2[i37] = i13;
                    iArr2[i16] = i13;
                    i16--;
                } else {
                    i10 = i12;
                    i16++;
                }
                iArr2[i16] = i10;
                z9 = !z9;
            }
            e9++;
            i12 = i10;
            i15 = 6;
        }
        throw V5.i.f7080c;
    }
}
