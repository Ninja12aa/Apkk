package z0;

import J2.D;
import a1.K;
import java.lang.reflect.Array;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;
import l0.C0938V;
import u7.AbstractC1330t;
import v0.AbstractC1341D;
import v0.C1364g;
import v0.C1372o;
import x4.AbstractC1444E;
import x4.AbstractC1451L;
import x4.AbstractC1484t;
import x4.C1447H;
import x4.i0;
import y0.AbstractC1506a;
import z4.AbstractC1557c;

/* loaded from: classes.dex */
public abstract class o {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f17962a = {0, 0, 0, 1};

    /* renamed from: b, reason: collision with root package name */
    public static final float[] f17963b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* renamed from: c, reason: collision with root package name */
    public static final Object f17964c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public static int[] f17965d = new int[10];

    public static void a(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    public static int b(byte[] bArr, int i9, int i10, boolean[] zArr) {
        int i11 = i10 - i9;
        AbstractC1506a.i(i11 >= 0);
        if (i11 == 0) {
            return i10;
        }
        if (zArr[0]) {
            a(zArr);
            return i9 - 3;
        }
        if (i11 > 1 && zArr[1] && bArr[i9] == 1) {
            a(zArr);
            return i9 - 2;
        }
        if (i11 > 2 && zArr[2] && bArr[i9] == 0 && bArr[i9 + 1] == 1) {
            a(zArr);
            return i9 - 1;
        }
        int i12 = i10 - 1;
        int i13 = i9 + 2;
        while (i13 < i12) {
            byte b9 = bArr[i13];
            if ((b9 & 254) == 0) {
                int i14 = i13 - 2;
                if (bArr[i14] == 0 && bArr[i13 - 1] == 0 && b9 == 1) {
                    a(zArr);
                    return i14;
                }
                i13 -= 2;
            }
            i13 += 3;
        }
        zArr[0] = i11 <= 2 ? !(i11 != 2 ? !(zArr[1] && bArr[i12] == 1) : !(zArr[2] && bArr[i10 + (-2)] == 0 && bArr[i12] == 1)) : bArr[i10 + (-3)] == 0 && bArr[i10 + (-2)] == 0 && bArr[i12] == 1;
        zArr[1] = i11 <= 1 ? zArr[2] && bArr[i12] == 0 : bArr[i10 + (-2)] == 0 && bArr[i12] == 0;
        zArr[2] = bArr[i12] == 0;
        return i10;
    }

    public static boolean c(byte[] bArr, int i9, C1372o c1372o) {
        int i10;
        if (Objects.equals(c1372o.f16970n, "video/avc")) {
            byte b9 = bArr[4];
            if (((b9 & 96) >> 5) == 0 && ((i10 = b9 & 31) == 1 || i10 == 9 || i10 == 14)) {
                return false;
            }
        } else if (Objects.equals(c1372o.f16970n, "video/hevc")) {
            Y0.j e9 = e(new K(bArr, 4, i9 + 4));
            int i11 = e9.f7687a;
            if (i11 == 35) {
                return false;
            }
            if (i11 <= 14 && i11 % 2 == 0) {
                if (e9.f7689c == c1372o.f16948E - 1) {
                    return false;
                }
            }
        }
        return true;
    }

    public static int d(C1372o c1372o) {
        if (Objects.equals(c1372o.f16970n, "video/avc")) {
            return 1;
        }
        return (Objects.equals(c1372o.f16970n, "video/hevc") || AbstractC1341D.b(c1372o.f16969k, "video/hevc") != null) ? 2 : 0;
    }

    public static Y0.j e(K k2) {
        k2.s();
        return new Y0.j(k2.i(6), k2.i(6), k2.i(3) - 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static h f(K k2, boolean z8, int i9, h hVar) {
        int[] iArr;
        int i10;
        boolean z9;
        int i11;
        int i12;
        boolean z10;
        int i13;
        int i14;
        int[] iArr2 = new int[6];
        if (z8) {
            int i15 = k2.i(2);
            z10 = k2.h();
            i13 = k2.i(5);
            i14 = 0;
            for (int i16 = 0; i16 < 32; i16++) {
                if (k2.h()) {
                    i14 |= 1 << i16;
                }
            }
            for (int i17 = 0; i17 < 6; i17++) {
                iArr2[i17] = k2.i(8);
            }
            i10 = i15;
        } else {
            if (hVar == null) {
                iArr = iArr2;
                i10 = 0;
                z9 = false;
                i11 = 0;
                i12 = 0;
                int i18 = k2.i(8);
                int i19 = 0;
                for (int i20 = 0; i20 < i9; i20++) {
                    if (k2.h()) {
                        i19 += 88;
                    }
                    if (k2.h()) {
                        i19 += 8;
                    }
                }
                k2.t(i19);
                if (i9 > 0) {
                    k2.t((8 - i9) * 2);
                }
                return new h(i10, z9, i11, i12, iArr, i18);
            }
            int i21 = hVar.f17916a;
            z10 = hVar.f17917b;
            i13 = hVar.f17918c;
            i14 = hVar.f17919d;
            iArr2 = hVar.f17920e;
            i10 = i21;
        }
        iArr = iArr2;
        z9 = z10;
        i11 = i13;
        i12 = i14;
        int i182 = k2.i(8);
        int i192 = 0;
        while (i20 < i9) {
        }
        k2.t(i192);
        if (i9 > 0) {
        }
        return new h(i10, z9, i11, i12, iArr, i182);
    }

    public static D g(byte[] bArr, int i9, int i10) {
        byte b9;
        int i11 = i9 + 2;
        do {
            i10--;
            b9 = bArr[i10];
            if (b9 != 0) {
                break;
            }
        } while (i10 > i11);
        if (b9 == 0 || i10 <= i11) {
            return null;
        }
        K k2 = new K(bArr, i11, i10 + 1);
        while (k2.d(16)) {
            int i12 = k2.i(8);
            int i13 = 0;
            while (i12 == 255) {
                i13 += 255;
                i12 = k2.i(8);
            }
            int i14 = i13 + i12;
            int i15 = k2.i(8);
            int i16 = 0;
            while (i15 == 255) {
                i16 += 255;
                i15 = k2.i(8);
            }
            int i17 = i16 + i15;
            if (i17 == 0 || !k2.d(i17)) {
                return null;
            }
            if (i14 == 176) {
                int m = k2.m();
                boolean h9 = k2.h();
                int m2 = h9 ? k2.m() : 0;
                int m8 = k2.m();
                int i18 = -1;
                for (int i19 = 0; i19 <= m8; i19++) {
                    i18 = k2.m();
                    k2.m();
                    int i20 = k2.i(6);
                    if (i20 == 63) {
                        return null;
                    }
                    k2.i(i20 == 0 ? Math.max(0, m - 30) : Math.max(0, (i20 + m) - 31));
                    if (h9) {
                        int i21 = k2.i(6);
                        if (i21 == 63) {
                            return null;
                        }
                        k2.i(i21 == 0 ? Math.max(0, m2 - 30) : Math.max(0, (i21 + m2) - 31));
                    }
                    if (k2.h()) {
                        k2.t(10);
                    }
                }
                return new D(i18);
            }
            k2.t(i17 * 8);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static k h(byte[] bArr, int i9, int i10, C0938V c0938v) {
        int i11;
        int i12;
        int i13;
        int i14;
        int m;
        int i15;
        int m2;
        int i16;
        int i17;
        int i18;
        int m8;
        int i19;
        h hVar;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        i iVar;
        int i29;
        int i30;
        int i31;
        i iVar2;
        Y0.j e9 = e(new K(bArr, i9, i10));
        K k2 = new K(bArr, i9 + 2, i10);
        int i32 = 4;
        k2.t(4);
        int i33 = k2.i(3);
        int i34 = e9.f7688b;
        boolean z8 = i34 != 0 && i33 == 7;
        if (c0938v != null) {
            AbstractC1451L abstractC1451L = (AbstractC1451L) c0938v.f13832a;
            if (!abstractC1451L.isEmpty()) {
                i11 = ((g) abstractC1451L.get(Math.min(i34, abstractC1451L.size() - 1))).f17914a;
                h hVar2 = null;
                if (z8) {
                    k2.s();
                    hVar2 = f(k2, true, i33, null);
                } else if (c0938v != null) {
                    i iVar3 = (i) c0938v.f13833b;
                    int i35 = iVar3.f17923b[i11];
                    AbstractC1451L abstractC1451L2 = iVar3.f17922a;
                    if (abstractC1451L2.size() > i35) {
                        hVar2 = (h) abstractC1451L2.get(i35);
                    }
                }
                k2.m();
                if (z8) {
                    int m9 = k2.m();
                    if (m9 == 3) {
                        k2.s();
                    }
                    int m10 = k2.m();
                    int m11 = k2.m();
                    if (k2.h()) {
                        int m12 = k2.m();
                        int m13 = k2.m();
                        int m14 = k2.m();
                        int m15 = k2.m();
                        i12 = m10 - ((m12 + m13) * ((m9 == 1 || m9 == 2) ? 2 : 1));
                        i13 = m11 - ((m14 + m15) * (m9 == 1 ? 2 : 1));
                    } else {
                        i12 = m10;
                        i13 = m11;
                    }
                    i14 = i13;
                    m = k2.m();
                    i15 = i12;
                    m2 = k2.m();
                    i16 = m11;
                    i17 = m10;
                } else {
                    int i36 = k2.h() ? k2.i(8) : -1;
                    if (c0938v != null && (iVar2 = (i) c0938v.f13834c) != null) {
                        if (i36 == -1) {
                            i36 = iVar2.f17923b[i11];
                        }
                        if (i36 != -1) {
                            AbstractC1451L abstractC1451L3 = iVar2.f17922a;
                            if (abstractC1451L3.size() > i36) {
                                j jVar = (j) abstractC1451L3.get(i36);
                                int i37 = jVar.f17924a;
                                i15 = jVar.f17927d;
                                int i38 = jVar.f17928e;
                                m = jVar.f17925b;
                                m2 = jVar.f17926c;
                                i14 = i38;
                                i16 = i14;
                                i17 = i15;
                            }
                        }
                    }
                    m = 0;
                    m2 = 0;
                    i15 = 0;
                    i17 = 0;
                    i14 = 0;
                    i16 = 0;
                }
                int m16 = k2.m();
                if (z8) {
                    i18 = -1;
                    for (int i39 = k2.h() ? 0 : i33; i39 <= i33; i39++) {
                        k2.m();
                        i18 = Math.max(k2.m(), i18);
                        k2.m();
                    }
                } else {
                    i18 = -1;
                }
                k2.m();
                k2.m();
                k2.m();
                k2.m();
                k2.m();
                k2.m();
                if (k2.h()) {
                    int i40 = 6;
                    if (z8 ? k2.h() : false) {
                        k2.t(6);
                    } else if (k2.h()) {
                        int i41 = 0;
                        while (i41 < i32) {
                            int i42 = 0;
                            while (i42 < i40) {
                                if (k2.h()) {
                                    int min = Math.min(64, 1 << ((i41 << 1) + 4));
                                    if (i41 > 1) {
                                        k2.n();
                                    }
                                    for (int i43 = 0; i43 < min; i43++) {
                                        k2.n();
                                    }
                                } else {
                                    k2.m();
                                }
                                i42 += i41 == 3 ? 3 : 1;
                                i40 = 6;
                            }
                            i41++;
                            i32 = 4;
                            i40 = 6;
                        }
                    }
                }
                k2.t(2);
                if (k2.h()) {
                    k2.t(8);
                    k2.m();
                    k2.m();
                    k2.s();
                }
                m8 = k2.m();
                int[] iArr = new int[0];
                int[] iArr2 = new int[0];
                i19 = 0;
                int i44 = -1;
                int i45 = -1;
                while (i19 < m8) {
                    if (i19 == 0 || !k2.h()) {
                        i29 = m8;
                        i30 = i19;
                        i31 = i11;
                        int m17 = k2.m();
                        i44 = k2.m();
                        int[] iArr3 = new int[m17];
                        int i46 = 0;
                        while (i46 < m17) {
                            iArr3[i46] = (i46 > 0 ? iArr3[i46 - 1] : 0) - (k2.m() + 1);
                            k2.s();
                            i46++;
                        }
                        int[] iArr4 = new int[i44];
                        int i47 = 0;
                        while (i47 < i44) {
                            iArr4[i47] = k2.m() + 1 + (i47 > 0 ? iArr4[i47 - 1] : 0);
                            k2.s();
                            i47++;
                        }
                        i45 = m17;
                        iArr = iArr3;
                        iArr2 = iArr4;
                    } else {
                        i29 = m8;
                        int i48 = i45 + i44;
                        int m18 = (1 - ((k2.h() ? 1 : 0) * 2)) * (k2.m() + 1);
                        i30 = i19;
                        int i49 = i48 + 1;
                        i31 = i11;
                        boolean[] zArr = new boolean[i49];
                        for (int i50 = 0; i50 <= i48; i50++) {
                            if (k2.h()) {
                                zArr[i50] = true;
                            } else {
                                zArr[i50] = k2.h();
                            }
                        }
                        int[] iArr5 = new int[i49];
                        int[] iArr6 = new int[i49];
                        int i51 = 0;
                        for (int i52 = i44 - 1; i52 >= 0; i52--) {
                            int i53 = iArr2[i52] + m18;
                            if (i53 < 0 && zArr[i45 + i52]) {
                                iArr5[i51] = i53;
                                i51++;
                            }
                        }
                        if (m18 < 0 && zArr[i48]) {
                            iArr5[i51] = m18;
                            i51++;
                        }
                        int i54 = i51;
                        int[] iArr7 = iArr;
                        for (int i55 = 0; i55 < i45; i55++) {
                            int i56 = iArr7[i55] + m18;
                            if (i56 < 0 && zArr[i55]) {
                                iArr5[i54] = i56;
                                i54++;
                            }
                        }
                        int[] copyOf = Arrays.copyOf(iArr5, i54);
                        int i57 = 0;
                        for (int i58 = i45 - 1; i58 >= 0; i58--) {
                            int i59 = iArr7[i58] + m18;
                            if (i59 > 0 && zArr[i58]) {
                                iArr6[i57] = i59;
                                i57++;
                            }
                        }
                        if (m18 > 0 && zArr[i48]) {
                            iArr6[i57] = m18;
                            i57++;
                        }
                        int i60 = i54;
                        int i61 = i57;
                        for (int i62 = 0; i62 < i44; i62++) {
                            int i63 = iArr2[i62] + m18;
                            if (i63 > 0 && zArr[i45 + i62]) {
                                iArr6[i61] = i63;
                                i61++;
                            }
                        }
                        iArr2 = Arrays.copyOf(iArr6, i61);
                        i44 = i61;
                        i45 = i60;
                        iArr = copyOf;
                    }
                    i19 = i30 + 1;
                    m8 = i29;
                    i11 = i31;
                }
                int i64 = i11;
                if (k2.h()) {
                    int m19 = k2.m();
                    for (int i65 = 0; i65 < m19; i65++) {
                        k2.t(m16 + 5);
                    }
                }
                k2.t(2);
                float f9 = 1.0f;
                if (k2.h()) {
                    hVar = hVar2;
                    i20 = m;
                    i21 = m2;
                    i22 = i14;
                    i23 = -1;
                    i24 = -1;
                    i25 = -1;
                } else {
                    if (k2.h()) {
                        int i66 = k2.i(8);
                        if (i66 == 255) {
                            int i67 = k2.i(16);
                            int i68 = k2.i(16);
                            if (i67 != 0 && i68 != 0) {
                                f9 = i67 / i68;
                            }
                        } else if (i66 < 17) {
                            f9 = f17963b[i66];
                        } else {
                            AbstractC1330t.i("Unexpected aspect_ratio_idc value: ", i66, "NalUnitUtil");
                        }
                    }
                    if (k2.h()) {
                        k2.s();
                    }
                    if (k2.h()) {
                        k2.t(3);
                        i28 = k2.h() ? 1 : 2;
                        if (k2.h()) {
                            int i69 = k2.i(8);
                            int i70 = k2.i(8);
                            k2.t(8);
                            i26 = C1364g.f(i69);
                            i27 = C1364g.g(i70);
                        } else {
                            i26 = -1;
                            i27 = -1;
                        }
                    } else {
                        if (c0938v != null && (iVar = (i) c0938v.f13835d) != null) {
                            int i71 = iVar.f17923b[i64];
                            AbstractC1451L abstractC1451L4 = iVar.f17922a;
                            if (abstractC1451L4.size() > i71) {
                                l lVar = (l) abstractC1451L4.get(i71);
                                int i72 = lVar.f17940a;
                                int i73 = lVar.f17941b;
                                i27 = lVar.f17942c;
                                i26 = i72;
                                i28 = i73;
                            }
                        }
                        i26 = -1;
                        i27 = -1;
                        i28 = -1;
                    }
                    if (k2.h()) {
                        k2.m();
                        k2.m();
                    }
                    k2.s();
                    if (k2.h()) {
                        i14 *= 2;
                    }
                    i23 = i26;
                    i25 = i27;
                    i24 = i28;
                    hVar = hVar2;
                    i20 = m;
                    i21 = m2;
                    i22 = i14;
                }
                return new k(i33, hVar, i20, i21, i15, i22, i17, i16, f9, i18, i23, i24, i25);
            }
        }
        i11 = 0;
        h hVar22 = null;
        if (z8) {
        }
        k2.m();
        if (z8) {
        }
        int m162 = k2.m();
        if (z8) {
        }
        k2.m();
        k2.m();
        k2.m();
        k2.m();
        k2.m();
        k2.m();
        if (k2.h()) {
        }
        k2.t(2);
        if (k2.h()) {
        }
        m8 = k2.m();
        int[] iArr8 = new int[0];
        int[] iArr22 = new int[0];
        i19 = 0;
        int i442 = -1;
        int i452 = -1;
        while (i19 < m8) {
        }
        int i642 = i11;
        if (k2.h()) {
        }
        k2.t(2);
        float f92 = 1.0f;
        if (k2.h()) {
        }
        return new k(i33, hVar, i20, i21, i15, i22, i17, i16, f92, i18, i23, i24, i25);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0118  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0938V i(byte[] bArr, int i9, int i10) {
        int[] iArr;
        int[] iArr2;
        i iVar;
        int i11;
        int i12;
        int i13;
        boolean z8;
        int i14;
        i0 i0Var;
        boolean[][] zArr;
        int i15;
        int i16;
        int i17;
        boolean[][] zArr2;
        int[] iArr3;
        int[] iArr4;
        int i18;
        boolean z9;
        int i19;
        boolean h9;
        int i20;
        int i21;
        int i22;
        boolean h10;
        int i23;
        int i24;
        boolean z10;
        boolean z11;
        K k2 = new K(bArr, i9, i10);
        e(k2);
        k2.t(4);
        boolean h11 = k2.h();
        boolean h12 = k2.h();
        int i25 = k2.i(6);
        int i26 = i25 + 1;
        int i27 = k2.i(3);
        k2.t(17);
        h f9 = f(k2, true, i27, null);
        for (int i28 = k2.h() ? 0 : i27; i28 <= i27; i28++) {
            k2.m();
            k2.m();
            k2.m();
        }
        int i29 = k2.i(6);
        int m = k2.m() + 1;
        int i30 = 6;
        int i31 = 1;
        i iVar2 = new i(AbstractC1451L.H(f9), new int[1], 0);
        boolean z12 = i26 >= 2 && m >= 2;
        boolean z13 = h11 && h12;
        int i32 = i29 + 1;
        boolean z14 = i32 >= i26;
        if (!z12 || !z13 || !z14) {
            return new C0938V(null, iVar2, null, null);
        }
        Class cls = Integer.TYPE;
        int[][] iArr5 = (int[][]) Array.newInstance((Class<?>) cls, m, i32);
        int[] iArr6 = new int[m];
        int[] iArr7 = new int[m];
        iArr5[0][0] = 0;
        iArr6[0] = 1;
        iArr7[0] = 0;
        for (int i33 = 1; i33 < m; i33++) {
            int i34 = 0;
            for (int i35 = 0; i35 <= i29; i35++) {
                if (k2.h()) {
                    iArr5[i33][i34] = i35;
                    iArr7[i33] = i35;
                    i34++;
                }
                iArr6[i33] = i34;
            }
        }
        if (k2.h()) {
            k2.t(64);
            if (k2.h()) {
                k2.m();
            }
            int m2 = k2.m();
            int i36 = 0;
            while (i36 < m2) {
                k2.m();
                if (i36 == 0 || k2.h()) {
                    boolean h13 = k2.h();
                    boolean h14 = k2.h();
                    z11 = h13;
                    z10 = h14;
                    if (h13 || h14) {
                        h9 = k2.h();
                        if (h9) {
                            k2.t(19);
                        }
                        k2.t(8);
                        if (h9) {
                            k2.t(4);
                        }
                        k2.t(15);
                        i21 = h13;
                        i20 = h14;
                        i22 = 0;
                        while (i22 <= i27) {
                            boolean h15 = k2.h();
                            if (!h15) {
                                h15 = k2.h();
                            }
                            if (h15) {
                                k2.m();
                                h10 = false;
                            } else {
                                h10 = k2.h();
                            }
                            if (h10) {
                                i23 = i36;
                                i24 = 0;
                            } else {
                                i23 = i36;
                                i24 = k2.m();
                            }
                            int[][] iArr8 = iArr5;
                            int i37 = i21 + i20;
                            int[] iArr9 = iArr7;
                            int i38 = 0;
                            while (i38 < i37) {
                                int i39 = i37;
                                for (int i40 = 0; i40 <= i24; i40++) {
                                    k2.m();
                                    k2.m();
                                    if (h9) {
                                        k2.m();
                                        k2.m();
                                    }
                                    k2.s();
                                }
                                i38++;
                                i37 = i39;
                            }
                            i22++;
                            i36 = i23;
                            iArr5 = iArr8;
                            iArr7 = iArr9;
                        }
                        i36++;
                    }
                } else {
                    z11 = false;
                    z10 = false;
                }
                h9 = false;
                i21 = z11;
                i20 = z10;
                i22 = 0;
                while (i22 <= i27) {
                }
                i36++;
            }
        }
        int[][] iArr10 = iArr5;
        int[] iArr11 = iArr7;
        if (!k2.h()) {
            return new C0938V(null, iVar2, null, null);
        }
        int i41 = k2.f8282e;
        if (i41 > 0) {
            k2.t(8 - i41);
        }
        h f10 = f(k2, false, i27, f9);
        boolean h16 = k2.h();
        boolean[] zArr3 = new boolean[16];
        int i42 = 0;
        for (int i43 = 0; i43 < 16; i43++) {
            boolean h17 = k2.h();
            zArr3[i43] = h17;
            if (h17) {
                i42++;
            }
        }
        if (i42 == 0 || !zArr3[1]) {
            return new C0938V(null, iVar2, null, null);
        }
        int[] iArr12 = new int[i42];
        for (int i44 = 0; i44 < i42 - (h16 ? 1 : 0); i44++) {
            iArr12[i44] = k2.i(3);
        }
        int[] iArr13 = new int[i42 + 1];
        if (h16) {
            int i45 = 1;
            while (i45 < i42) {
                int[] iArr14 = iArr13;
                for (int i46 = 0; i46 < i45; i46++) {
                    iArr14[i45] = iArr12[i46] + 1 + iArr14[i45];
                }
                i45++;
                iArr13 = iArr14;
            }
            iArr = iArr13;
            iArr[i42] = 6;
        } else {
            iArr = iArr13;
        }
        int[][] iArr15 = (int[][]) Array.newInstance((Class<?>) cls, i26, i42);
        int[] iArr16 = new int[i26];
        iArr16[0] = 0;
        boolean h18 = k2.h();
        int i47 = 1;
        while (i47 < i26) {
            if (h18) {
                i19 = i47;
                iArr16[i19] = k2.i(i30);
            } else {
                i19 = i47;
                iArr16[i19] = i19;
            }
            if (h16) {
                for (int i48 = 0; i48 < i42; i48++) {
                    iArr15[i19][i48] = (iArr16[i19] & ((1 << iArr[r31]) - 1)) >> iArr[i48];
                }
            } else {
                int i49 = 0;
                while (i49 < i42) {
                    int i50 = i49;
                    iArr15[i19][i50] = k2.i(iArr12[i49] + 1);
                    i49 = i50 + 1;
                }
            }
            i47 = i19 + 1;
            i30 = 6;
        }
        int[] iArr17 = new int[i32];
        int i51 = 1;
        int i52 = 0;
        while (i52 < i26) {
            iArr17[iArr16[i52]] = -1;
            int[] iArr18 = iArr17;
            int i53 = 0;
            int i54 = 0;
            while (i53 < 16) {
                if (zArr3[i53]) {
                    if (i53 == i31) {
                        iArr18[iArr16[i52]] = iArr15[i52][i54];
                    }
                    i54++;
                }
                i53++;
                i31 = 1;
            }
            if (i52 > 0) {
                int i55 = 0;
                while (true) {
                    if (i55 >= i52) {
                        z9 = true;
                        break;
                    }
                    int i56 = i55;
                    if (iArr18[iArr16[i52]] == iArr18[iArr16[i55]]) {
                        z9 = false;
                        break;
                    }
                    i55 = i56 + 1;
                }
                if (z9) {
                    i51++;
                }
            }
            i52++;
            iArr17 = iArr18;
            i31 = 1;
        }
        int[] iArr19 = iArr17;
        int i57 = k2.i(4);
        if (i51 < 2 || i57 == 0) {
            return new C0938V(null, iVar2, null, null);
        }
        int[] iArr20 = new int[i51];
        for (int i58 = 0; i58 < i51; i58++) {
            iArr20[i58] = k2.i(i57);
        }
        int[] iArr21 = new int[i32];
        int i59 = 0;
        while (i59 < i26) {
            iArr21[Math.min(iArr16[i59], i29)] = i59;
            i59++;
            iArr20 = iArr20;
        }
        int[] iArr22 = iArr20;
        C1447H C8 = AbstractC1451L.C();
        int i60 = 0;
        while (i60 <= i29) {
            int i61 = i51;
            int[] iArr23 = iArr16;
            int min = Math.min(iArr19[i60], i61 - 1);
            int[] iArr24 = iArr21;
            C8.a(new g(iArr24[i60], min >= 0 ? iArr22[min] : -1));
            i60++;
            i51 = i61;
            iArr21 = iArr24;
            iArr16 = iArr23;
        }
        int[] iArr25 = iArr16;
        i0 f11 = C8.f();
        if (((g) f11.get(0)).f17915b == -1) {
            return new C0938V(null, iVar2, null, null);
        }
        int i62 = 1;
        while (true) {
            if (i62 > i29) {
                i62 = -1;
                break;
            }
            if (((g) f11.get(i62)).f17915b != -1) {
                break;
            }
            i62++;
        }
        if (i62 == -1) {
            return new C0938V(null, iVar2, null, null);
        }
        Class cls2 = Boolean.TYPE;
        boolean[][] zArr4 = (boolean[][]) Array.newInstance((Class<?>) cls2, i26, i26);
        boolean[][] zArr5 = (boolean[][]) Array.newInstance((Class<?>) cls2, i26, i26);
        int i63 = 1;
        while (i63 < i26) {
            boolean[][] zArr6 = zArr5;
            for (int i64 = 0; i64 < i63; i64++) {
                boolean[] zArr7 = zArr4[i63];
                boolean[] zArr8 = zArr6[i63];
                boolean h19 = k2.h();
                zArr8[i64] = h19;
                zArr7[i64] = h19;
            }
            i63++;
            zArr5 = zArr6;
        }
        boolean[][] zArr9 = zArr5;
        for (int i65 = 1; i65 < i26; i65++) {
            int i66 = 0;
            while (i66 < i25) {
                boolean[][] zArr10 = zArr4;
                int i67 = 0;
                while (true) {
                    if (i67 < i65) {
                        boolean[] zArr11 = zArr9[i65];
                        if (zArr11[i67] && zArr9[i67][i66]) {
                            zArr11[i66] = true;
                            break;
                        }
                        i67++;
                    }
                }
                i66++;
                zArr4 = zArr10;
            }
        }
        boolean[][] zArr12 = zArr4;
        int[] iArr26 = new int[i32];
        for (int i68 = 0; i68 < i26; i68++) {
            int i69 = 0;
            for (int i70 = 0; i70 < i68; i70++) {
                i69 += zArr12[i68][i70] ? 1 : 0;
            }
            iArr26[iArr25[i68]] = i69;
        }
        int i71 = 0;
        for (int i72 = 0; i72 < i26; i72++) {
            if (iArr26[iArr25[i72]] == 0) {
                i71++;
            }
        }
        if (i71 > 1) {
            return new C0938V(null, iVar2, null, null);
        }
        int[] iArr27 = new int[i26];
        int[] iArr28 = new int[m];
        if (k2.h()) {
            iArr2 = iArr26;
            int i73 = 0;
            while (i73 < i26) {
                int i74 = i73;
                iArr27[i74] = k2.i(3);
                i73 = i74 + 1;
            }
        } else {
            iArr2 = iArr26;
            Arrays.fill(iArr27, 0, i26, i27);
        }
        int i75 = 0;
        while (i75 < m) {
            int i76 = i75;
            int[] iArr29 = iArr27;
            int[] iArr30 = iArr28;
            int i77 = 0;
            for (int i78 = 0; i78 < iArr6[i76]; i78++) {
                i77 = Math.max(i77, iArr29[((g) f11.get(iArr10[i76][i78])).f17914a]);
            }
            iArr30[i76] = i77 + 1;
            i75 = i76 + 1;
            iArr27 = iArr29;
            iArr28 = iArr30;
        }
        int[] iArr31 = iArr28;
        if (k2.h()) {
            int i79 = 0;
            while (i79 < i25) {
                int i80 = i79 + 1;
                int i81 = i80;
                while (i81 < i26) {
                    if (zArr12[i81][i79]) {
                        i18 = i25;
                        k2.t(3);
                    } else {
                        i18 = i25;
                    }
                    i81++;
                    i25 = i18;
                }
                i79 = i80;
            }
        }
        k2.s();
        int m8 = k2.m() + 1;
        C1447H C9 = AbstractC1451L.C();
        C9.a(f9);
        if (m8 > 1) {
            C9.a(f10);
            for (int i82 = 2; i82 < m8; i82++) {
                f10 = f(k2, k2.h(), i27, f10);
                C9.a(f10);
            }
        }
        i0 f12 = C9.f();
        int m9 = k2.m() + m;
        if (m9 > m) {
            return new C0938V(null, iVar2, null, null);
        }
        int i83 = k2.i(2);
        boolean[][] zArr13 = (boolean[][]) Array.newInstance((Class<?>) cls2, m9, i32);
        int[] iArr32 = new int[m9];
        int i84 = 0;
        int[] iArr33 = new int[m9];
        int i85 = 0;
        while (i85 < m) {
            iArr32[i85] = i84;
            iArr33[i85] = iArr11[i85];
            if (i83 == 0) {
                i17 = i85;
                zArr2 = zArr13;
                iArr3 = iArr32;
                iArr4 = iArr6;
                Arrays.fill(zArr13[i17], i84, iArr6[i17], true);
                iArr3[i17] = iArr4[i17];
            } else {
                i17 = i85;
                zArr2 = zArr13;
                iArr3 = iArr32;
                iArr4 = iArr6;
                if (i83 == 1) {
                    int i86 = iArr11[i17];
                    for (int i87 = 0; i87 < iArr4[i17]; i87++) {
                        zArr2[i17][i87] = iArr10[i17][i87] == i86;
                    }
                    iArr3[i17] = 1;
                } else {
                    i84 = 0;
                    zArr2[0][0] = true;
                    iArr3[0] = 1;
                    i85 = i17 + 1;
                    zArr13 = zArr2;
                    iArr32 = iArr3;
                    iArr6 = iArr4;
                }
            }
            i84 = 0;
            i85 = i17 + 1;
            zArr13 = zArr2;
            iArr32 = iArr3;
            iArr6 = iArr4;
        }
        boolean[][] zArr14 = zArr13;
        int[] iArr34 = iArr32;
        int[] iArr35 = iArr6;
        int[] iArr36 = new int[i32];
        int i88 = 2;
        int[] iArr37 = new int[2];
        iArr37[1] = i32;
        iArr37[i84] = m9;
        boolean[][] zArr15 = (boolean[][]) Array.newInstance((Class<?>) cls2, iArr37);
        int i89 = 1;
        int i90 = 0;
        while (i89 < m9) {
            if (i83 == i88) {
                for (int i91 = 0; i91 < iArr35[i89]; i91++) {
                    zArr14[i89][i91] = k2.h();
                    int i92 = iArr34[i89];
                    boolean z15 = zArr14[i89][i91];
                    iArr34[i89] = i92 + (z15 ? 1 : 0);
                    if (z15) {
                        iArr33[i89] = iArr10[i89][i91];
                    }
                }
            }
            if (i90 == 0) {
                i14 = 0;
                if (iArr10[i89][0] == 0 && zArr14[i89][0]) {
                    for (int i93 = 1; i93 < iArr35[i89]; i93++) {
                        if (iArr10[i89][i93] == i62 && zArr14[i89][i62]) {
                            i90 = i89;
                        }
                    }
                }
            } else {
                i14 = 0;
            }
            int i94 = i14;
            while (i94 < iArr35[i89]) {
                if (m8 > 1) {
                    zArr15[i89][i94] = zArr14[i89][i94];
                    i0Var = f12;
                    zArr = zArr15;
                    RoundingMode roundingMode = RoundingMode.CEILING;
                    int c3 = AbstractC1557c.c(m8);
                    if (zArr[i89][i94]) {
                        i15 = m8;
                    } else {
                        g gVar = (g) f11.get(iArr10[i89][i94]);
                        i15 = m8;
                        int i95 = i14;
                        while (i95 < i94) {
                            int i96 = i95;
                            i16 = i62;
                            if (zArr9[gVar.f17914a][((g) f11.get(iArr10[i89][i96])).f17914a]) {
                                zArr[i89][i94] = true;
                                break;
                            }
                            i95 = i96 + 1;
                            i62 = i16;
                        }
                    }
                    i16 = i62;
                    if (zArr[i89][i94]) {
                        if (i90 <= 0 || i89 != i90) {
                            k2.t(c3);
                        } else {
                            iArr36[i94] = k2.i(c3);
                        }
                    }
                } else {
                    i0Var = f12;
                    zArr = zArr15;
                    i15 = m8;
                    i16 = i62;
                }
                i94++;
                f12 = i0Var;
                zArr15 = zArr;
                m8 = i15;
                i62 = i16;
            }
            i0 i0Var2 = f12;
            boolean[][] zArr16 = zArr15;
            int i97 = m8;
            int i98 = i62;
            if (iArr34[i89] == 1 && iArr2[iArr33[i89]] > 0) {
                k2.s();
            }
            i89++;
            f12 = i0Var2;
            zArr15 = zArr16;
            m8 = i97;
            i62 = i98;
            i88 = 2;
        }
        i0 i0Var3 = f12;
        boolean[][] zArr17 = zArr15;
        if (i90 == 0) {
            return new C0938V(null, iVar2, null, null);
        }
        int m10 = k2.m();
        int i99 = m10 + 1;
        AbstractC1484t.d(i99, "expectedSize");
        AbstractC1484t.d(i99, "initialCapacity");
        int[] iArr38 = new int[i26];
        Object[] objArr = new Object[i99];
        int i100 = 0;
        int i101 = 0;
        boolean z16 = false;
        while (i100 < i99) {
            int i102 = i100;
            int i103 = k2.i(16);
            int i104 = k2.i(16);
            boolean z17 = z16;
            if (k2.h()) {
                i11 = k2.i(2);
                if (i11 == 3) {
                    k2.s();
                }
                i12 = k2.i(4);
                i13 = k2.i(4);
            } else {
                i11 = 0;
                i12 = 0;
                i13 = 0;
            }
            if (k2.h()) {
                int m11 = k2.m();
                int m12 = k2.m();
                int m13 = k2.m();
                int m14 = k2.m();
                i103 -= (m11 + m12) * ((i11 == 1 || i11 == 2) ? 2 : 1);
                i104 -= (m13 + m14) * (i11 == 1 ? 2 : 1);
            }
            j jVar = new j(i11, i12, i13, i103, i104);
            int e9 = AbstractC1444E.e(objArr.length, i101 + 1);
            if (e9 > objArr.length || z17) {
                objArr = Arrays.copyOf(objArr, e9);
                z8 = false;
            } else {
                z8 = z17;
            }
            objArr[i101] = jVar;
            i101++;
            i100 = i102 + 1;
            z16 = z8;
        }
        if (i99 <= 1 || !k2.h()) {
            for (int i105 = 1; i105 < i26; i105++) {
                iArr38[i105] = Math.min(i105, m10);
            }
        } else {
            RoundingMode roundingMode2 = RoundingMode.CEILING;
            int c9 = AbstractC1557c.c(i99);
            for (int i106 = 1; i106 < i26; i106++) {
                iArr38[i106] = k2.i(c9);
            }
        }
        i iVar3 = new i(AbstractC1451L.B(i101, objArr), iArr38, 1);
        k2.t(2);
        for (int i107 = 1; i107 < i26; i107++) {
            if (iArr2[iArr25[i107]] == 0) {
                k2.s();
            }
        }
        for (int i108 = 1; i108 < m9; i108++) {
            boolean h20 = k2.h();
            int i109 = 0;
            while (i109 < iArr31[i108]) {
                if ((i109 <= 0 || !h20) ? i109 == 0 : k2.h()) {
                    for (int i110 = 0; i110 < iArr35[i108]; i110++) {
                        if (zArr17[i108][i110]) {
                            k2.m();
                        }
                    }
                    k2.m();
                    k2.m();
                }
                i109++;
            }
        }
        int m15 = k2.m() + 2;
        if (k2.h()) {
            k2.t(m15);
        } else {
            for (int i111 = 1; i111 < i26; i111++) {
                for (int i112 = 0; i112 < i111; i112++) {
                    if (zArr12[i111][i112]) {
                        k2.t(m15);
                    }
                }
            }
        }
        int m16 = k2.m();
        for (int i113 = 1; i113 <= m16; i113++) {
            k2.t(8);
        }
        if (k2.h()) {
            int i114 = k2.f8282e;
            if (i114 > 0) {
                k2.t(8 - i114);
            }
            if (!k2.h() ? k2.h() : true) {
                k2.s();
            }
            boolean h21 = k2.h();
            boolean h22 = k2.h();
            if (h21 || h22) {
                for (int i115 = 0; i115 < m; i115++) {
                    for (int i116 = 0; i116 < iArr31[i115]; i116++) {
                        boolean h23 = h21 ? k2.h() : false;
                        boolean h24 = h22 ? k2.h() : false;
                        if (h23) {
                            k2.t(32);
                        }
                        if (h24) {
                            k2.t(18);
                        }
                    }
                }
            }
            boolean h25 = k2.h();
            int i117 = h25 ? k2.i(4) + 1 : i26;
            AbstractC1484t.d(i117, "expectedSize");
            AbstractC1484t.d(i117, "initialCapacity");
            int[] iArr39 = new int[i26];
            Object[] objArr2 = new Object[i117];
            int i118 = 0;
            int i119 = 0;
            boolean z18 = false;
            while (i118 < i117) {
                k2.t(3);
                int i120 = k2.h() ? 1 : 2;
                int f13 = C1364g.f(k2.i(8));
                boolean z19 = h25;
                int g2 = C1364g.g(k2.i(8));
                k2.t(8);
                l lVar = new l(f13, i120, g2);
                int e10 = AbstractC1444E.e(objArr2.length, i119 + 1);
                if (e10 > objArr2.length || z18) {
                    objArr2 = Arrays.copyOf(objArr2, e10);
                    z18 = false;
                }
                objArr2[i119] = lVar;
                i118++;
                i119++;
                h25 = z19;
                z18 = z18;
            }
            if (h25 && i117 > 1) {
                for (int i121 = 0; i121 < i26; i121++) {
                    iArr39[i121] = k2.i(4);
                }
            }
            iVar = new i(AbstractC1451L.B(i119, objArr2), iArr39, 2);
        } else {
            iVar = null;
        }
        return new C0938V(f11, new i(i0Var3, iArr36, 0), iVar3, iVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0269  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static n j(byte[] bArr, int i9, int i10) {
        int m;
        boolean h9;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z8;
        boolean h10;
        boolean z9;
        int i17;
        boolean z10;
        int i18;
        int i19;
        int i20;
        int i21;
        float f9;
        int i22;
        int i23;
        int i24;
        K k2 = new K(bArr, i9 + 1, i10);
        int i25 = k2.i(8);
        int i26 = k2.i(8);
        int i27 = k2.i(8);
        int m2 = k2.m();
        if (i25 == 100 || i25 == 110 || i25 == 122 || i25 == 244 || i25 == 44 || i25 == 83 || i25 == 86 || i25 == 118 || i25 == 128 || i25 == 138) {
            m = k2.m();
            h9 = m == 3 ? k2.h() : false;
            int m8 = k2.m();
            int m9 = k2.m();
            k2.s();
            if (k2.h()) {
                int i28 = m != 3 ? 8 : 12;
                i11 = 16;
                int i29 = 0;
                while (i29 < i28) {
                    if (k2.h()) {
                        int i30 = i29 < 6 ? 16 : 64;
                        int i31 = 8;
                        int i32 = 8;
                        for (int i33 = 0; i33 < i30; i33++) {
                            if (i31 != 0) {
                                i31 = ((k2.n() + i32) + 256) % 256;
                            }
                            if (i31 != 0) {
                                i32 = i31;
                            }
                        }
                    }
                    i29++;
                }
            } else {
                i11 = 16;
            }
            i12 = m8;
            i13 = m9;
        } else {
            m = 1;
            i11 = 16;
            i12 = 0;
            i13 = 0;
            h9 = false;
        }
        int m10 = k2.m() + 4;
        int m11 = k2.m();
        if (m11 == 0) {
            i16 = k2.m() + 4;
            i14 = 1;
            i15 = m10;
        } else {
            if (m11 == 1) {
                boolean h11 = k2.h();
                k2.n();
                k2.n();
                long m12 = k2.m();
                i14 = 1;
                i15 = m10;
                for (int i34 = 0; i34 < m12; i34++) {
                    k2.m();
                }
                z8 = h11;
                i16 = 0;
                k2.m();
                k2.s();
                int m13 = k2.m() + 1;
                int m14 = k2.m() + 1;
                h10 = k2.h();
                int i35 = 2 - (h10 ? 1 : 0);
                int i36 = m14 * i35;
                if (!h10) {
                    k2.s();
                }
                k2.s();
                int i37 = m13 * 16;
                int i38 = i36 * 16;
                if (!k2.h()) {
                    int m15 = k2.m();
                    int m16 = k2.m();
                    int m17 = k2.m();
                    int m18 = k2.m();
                    if (m != 0) {
                        int i39 = i14;
                        if (m != 3) {
                            i14 = 2;
                        }
                        i35 *= m == i39 ? 2 : i39;
                    }
                    i37 -= (m15 + m16) * i14;
                    i38 -= (m17 + m18) * i35;
                }
                int i40 = i38;
                int i41 = i37;
                int i42 = ((i25 != 44 || i25 == 86 || i25 == 100 || i25 == 110 || i25 == 122 || i25 == 244) && (i26 & 16) != 0) ? 0 : i11;
                int i43 = -1;
                float f10 = 1.0f;
                if (k2.h()) {
                    z9 = h10 ? 1 : 0;
                    i17 = i42;
                    z10 = h9;
                    i18 = -1;
                    i19 = -1;
                    i20 = m11;
                    i21 = i16;
                    f9 = 1.0f;
                    i22 = -1;
                } else {
                    if (k2.h()) {
                        int i44 = k2.i(8);
                        if (i44 == 255) {
                            int i45 = i11;
                            int i46 = k2.i(i45);
                            int i47 = k2.i(i45);
                            if (i46 != 0 && i47 != 0) {
                                f10 = i46 / i47;
                            }
                        } else if (i44 < 17) {
                            f10 = f17963b[i44];
                        } else {
                            AbstractC1330t.i("Unexpected aspect_ratio_idc value: ", i44, "NalUnitUtil");
                        }
                    }
                    if (k2.h()) {
                        k2.s();
                    }
                    if (k2.h()) {
                        k2.t(3);
                        i23 = k2.h() ? 1 : 2;
                        if (k2.h()) {
                            int i48 = k2.i(8);
                            int i49 = k2.i(8);
                            k2.t(8);
                            int f11 = C1364g.f(i48);
                            int g2 = C1364g.g(i49);
                            i43 = f11;
                            i24 = g2;
                        } else {
                            i24 = -1;
                        }
                    } else {
                        i23 = -1;
                        i24 = -1;
                    }
                    if (k2.h()) {
                        k2.m();
                        k2.m();
                    }
                    if (k2.h()) {
                        k2.t(65);
                    }
                    boolean h12 = k2.h();
                    if (h12) {
                        k(k2);
                    }
                    boolean h13 = k2.h();
                    if (h13) {
                        k(k2);
                    }
                    if (h12 || h13) {
                        k2.s();
                    }
                    k2.s();
                    if (k2.h()) {
                        k2.s();
                        k2.m();
                        k2.m();
                        k2.m();
                        k2.m();
                        i42 = k2.m();
                        k2.m();
                    }
                    int i50 = i43;
                    i21 = i16;
                    f9 = f10;
                    i22 = i50;
                    i18 = i23;
                    i19 = i24;
                    z9 = h10 ? 1 : 0;
                    i17 = i42;
                    z10 = h9;
                    i20 = m11;
                }
                return new n(i25, i26, i27, m2, i41, i40, f9, i12, i13, z10, z9, i15, i20, i21, z8, i22, i18, i19, i17);
            }
            i14 = 1;
            i15 = m10;
            i16 = 0;
        }
        z8 = false;
        k2.m();
        k2.s();
        int m132 = k2.m() + 1;
        int m142 = k2.m() + 1;
        h10 = k2.h();
        int i352 = 2 - (h10 ? 1 : 0);
        int i362 = m142 * i352;
        if (!h10) {
        }
        k2.s();
        int i372 = m132 * 16;
        int i382 = i362 * 16;
        if (!k2.h()) {
        }
        int i402 = i382;
        int i412 = i372;
        if (i25 != 44) {
        }
        int i432 = -1;
        float f102 = 1.0f;
        if (k2.h()) {
        }
        return new n(i25, i26, i27, m2, i412, i402, f9, i12, i13, z10, z9, i15, i20, i21, z8, i22, i18, i19, i17);
    }

    public static void k(K k2) {
        int m = k2.m() + 1;
        k2.t(8);
        for (int i9 = 0; i9 < m; i9++) {
            k2.m();
            k2.m();
            k2.s();
        }
        k2.t(20);
    }

    public static ArrayList l(ByteBuffer byteBuffer) {
        int remaining;
        ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        ArrayList arrayList = new ArrayList();
        while (asReadOnlyBuffer.hasRemaining()) {
            byte b9 = asReadOnlyBuffer.get();
            int i9 = (b9 >> 3) & 15;
            if (((b9 >> 2) & 1) != 0) {
                asReadOnlyBuffer.get();
            }
            if (((b9 >> 1) & 1) != 0) {
                remaining = 0;
                for (int i10 = 0; i10 < 8; i10++) {
                    byte b10 = asReadOnlyBuffer.get();
                    remaining |= (b10 & Byte.MAX_VALUE) << (i10 * 7);
                    if ((b10 & 128) == 0) {
                        break;
                    }
                }
            } else {
                remaining = asReadOnlyBuffer.remaining();
            }
            ByteBuffer duplicate = asReadOnlyBuffer.duplicate();
            duplicate.limit(asReadOnlyBuffer.position() + remaining);
            arrayList.add(new q(i9, duplicate));
            asReadOnlyBuffer.position(asReadOnlyBuffer.position() + remaining);
        }
        return arrayList;
    }

    public static int m(byte[] bArr, int i9) {
        int i10;
        synchronized (f17964c) {
            int i11 = 0;
            int i12 = 0;
            while (i11 < i9) {
                while (true) {
                    if (i11 >= i9 - 2) {
                        i11 = i9;
                        break;
                    }
                    try {
                        if (bArr[i11] == 0 && bArr[i11 + 1] == 0 && bArr[i11 + 2] == 3) {
                            break;
                        }
                        i11++;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i11 < i9) {
                    int[] iArr = f17965d;
                    if (iArr.length <= i12) {
                        f17965d = Arrays.copyOf(iArr, iArr.length * 2);
                    }
                    f17965d[i12] = i11;
                    i11 += 3;
                    i12++;
                }
            }
            i10 = i9 - i12;
            int i13 = 0;
            int i14 = 0;
            for (int i15 = 0; i15 < i12; i15++) {
                int i16 = f17965d[i15] - i14;
                System.arraycopy(bArr, i14, bArr, i13, i16);
                int i17 = i13 + i16;
                int i18 = i17 + 1;
                bArr[i17] = 0;
                i13 = i17 + 2;
                bArr[i18] = 0;
                i14 += i16 + 3;
            }
            System.arraycopy(bArr, i14, bArr, i13, i10 - i13);
        }
        return i10;
    }
}
