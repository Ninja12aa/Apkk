package a1;

import java.util.Collections;
import java.util.List;
import l0.C0938V;
import v0.C1342E;
import x4.AbstractC1451L;
import y0.AbstractC1508c;
import y0.C1521p;

/* loaded from: classes.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final List f8403a;

    /* renamed from: b, reason: collision with root package name */
    public final int f8404b;

    /* renamed from: c, reason: collision with root package name */
    public final int f8405c;

    /* renamed from: d, reason: collision with root package name */
    public final int f8406d;

    /* renamed from: e, reason: collision with root package name */
    public final int f8407e;

    /* renamed from: f, reason: collision with root package name */
    public final int f8408f;

    /* renamed from: g, reason: collision with root package name */
    public final int f8409g;

    /* renamed from: h, reason: collision with root package name */
    public final int f8410h;

    /* renamed from: i, reason: collision with root package name */
    public final int f8411i;

    /* renamed from: j, reason: collision with root package name */
    public final int f8412j;

    /* renamed from: k, reason: collision with root package name */
    public final int f8413k;
    public final float l;
    public final int m;

    /* renamed from: n, reason: collision with root package name */
    public final String f8414n;

    /* renamed from: o, reason: collision with root package name */
    public final C0938V f8415o;

    public z(List list, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, float f9, int i19, String str, C0938V c0938v) {
        this.f8403a = list;
        this.f8404b = i9;
        this.f8405c = i10;
        this.f8406d = i11;
        this.f8407e = i12;
        this.f8408f = i13;
        this.f8409g = i14;
        this.f8410h = i15;
        this.f8411i = i16;
        this.f8412j = i17;
        this.f8413k = i18;
        this.l = f9;
        this.m = i19;
        this.f8414n = str;
        this.f8415o = c0938v;
    }

    public static z a(C1521p c1521p, boolean z8, C0938V c0938v) {
        boolean z9;
        J2.D g2;
        int i9;
        int i10 = 4;
        try {
            if (z8) {
                c1521p.K(4);
            } else {
                c1521p.K(21);
            }
            int x8 = c1521p.x() & 3;
            int x9 = c1521p.x();
            int i11 = c1521p.f17718b;
            int i12 = 0;
            int i13 = 0;
            int i14 = 0;
            while (true) {
                z9 = true;
                if (i13 >= x9) {
                    break;
                }
                c1521p.K(1);
                int D8 = c1521p.D();
                for (int i15 = 0; i15 < D8; i15++) {
                    int D9 = c1521p.D();
                    i14 += D9 + 4;
                    c1521p.K(D9);
                }
                i13++;
            }
            c1521p.J(i11);
            byte[] bArr = new byte[i14];
            C0938V c0938v2 = c0938v;
            int i16 = -1;
            int i17 = -1;
            int i18 = -1;
            int i19 = -1;
            int i20 = -1;
            int i21 = -1;
            int i22 = -1;
            int i23 = -1;
            int i24 = -1;
            int i25 = -1;
            float f9 = 1.0f;
            String str = null;
            int i26 = 0;
            int i27 = 0;
            while (i26 < x9) {
                int x10 = c1521p.x() & 63;
                int D10 = c1521p.D();
                int i28 = i12;
                C0938V c0938v3 = c0938v2;
                while (i28 < D10) {
                    boolean z10 = z9;
                    int D11 = c1521p.D();
                    int i29 = x8;
                    System.arraycopy(z0.o.f17962a, i12, bArr, i27, i10);
                    int i30 = i27 + 4;
                    System.arraycopy(c1521p.f17717a, c1521p.f17718b, bArr, i30, D11);
                    if (x10 == 32 && i28 == 0) {
                        c0938v3 = z0.o.i(bArr, i30, i30 + D11);
                    } else {
                        if (x10 == 33 && i28 == 0) {
                            z0.k h9 = z0.o.h(bArr, i30, i30 + D11, c0938v3);
                            i16 = h9.f17929a + 1;
                            i17 = h9.f17935g;
                            int i31 = h9.f17936h;
                            i19 = h9.f17931c + 8;
                            i20 = h9.f17932d + 8;
                            int i32 = h9.f17939k;
                            i18 = i31;
                            int i33 = h9.l;
                            int i34 = h9.m;
                            float f10 = h9.f17937i;
                            int i35 = h9.f17938j;
                            z0.h hVar = h9.f17930b;
                            if (hVar != null) {
                                i9 = i35;
                                str = AbstractC1508c.b(hVar.f17916a, hVar.f17917b, hVar.f17918c, hVar.f17919d, hVar.f17920e, hVar.f17921f);
                            } else {
                                i9 = i35;
                            }
                            i25 = i9;
                            f9 = f10;
                            i23 = i34;
                            i22 = i33;
                            i21 = i32;
                        } else if (x10 == 39 && i28 == 0 && (g2 = z0.o.g(bArr, i30, i30 + D11)) != null && c0938v3 != null) {
                            i12 = 0;
                            i24 = g2.f3478a == ((z0.g) ((AbstractC1451L) c0938v3.f13832a).get(0)).f17915b ? 4 : 5;
                        }
                        i12 = 0;
                    }
                    i27 = i30 + D11;
                    c1521p.K(D11);
                    i28++;
                    z9 = z10;
                    x8 = i29;
                    i10 = 4;
                }
                i26++;
                c0938v2 = c0938v3;
                i10 = 4;
            }
            return new z(i14 == 0 ? Collections.EMPTY_LIST : Collections.singletonList(bArr), x8 + 1, i16, i17, i18, i19, i20, i21, i22, i23, i24, f9, i25, str, c0938v2);
        } catch (ArrayIndexOutOfBoundsException e9) {
            throw C1342E.a(e9, "Error parsing".concat(z8 ? "L-HEVC config" : "HEVC config"));
        }
    }
}
