package L;

import android.graphics.Path;
import android.util.Log;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public char f4125a;

    /* renamed from: b, reason: collision with root package name */
    public final float[] f4126b;

    public e(char c3, float[] fArr) {
        this.f4125a = c3;
        this.f4126b = fArr;
    }

    public static void a(Path path, float f9, float f10, float f11, float f12, float f13, float f14, float f15, boolean z8, boolean z9) {
        double d4;
        double d7;
        double radians = Math.toRadians(f15);
        double cos = Math.cos(radians);
        double sin = Math.sin(radians);
        double d9 = f9;
        double d10 = f10;
        double d11 = f13;
        double d12 = ((d10 * sin) + (d9 * cos)) / d11;
        double d13 = f14;
        double d14 = ((d10 * cos) + ((-f9) * sin)) / d13;
        double d15 = f12;
        double d16 = ((d15 * sin) + (f11 * cos)) / d11;
        double d17 = ((d15 * cos) + ((-f11) * sin)) / d13;
        double d18 = d12 - d16;
        double d19 = d14 - d17;
        double d20 = (d12 + d16) / 2.0d;
        double d21 = (d14 + d17) / 2.0d;
        double d22 = (d19 * d19) + (d18 * d18);
        if (d22 == 0.0d) {
            Log.w("PathParser", " Points are coincident");
            return;
        }
        double d23 = (1.0d / d22) - 0.25d;
        if (d23 < 0.0d) {
            Log.w("PathParser", "Points are too far apart " + d22);
            float sqrt = (float) (Math.sqrt(d22) / 1.99999d);
            a(path, f9, f10, f11, f12, f13 * sqrt, sqrt * f14, f15, z8, z9);
            return;
        }
        double sqrt2 = Math.sqrt(d23);
        double d24 = sqrt2 * d18;
        double d25 = sqrt2 * d19;
        if (z8 == z9) {
            d4 = d20 - d25;
            d7 = d21 + d24;
        } else {
            d4 = d20 + d25;
            d7 = d21 - d24;
        }
        double atan2 = Math.atan2(d14 - d7, d12 - d4);
        double atan22 = Math.atan2(d17 - d7, d16 - d4) - atan2;
        if (z9 != (atan22 >= 0.0d)) {
            atan22 = atan22 > 0.0d ? atan22 - 6.283185307179586d : atan22 + 6.283185307179586d;
        }
        double d26 = d4 * d11;
        double d27 = d7 * d13;
        double d28 = (d26 * cos) - (d27 * sin);
        double d29 = (d27 * cos) + (d26 * sin);
        int ceil = (int) Math.ceil(Math.abs((atan22 * 4.0d) / 3.141592653589793d));
        double cos2 = Math.cos(radians);
        double sin2 = Math.sin(radians);
        double cos3 = Math.cos(atan2);
        double sin3 = Math.sin(atan2);
        double d30 = -d11;
        double d31 = d30 * cos2;
        double d32 = d13 * sin2;
        double d33 = (d31 * sin3) - (d32 * cos3);
        double d34 = d30 * sin2;
        double d35 = d13 * cos2;
        double d36 = atan22 / ceil;
        double d37 = (cos3 * d35) + (sin3 * d34);
        double d38 = d9;
        double d39 = d10;
        int i9 = 0;
        double d40 = atan2;
        while (i9 < ceil) {
            double d41 = d40 + d36;
            double sin4 = Math.sin(d41);
            double cos4 = Math.cos(d41);
            int i10 = ceil;
            double d42 = (((d11 * cos2) * cos4) + d28) - (d32 * sin4);
            double d43 = (d35 * sin4) + (d11 * sin2 * cos4) + d29;
            double d44 = (d31 * sin4) - (d32 * cos4);
            double d45 = (cos4 * d35) + (sin4 * d34);
            double d46 = d41 - d40;
            double tan = Math.tan(d46 / 2.0d);
            double sqrt3 = ((Math.sqrt(((tan * 3.0d) * tan) + 4.0d) - 1.0d) * Math.sin(d46)) / 3.0d;
            path.rLineTo(0.0f, 0.0f);
            path.cubicTo((float) ((d33 * sqrt3) + d38), (float) ((d37 * sqrt3) + d39), (float) (d42 - (sqrt3 * d44)), (float) (d43 - (sqrt3 * d45)), (float) d42, (float) d43);
            i9++;
            d39 = d43;
            cos2 = cos2;
            d34 = d34;
            d40 = d41;
            d37 = d45;
            d38 = d42;
            ceil = i10;
            d33 = d44;
            d36 = d36;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(e[] eVarArr, Path path) {
        int i9;
        int i10;
        e eVar;
        int i11;
        char c3;
        float f9;
        float f10;
        float f11;
        float f12;
        e eVar2;
        boolean z8;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        float f20;
        Path path2 = path;
        float[] fArr = new float[6];
        int length = eVarArr.length;
        char c9 = 'm';
        int i12 = 0;
        char c10 = 'm';
        int i13 = 0;
        while (i13 < length) {
            e eVar3 = eVarArr[i13];
            char c11 = eVar3.f4125a;
            float f21 = fArr[i12];
            float f22 = fArr[1];
            float f23 = fArr[2];
            float f24 = fArr[3];
            float f25 = fArr[4];
            float f26 = fArr[5];
            switch (c11) {
                case 'A':
                case 'a':
                    i9 = 7;
                    break;
                case 'C':
                case 'c':
                    i9 = 6;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case 'v':
                    i9 = 1;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i9 = 4;
                    break;
                case 'Z':
                case 'z':
                    path2.close();
                    path2.moveTo(f25, f26);
                    f21 = f25;
                    f23 = f21;
                    f22 = f26;
                    f24 = f22;
                default:
                    i9 = 2;
                    break;
            }
            float f27 = f22;
            float f28 = f25;
            float f29 = f26;
            float f30 = f21;
            int i14 = i12;
            while (true) {
                float[] fArr2 = eVar3.f4126b;
                if (i14 < fArr2.length) {
                    int i15 = i12;
                    if (c11 == 'A') {
                        i10 = i14;
                        eVar = eVar3;
                        float f31 = f30;
                        float f32 = f27;
                        i11 = i13;
                        c3 = c11;
                        int i16 = i10 + 5;
                        int i17 = i10 + 6;
                        a(path, f31, f32, fArr2[i16], fArr2[i17], fArr2[i10], fArr2[i10 + 1], fArr2[i10 + 2], fArr2[i10 + 3] != 0.0f ? 1 : i15, fArr2[i10 + 4] != 0.0f ? 1 : i15);
                        f23 = fArr2[i16];
                        f9 = fArr2[i17];
                        f24 = f9;
                        f10 = f23;
                    } else if (c11 == 'C') {
                        i10 = i14;
                        i11 = i13;
                        eVar = eVar3;
                        c3 = c11;
                        int i18 = i10 + 2;
                        int i19 = i10 + 3;
                        int i20 = i10 + 4;
                        int i21 = i10 + 5;
                        path2.cubicTo(fArr2[i10], fArr2[i10 + 1], fArr2[i18], fArr2[i19], fArr2[i20], fArr2[i21]);
                        float f33 = fArr2[i20];
                        float f34 = fArr2[i21];
                        f23 = fArr2[i18];
                        f24 = fArr2[i19];
                        f9 = f34;
                        f10 = f33;
                    } else if (c11 != 'H') {
                        if (c11 == 'Q') {
                            i10 = i14;
                            i11 = i13;
                            eVar = eVar3;
                            c3 = c11;
                            int i22 = i10 + 1;
                            int i23 = i10 + 2;
                            int i24 = i10 + 3;
                            path2.quadTo(fArr2[i10], fArr2[i22], fArr2[i23], fArr2[i24]);
                            f11 = fArr2[i10];
                            float f35 = fArr2[i22];
                            f12 = fArr2[i23];
                            f24 = f35;
                            f9 = fArr2[i24];
                        } else if (c11 == 'V') {
                            i10 = i14;
                            i11 = i13;
                            eVar = eVar3;
                            f10 = f30;
                            c3 = c11;
                            path2.lineTo(f10, fArr2[i10]);
                            f9 = fArr2[i10];
                        } else if (c11 != 'a') {
                            if (c11 == 'c') {
                                i10 = i14;
                                int i25 = i10 + 2;
                                int i26 = i10 + 3;
                                int i27 = i10 + 4;
                                int i28 = i10 + 5;
                                path2.rCubicTo(fArr2[i10], fArr2[i10 + 1], fArr2[i25], fArr2[i26], fArr2[i27], fArr2[i28]);
                                float f36 = fArr2[i25] + f30;
                                float f37 = f27 + fArr2[i26];
                                f30 += fArr2[i27];
                                f27 += fArr2[i28];
                                f23 = f36;
                                f24 = f37;
                            } else if (c11 != 'h') {
                                if (c11 != 'q') {
                                    if (c11 != 'v') {
                                        if (c11 == 'L') {
                                            i10 = i14;
                                            int i29 = i10 + 1;
                                            path2.lineTo(fArr2[i10], fArr2[i29]);
                                            f10 = fArr2[i10];
                                            f9 = fArr2[i29];
                                        } else if (c11 == 'M') {
                                            i10 = i14;
                                            f10 = fArr2[i10];
                                            f9 = fArr2[i10 + 1];
                                            if (i10 > 0) {
                                                path2.lineTo(f10, f9);
                                            } else {
                                                path2.moveTo(f10, f9);
                                                f28 = f10;
                                                f29 = f9;
                                            }
                                        } else if (c11 == 'S') {
                                            i10 = i14;
                                            if (c10 == 'c' || c10 == 's' || c10 == 'C' || c10 == 'S') {
                                                f30 = (f30 * 2.0f) - f23;
                                                f27 = (f27 * 2.0f) - f24;
                                            }
                                            float f38 = f30;
                                            float f39 = f27;
                                            int i30 = i10 + 1;
                                            int i31 = i10 + 2;
                                            int i32 = i10 + 3;
                                            path2.cubicTo(f38, f39, fArr2[i10], fArr2[i30], fArr2[i31], fArr2[i32]);
                                            f11 = fArr2[i10];
                                            float f40 = fArr2[i30];
                                            f12 = fArr2[i31];
                                            f24 = f40;
                                            f9 = fArr2[i32];
                                            i11 = i13;
                                            eVar = eVar3;
                                            c3 = c11;
                                        } else if (c11 == 'T') {
                                            i10 = i14;
                                            if (c10 == 'q' || c10 == 't' || c10 == 'Q' || c10 == 'T') {
                                                f30 = (f30 * 2.0f) - f23;
                                                f27 = (f27 * 2.0f) - f24;
                                            }
                                            float f41 = f27;
                                            float f42 = fArr2[i10];
                                            int i33 = i10 + 1;
                                            path2.quadTo(f30, f41, f42, fArr2[i33]);
                                            f24 = f41;
                                            f10 = fArr2[i10];
                                            f9 = fArr2[i33];
                                            i11 = i13;
                                            eVar = eVar3;
                                            f23 = f30;
                                            c3 = c11;
                                        } else if (c11 == 'l') {
                                            i10 = i14;
                                            int i34 = i10 + 1;
                                            path2.rLineTo(fArr2[i10], fArr2[i34]);
                                            f30 += fArr2[i10];
                                            f16 = fArr2[i34];
                                        } else if (c11 == c9) {
                                            i10 = i14;
                                            float f43 = fArr2[i10];
                                            f30 += f43;
                                            float f44 = fArr2[i10 + 1];
                                            f27 += f44;
                                            if (i10 > 0) {
                                                path2.rLineTo(f43, f44);
                                            } else {
                                                path2.rMoveTo(f43, f44);
                                                eVar = eVar3;
                                                f10 = f30;
                                                f28 = f10;
                                                f9 = f27;
                                                f29 = f9;
                                                i11 = i13;
                                                c3 = c11;
                                            }
                                        } else if (c11 == 's') {
                                            if (c10 == 'c' || c10 == 's' || c10 == 'C' || c10 == 'S') {
                                                f17 = f27 - f24;
                                                f18 = f30 - f23;
                                            } else {
                                                f18 = 0.0f;
                                                f17 = 0.0f;
                                            }
                                            int i35 = i14 + 1;
                                            int i36 = i14 + 2;
                                            int i37 = i14 + 3;
                                            i10 = i14;
                                            path2.rCubicTo(f18, f17, fArr2[i14], fArr2[i35], fArr2[i36], fArr2[i37]);
                                            f13 = fArr2[i10] + f30;
                                            f14 = f27 + fArr2[i35];
                                            f30 += fArr2[i36];
                                            f15 = fArr2[i37];
                                        } else if (c11 != 't') {
                                            i10 = i14;
                                        } else {
                                            if (c10 == 'q' || c10 == 't' || c10 == 'Q' || c10 == 'T') {
                                                f19 = f30 - f23;
                                                f20 = f27 - f24;
                                            } else {
                                                f20 = 0.0f;
                                                f19 = 0.0f;
                                            }
                                            int i38 = i14 + 1;
                                            path2.rQuadTo(f19, f20, fArr2[i14], fArr2[i38]);
                                            float f45 = f19 + f30;
                                            float f46 = f27 + f20;
                                            float f47 = f30 + fArr2[i14];
                                            f27 += fArr2[i38];
                                            f24 = f46;
                                            i10 = i14;
                                            eVar = eVar3;
                                            f10 = f47;
                                            f23 = f45;
                                            f9 = f27;
                                            i11 = i13;
                                            c3 = c11;
                                        }
                                        i11 = i13;
                                        eVar = eVar3;
                                        c3 = c11;
                                    } else {
                                        i10 = i14;
                                        path2.rLineTo(0.0f, fArr2[i10]);
                                        f16 = fArr2[i10];
                                    }
                                    f27 += f16;
                                } else {
                                    i10 = i14;
                                    int i39 = i10 + 1;
                                    int i40 = i10 + 2;
                                    int i41 = i10 + 3;
                                    path2.rQuadTo(fArr2[i10], fArr2[i39], fArr2[i40], fArr2[i41]);
                                    f13 = fArr2[i10] + f30;
                                    f14 = f27 + fArr2[i39];
                                    f30 += fArr2[i40];
                                    f15 = fArr2[i41];
                                }
                                f27 += f15;
                                f23 = f13;
                                f24 = f14;
                            } else {
                                i10 = i14;
                                path2.rLineTo(fArr2[i10], 0.0f);
                                f30 += fArr2[i10];
                            }
                            eVar = eVar3;
                            f10 = f30;
                            f9 = f27;
                            i11 = i13;
                            c3 = c11;
                        } else {
                            i10 = i14;
                            int i42 = i10 + 5;
                            float f48 = fArr2[i42] + f30;
                            int i43 = i10 + 6;
                            float f49 = fArr2[i43] + f27;
                            float f50 = fArr2[i10];
                            float f51 = fArr2[i10 + 1];
                            float f52 = fArr2[i10 + 2];
                            if (fArr2[i10 + 3] != 0.0f) {
                                eVar2 = eVar3;
                                z8 = 1;
                            } else {
                                eVar2 = eVar3;
                                z8 = i15;
                            }
                            eVar = eVar2;
                            float f53 = f30;
                            c3 = c11;
                            float f54 = f27;
                            i11 = i13;
                            a(path, f53, f54, f48, f49, f50, f51, f52, z8, fArr2[i10 + 4] != 0.0f ? 1 : i15);
                            f10 = f53 + fArr2[i42];
                            f9 = f54 + fArr2[i43];
                            f23 = f10;
                            f24 = f9;
                        }
                        f23 = f11;
                        f10 = f12;
                    } else {
                        i10 = i14;
                        eVar = eVar3;
                        c3 = c11;
                        f9 = f27;
                        i11 = i13;
                        path2.lineTo(fArr2[i10], f9);
                        f10 = fArr2[i10];
                    }
                    c11 = c3;
                    eVar3 = eVar;
                    i13 = i11;
                    i12 = i15;
                    c9 = 'm';
                    f30 = f10;
                    f27 = f9;
                    c10 = c11;
                    i14 = i10 + i9;
                    path2 = path;
                }
            }
            int i44 = i12;
            fArr[i44] = f30;
            fArr[1] = f27;
            fArr[2] = f23;
            fArr[3] = f24;
            fArr[4] = f28;
            fArr[5] = f29;
            c10 = eVar3.f4125a;
            i13++;
            path2 = path;
            i12 = i44;
            c9 = 'm';
        }
    }

    public e(e eVar) {
        this.f4125a = eVar.f4125a;
        float[] fArr = eVar.f4126b;
        this.f4126b = s8.k.d(fArr, fArr.length);
    }
}
