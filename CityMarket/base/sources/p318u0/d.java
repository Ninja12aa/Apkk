package p318u0;

import android.graphics.Path;
import android.support.v4.media.session.c;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.ArrayList;

/* JADX INFO: compiled from: PathParser.java */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: compiled from: PathParser.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f36481a;
    }

    /* JADX INFO: compiled from: PathParser.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public char f36482a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float[] f36483b;

        public b(char c10, float[] fArr) {
            this.f36482a = c10;
            this.f36483b = fArr;
        }

        public b(b bVar) {
            this.f36482a = bVar.f36482a;
            float[] fArr = bVar.f36483b;
            this.f36483b = d.a(fArr, fArr.length);
        }

        public static void a(Path path, float f10, float f11, float f12, float f13, float f14, float f15, float f16, boolean z10, boolean z11) {
            double d10;
            double d11;
            double radians = Math.toRadians(f16);
            double dCos = Math.cos(radians);
            double dSin = Math.sin(radians);
            double d12 = f10;
            double d13 = f11;
            double d14 = (d13 * dSin) + (d12 * dCos);
            double d15 = d12;
            double d16 = f14;
            double d17 = d14 / d16;
            double d18 = f15;
            double d19 = ((d13 * dCos) + (((double) (-f10)) * dSin)) / d18;
            double d20 = d13;
            double d21 = f13;
            double d22 = ((d21 * dSin) + (((double) f12) * dCos)) / d16;
            double d23 = ((d21 * dCos) + (((double) (-f12)) * dSin)) / d18;
            double d24 = d17 - d22;
            double d25 = d19 - d23;
            double d26 = (d17 + d22) / 2.0d;
            double d27 = (d19 + d23) / 2.0d;
            double d28 = (d25 * d25) + (d24 * d24);
            if (d28 == 0.0d) {
                Log.w("PathParser", " Points are coincident");
                return;
            }
            double d29 = (1.0d / d28) - 0.25d;
            if (d29 < 0.0d) {
                Log.w("PathParser", "Points are too far apart " + d28);
                float fSqrt = (float) (Math.sqrt(d28) / 1.99999d);
                a(path, f10, f11, f12, f13, f14 * fSqrt, f15 * fSqrt, f16, z10, z11);
                return;
            }
            double dSqrt = Math.sqrt(d29);
            double d30 = d24 * dSqrt;
            double d31 = dSqrt * d25;
            if (z10 == z11) {
                d10 = d26 - d31;
                d11 = d27 + d30;
            } else {
                d10 = d26 + d31;
                d11 = d27 - d30;
            }
            double dAtan2 = Math.atan2(d19 - d11, d17 - d10);
            double dAtan3 = Math.atan2(d23 - d11, d22 - d10) - dAtan2;
            if (z11 != (dAtan3 >= 0.0d)) {
                dAtan3 = dAtan3 > 0.0d ? dAtan3 - 6.283185307179586d : dAtan3 + 6.283185307179586d;
            }
            double d32 = d10 * d16;
            double d33 = d11 * d18;
            double d34 = (d32 * dCos) - (d33 * dSin);
            double d35 = (d33 * dCos) + (d32 * dSin);
            int iCeil = (int) Math.ceil(Math.abs((dAtan3 * 4.0d) / 3.141592653589793d));
            double dCos2 = Math.cos(radians);
            double dSin2 = Math.sin(radians);
            double dCos3 = Math.cos(dAtan2);
            double dSin3 = Math.sin(dAtan2);
            double d36 = -d16;
            double d37 = d36 * dCos2;
            double d38 = d18 * dSin2;
            double d39 = (d37 * dSin3) - (d38 * dCos3);
            double d40 = d36 * dSin2;
            double d41 = d18 * dCos2;
            double d42 = (dCos3 * d41) + (dSin3 * d40);
            double d43 = d41;
            double d44 = dAtan3 / ((double) iCeil);
            int i10 = 0;
            while (i10 < iCeil) {
                double d45 = dAtan2 + d44;
                double dSin4 = Math.sin(d45);
                double dCos4 = Math.cos(d45);
                double d46 = d44;
                double d47 = (((d16 * dCos2) * dCos4) + d34) - (d38 * dSin4);
                double d48 = d43;
                double d49 = d34;
                double d50 = (d48 * dSin4) + (d16 * dSin2 * dCos4) + d35;
                double d51 = (d37 * dSin4) - (d38 * dCos4);
                double d52 = (dCos4 * d48) + (dSin4 * d40);
                double d53 = d45 - dAtan2;
                double dTan = Math.tan(d53 / 2.0d);
                double dSqrt2 = ((Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d) * Math.sin(d53)) / 3.0d;
                path.rLineTo(0.0f, 0.0f);
                path.cubicTo((float) ((d39 * dSqrt2) + d15), (float) ((d42 * dSqrt2) + d20), (float) (d47 - (dSqrt2 * d51)), (float) (d50 - (dSqrt2 * d52)), (float) d47, (float) d50);
                i10++;
                dAtan2 = d45;
                d40 = d40;
                dCos2 = dCos2;
                iCeil = iCeil;
                d42 = d52;
                d16 = d16;
                d39 = d51;
                d15 = d47;
                d20 = d50;
                d34 = d49;
                d44 = d46;
                d43 = d48;
            }
        }

        @Deprecated
        public static void b(@NonNull b[] bVarArr, @NonNull Path path) {
            int i10;
            int i11;
            float f10;
            float f11;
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
            b[] bVarArr2 = bVarArr;
            int i12 = 6;
            float[] fArr = new float[6];
            int length = bVarArr2.length;
            int i13 = 0;
            char c10 = 'm';
            while (i13 < length) {
                b bVar = bVarArr2[i13];
                char c11 = bVar.f36482a;
                float f22 = fArr[0];
                float f23 = fArr[1];
                float f24 = fArr[2];
                float f25 = fArr[3];
                float f26 = fArr[4];
                float f27 = fArr[5];
                switch (c11) {
                    case 'A':
                    case 'a':
                        i10 = 7;
                        break;
                    case 'C':
                    case 'c':
                        i10 = i12;
                        break;
                    case 'H':
                    case 'V':
                    case 'h':
                    case 'v':
                        i10 = 1;
                        break;
                    case 'Q':
                    case 'S':
                    case 'q':
                    case 's':
                        i10 = 4;
                        break;
                    case 'Z':
                    case 'z':
                        path.close();
                        path.moveTo(f26, f27);
                        f22 = f26;
                        f24 = f22;
                        f23 = f27;
                        f25 = f23;
                    default:
                        i10 = 2;
                        break;
                }
                float f28 = f26;
                float f29 = f27;
                float f30 = f22;
                float f31 = f23;
                int i14 = 0;
                while (true) {
                    float[] fArr2 = bVar.f36483b;
                    if (i14 < fArr2.length) {
                        if (c11 != 'A') {
                            if (c11 != 'C') {
                                if (c11 == 'H') {
                                    i11 = i14;
                                    c11 = c11;
                                    i13 = i13;
                                    length = length;
                                    bVar = bVar;
                                    path.lineTo(fArr2[i11], f31);
                                    f30 = fArr2[i11];
                                } else if (c11 == 'Q') {
                                    i11 = i14;
                                    float f32 = fArr2[i11];
                                    int i15 = i11 + 1;
                                    float f33 = fArr2[i15];
                                    int i16 = i11 + 2;
                                    int i17 = i11 + 3;
                                    path.quadTo(f32, f33, fArr2[i16], fArr2[i17]);
                                    f10 = fArr2[i11];
                                    f11 = fArr2[i15];
                                    f30 = fArr2[i16];
                                    f31 = fArr2[i17];
                                } else if (c11 == 'V') {
                                    i11 = i14;
                                    c11 = c11;
                                    i13 = i13;
                                    length = length;
                                    bVar = bVar;
                                    path.lineTo(f30, fArr2[i11]);
                                    f31 = fArr2[i11];
                                } else if (c11 != 'a') {
                                    if (c11 != 'c') {
                                        if (c11 != 'h') {
                                            if (c11 == 'q') {
                                                i11 = i14;
                                                float f34 = f31;
                                                float f35 = f30;
                                                int i18 = i11 + 1;
                                                int i19 = i11 + 2;
                                                int i20 = i11 + 3;
                                                path.rQuadTo(fArr2[i11], fArr2[i18], fArr2[i19], fArr2[i20]);
                                                float f36 = f35 + fArr2[i11];
                                                float f37 = fArr2[i18] + f34;
                                                float f38 = f35 + fArr2[i19];
                                                f31 = f34 + fArr2[i20];
                                                f25 = f37;
                                                f24 = f36;
                                                f30 = f38;
                                            } else if (c11 == 'v') {
                                                i11 = i14;
                                                path.rLineTo(0.0f, fArr2[i11]);
                                                f31 += fArr2[i11];
                                            } else if (c11 == 'L') {
                                                i11 = i14;
                                                int i21 = i11 + 1;
                                                path.lineTo(fArr2[i11], fArr2[i21]);
                                                f30 = fArr2[i11];
                                                f31 = fArr2[i21];
                                            } else if (c11 == 'M') {
                                                i11 = i14;
                                                f30 = fArr2[i11];
                                                f31 = fArr2[i11 + 1];
                                                if (i11 > 0) {
                                                    path.lineTo(f30, f31);
                                                } else {
                                                    path.moveTo(f30, f31);
                                                    f29 = f31;
                                                    f28 = f30;
                                                }
                                            } else if (c11 == 'S') {
                                                i11 = i14;
                                                float f39 = f31;
                                                float f40 = f30;
                                                if (c10 == 'c' || c10 == 's' || c10 == 'C' || c10 == 'S') {
                                                    f16 = (f39 * 2.0f) - f25;
                                                    f17 = (f40 * 2.0f) - f24;
                                                } else {
                                                    f17 = f40;
                                                    f16 = f39;
                                                }
                                                int i22 = i11 + 1;
                                                int i23 = i11 + 2;
                                                int i24 = i11 + 3;
                                                path.cubicTo(f17, f16, fArr2[i11], fArr2[i22], fArr2[i23], fArr2[i24]);
                                                float f41 = fArr2[i11];
                                                float f42 = fArr2[i22];
                                                f30 = fArr2[i23];
                                                f31 = fArr2[i24];
                                                f25 = f42;
                                                f24 = f41;
                                            } else if (c11 == 'T') {
                                                i11 = i14;
                                                float f43 = f31;
                                                float f44 = f30;
                                                if (c10 == 'q' || c10 == 't' || c10 == 'Q' || c10 == 'T') {
                                                    f12 = (f44 * 2.0f) - f24;
                                                    f13 = (f43 * 2.0f) - f25;
                                                } else {
                                                    f12 = f44;
                                                    f13 = f43;
                                                }
                                                int i25 = i11 + 1;
                                                path.quadTo(f12, f13, fArr2[i11], fArr2[i25]);
                                                f14 = fArr2[i11];
                                                f15 = fArr2[i25];
                                            } else if (c11 == 'l') {
                                                i11 = i14;
                                                int i26 = i11 + 1;
                                                path.rLineTo(fArr2[i11], fArr2[i26]);
                                                f30 += fArr2[i11];
                                                f31 += fArr2[i26];
                                            } else if (c11 == 'm') {
                                                i11 = i14;
                                                float f45 = fArr2[i11];
                                                f30 += f45;
                                                float f46 = fArr2[i11 + 1];
                                                f31 += f46;
                                                if (i11 > 0) {
                                                    path.rLineTo(f45, f46);
                                                } else {
                                                    path.rMoveTo(f45, f46);
                                                    f29 = f31;
                                                    f28 = f30;
                                                }
                                            } else if (c11 == 's') {
                                                if (c10 == 'c' || c10 == 's' || c10 == 'C' || c10 == 'S') {
                                                    float f47 = f30 - f24;
                                                    f18 = f31 - f25;
                                                    f19 = f47;
                                                } else {
                                                    f18 = 0.0f;
                                                    f19 = 0.0f;
                                                }
                                                int i27 = i14 + 1;
                                                int i28 = i14 + 2;
                                                int i29 = i14 + 3;
                                                i11 = i14;
                                                float f48 = f31;
                                                float f49 = f30;
                                                path.rCubicTo(f19, f18, fArr2[i14], fArr2[i27], fArr2[i28], fArr2[i29]);
                                                f12 = f49 + fArr2[i11];
                                                f13 = f48 + fArr2[i27];
                                                f14 = f49 + fArr2[i28];
                                                f15 = fArr2[i29] + f48;
                                            } else if (c11 != 't') {
                                                i11 = i14;
                                            } else {
                                                if (c10 == 'q' || c10 == 't' || c10 == 'Q' || c10 == 'T') {
                                                    f20 = f30 - f24;
                                                    f21 = f31 - f25;
                                                } else {
                                                    f21 = 0.0f;
                                                    f20 = 0.0f;
                                                }
                                                int i30 = i14 + 1;
                                                path.rQuadTo(f20, f21, fArr2[i14], fArr2[i30]);
                                                float f50 = f20 + f30;
                                                float f51 = f21 + f31;
                                                f30 += fArr2[i14];
                                                f31 += fArr2[i30];
                                                f25 = f51;
                                                i11 = i14;
                                                f24 = f50;
                                            }
                                            bVar = bVar;
                                        } else {
                                            i11 = i14;
                                            path.rLineTo(fArr2[i11], 0.0f);
                                            f30 += fArr2[i11];
                                        }
                                        bVar = bVar;
                                    } else {
                                        i11 = i14;
                                        float f52 = f31;
                                        float f53 = f30;
                                        int i31 = i11 + 2;
                                        int i32 = i11 + 3;
                                        int i33 = i11 + 4;
                                        int i34 = i11 + 5;
                                        path.rCubicTo(fArr2[i11], fArr2[i11 + 1], fArr2[i31], fArr2[i32], fArr2[i33], fArr2[i34]);
                                        f12 = f53 + fArr2[i31];
                                        f13 = f52 + fArr2[i32];
                                        f14 = f53 + fArr2[i33];
                                        f15 = fArr2[i34] + f52;
                                    }
                                    f25 = f13;
                                    f24 = f12;
                                    f30 = f14;
                                    f31 = f15;
                                    bVar = bVar;
                                } else {
                                    i11 = i14;
                                    float f54 = f31;
                                    float f55 = f30;
                                    int i35 = i11 + 5;
                                    int i36 = i11 + 6;
                                    a(path, f55, f54, fArr2[i35] + f55, fArr2[i36] + f54, fArr2[i11], fArr2[i11 + 1], fArr2[i11 + 2], fArr2[i11 + 3] != 0.0f, fArr2[i11 + 4] != 0.0f);
                                    f30 = f55 + fArr2[i35];
                                    f31 = f54 + fArr2[i36];
                                }
                                i14 = i11 + i10;
                                bVar = bVar;
                                length = length;
                                c10 = c11;
                                c11 = c10;
                                i13 = i13;
                            } else {
                                i11 = i14;
                                int i37 = i11 + 2;
                                int i38 = i11 + 3;
                                int i39 = i11 + 4;
                                int i40 = i11 + 5;
                                path.cubicTo(fArr2[i11], fArr2[i11 + 1], fArr2[i37], fArr2[i38], fArr2[i39], fArr2[i40]);
                                f30 = fArr2[i39];
                                f31 = fArr2[i40];
                                f10 = fArr2[i37];
                                f11 = fArr2[i38];
                            }
                            f24 = f10;
                            f25 = f11;
                            i14 = i11 + i10;
                            bVar = bVar;
                            length = length;
                            c10 = c11;
                            c11 = c10;
                            i13 = i13;
                        } else {
                            i11 = i14;
                            int i41 = i11 + 5;
                            int i42 = i11 + 6;
                            a(path, f30, f31, fArr2[i41], fArr2[i42], fArr2[i11], fArr2[i11 + 1], fArr2[i11 + 2], fArr2[i11 + 3] != 0.0f, fArr2[i11 + 4] != 0.0f);
                            f30 = fArr2[i41];
                            f31 = fArr2[i42];
                        }
                        f25 = f31;
                        f24 = f30;
                        i14 = i11 + i10;
                        bVar = bVar;
                        length = length;
                        c10 = c11;
                        c11 = c10;
                        i13 = i13;
                    }
                }
                fArr[0] = f30;
                fArr[1] = f31;
                fArr[2] = f24;
                fArr[3] = f25;
                fArr[4] = f28;
                fArr[5] = f29;
                c10 = bVar.f36482a;
                i13++;
                bVarArr2 = bVarArr;
                length = length;
                i12 = 6;
            }
        }
    }

    private d() {
    }

    public static float[] a(float[] fArr, int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (length < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int iMin = Math.min(i10, length);
        float[] fArr2 = new float[i10];
        System.arraycopy(fArr, 0, fArr2, 0, iMin);
        return fArr2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002c  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:41:0x0097 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:47:0x00a4 A[Catch: NumberFormatException -> 0x00b2, TryCatch #0 {NumberFormatException -> 0x00b2, blocks: (B:22:0x0054, B:24:0x0067, B:25:0x006e, B:27:0x0074, B:31:0x0080, B:45:0x009f, B:35:0x0089, B:40:0x0095, B:47:0x00a4, B:50:0x00b4, B:54:0x00bb, B:55:0x00be), top: B:70:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:54:0x00bb A[Catch: NumberFormatException -> 0x00b2, TryCatch #0 {NumberFormatException -> 0x00b2, blocks: (B:22:0x0054, B:24:0x0067, B:25:0x006e, B:27:0x0074, B:31:0x0080, B:45:0x009f, B:35:0x0089, B:40:0x0095, B:47:0x00a4, B:50:0x00b4, B:54:0x00bb, B:55:0x00be), top: B:70:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e1 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    public static b[] b(@NonNull String str) {
        int i10;
        String strTrim;
        float[] fArrA;
        int i11;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        ArrayList arrayList = new ArrayList();
        int i12 = 0;
        int i13 = 0;
        int i14 = 1;
        while (i14 < str.length()) {
            while (i14 < str.length()) {
                char cCharAt = str.charAt(i14);
                if ((cCharAt - 'Z') * (cCharAt - 'A') > 0) {
                    if ((cCharAt - 'z') * (cCharAt - 'a') > 0) {
                        continue;
                    } else if (cCharAt != 'e' && cCharAt != 'E') {
                        strTrim = str.substring(i13, i14).trim();
                        if (strTrim.isEmpty()) {
                            if (strTrim.charAt(i12) != 'z' || strTrim.charAt(i12) == 'Z') {
                                fArrA = new float[i12];
                                i11 = i12;
                            } else {
                                try {
                                    float[] fArr = new float[strTrim.length()];
                                    a aVar = new a();
                                    int length = strTrim.length();
                                    int i15 = i12;
                                    int i16 = 1;
                                    boolean z14 = i12;
                                    while (i16 < length) {
                                        aVar.f36481a = z14;
                                        boolean z15 = z14;
                                        boolean z16 = z15 ? 1 : 0;
                                        boolean z17 = z16 ? 1 : 0;
                                        int i17 = i16;
                                        boolean z18 = z15;
                                        boolean z19 = z16;
                                        while (i17 < strTrim.length()) {
                                            char cCharAt2 = strTrim.charAt(i17);
                                            if (cCharAt2 == ' ') {
                                                z10 = false;
                                                z11 = true;
                                                z12 = z19;
                                            } else if (cCharAt2 != 'E' && cCharAt2 != 'e') {
                                                switch (cCharAt2) {
                                                    case '-':
                                                        z13 = z17;
                                                        z13 = z17;
                                                        if (i17 != i16 && !z18) {
                                                            aVar.f36481a = true;
                                                            break;
                                                        } else {
                                                            z10 = false;
                                                            z12 = z19;
                                                            z11 = z13;
                                                            break;
                                                        }
                                                    case ',':
                                                        z10 = false;
                                                        z11 = true;
                                                        z12 = z19;
                                                        break;
                                                    case '.':
                                                        if (!z19) {
                                                            z10 = false;
                                                            z12 = true;
                                                        } else {
                                                            aVar.f36481a = true;
                                                            z13 = true;
                                                            z10 = false;
                                                            z12 = z19;
                                                            z11 = z13;
                                                        }
                                                        break;
                                                    default:
                                                        z13 = z17;
                                                        z10 = false;
                                                        z12 = z19;
                                                        z11 = z13;
                                                        break;
                                                }
                                            } else {
                                                z10 = true;
                                                z12 = z19;
                                                z11 = z17;
                                            }
                                            if (z11) {
                                                z11 = z17;
                                                if (i16 < i17) {
                                                    int i18 = (i15 == true ? 1 : 0) + 1;
                                                    fArr[i15 == true ? 1 : 0] = Float.parseFloat(strTrim.substring(i16, i17));
                                                    i15 = i18;
                                                }
                                                if (aVar.f36481a) {
                                                    i16 = i17;
                                                } else {
                                                    i16 = i17 + 1;
                                                }
                                                z14 = 0;
                                                i15 = i15;
                                            } else {
                                                z11 = z17;
                                                i17++;
                                                z18 = z10;
                                                z19 = z12;
                                                z17 = z11;
                                            }
                                        }
                                        if (i16 < i17) {
                                            int i19 = (i15 == true ? 1 : 0) + 1;
                                            fArr[i15 == true ? 1 : 0] = Float.parseFloat(strTrim.substring(i16, i17));
                                            i15 = i19;
                                        }
                                        if (aVar.f36481a) {
                                            i16 = i17;
                                        } else {
                                            i16 = i17 + 1;
                                        }
                                        z14 = 0;
                                        i15 = i15;
                                    }
                                    fArrA = a(fArr, i15 == true ? 1 : 0);
                                    i11 = 0;
                                } catch (NumberFormatException e10) {
                                    throw new RuntimeException(c.k("error in parsing \"", strTrim, "\""), e10);
                                }
                            }
                            arrayList.add(new b(strTrim.charAt(i11), fArrA));
                        }
                        i13 = i14;
                        i14++;
                        i12 = 0;
                    }
                } else if (cCharAt != 'e') {
                    continue;
                }
                i14++;
            }
            strTrim = str.substring(i13, i14).trim();
            if (strTrim.isEmpty()) {
                if (strTrim.charAt(i12) != 'z') {
                    fArrA = new float[i12];
                    i11 = i12;
                } else {
                    fArrA = new float[i12];
                    i11 = i12;
                }
                arrayList.add(new b(strTrim.charAt(i11), fArrA));
            }
            i13 = i14;
            i14++;
            i12 = 0;
        }
        if (i14 - i13 != 1 || i13 >= str.length()) {
            i10 = 0;
        } else {
            i10 = 0;
            arrayList.add(new b(str.charAt(i13), new float[0]));
        }
        return (b[]) arrayList.toArray(new b[i10]);
    }

    @NonNull
    public static b[] c(@NonNull b[] bVarArr) {
        b[] bVarArr2 = new b[bVarArr.length];
        for (int i10 = 0; i10 < bVarArr.length; i10++) {
            bVarArr2[i10] = new b(bVarArr[i10]);
        }
        return bVarArr2;
    }
}
