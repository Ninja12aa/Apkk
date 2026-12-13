package X5;

import A0.n;
import B.j;
import D6.i;
import V5.e;
import V5.l;
import Y6.f;
import Z5.b;
import b6.C0446a;
import b6.C0448c;
import java.util.Arrays;
import org.apache.tika.metadata.OfficeOpenXMLExtended;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: b, reason: collision with root package name */
    public static final String[] f7589b = {"CTRL_PS", StringUtils.SPACE, "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "CTRL_LL", "CTRL_ML", "CTRL_DL", "CTRL_BS"};

    /* renamed from: c, reason: collision with root package name */
    public static final String[] f7590c = {"CTRL_PS", StringUtils.SPACE, "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", OfficeOpenXMLExtended.WORD_PROCESSING_PREFIX, "x", "y", "z", "CTRL_US", "CTRL_ML", "CTRL_DL", "CTRL_BS"};

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f7591d = {"CTRL_PS", StringUtils.SPACE, "\u0001", "\u0002", "\u0003", "\u0004", "\u0005", "\u0006", "\u0007", "\b", "\t", "\n", "\u000b", "\f", "\r", "\u001b", "\u001c", "\u001d", "\u001e", "\u001f", "@", "\\", "^", "_", "`", "|", "~", "\u007f", "CTRL_LL", "CTRL_UL", "CTRL_PL", "CTRL_BS"};

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f7592e = {StringUtils.EMPTY, "\r", "\r\n", ". ", ", ", ": ", "!", "\"", "#", "$", "%", "&", "'", "(", ")", "*", "+", ",", "-", ".", "/", TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER, ";", "<", "=", ">", "?", "[", "]", "{", "}", "CTRL_UL"};

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f7593f = {"CTRL_PS", StringUtils.SPACE, "0", "1", "2", "3", "4", "5", "6", "7", "8", "9", ",", ".", "CTRL_UL", "CTRL_US"};

    /* renamed from: a, reason: collision with root package name */
    public n f7594a;

    public static int b(boolean[] zArr, int i9, int i10) {
        int i11 = 0;
        for (int i12 = i9; i12 < i9 + i10; i12++) {
            i11 <<= 1;
            if (zArr[i12]) {
                i11 |= 1;
            }
        }
        return i11;
    }

    public final i a(n nVar) {
        int i9;
        int i10;
        int i11;
        C0446a c0446a;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        String str;
        int i17;
        int i18 = 2;
        int i19 = 1;
        this.f7594a = nVar;
        b bVar = (b) nVar.f66d;
        boolean z8 = nVar.f63a;
        int i20 = z8 ? 11 : 14;
        int i21 = nVar.f65c;
        int i22 = i20 + (i21 << 2);
        int[] iArr = new int[i22];
        int i23 = ((z8 ? 88 : 112) + (i21 << 4)) * i21;
        boolean[] zArr = new boolean[i23];
        if (z8) {
            i9 = 3;
            for (int i24 = 0; i24 < i22; i24++) {
                iArr[i24] = i24;
            }
            i10 = 4;
        } else {
            i9 = 3;
            i10 = 4;
            int i25 = i22 / 2;
            int i26 = ((((i25 - 1) / 15) * 2) + (i22 + 1)) / 2;
            for (int i27 = 0; i27 < i25; i27++) {
                iArr[(i25 - i27) - 1] = (i26 - r20) - 1;
                iArr[i25 + i27] = i26 + (i27 / 15) + i27 + 1;
            }
        }
        int i28 = 0;
        int i29 = 0;
        while (true) {
            if (i28 >= i21) {
                break;
            }
            int i30 = ((i21 - i28) << 2) + (z8 ? 9 : 12);
            int i31 = i28 << 1;
            int i32 = (i22 - 1) - i31;
            int i33 = 0;
            while (i33 < i30) {
                int i34 = i33 << 1;
                int i35 = i19;
                int i36 = 0;
                while (i36 < i18) {
                    int i37 = i31 + i36;
                    int i38 = i31 + i33;
                    zArr[i29 + i34 + i36] = bVar.b(iArr[i37], iArr[i38]);
                    int i39 = i32 - i36;
                    zArr[(i30 * 2) + i29 + i34 + i36] = bVar.b(iArr[i38], iArr[i39]);
                    int i40 = i32 - i33;
                    zArr[(i30 * 4) + i29 + i34 + i36] = bVar.b(iArr[i39], iArr[i40]);
                    zArr[(i30 * 6) + i29 + i34 + i36] = bVar.b(iArr[i40], iArr[i37]);
                    i36++;
                    i21 = i21;
                    i18 = 2;
                }
                i33++;
                i19 = i35;
                i18 = 2;
            }
            i29 += i30 << 3;
            i28++;
            i21 = i21;
            i18 = 2;
        }
        int i41 = i19;
        n nVar2 = this.f7594a;
        int i42 = nVar2.f65c;
        if (i42 <= 2) {
            c0446a = C0446a.f9460j;
            i12 = 6;
        } else if (i42 <= 8) {
            c0446a = C0446a.f9462n;
            i12 = 8;
        } else {
            if (i42 <= 22) {
                c0446a = C0446a.f9459i;
                i11 = 10;
            } else {
                c0446a = C0446a.f9458h;
            }
            i12 = i11;
        }
        int i43 = i23 / i12;
        int i44 = nVar2.f64b;
        if (i43 < i44) {
            throw e.a();
        }
        int i45 = i23 % i12;
        int[] iArr2 = new int[i43];
        int i46 = 0;
        while (i46 < i43) {
            iArr2[i46] = b(zArr, i45, i12);
            i46++;
            i45 += i12;
        }
        try {
            new f(c0446a, 6).q(iArr2, i43 - i44);
            int i47 = i41 << i12;
            int i48 = i47 - 1;
            int i49 = 0;
            int i50 = 0;
            while (i49 < i44) {
                int i51 = iArr2[i49];
                if (i51 == 0 || i51 == i48) {
                    throw e.a();
                }
                int i52 = i41;
                if (i51 == i52 || i51 == i47 - 2) {
                    i50 += i52;
                }
                i49 += i52;
                i41 = i52;
            }
            int i53 = (i44 * i12) - i50;
            boolean[] zArr2 = new boolean[i53];
            int i54 = 0;
            int i55 = 0;
            while (i54 < i44) {
                int i56 = iArr2[i54];
                int i57 = 1;
                if (i56 == 1 || i56 == i47 - 2) {
                    i17 = 1;
                    Arrays.fill(zArr2, i55, (i55 + i12) - 1, i56 > 1);
                    i55 = (i12 - 1) + i55;
                } else {
                    int i58 = i12 - 1;
                    while (i58 >= 0) {
                        int i59 = i55 + 1;
                        zArr2[i55] = (i56 & (i57 << i58)) != 0;
                        i58--;
                        i55 = i59;
                        i57 = 1;
                    }
                    i17 = i57;
                }
                i54 += i17;
            }
            int i60 = 8;
            int i61 = (i53 + 7) / 8;
            byte[] bArr = new byte[i61];
            int i62 = 0;
            while (i62 < i61) {
                int i63 = i62 << 3;
                int i64 = i53 - i63;
                bArr[i62] = i64 >= i60 ? (byte) b(zArr2, i63, i60) : (byte) (b(zArr2, i63, i64) << (8 - i64));
                i62++;
                i60 = 8;
            }
            StringBuilder sb = new StringBuilder(20);
            int i65 = 0;
            int i66 = 1;
            int i67 = 1;
            while (i65 < i53) {
                if (i67 != 6) {
                    int i68 = i67 == i10 ? 4 : 5;
                    if (i53 - i65 < i68) {
                        break;
                    }
                    int b9 = b(zArr2, i65, i68);
                    i65 += i68;
                    int d4 = j.d(i67);
                    if (d4 != 0) {
                        i14 = 1;
                        if (d4 != 1) {
                            i15 = 2;
                            if (d4 != 2) {
                                i13 = i9;
                                if (d4 != i13) {
                                    i16 = 4;
                                    if (d4 != 4) {
                                        throw new IllegalStateException("Bad table");
                                    }
                                    str = f7592e[b9];
                                } else {
                                    i16 = 4;
                                    str = f7593f[b9];
                                }
                            } else {
                                i13 = i9;
                                i16 = 4;
                                str = f7591d[b9];
                            }
                        } else {
                            i13 = i9;
                            i15 = 2;
                            i16 = 4;
                            str = f7590c[b9];
                        }
                    } else {
                        i13 = i9;
                        i14 = 1;
                        i15 = 2;
                        i16 = 4;
                        str = f7589b[b9];
                    }
                    if (str.startsWith("CTRL_")) {
                        char charAt = str.charAt(5);
                        i66 = charAt != 'B' ? charAt != 'D' ? charAt != 'P' ? charAt != 'L' ? charAt != 'M' ? i14 : i13 : i15 : 5 : i16 : 6;
                        if (str.charAt(6) != 'L') {
                            int i69 = i67;
                            i67 = i66;
                            i66 = i69;
                            i9 = i13;
                            i10 = i16;
                        }
                    } else {
                        sb.append(str);
                    }
                    i67 = i66;
                    i9 = i13;
                    i10 = i16;
                } else {
                    if (i53 - i65 < 5) {
                        break;
                    }
                    int b10 = b(zArr2, i65, 5);
                    int i70 = i65 + 5;
                    if (b10 == 0) {
                        if (i53 - i70 < 11) {
                            break;
                        }
                        b10 = b(zArr2, i70, 11) + 31;
                        i70 = i65 + 16;
                    }
                    int i71 = 0;
                    while (true) {
                        if (i71 >= b10) {
                            i65 = i70;
                            break;
                        }
                        if (i53 - i70 < 8) {
                            i65 = i53;
                            break;
                        }
                        sb.append((char) b(zArr2, i70, 8));
                        i70 += 8;
                        i71++;
                    }
                    i67 = i66;
                }
            }
            return new i(bArr, sb.toString(), null, null);
        } catch (C0448c e9) {
            e eVar = e.f7074c;
            if (l.f7086a) {
                throw new e(e9);
            }
            throw e.f7074c;
        }
    }
}
