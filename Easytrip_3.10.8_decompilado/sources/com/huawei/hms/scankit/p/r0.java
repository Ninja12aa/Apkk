package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import com.nimbusds.jose.shaded.ow2asm.Opcodes;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: Code128Reader.java */
/* loaded from: classes5.dex */
public final class r0 extends g5 {
    public static final int[][] a = {new int[]{2, 1, 2, 2, 2, 2}, new int[]{2, 2, 2, 1, 2, 2}, new int[]{2, 2, 2, 2, 2, 1}, new int[]{1, 2, 1, 2, 2, 3}, new int[]{1, 2, 1, 3, 2, 2}, new int[]{1, 3, 1, 2, 2, 2}, new int[]{1, 2, 2, 2, 1, 3}, new int[]{1, 2, 2, 3, 1, 2}, new int[]{1, 3, 2, 2, 1, 2}, new int[]{2, 2, 1, 2, 1, 3}, new int[]{2, 2, 1, 3, 1, 2}, new int[]{2, 3, 1, 2, 1, 2}, new int[]{1, 1, 2, 2, 3, 2}, new int[]{1, 2, 2, 1, 3, 2}, new int[]{1, 2, 2, 2, 3, 1}, new int[]{1, 1, 3, 2, 2, 2}, new int[]{1, 2, 3, 1, 2, 2}, new int[]{1, 2, 3, 2, 2, 1}, new int[]{2, 2, 3, 2, 1, 1}, new int[]{2, 2, 1, 1, 3, 2}, new int[]{2, 2, 1, 2, 3, 1}, new int[]{2, 1, 3, 2, 1, 2}, new int[]{2, 2, 3, 1, 1, 2}, new int[]{3, 1, 2, 1, 3, 1}, new int[]{3, 1, 1, 2, 2, 2}, new int[]{3, 2, 1, 1, 2, 2}, new int[]{3, 2, 1, 2, 2, 1}, new int[]{3, 1, 2, 2, 1, 2}, new int[]{3, 2, 2, 1, 1, 2}, new int[]{3, 2, 2, 2, 1, 1}, new int[]{2, 1, 2, 1, 2, 3}, new int[]{2, 1, 2, 3, 2, 1}, new int[]{2, 3, 2, 1, 2, 1}, new int[]{1, 1, 1, 3, 2, 3}, new int[]{1, 3, 1, 1, 2, 3}, new int[]{1, 3, 1, 3, 2, 1}, new int[]{1, 1, 2, 3, 1, 3}, new int[]{1, 3, 2, 1, 1, 3}, new int[]{1, 3, 2, 3, 1, 1}, new int[]{2, 1, 1, 3, 1, 3}, new int[]{2, 3, 1, 1, 1, 3}, new int[]{2, 3, 1, 3, 1, 1}, new int[]{1, 1, 2, 1, 3, 3}, new int[]{1, 1, 2, 3, 3, 1}, new int[]{1, 3, 2, 1, 3, 1}, new int[]{1, 1, 3, 1, 2, 3}, new int[]{1, 1, 3, 3, 2, 1}, new int[]{1, 3, 3, 1, 2, 1}, new int[]{3, 1, 3, 1, 2, 1}, new int[]{2, 1, 1, 3, 3, 1}, new int[]{2, 3, 1, 1, 3, 1}, new int[]{2, 1, 3, 1, 1, 3}, new int[]{2, 1, 3, 3, 1, 1}, new int[]{2, 1, 3, 1, 3, 1}, new int[]{3, 1, 1, 1, 2, 3}, new int[]{3, 1, 1, 3, 2, 1}, new int[]{3, 3, 1, 1, 2, 1}, new int[]{3, 1, 2, 1, 1, 3}, new int[]{3, 1, 2, 3, 1, 1}, new int[]{3, 3, 2, 1, 1, 1}, new int[]{3, 1, 4, 1, 1, 1}, new int[]{2, 2, 1, 4, 1, 1}, new int[]{4, 3, 1, 1, 1, 1}, new int[]{1, 1, 1, 2, 2, 4}, new int[]{1, 1, 1, 4, 2, 2}, new int[]{1, 2, 1, 1, 2, 4}, new int[]{1, 2, 1, 4, 2, 1}, new int[]{1, 4, 1, 1, 2, 2}, new int[]{1, 4, 1, 2, 2, 1}, new int[]{1, 1, 2, 2, 1, 4}, new int[]{1, 1, 2, 4, 1, 2}, new int[]{1, 2, 2, 1, 1, 4}, new int[]{1, 2, 2, 4, 1, 1}, new int[]{1, 4, 2, 1, 1, 2}, new int[]{1, 4, 2, 2, 1, 1}, new int[]{2, 4, 1, 2, 1, 1}, new int[]{2, 2, 1, 1, 1, 4}, new int[]{4, 1, 3, 1, 1, 1}, new int[]{2, 4, 1, 1, 1, 2}, new int[]{1, 3, 4, 1, 1, 1}, new int[]{1, 1, 1, 2, 4, 2}, new int[]{1, 2, 1, 1, 4, 2}, new int[]{1, 2, 1, 2, 4, 1}, new int[]{1, 1, 4, 2, 1, 2}, new int[]{1, 2, 4, 1, 1, 2}, new int[]{1, 2, 4, 2, 1, 1}, new int[]{4, 1, 1, 2, 1, 2}, new int[]{4, 2, 1, 1, 1, 2}, new int[]{4, 2, 1, 2, 1, 1}, new int[]{2, 1, 2, 1, 4, 1}, new int[]{2, 1, 4, 1, 2, 1}, new int[]{4, 1, 2, 1, 2, 1}, new int[]{1, 1, 1, 1, 4, 3}, new int[]{1, 1, 1, 3, 4, 1}, new int[]{1, 3, 1, 1, 4, 1}, new int[]{1, 1, 4, 1, 1, 3}, new int[]{1, 1, 4, 3, 1, 1}, new int[]{4, 1, 1, 1, 1, 3}, new int[]{4, 1, 1, 3, 1, 1}, new int[]{1, 1, 3, 1, 4, 1}, new int[]{1, 1, 4, 1, 3, 1}, new int[]{3, 1, 1, 1, 4, 1}, new int[]{4, 1, 1, 1, 3, 1}, new int[]{2, 1, 1, 4, 1, 2}, new int[]{2, 1, 1, 2, 1, 4}, new int[]{2, 1, 1, 2, 3, 2}, new int[]{2, 3, 3, 1, 1, 1, 2}};

