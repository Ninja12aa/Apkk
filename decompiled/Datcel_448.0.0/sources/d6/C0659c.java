package d6;

import D0.j;
import L0.w;

/* renamed from: d6.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0659c {

    /* renamed from: h, reason: collision with root package name */
    public static final C0659c[] f11472h;

    /* renamed from: a, reason: collision with root package name */
    public final int f11473a;

    /* renamed from: b, reason: collision with root package name */
    public final int f11474b;

    /* renamed from: c, reason: collision with root package name */
    public final int f11475c;

    /* renamed from: d, reason: collision with root package name */
    public final int f11476d;

    /* renamed from: e, reason: collision with root package name */
    public final int f11477e;

    /* renamed from: f, reason: collision with root package name */
    public final w f11478f;

    /* renamed from: g, reason: collision with root package name */
    public final int f11479g;

    static {
        C0659c c0659c = new C0659c(1, 10, 10, 8, 8, new w(5, new j(1, 3, 5)));
        C0659c c0659c2 = new C0659c(2, 12, 12, 10, 10, new w(7, new j(1, 5, 5)));
        C0659c c0659c3 = new C0659c(3, 14, 14, 12, 12, new w(10, new j(1, 8, 5)));
        C0659c c0659c4 = new C0659c(4, 16, 16, 14, 14, new w(12, new j(1, 12, 5)));
        C0659c c0659c5 = new C0659c(5, 18, 18, 16, 16, new w(14, new j(1, 18, 5)));
        C0659c c0659c6 = new C0659c(6, 20, 20, 18, 18, new w(18, new j(1, 22, 5)));
        C0659c c0659c7 = new C0659c(7, 22, 22, 20, 20, new w(20, new j(1, 30, 5)));
        C0659c c0659c8 = new C0659c(8, 24, 24, 22, 22, new w(24, new j(1, 36, 5)));
        C0659c c0659c9 = new C0659c(9, 26, 26, 24, 24, new w(28, new j(1, 44, 5)));
        C0659c c0659c10 = new C0659c(10, 32, 32, 14, 14, new w(36, new j(1, 62, 5)));
        C0659c c0659c11 = new C0659c(11, 36, 36, 16, 16, new w(42, new j(1, 86, 5)));
        C0659c c0659c12 = new C0659c(12, 40, 40, 18, 18, new w(48, new j(1, 114, 5)));
        C0659c c0659c13 = new C0659c(13, 44, 44, 20, 20, new w(56, new j(1, 144, 5)));
        C0659c c0659c14 = new C0659c(14, 48, 48, 22, 22, new w(68, new j(1, 174, 5)));
        C0659c c0659c15 = new C0659c(15, 52, 52, 24, 24, new w(42, new j(2, 102, 5)));
        C0659c c0659c16 = new C0659c(16, 64, 64, 14, 14, new w(56, new j(2, 140, 5)));
        C0659c c0659c17 = new C0659c(17, 72, 72, 16, 16, new w(36, new j(4, 92, 5)));
        C0659c c0659c18 = new C0659c(18, 80, 80, 18, 18, new w(48, new j(4, 114, 5)));
        C0659c c0659c19 = new C0659c(19, 88, 88, 20, 20, new w(56, new j(4, 144, 5)));
        C0659c c0659c20 = new C0659c(20, 96, 96, 22, 22, new w(68, new j(4, 174, 5)));
        C0659c c0659c21 = new C0659c(21, 104, 104, 24, 24, new w(56, new j(6, 136, 5)));
        C0659c c0659c22 = new C0659c(22, 120, 120, 18, 18, new w(68, new j(6, 175, 5)));
        C0659c c0659c23 = new C0659c(23, 132, 132, 20, 20, new w(62, new j(8, 163, 5)));
        j jVar = new j(8, 156, 5);
        j jVar2 = new j(2, 155, 5);
        w wVar = new w();
        wVar.f4273a = 62;
        wVar.f4274b = new j[]{jVar, jVar2};
        f11472h = new C0659c[]{c0659c, c0659c2, c0659c3, c0659c4, c0659c5, c0659c6, c0659c7, c0659c8, c0659c9, c0659c10, c0659c11, c0659c12, c0659c13, c0659c14, c0659c15, c0659c16, c0659c17, c0659c18, c0659c19, c0659c20, c0659c21, c0659c22, c0659c23, new C0659c(24, 144, 144, 22, 22, wVar), new C0659c(25, 8, 18, 6, 16, new w(7, new j(1, 5, 5))), new C0659c(26, 8, 32, 6, 14, new w(11, new j(1, 10, 5))), new C0659c(27, 12, 26, 10, 24, new w(14, new j(1, 16, 5))), new C0659c(28, 12, 36, 10, 16, new w(18, new j(1, 22, 5))), new C0659c(29, 16, 36, 14, 16, new w(24, new j(1, 32, 5))), new C0659c(30, 16, 48, 14, 22, new w(28, new j(1, 49, 5)))};
    }

    public C0659c(int i9, int i10, int i11, int i12, int i13, w wVar) {
        this.f11473a = i9;
        this.f11474b = i10;
        this.f11475c = i11;
        this.f11476d = i12;
        this.f11477e = i13;
        this.f11478f = wVar;
        int i14 = 0;
        for (j jVar : (j[]) wVar.f4274b) {
            i14 += (jVar.f1283c + wVar.f4273a) * jVar.f1282b;
        }
        this.f11479g = i14;
    }

    public final String toString() {
        return String.valueOf(this.f11473a);
    }
}
