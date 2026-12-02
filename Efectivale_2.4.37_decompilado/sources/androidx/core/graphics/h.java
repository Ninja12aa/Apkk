package androidx.core.graphics;

import android.graphics.Path;
import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        int f2754a;

        /* renamed from: b, reason: collision with root package name */
        boolean f2755b;

        a() {
        }
    }

    private static void a(ArrayList arrayList, char c7, float[] fArr) {
        arrayList.add(new b(c7, fArr));
    }

    public static boolean b(b[] bVarArr, b[] bVarArr2) {
        if (bVarArr == null || bVarArr2 == null || bVarArr.length != bVarArr2.length) {
            return false;
        }
        for (int i6 = 0; i6 < bVarArr.length; i6++) {
            b bVar = bVarArr[i6];
            char c7 = bVar.f2756a;
            b bVar2 = bVarArr2[i6];
            if (c7 != bVar2.f2756a || bVar.f2757b.length != bVar2.f2757b.length) {
                return false;
            }
        }
        return true;
    }

    static float[] c(float[] fArr, int i6, int i7) {
        if (i6 <= i7) {
            int length = fArr.length;
            if (i6 >= 0 && i6 <= length) {
                int i8 = i7 - i6;
                int min = Math.min(i8, length - i6);
                float[] fArr2 = new float[i8];
                System.arraycopy(fArr, i6, fArr2, 0, min);
                return fArr2;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
        throw new IllegalArgumentException();
    }

    public static b[] d(String str) {
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i6 = 1;
        int i7 = 0;
        while (i6 < str.length()) {
            int i8 = i(str, i6);
            String trim = str.substring(i7, i8).trim();
            if (trim.length() > 0) {
                a(arrayList, trim.charAt(0), h(trim));
            }
            i7 = i8;
            i6 = i8 + 1;
        }
        if (i6 - i7 == 1 && i7 < str.length()) {
            a(arrayList, str.charAt(i7), new float[0]);
        }
        return (b[]) arrayList.toArray(new b[arrayList.size()]);
    }

    public static Path e(String str) {
        Path path = new Path();
        b[] d6 = d(str);
        if (d6 != null) {
            try {
                b.e(d6, path);
                return path;
            } catch (RuntimeException e6) {
                throw new RuntimeException("Error in parsing " + str, e6);
            }
        }
        return null;
    }

    public static b[] f(b[] bVarArr) {
        if (bVarArr == null) {
            return null;
        }
        b[] bVarArr2 = new b[bVarArr.length];
        for (int i6 = 0; i6 < bVarArr.length; i6++) {
            bVarArr2[i6] = new b(bVarArr[i6]);
        }
        return bVarArr2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x001e. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0039 A[LOOP:0: B:2:0x0007->B:14:0x0039, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void g(String str, int i6, a aVar) {
        aVar.f2755b = false;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        for (int i7 = i6; i7 < str.length(); i7++) {
            char charAt = str.charAt(i7);
            if (charAt != ' ') {
                if (charAt != 'E' && charAt != 'e') {
                    switch (charAt) {
                        case ',':
                            break;
                        case '-':
                            if (i7 != i6 && !z6) {
                                aVar.f2755b = true;
                                break;
                            }
                            z6 = false;
                            break;
                        case '.':
                            if (!z7) {
                                z6 = false;
                                z7 = true;
                                break;
                            } else {
                                aVar.f2755b = true;
                                break;
                            }
                        default:
                            z6 = false;
                            break;
                    }
                } else {
                    z6 = true;
                }
                if (!z8) {
                    aVar.f2754a = i7;
                }
            }
            z6 = false;
            z8 = true;
            if (!z8) {
            }
        }
        aVar.f2754a = i7;
    }

    private static float[] h(String str) {
        if (str.charAt(0) != 'z' && str.charAt(0) != 'Z') {
            try {
                float[] fArr = new float[str.length()];
                a aVar = new a();
                int length = str.length();
                int i6 = 1;
                int i7 = 0;
                while (i6 < length) {
                    g(str, i6, aVar);
                    int i8 = aVar.f2754a;
                    if (i6 < i8) {
                        fArr[i7] = Float.parseFloat(str.substring(i6, i8));
                        i7++;
                    }
                    if (aVar.f2755b) {
                        i6 = i8;
                    } else {
                        i6 = i8 + 1;
                    }
                }
                return c(fArr, 0, i7);
            } catch (NumberFormatException e6) {
                throw new RuntimeException("error in parsing \"" + str + "\"", e6);
            }
        }
        return new float[0];
    }

    private static int i(String str, int i6) {
        while (i6 < str.length()) {
            char charAt = str.charAt(i6);
            if (((charAt - 'A') * (charAt - 'Z') <= 0 || (charAt - 'a') * (charAt - 'z') <= 0) && charAt != 'e' && charAt != 'E') {
                break;
            }
            i6++;
        }
        return i6;
    }

    public static void j(b[] bVarArr, b[] bVarArr2) {
        for (int i6 = 0; i6 < bVarArr2.length; i6++) {
            bVarArr[i6].f2756a = bVarArr2[i6].f2756a;
            int i7 = 0;
            while (true) {
                float[] fArr = bVarArr2[i6].f2757b;
                if (i7 < fArr.length) {
                    bVarArr[i6].f2757b[i7] = fArr[i7];
                    i7++;
                }
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public char f2756a;

        /* renamed from: b, reason: collision with root package name */
        public float[] f2757b;

        b(char c7, float[] fArr) {
            this.f2756a = c7;
            this.f2757b = fArr;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        private static void a(Path path, float[] fArr, char c7, char c8, float[] fArr2) {
            int i6;
            int i7;
            boolean z6;
            boolean z7;
            char c9;
            char c10;
            int i8;
            float f6;
            boolean z8;
            boolean z9;
            float f7;
            float f8;
            float f9;
            float f10;
            float f11;
            boolean z10;
            boolean z11;
            float f12;
            float f13;
            float f14;
            float f15;
            float f16;
            float f17;
            float f18;
            float f19;
            float f20;
            float f21;
            Path path2 = path;
            boolean z12 = false;
            float f22 = fArr[0];
            boolean z13 = true;
            float f23 = fArr[1];
            char c11 = 2;
            float f24 = fArr[2];
            char c12 = 3;
            float f25 = fArr[3];
            float f26 = fArr[4];
            float f27 = fArr[5];
            switch (c8) {
                case 'A':
                case 'a':
                    i6 = 7;
                    i7 = i6;
                    break;
                case 'C':
                case 'c':
                    i6 = 6;
                    i7 = i6;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case 'v':
                    i7 = 1;
                    break;
                case 'L':
                case 'M':
                case 'T':
                case 'l':
                case 'm':
                case 't':
                default:
                    i7 = 2;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i7 = 4;
                    break;
                case 'Z':
                case 'z':
                    path2.close();
                    path2.moveTo(f26, f27);
                    f22 = f26;
                    f24 = f22;
                    f23 = f27;
                    f25 = f23;
                    i7 = 2;
                    break;
            }
            float f28 = f22;
            float f29 = f23;
            float f30 = f26;
            float f31 = f27;
            int i9 = 0;
            char c13 = c7;
            while (i9 < fArr2.length) {
                if (c8 != 'A') {
                    if (c8 != 'C') {
                        if (c8 != 'H') {
                            if (c8 != 'Q') {
                                z6 = z12;
                                if (c8 != 'V') {
                                    if (c8 != 'a') {
                                        if (c8 != 'c') {
                                            z7 = z13;
                                            if (c8 != 'h') {
                                                if (c8 != 'q') {
                                                    c9 = c11;
                                                    if (c8 != 'v') {
                                                        if (c8 != 'L') {
                                                            if (c8 != 'M') {
                                                                c10 = c12;
                                                                if (c8 != 'S') {
                                                                    if (c8 != 'T') {
                                                                        if (c8 != 'l') {
                                                                            if (c8 != 'm') {
                                                                                if (c8 != 's') {
                                                                                    if (c8 == 't') {
                                                                                        if (c13 != 'q' && c13 != 't' && c13 != 'Q' && c13 != 'T') {
                                                                                            f21 = 0.0f;
                                                                                            f20 = 0.0f;
                                                                                        } else {
                                                                                            f20 = f28 - f24;
                                                                                            f21 = f29 - f25;
                                                                                        }
                                                                                        int i10 = i9 + 1;
                                                                                        path2.rQuadTo(f20, f21, fArr2[i9], fArr2[i10]);
                                                                                        float f32 = f20 + f28;
                                                                                        float f33 = f21 + f29;
                                                                                        f28 += fArr2[i9];
                                                                                        f29 += fArr2[i10];
                                                                                        f25 = f33;
                                                                                        f24 = f32;
                                                                                    }
                                                                                } else {
                                                                                    if (c13 != 'c' && c13 != 's' && c13 != 'C' && c13 != 'S') {
                                                                                        f19 = 0.0f;
                                                                                        f18 = 0.0f;
                                                                                    } else {
                                                                                        f18 = f29 - f25;
                                                                                        f19 = f28 - f24;
                                                                                    }
                                                                                    int i11 = i9 + 1;
                                                                                    int i12 = i9 + 2;
                                                                                    int i13 = i9 + 3;
                                                                                    path2.rCubicTo(f19, f18, fArr2[i9], fArr2[i11], fArr2[i12], fArr2[i13]);
                                                                                    f12 = fArr2[i9] + f28;
                                                                                    f13 = fArr2[i11] + f29;
                                                                                    f28 += fArr2[i12];
                                                                                    f14 = fArr2[i13];
                                                                                }
                                                                            } else {
                                                                                float f34 = fArr2[i9];
                                                                                f28 += f34;
                                                                                float f35 = fArr2[i9 + 1];
                                                                                f29 += f35;
                                                                                if (i9 > 0) {
                                                                                    path2.rLineTo(f34, f35);
                                                                                } else {
                                                                                    path2.rMoveTo(f34, f35);
                                                                                    f30 = f28;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            int i14 = i9 + 1;
                                                                            path2.rLineTo(fArr2[i9], fArr2[i14]);
                                                                            f28 += fArr2[i9];
                                                                            f15 = fArr2[i14];
                                                                        }
                                                                    } else {
                                                                        if (c13 == 'q' || c13 == 't' || c13 == 'Q' || c13 == 'T') {
                                                                            f28 = (f28 * 2.0f) - f24;
                                                                            f29 = (f29 * 2.0f) - f25;
                                                                        }
                                                                        int i15 = i9 + 1;
                                                                        path2.quadTo(f28, f29, fArr2[i9], fArr2[i15]);
                                                                        float f36 = fArr2[i9];
                                                                        f9 = fArr2[i15];
                                                                        f24 = f28;
                                                                        f25 = f29;
                                                                        i8 = i9;
                                                                        f28 = f36;
                                                                    }
                                                                } else {
                                                                    if (c13 == 'c' || c13 == 's' || c13 == 'C' || c13 == 'S') {
                                                                        f28 = (f28 * 2.0f) - f24;
                                                                        f29 = (f29 * 2.0f) - f25;
                                                                    }
                                                                    float f37 = f28;
                                                                    float f38 = f29;
                                                                    int i16 = i9 + 1;
                                                                    int i17 = i9 + 2;
                                                                    int i18 = i9 + 3;
                                                                    path2.cubicTo(f37, f38, fArr2[i9], fArr2[i16], fArr2[i17], fArr2[i18]);
                                                                    f7 = fArr2[i9];
                                                                    f8 = fArr2[i16];
                                                                    f28 = fArr2[i17];
                                                                    f29 = fArr2[i18];
                                                                    i8 = i9;
                                                                }
                                                            } else {
                                                                c10 = c12;
                                                                f16 = fArr2[i9];
                                                                f17 = fArr2[i9 + 1];
                                                                if (i9 > 0) {
                                                                    path2.lineTo(f16, f17);
                                                                } else {
                                                                    path2.moveTo(f16, f17);
                                                                    f28 = f16;
                                                                    f30 = f28;
                                                                    f29 = f17;
                                                                }
                                                            }
                                                            f31 = f29;
                                                        } else {
                                                            c10 = c12;
                                                            int i19 = i9 + 1;
                                                            path2.lineTo(fArr2[i9], fArr2[i19]);
                                                            f16 = fArr2[i9];
                                                            f17 = fArr2[i19];
                                                        }
                                                        f28 = f16;
                                                        f29 = f17;
                                                    } else {
                                                        c10 = c12;
                                                        path2.rLineTo(0.0f, fArr2[i9]);
                                                        f15 = fArr2[i9];
                                                    }
                                                    f29 += f15;
                                                } else {
                                                    c9 = c11;
                                                    c10 = c12;
                                                    int i20 = i9 + 1;
                                                    int i21 = i9 + 2;
                                                    int i22 = i9 + 3;
                                                    path2.rQuadTo(fArr2[i9], fArr2[i20], fArr2[i21], fArr2[i22]);
                                                    f12 = fArr2[i9] + f28;
                                                    f13 = fArr2[i20] + f29;
                                                    f28 += fArr2[i21];
                                                    f14 = fArr2[i22];
                                                }
                                                f29 += f14;
                                                f24 = f12;
                                                f25 = f13;
                                            } else {
                                                c9 = c11;
                                                c10 = c12;
                                                path2.rLineTo(fArr2[i9], 0.0f);
                                                f28 += fArr2[i9];
                                            }
                                        } else {
                                            z7 = z13;
                                            c9 = c11;
                                            c10 = c12;
                                            int i23 = i9 + 2;
                                            int i24 = i9 + 3;
                                            int i25 = i9 + 4;
                                            int i26 = i9 + 5;
                                            path2.rCubicTo(fArr2[i9], fArr2[i9 + 1], fArr2[i23], fArr2[i24], fArr2[i25], fArr2[i26]);
                                            float f39 = fArr2[i23] + f28;
                                            float f40 = fArr2[i24] + f29;
                                            f28 += fArr2[i25];
                                            f29 += fArr2[i26];
                                            f24 = f39;
                                            f25 = f40;
                                        }
                                        i8 = i9;
                                    } else {
                                        z7 = z13;
                                        c9 = c11;
                                        c10 = c12;
                                        int i27 = i9 + 5;
                                        float f41 = fArr2[i27] + f28;
                                        int i28 = i9 + 6;
                                        float f42 = fArr2[i28] + f29;
                                        float f43 = fArr2[i9];
                                        float f44 = fArr2[i9 + 1];
                                        float f45 = fArr2[i9 + 2];
                                        if (fArr2[i9 + 3] != 0.0f) {
                                            f10 = 0.0f;
                                            f11 = f29;
                                            z10 = z7;
                                        } else {
                                            f10 = 0.0f;
                                            f11 = f29;
                                            z10 = z6;
                                        }
                                        i8 = i9;
                                        if (fArr2[i9 + 4] != f10) {
                                            z11 = z7;
                                        } else {
                                            z11 = z6;
                                        }
                                        float f46 = f28;
                                        c(path, f46, f11, f41, f42, f43, f44, f45, z10, z11);
                                        f28 = f46 + fArr2[i27];
                                        f29 = f11 + fArr2[i28];
                                        f24 = f28;
                                        f25 = f29;
                                    }
                                } else {
                                    z7 = z13;
                                    c9 = c11;
                                    c10 = c12;
                                    i8 = i9;
                                    path2.lineTo(f28, fArr2[i8]);
                                    f9 = fArr2[i8];
                                }
                                f29 = f9;
                            } else {
                                z6 = z12;
                                z7 = z13;
                                c9 = c11;
                                c10 = c12;
                                i8 = i9;
                                int i29 = i8 + 1;
                                int i30 = i8 + 2;
                                int i31 = i8 + 3;
                                path2.quadTo(fArr2[i8], fArr2[i29], fArr2[i30], fArr2[i31]);
                                f7 = fArr2[i8];
                                f8 = fArr2[i29];
                                f28 = fArr2[i30];
                                f29 = fArr2[i31];
                            }
                            f24 = f7;
                            f25 = f8;
                        } else {
                            z6 = z12;
                            z7 = z13;
                            c9 = c11;
                            c10 = c12;
                            i8 = i9;
                            path2.lineTo(fArr2[i8], f29);
                            f28 = fArr2[i8];
                        }
                    } else {
                        z6 = z12;
                        z7 = z13;
                        c9 = c11;
                        c10 = c12;
                        i8 = i9;
                        int i32 = i8 + 2;
                        int i33 = i8 + 3;
                        int i34 = i8 + 4;
                        int i35 = i8 + 5;
                        path2.cubicTo(fArr2[i8], fArr2[i8 + 1], fArr2[i32], fArr2[i33], fArr2[i34], fArr2[i35]);
                        float f47 = fArr2[i34];
                        float f48 = fArr2[i35];
                        float f49 = fArr2[i32];
                        float f50 = fArr2[i33];
                        f28 = f47;
                        f29 = f48;
                        f25 = f50;
                        f24 = f49;
                    }
                } else {
                    float f51 = f28;
                    float f52 = f29;
                    z6 = z12;
                    z7 = z13;
                    c9 = c11;
                    c10 = c12;
                    i8 = i9;
                    int i36 = i8 + 5;
                    float f53 = fArr2[i36];
                    int i37 = i8 + 6;
                    float f54 = fArr2[i37];
                    float f55 = fArr2[i8];
                    float f56 = fArr2[i8 + 1];
                    float f57 = fArr2[i8 + 2];
                    if (fArr2[i8 + 3] != 0.0f) {
                        f6 = 0.0f;
                        z8 = z7;
                    } else {
                        f6 = 0.0f;
                        z8 = z6;
                    }
                    if (fArr2[i8 + 4] != f6) {
                        z9 = z7;
                    } else {
                        z9 = z6;
                    }
                    c(path, f51, f52, f53, f54, f55, f56, f57, z8, z9);
                    f24 = fArr2[i36];
                    f28 = f24;
                    f25 = fArr2[i37];
                    f29 = f25;
                }
                i9 = i8 + i7;
                path2 = path;
                c13 = c8;
                z12 = z6;
                z13 = z7;
                c11 = c9;
                c12 = c10;
            }
            fArr[z12 ? 1 : 0] = f28;
            fArr[z13 ? 1 : 0] = f29;
            fArr[c11] = f24;
            fArr[c12] = f25;
            fArr[4] = f30;
            fArr[5] = f31;
        }

        private static void b(Path path, double d6, double d7, double d8, double d9, double d10, double d11, double d12, double d13, double d14) {
            double d15 = d8;
            int ceil = (int) Math.ceil(Math.abs((d14 * 4.0d) / 3.141592653589793d));
            double cos = Math.cos(d12);
            double sin = Math.sin(d12);
            double cos2 = Math.cos(d13);
            double sin2 = Math.sin(d13);
            double d16 = -d15;
            double d17 = d16 * cos;
            double d18 = d9 * sin;
            double d19 = (d17 * sin2) - (d18 * cos2);
            double d20 = d16 * sin;
            double d21 = d9 * cos;
            double d22 = (sin2 * d20) + (cos2 * d21);
            double d23 = d14 / ceil;
            double d24 = d22;
            double d25 = d19;
            int i6 = 0;
            double d26 = d10;
            double d27 = d11;
            double d28 = d13;
            while (i6 < ceil) {
                double d29 = d28 + d23;
                double sin3 = Math.sin(d29);
                double cos3 = Math.cos(d29);
                double d30 = (d6 + ((d15 * cos) * cos3)) - (d18 * sin3);
                int i7 = i6;
                double d31 = d7 + (d8 * sin * cos3) + (d21 * sin3);
                double d32 = (d17 * sin3) - (d18 * cos3);
                double d33 = (sin3 * d20) + (cos3 * d21);
                double d34 = d29 - d28;
                double tan = Math.tan(d34 / 2.0d);
                double sin4 = (Math.sin(d34) * (Math.sqrt(((tan * 3.0d) * tan) + 4.0d) - 1.0d)) / 3.0d;
                double d35 = d26 + (d25 * sin4);
                path.rLineTo(0.0f, 0.0f);
                path.cubicTo((float) d35, (float) (d27 + (d24 * sin4)), (float) (d30 - (sin4 * d32)), (float) (d31 - (sin4 * d33)), (float) d30, (float) d31);
                sin = sin;
                d23 = d23;
                d26 = d30;
                d20 = d20;
                d28 = d29;
                d24 = d33;
                cos = cos;
                d15 = d8;
                d27 = d31;
                i6 = i7 + 1;
                ceil = ceil;
                d25 = d32;
            }
        }

        private static void c(Path path, float f6, float f7, float f8, float f9, float f10, float f11, float f12, boolean z6, boolean z7) {
            double d6;
            double d7;
            boolean z8;
            double radians = Math.toRadians(f12);
            double cos = Math.cos(radians);
            double sin = Math.sin(radians);
            double d8 = f6;
            double d9 = f7;
            double d10 = f10;
            double d11 = ((d8 * cos) + (d9 * sin)) / d10;
            double d12 = f11;
            double d13 = (((-f6) * sin) + (d9 * cos)) / d12;
            double d14 = f9;
            double d15 = ((f8 * cos) + (d14 * sin)) / d10;
            double d16 = (((-f8) * sin) + (d14 * cos)) / d12;
            double d17 = d11 - d15;
            double d18 = d13 - d16;
            double d19 = (d11 + d15) / 2.0d;
            double d20 = (d13 + d16) / 2.0d;
            double d21 = (d17 * d17) + (d18 * d18);
            if (d21 == 0.0d) {
                Log.w("PathParser", " Points are coincident");
                return;
            }
            double d22 = (1.0d / d21) - 0.25d;
            if (d22 < 0.0d) {
                Log.w("PathParser", "Points are too far apart " + d21);
                float sqrt = (float) (Math.sqrt(d21) / 1.99999d);
                c(path, f6, f7, f8, f9, f10 * sqrt, sqrt * f11, f12, z6, z7);
                return;
            }
            double sqrt2 = Math.sqrt(d22);
            double d23 = d17 * sqrt2;
            double d24 = sqrt2 * d18;
            if (z6 == z7) {
                d6 = d19 - d24;
                d7 = d20 + d23;
            } else {
                d6 = d19 + d24;
                d7 = d20 - d23;
            }
            double atan2 = Math.atan2(d13 - d7, d11 - d6);
            double atan22 = Math.atan2(d16 - d7, d15 - d6) - atan2;
            if (atan22 >= 0.0d) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (z7 != z8) {
                if (atan22 > 0.0d) {
                    atan22 -= 6.283185307179586d;
                } else {
                    atan22 += 6.283185307179586d;
                }
            }
            double d25 = d6 * d10;
            double d26 = d7 * d12;
            b(path, (d25 * cos) - (d26 * sin), (d25 * sin) + (d26 * cos), d10, d12, d8, d9, radians, atan2, atan22);
        }

        public static void e(b[] bVarArr, Path path) {
            float[] fArr = new float[6];
            char c7 = 'm';
            for (int i6 = 0; i6 < bVarArr.length; i6++) {
                b bVar = bVarArr[i6];
                a(path, fArr, c7, bVar.f2756a, bVar.f2757b);
                c7 = bVarArr[i6].f2756a;
            }
        }

        public void d(b bVar, b bVar2, float f6) {
            this.f2756a = bVar.f2756a;
            int i6 = 0;
            while (true) {
                float[] fArr = bVar.f2757b;
                if (i6 < fArr.length) {
                    this.f2757b[i6] = (fArr[i6] * (1.0f - f6)) + (bVar2.f2757b[i6] * f6);
                    i6++;
                } else {
                    return;
                }
            }
        }

        b(b bVar) {
            this.f2756a = bVar.f2756a;
            float[] fArr = bVar.f2757b;
            this.f2757b = h.c(fArr, 0, fArr.length);
        }
    }
}