    private static boolean a(r rVar, int i, int i2) {
        return rVar.a(i, i2, false, false);
    }

    private static float b(r rVar, int[] iArr, int i) {
        int[] iArr2 = new int[7];
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        for (int i2 : iArr) {
            i += i2;
        }
        boolean z = true;
        int i3 = 0;
        while (z && i < rVar.e()) {
            if (rVar.b(i)) {
                i3++;
                i++;
            } else {
                iArr2[6] = i3;
                z = false;
            }
        }
        int[][] iArr3 = a;
        return g5.a(iArr2, iArr3[iArr3.length - 1], 0.7f);
    }

    private int[] c(StringBuilder sb, int[] iArr) throws a {
        int i;
        int i2;
        int i3 = iArr[0];
        int i4 = iArr[1] == 1 ? 1 : 0;
        int i5 = iArr[2] == 1 ? 1 : 0;
        int i6 = iArr[3] == 1 ? 1 : 0;
        int i7 = iArr[4];
        int i8 = iArr[5] == 1 ? 1 : 0;
        int i9 = iArr[6] == 1 ? 1 : 0;
        if (i3 < 100) {
            if (i3 < 10) {
                sb.append('0');
            }
            sb.append(i3);
            i = i6;
        } else {
            i = i3 == 106 ? i6 : 0;
            if (i3 != 106) {
                switch (i3) {
                    case 100:
                        i2 = 100;
                        break;
                    case 101:
                        i2 = 101;
                        break;
                    case 102:
                        break;
                    default:
                        throw a.a();
                }
                return new int[]{i3, i4, i5, i, i2, i8, i9};
            }
            i9 = 1;
        }
        i2 = i7;
        return new int[]{i3, i4, i5, i, i2, i8, i9};
    }

