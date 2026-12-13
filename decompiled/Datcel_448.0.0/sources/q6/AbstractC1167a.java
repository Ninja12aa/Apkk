package q6;

import E.g;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.EnumMap;
import org.apache.tika.fork.ForkServer;

/* renamed from: q6.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1167a {

    /* renamed from: a, reason: collision with root package name */
    public static final char[] f15610a = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:".toCharArray();

    public static void a(g gVar, StringBuilder sb, int i9, boolean z8) {
        while (i9 > 1) {
            if (gVar.d() < 11) {
                throw V5.e.a();
            }
            int f9 = gVar.f(11);
            sb.append(f(f9 / 45));
            sb.append(f(f9 % 45));
            i9 -= 2;
        }
        if (i9 == 1) {
            if (gVar.d() < 6) {
                throw V5.e.a();
            }
            sb.append(f(gVar.f(6)));
        }
        if (z8) {
            for (int length = sb.length(); length < sb.length(); length++) {
                if (sb.charAt(length) == '%') {
                    if (length < sb.length() - 1) {
                        int i10 = length + 1;
                        if (sb.charAt(i10) == '%') {
                            sb.deleteCharAt(i10);
                        }
                    }
                    sb.setCharAt(length, (char) 29);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x015c, code lost:
    
        if (r9 == r24) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0160, code lost:
    
        if ((r21 * 10) >= r30) goto L118;
     */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0120 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(g gVar, StringBuilder sb, int i9, Z5.c cVar, ArrayList arrayList, EnumMap enumMap) {
        String name;
        int i10;
        int i11 = 2;
        byte b9 = 128;
        int i12 = 3;
        if ((i9 << 3) > gVar.d()) {
            throw V5.e.a();
        }
        byte[] bArr = new byte[i9];
        int i13 = 0;
        for (int i14 = 0; i14 < i9; i14++) {
            bArr[i14] = (byte) gVar.f(8);
        }
        if (cVar == null) {
            String str = Z5.f.f8200a;
            if (enumMap != null) {
                V5.c cVar2 = V5.c.f7060d;
                if (enumMap.containsKey(cVar2)) {
                    name = enumMap.get(cVar2).toString();
                }
            }
            boolean z8 = i9 > 3 && bArr[0] == -17 && bArr[1] == -69 && bArr[2] == -65;
            boolean z9 = true;
            boolean z10 = true;
            boolean z11 = true;
            int i15 = 0;
            int i16 = 0;
            int i17 = 0;
            int i18 = 0;
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            int i24 = 0;
            int i25 = 0;
            while (i17 < i9 && (z9 || z10 || z11)) {
                int i26 = i11;
                byte b10 = bArr[i17];
                int i27 = i12;
                int i28 = b10 & ForkServer.ERROR;
                if (z11) {
                    if (i18 <= 0) {
                        i10 = 64;
                        if ((b10 & 128) != 0) {
                            if ((b10 & 64) != 0) {
                                int i29 = i18 + 1;
                                if ((b10 & 32) == 0) {
                                    i20++;
                                } else {
                                    i29 = i18 + 2;
                                    if ((b10 & 16) == 0) {
                                        i21++;
                                    } else {
                                        i18 += 3;
                                        if ((b10 & 8) == 0) {
                                            i22++;
                                        }
                                    }
                                }
                                i18 = i29;
                            }
                        }
                        if (z9) {
                            if (i28 > 127 && i28 < 160) {
                                z9 = false;
                            } else if (i28 > 159 && (i28 < 192 || i28 == 215 || i28 == 247)) {
                                i23++;
                            }
                        }
                        if (z10) {
                            if (i19 > 0) {
                                if (i28 >= i10 && i28 != 127 && i28 <= 252) {
                                    i19--;
                                }
                                z10 = false;
                            } else {
                                if (i28 != b9 && i28 != 160 && i28 <= 239) {
                                    if (i28 <= 160 || i28 >= 224) {
                                        if (i28 > 127) {
                                            i19++;
                                            int i30 = i24 + 1;
                                            if (i30 > i16) {
                                                i16 = i30;
                                                i24 = i16;
                                            } else {
                                                i24 = i30;
                                            }
                                        } else {
                                            i24 = 0;
                                        }
                                        i25 = 0;
                                    } else {
                                        i13++;
                                        int i31 = i25 + 1;
                                        if (i31 > i15) {
                                            i15 = i31;
                                            i25 = i15;
                                        } else {
                                            i25 = i31;
                                        }
                                        i24 = 0;
                                    }
                                }
                                z10 = false;
                            }
                        }
                        i17++;
                        i11 = i26;
                        i12 = i27;
                        b9 = 128;
                    } else if ((b10 & b9) != 0) {
                        i18--;
                    } else {
                        i10 = 64;
                    }
                    z11 = false;
                    if (z9) {
                    }
                    if (z10) {
                    }
                    i17++;
                    i11 = i26;
                    i12 = i27;
                    b9 = 128;
                }
                i10 = 64;
                if (z9) {
                }
                if (z10) {
                }
                i17++;
                i11 = i26;
                i12 = i27;
                b9 = 128;
            }
            int i32 = i11;
            int i33 = i12;
            if (z11 && i18 > 0) {
                z11 = false;
            }
            if (z10 && i19 > 0) {
                z10 = false;
            }
            if (!z11 || (!z8 && i20 + i21 + i22 <= 0)) {
                if (!z10 || (!Z5.f.f8201b && i15 < i33 && i16 < i33)) {
                    if (!z9 || !z10) {
                        if (!z9) {
                            if (!z10) {
                                if (!z11) {
                                    name = Z5.f.f8200a;
                                }
                            }
                        }
                        name = "ISO8859_1";
                    } else if (i15 == i32) {
                    }
                }
                name = "SJIS";
            }
            name = "UTF8";
        } else {
            name = cVar.name();
        }
        try {
            sb.append(new String(bArr, name));
            arrayList.add(bArr);
        } catch (UnsupportedEncodingException unused) {
            throw V5.e.a();
        }
    }

    public static void c(g gVar, StringBuilder sb, int i9) {
        if (i9 * 13 > gVar.d()) {
            throw V5.e.a();
        }
        byte[] bArr = new byte[i9 * 2];
        int i10 = 0;
        while (i9 > 0) {
            int f9 = gVar.f(13);
            int i11 = (f9 % 96) | ((f9 / 96) << 8);
            int i12 = i11 + (i11 < 959 ? 41377 : 42657);
            bArr[i10] = (byte) (i12 >> 8);
            bArr[i10 + 1] = (byte) i12;
            i10 += 2;
            i9--;
        }
        try {
            sb.append(new String(bArr, "GB2312"));
        } catch (UnsupportedEncodingException unused) {
            throw V5.e.a();
        }
    }

    public static void d(g gVar, StringBuilder sb, int i9) {
        if (i9 * 13 > gVar.d()) {
            throw V5.e.a();
        }
        byte[] bArr = new byte[i9 * 2];
        int i10 = 0;
        while (i9 > 0) {
            int f9 = gVar.f(13);
            int i11 = (f9 % 192) | ((f9 / 192) << 8);
            int i12 = i11 + (i11 < 7936 ? 33088 : 49472);
            bArr[i10] = (byte) (i12 >> 8);
            bArr[i10 + 1] = (byte) i12;
            i10 += 2;
            i9--;
        }
        try {
            sb.append(new String(bArr, "SJIS"));
        } catch (UnsupportedEncodingException unused) {
            throw V5.e.a();
        }
    }

    public static void e(g gVar, StringBuilder sb, int i9) {
        while (i9 >= 3) {
            if (gVar.d() < 10) {
                throw V5.e.a();
            }
            int f9 = gVar.f(10);
            if (f9 >= 1000) {
                throw V5.e.a();
            }
            sb.append(f(f9 / 100));
            sb.append(f((f9 / 10) % 10));
            sb.append(f(f9 % 10));
            i9 -= 3;
        }
        if (i9 == 2) {
            if (gVar.d() < 7) {
                throw V5.e.a();
            }
            int f10 = gVar.f(7);
            if (f10 >= 100) {
                throw V5.e.a();
            }
            sb.append(f(f10 / 10));
            sb.append(f(f10 % 10));
            return;
        }
        if (i9 == 1) {
            if (gVar.d() < 4) {
                throw V5.e.a();
            }
            int f11 = gVar.f(4);
            if (f11 >= 10) {
                throw V5.e.a();
            }
            sb.append(f(f11));
        }
    }

    public static char f(int i9) {
        char[] cArr = f15610a;
        if (i9 < cArr.length) {
            return cArr[i9];
        }
        throw V5.e.a();
    }
}