    private static int[] a(r rVar) throws a {
        int e = rVar.e();
        int c = rVar.c(0);
        int[] iArr = new int[6];
        boolean z = false;
        int i = 0;
        int i2 = c;
        while (c < e) {
            if (rVar.b(c) != z) {
                iArr[i] = iArr[i] + 1;
            } else {
                if (i == 5) {
                    int i3 = -1;
                    float f = 0.25f;
                    for (int i4 = 103; i4 <= 105; i4++) {
                        float a2 = g5.a(iArr, a[i4], 0.7f);
                        if (a2 < f) {
                            i3 = i4;
                            f = a2;
                        }
                    }
                    if (i3 >= 0) {
                        return new int[]{i2, c, i3};
                    }
                    i2 += iArr[0] + iArr[1];
                    int i5 = i - 1;
                    System.arraycopy(iArr, 2, iArr, 0, i5);
                    iArr[i5] = 0;
                    iArr[i] = 0;
                    i--;
                } else {
                    i++;
                }
                iArr[i] = 1;
                z = !z;
            }
            c++;
        }
        throw a.a();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:33:0x004c. Please report as an issue. */
    private int[] b(StringBuilder sb, int[] iArr) throws a {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = iArr[0];
        int i7 = 1;
        int i8 = iArr[1] == 1 ? 1 : 0;
        int i9 = iArr[2] == 1 ? 1 : 0;
        int i10 = iArr[3] == 1 ? 1 : 0;
        int i11 = iArr[4];
        int i12 = iArr[5] == 1 ? 1 : 0;
        int i13 = iArr[6] == 1 ? 1 : 0;
        if (i6 >= 96) {
            if (i6 != 106) {
                i10 = 0;
            }
            if (i6 != 106) {
                int i14 = 101;
                switch (i6) {
                    case 96:
                    case 97:
                    case 102:
                        i7 = i8;
                        break;
                    case 98:
                        i = i13;
                        i5 = 1;
                        i7 = i8;
                        i2 = i9;
                        i3 = i10;
                        i4 = 101;
                        break;
                    case 99:
                        i14 = 99;
                        i7 = i8;
                        i2 = i9;
                        i3 = i10;
                        i5 = i12;
                        i4 = i14;
                        i = i13;
                        break;
                    case 100:
                        if (i9 == 0 && i8 != 0) {
                            i2 = 1;
                            i3 = i10;
                            i4 = i11;
                            i5 = i12;
                            i = i13;
                            i7 = 0;
                            break;
                        } else if (i9 != 0 && i8 != 0) {
                            i7 = 0;
                            i2 = 0;
                            i3 = i10;
                            i4 = i11;
                            i5 = i12;
                            i = i13;
                            break;
                        }
                        break;
                    case 101:
                        i7 = i8;
                        i2 = i9;
                        i3 = i10;
                        i5 = i12;
                        i4 = i14;
                        i = i13;
                        break;
                    default:
                        throw a.a();
                }
            } else {
                int i15 = i12;
                i = 1;
                i7 = i8;
                i2 = i9;
                i3 = i10;
                i4 = i11;
                i5 = i15;
            }
            return new int[]{i6, i7, i2, i3, i4, i5, i};
        }
        if (i8 == i9) {
            sb.append((char) (i6 + 32));
        } else {
            sb.append((char) (i6 + Opcodes.IF_ICMPNE));
        }
        i7 = 0;
        i2 = i9;
        i3 = i10;
        i4 = i11;
        i5 = i12;
        i = i13;
        return new int[]{i6, i7, i2, i3, i4, i5, i};
    }

    private static int a(r rVar, int[] iArr, int i) throws a {
        float a2;
        g5.a(rVar, i, iArr);
        float f = 0.25f;
        int i2 = -1;
        int i3 = 0;
        while (true) {
            int[][] iArr2 = a;
            if (i3 >= iArr2.length) {
                break;
            }
            int[] iArr3 = iArr2[i3];
            if (i3 == iArr2.length - 1) {
                a2 = b(rVar, iArr, i);
            } else {
                a2 = g5.a(iArr, iArr3, 0.7f);
            }
            if (a2 < f) {
                i2 = i3;
                f = a2;
            }
            i3++;
        }
        if (i2 >= 0) {
            return i2;
        }
        throw a.a();
    }

    @Override // com.huawei.hms.scankit.p.g5
    public s6 a(int i, r rVar, Map<l1, ?> map) throws a {
        int[] a2 = a(rVar);
        int i2 = a2[0];
        int i3 = i2 - (((a2[1] - i2) / 11) * 10);
        if (i3 > 0 && i3 < i2) {
            if (!a(rVar, i3, i2)) {
                throw a.a();
            }
        }
        int i4 = a2[2];
        ArrayList arrayList = new ArrayList(20);
        arrayList.add(Byte.valueOf((byte) i4));
        int i5 = i4 == 103 ? 101 : i4 == 104 ? 100 : i4 == 105 ? 99 : 0;
        if (i5 != 0) {
            StringBuilder sb = new StringBuilder(20);
            int[] iArr = new int[7];
            iArr[6] = i5;
            a(sb, a2, iArr, i4, rVar, arrayList);
            int i6 = iArr[0];
            int i7 = iArr[1];
            int i8 = iArr[2];
            int i9 = iArr[3];
            int i10 = iArr[4];
            boolean z = iArr[5] == 1;
            int i11 = iArr[6];
            int i12 = i7 - i6;
            if ((i9 - (i10 * i8)) % 103 == i8) {
                int length = sb.length();
                if (length != 0) {
                    if (length > 0 && z) {
                        if (i11 == 99) {
                            sb.delete(length - 2, length);
                        } else {
                            sb.delete(length - 1, length);
                        }
                    }
                    float f = a2[0];
                    float f2 = i6 + ((i12 * 13) / 11);
                    int size = arrayList.size();
                    byte[] bArr = new byte[size];
                    for (int i13 = 0; i13 < size; i13++) {
                        bArr[i13] = arrayList.get(i13).byteValue();
                    }
                    float f3 = i;
                    return new s6(sb.toString(), bArr, new u6[]{new u6(f, f3), new u6(f2, f3)}, BarcodeFormat.CODE_128);
                }
                throw a.a();
            }
            throw a.a();
        }
        throw a.a();
    }

    private void a(StringBuilder sb, int[] iArr, int[] iArr2, int i, r rVar, List<Byte> list) throws a {
        r0 r0Var = this;
        boolean z = false;
        int i2 = iArr[0];
        int i3 = iArr[1];
        int[] iArr3 = new int[6];
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        boolean z2 = false;
        int i9 = 0;
        int i10 = 1;
        int i11 = iArr2[6];
        int i12 = i3;
        int i13 = i2;
        int i14 = i;
        while (i4 == 0) {
            int a2 = a(rVar, iArr3, i12);
            list.add(Byte.valueOf((byte) a2));
            if (a2 != 106) {
                i6++;
                i14 += i6 * a2;
                i10 = 1;
            }
            int i15 = i12;
            for (int i16 = 0; i16 < 6; i16++) {
                i15 += iArr3[i16];
            }
            if (a2 != 105) {
                int[] iArr4 = {a2, i7, i8, i10, i11, 0, i4};
                if (i11 == 101) {
                    iArr4 = r0Var.a(sb, iArr4);
                } else if (i11 == 100) {
                    iArr4 = r0Var.b(sb, iArr4);
                } else if (i11 == 99) {
                    iArr4 = r0Var.c(sb, iArr4);
                }
                int i17 = iArr4[0];
                i7 = iArr4[1] == 1 ? 1 : 0;
                i8 = iArr4[2] == 1 ? 1 : 0;
                int i18 = iArr4[3] == 1 ? 1 : 0;
                boolean z3 = iArr4[5] == 1;
                int i19 = iArr4[6] == 1 ? 1 : 0;
                if (z2) {
                    i11 = iArr4[4] == 101 ? 100 : 101;
                } else {
                    i11 = iArr4[4];
                }
                z2 = z3;
                i5 = i9;
                z = false;
                i4 = i19;
                i9 = i17;
                r0Var = this;
                i10 = i18;
                i13 = i12;
                i12 = i15;
            } else {
                throw a.a();
            }
        }
        iArr2[z ? 1 : 0] = i13;
        iArr2[1] = i12;
        iArr2[2] = i5;
        iArr2[3] = i14;
        iArr2[4] = i6;
        iArr2[5] = i10;
        iArr2[6] = i11;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:38:0x0066. Please report as an issue. */
    private int[] a(StringBuilder sb, int[] iArr) throws a {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = iArr[0];
        int i7 = 1;
        int i8 = iArr[1] == 1 ? 1 : 0;
        int i9 = iArr[2] == 1 ? 1 : 0;
        int i10 = iArr[3] == 1 ? 1 : 0;
        int i11 = iArr[4];
        int i12 = iArr[5] == 1 ? 1 : 0;
        int i13 = iArr[6] == 1 ? 1 : 0;
        if (i6 < 64) {
            if (i8 == i9) {
                sb.append((char) (i6 + 32));
            } else {
                sb.append((char) (i6 + Opcodes.IF_ICMPNE));
            }
        } else {
            if (i6 >= 96) {
                if (i6 != 106) {
                    i10 = 0;
                }
                if (i6 != 106) {
                    int i14 = 100;
                    switch (i6) {
                        case 96:
                        case 97:
                        case 102:
                            i7 = i8;
                            i2 = i9;
                            i3 = i10;
                            i4 = i11;
                            i5 = i12;
                            i = i13;
                            break;
                        case 98:
                            i = i13;
                            i5 = 1;
                            i7 = i8;
                            i2 = i9;
                            i3 = i10;
                            i4 = 100;
                            break;
                        case 99:
                            i14 = 99;
                        case 100:
                            i7 = i8;
                            i2 = i9;
                            i3 = i10;
                            i5 = i12;
                            i4 = i14;
                            i = i13;
                            break;
                        case 101:
                            if (i9 == 0 && i8 != 0) {
                                i2 = 1;
                                i3 = i10;
                                i4 = i11;
                                i5 = i12;
                                i = i13;
                                i7 = 0;
                                break;
                            } else {
                                if (i9 != 0 && i8 != 0) {
                                    i7 = 0;
                                    i2 = 0;
                                    i3 = i10;
                                    i4 = i11;
                                    i5 = i12;
                                    i = i13;
                                    break;
                                }
                                i2 = i9;
                                i3 = i10;
                                i4 = i11;
                                i5 = i12;
                                i = i13;
                            }
                        default:
                            throw a.a();
                    }
                } else {
                    int i15 = i12;
                    i = 1;
                    i7 = i8;
                    i2 = i9;
                    i3 = i10;
                    i4 = i11;
                    i5 = i15;
                }
                return new int[]{i6, i7, i2, i3, i4, i5, i};
            }
            if (i8 == i9) {
                sb.append((char) (i6 - 64));
            } else {
                sb.append((char) (i6 + 64));
            }
        }
        i7 = 0;
        i2 = i9;
        i3 = i10;
        i4 = i11;
        i5 = i12;
        i = i13;
        return new int[]{i6, i7, i2, i3, i4, i5, i};
    }
}
