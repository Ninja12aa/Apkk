package B;

import J5.B;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: o, reason: collision with root package name */
    public static int f191o = 1000;

    /* renamed from: p, reason: collision with root package name */
    public static boolean f192p = true;

    /* renamed from: b, reason: collision with root package name */
    public final i f194b;

    /* renamed from: e, reason: collision with root package name */
    public c[] f197e;

    /* renamed from: k, reason: collision with root package name */
    public final B f203k;

    /* renamed from: n, reason: collision with root package name */
    public c f204n;

    /* renamed from: a, reason: collision with root package name */
    public int f193a = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f195c = 32;

    /* renamed from: d, reason: collision with root package name */
    public int f196d = 32;

    /* renamed from: f, reason: collision with root package name */
    public boolean f198f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean[] f199g = new boolean[32];

    /* renamed from: h, reason: collision with root package name */
    public int f200h = 1;

    /* renamed from: i, reason: collision with root package name */
    public int f201i = 0;

    /* renamed from: j, reason: collision with root package name */
    public int f202j = 32;
    public k[] l = new k[f191o];
    public int m = 0;

    public e() {
        this.f197e = null;
        this.f197e = new c[32];
        q();
        B b9 = new B(2, false);
        b9.f3830b = new f();
        b9.f3831c = new f();
        b9.f3832d = new f();
        b9.f3833e = new k[32];
        this.f203k = b9;
        i iVar = new i(b9);
        iVar.f212f = new k[128];
        iVar.f213g = new k[128];
        iVar.f214h = 0;
        iVar.f215i = new h(iVar);
        this.f194b = iVar;
        if (f192p) {
            this.f204n = new d(b9);
        } else {
            this.f204n = new c(b9);
        }
    }

    public static int m(Object obj) {
        k kVar = ((C.c) obj).f485g;
        if (kVar != null) {
            return (int) (kVar.f221e + 0.5f);
        }
        return 0;
    }

    public final k a(int i9) {
        k kVar = (k) ((f) this.f203k.f3832d).a();
        if (kVar == null) {
            kVar = new k(i9);
            kVar.l = i9;
        } else {
            kVar.c();
            kVar.l = i9;
        }
        int i10 = this.m;
        int i11 = f191o;
        if (i10 >= i11) {
            int i12 = i11 * 2;
            f191o = i12;
            this.l = (k[]) Arrays.copyOf(this.l, i12);
        }
        k[] kVarArr = this.l;
        int i13 = this.m;
        this.m = i13 + 1;
        kVarArr[i13] = kVar;
        return kVar;
    }

    public final void b(k kVar, k kVar2, int i9, float f9, k kVar3, k kVar4, int i10, int i11) {
        c k2 = k();
        if (kVar2 == kVar3) {
            k2.f189d.h(kVar, 1.0f);
            k2.f189d.h(kVar4, 1.0f);
            k2.f189d.h(kVar2, -2.0f);
        } else if (f9 == 0.5f) {
            k2.f189d.h(kVar, 1.0f);
            k2.f189d.h(kVar2, -1.0f);
            k2.f189d.h(kVar3, -1.0f);
            k2.f189d.h(kVar4, 1.0f);
            if (i9 > 0 || i10 > 0) {
                k2.f187b = (-i9) + i10;
            }
        } else if (f9 <= 0.0f) {
            k2.f189d.h(kVar, -1.0f);
            k2.f189d.h(kVar2, 1.0f);
            k2.f187b = i9;
        } else if (f9 >= 1.0f) {
            k2.f189d.h(kVar4, -1.0f);
            k2.f189d.h(kVar3, 1.0f);
            k2.f187b = -i10;
        } else {
            float f10 = 1.0f - f9;
            k2.f189d.h(kVar, f10 * 1.0f);
            k2.f189d.h(kVar2, f10 * (-1.0f));
            k2.f189d.h(kVar3, (-1.0f) * f9);
            k2.f189d.h(kVar4, 1.0f * f9);
            if (i9 > 0 || i10 > 0) {
                k2.f187b = (i10 * f9) + ((-i9) * f10);
            }
        }
        if (i11 != 8) {
            k2.a(this, i11);
        }
        c(k2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x00bc, code lost:
    
        if (r4.f227k <= 1) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00bf, code lost:
    
        r12 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00c9, code lost:
    
        if (r4.f227k <= 1) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x00de, code lost:
    
        if (r4.f227k <= 1) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x00e1, code lost:
    
        r14 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x00eb, code lost:
    
        if (r4.f227k <= 1) goto L80;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(c cVar) {
        boolean z8;
        boolean z9;
        k e9;
        ArrayList arrayList;
        if (this.f201i + 1 >= this.f202j || this.f200h + 1 >= this.f196d) {
            n();
        }
        if (cVar.f190e) {
            z8 = false;
        } else {
            if (this.f197e.length != 0) {
                boolean z10 = false;
                while (!z10) {
                    int f9 = cVar.f189d.f();
                    int i9 = 0;
                    while (true) {
                        arrayList = cVar.f188c;
                        if (i9 >= f9) {
                            break;
                        }
                        k i10 = cVar.f189d.i(i9);
                        if (i10.f219c != -1 || i10.f222f) {
                            arrayList.add(i10);
                        }
                        i9++;
                    }
                    if (arrayList.size() > 0) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            k kVar = (k) it.next();
                            if (kVar.f222f) {
                                cVar.g(kVar, true);
                            } else {
                                cVar.h(this.f197e[kVar.f219c], true);
                            }
                        }
                        arrayList.clear();
                    } else {
                        z10 = true;
                    }
                }
            }
            float f10 = 0.0f;
            if (cVar.f186a == null && cVar.f187b == 0.0f && cVar.f189d.f() == 0) {
                return;
            }
            float f11 = cVar.f187b;
            if (f11 < 0.0f) {
                cVar.f187b = f11 * (-1.0f);
                cVar.f189d.k();
            }
            int f12 = cVar.f189d.f();
            float f13 = 0.0f;
            float f14 = 0.0f;
            k kVar2 = null;
            k kVar3 = null;
            int i11 = 0;
            boolean z11 = false;
            boolean z12 = false;
            while (i11 < f12) {
                float a2 = cVar.f189d.a(i11);
                k i12 = cVar.f189d.i(i11);
                float f15 = f10;
                if (i12.l == 1) {
                    if (kVar2 != null) {
                        if (f13 <= a2) {
                            if (!z11) {
                                if (i12.f227k > 1) {
                                }
                            }
                        }
                        z11 = true;
                    }
                    kVar2 = i12;
                    f13 = a2;
                } else if (kVar2 == null && a2 < f15) {
                    if (kVar3 != null) {
                        if (f14 <= a2) {
                            if (!z12) {
                                if (i12.f227k > 1) {
                                }
                            }
                        }
                        z12 = true;
                    }
                    kVar3 = i12;
                    f14 = a2;
                }
                i11++;
                f10 = f15;
            }
            float f16 = f10;
            if (kVar2 == null) {
                kVar2 = kVar3;
            }
            if (kVar2 == null) {
                z9 = true;
            } else {
                cVar.f(kVar2);
                z9 = false;
            }
            if (cVar.f189d.f() == 0) {
                cVar.f190e = true;
            }
            if (z9) {
                if (this.f200h + 1 >= this.f196d) {
                    n();
                }
                k a4 = a(3);
                int i13 = this.f193a + 1;
                this.f193a = i13;
                this.f200h++;
                a4.f218b = i13;
                ((k[]) this.f203k.f3833e)[i13] = a4;
                cVar.f186a = a4;
                h(cVar);
                c cVar2 = this.f204n;
                cVar2.f186a = null;
                cVar2.f189d.clear();
                for (int i14 = 0; i14 < cVar.f189d.f(); i14++) {
                    cVar2.f189d.g(cVar.f189d.i(i14), cVar.f189d.a(i14), true);
                }
                p(this.f204n);
                if (a4.f219c == -1) {
                    if (cVar.f186a == a4 && (e9 = cVar.e(null, a4)) != null) {
                        cVar.f(e9);
                    }
                    if (!cVar.f190e) {
                        cVar.f186a.d(cVar);
                    }
                    this.f201i--;
                }
                z8 = true;
            } else {
                z8 = false;
            }
            k kVar4 = cVar.f186a;
            if (kVar4 == null) {
                return;
            }
            if (kVar4.l != 1 && cVar.f187b < f16) {
                return;
            }
        }
        if (z8) {
            return;
        }
        h(cVar);
    }

    public final void d(k kVar, int i9) {
        int i10 = kVar.f219c;
        if (i10 == -1) {
            kVar.f221e = i9;
            kVar.f222f = true;
            int i11 = kVar.f226j;
            for (int i12 = 0; i12 < i11; i12++) {
                kVar.f225i[i12].g(kVar, false);
            }
            kVar.f226j = 0;
            return;
        }
        if (i10 == -1) {
            c k2 = k();
            k2.f186a = kVar;
            float f9 = i9;
            kVar.f221e = f9;
            k2.f187b = f9;
            k2.f190e = true;
            c(k2);
            return;
        }
        c cVar = this.f197e[i10];
        if (cVar.f190e) {
            cVar.f187b = i9;
            return;
        }
        if (cVar.f189d.f() == 0) {
            cVar.f190e = true;
            cVar.f187b = i9;
            return;
        }
        c k8 = k();
        if (i9 < 0) {
            k8.f187b = i9 * (-1);
            k8.f189d.h(kVar, 1.0f);
        } else {
            k8.f187b = i9;
            k8.f189d.h(kVar, -1.0f);
        }
        c(k8);
    }

    public final void e(k kVar, k kVar2, int i9, int i10) {
        boolean z8 = false;
        if (i10 == 8 && kVar2.f222f && kVar.f219c == -1) {
            kVar.f221e = kVar2.f221e + i9;
            kVar.f222f = true;
            int i11 = kVar.f226j;
            for (int i12 = 0; i12 < i11; i12++) {
                kVar.f225i[i12].g(kVar, false);
            }
            kVar.f226j = 0;
            return;
        }
        c k2 = k();
        if (i9 != 0) {
            if (i9 < 0) {
                i9 *= -1;
                z8 = true;
            }
            k2.f187b = i9;
        }
        if (z8) {
            k2.f189d.h(kVar, 1.0f);
            k2.f189d.h(kVar2, -1.0f);
        } else {
            k2.f189d.h(kVar, -1.0f);
            k2.f189d.h(kVar2, 1.0f);
        }
        if (i10 != 8) {
            k2.a(this, i10);
        }
        c(k2);
    }

    public final void f(k kVar, k kVar2, int i9, int i10) {
        c k2 = k();
        k l = l();
        l.f220d = 0;
        k2.b(kVar, kVar2, l, i9);
        if (i10 != 8) {
            k2.f189d.h(i(i10), (int) (k2.f189d.b(l) * (-1.0f)));
        }
        c(k2);
    }

    public final void g(k kVar, k kVar2, int i9, int i10) {
        c k2 = k();
        k l = l();
        l.f220d = 0;
        k2.c(kVar, kVar2, l, i9);
        if (i10 != 8) {
            k2.f189d.h(i(i10), (int) (k2.f189d.b(l) * (-1.0f)));
        }
        c(k2);
    }

    public final void h(c cVar) {
        boolean z8 = f192p;
        B b9 = this.f203k;
        if (z8) {
            c cVar2 = this.f197e[this.f201i];
            if (cVar2 != null) {
                ((f) b9.f3830b).b(cVar2);
            }
        } else {
            c cVar3 = this.f197e[this.f201i];
            if (cVar3 != null) {
                ((f) b9.f3831c).b(cVar3);
            }
        }
        c[] cVarArr = this.f197e;
        int i9 = this.f201i;
        cVarArr[i9] = cVar;
        k kVar = cVar.f186a;
        kVar.f219c = i9;
        this.f201i = i9 + 1;
        kVar.d(cVar);
    }

    public final k i(int i9) {
        if (this.f200h + 1 >= this.f196d) {
            n();
        }
        k a2 = a(4);
        int i10 = this.f193a + 1;
        this.f193a = i10;
        this.f200h++;
        a2.f218b = i10;
        a2.f220d = i9;
        ((k[]) this.f203k.f3833e)[i10] = a2;
        i iVar = this.f194b;
        iVar.f215i.f210a = a2;
        float[] fArr = a2.f224h;
        Arrays.fill(fArr, 0.0f);
        fArr[a2.f220d] = 1.0f;
        iVar.i(a2);
        return a2;
    }

    public final k j(Object obj) {
        if (obj == null) {
            return null;
        }
        if (this.f200h + 1 >= this.f196d) {
            n();
        }
        if (!(obj instanceof C.c)) {
            return null;
        }
        C.c cVar = (C.c) obj;
        k kVar = cVar.f485g;
        if (kVar == null) {
            cVar.i();
            kVar = cVar.f485g;
        }
        int i9 = kVar.f218b;
        B b9 = this.f203k;
        if (i9 != -1 && i9 <= this.f193a && ((k[]) b9.f3833e)[i9] != null) {
            return kVar;
        }
        if (i9 != -1) {
            kVar.c();
        }
        int i10 = this.f193a + 1;
        this.f193a = i10;
        this.f200h++;
        kVar.f218b = i10;
        kVar.l = 1;
        ((k[]) b9.f3833e)[i10] = kVar;
        return kVar;
    }

    public final c k() {
        boolean z8 = f192p;
        B b9 = this.f203k;
        if (z8) {
            c cVar = (c) ((f) b9.f3830b).a();
            if (cVar == null) {
                return new d(b9);
            }
            cVar.f186a = null;
            cVar.f189d.clear();
            cVar.f187b = 0.0f;
            cVar.f190e = false;
            return cVar;
        }
        c cVar2 = (c) ((f) b9.f3831c).a();
        if (cVar2 == null) {
            return new c(b9);
        }
        cVar2.f186a = null;
        cVar2.f189d.clear();
        cVar2.f187b = 0.0f;
        cVar2.f190e = false;
        return cVar2;
    }

    public final k l() {
        if (this.f200h + 1 >= this.f196d) {
            n();
        }
        k a2 = a(3);
        int i9 = this.f193a + 1;
        this.f193a = i9;
        this.f200h++;
        a2.f218b = i9;
        ((k[]) this.f203k.f3833e)[i9] = a2;
        return a2;
    }

    public final void n() {
        int i9 = this.f195c * 2;
        this.f195c = i9;
        this.f197e = (c[]) Arrays.copyOf(this.f197e, i9);
        B b9 = this.f203k;
        b9.f3833e = (k[]) Arrays.copyOf((k[]) b9.f3833e, this.f195c);
        int i10 = this.f195c;
        this.f199g = new boolean[i10];
        this.f196d = i10;
        this.f202j = i10;
    }

    public final void o(i iVar) {
        B b9;
        int i9 = 0;
        while (true) {
            if (i9 >= this.f201i) {
                break;
            }
            c cVar = this.f197e[i9];
            int i10 = 1;
            if (cVar.f186a.l != 1) {
                float f9 = 0.0f;
                if (cVar.f187b < 0.0f) {
                    boolean z8 = false;
                    int i11 = 0;
                    while (!z8) {
                        i11 += i10;
                        float f10 = Float.MAX_VALUE;
                        int i12 = -1;
                        int i13 = -1;
                        int i14 = 0;
                        int i15 = 0;
                        while (true) {
                            int i16 = this.f201i;
                            b9 = this.f203k;
                            if (i14 >= i16) {
                                break;
                            }
                            c cVar2 = this.f197e[i14];
                            if (cVar2.f186a.l != i10 && !cVar2.f190e && cVar2.f187b < f9) {
                                int i17 = i10;
                                while (i17 < this.f200h) {
                                    k kVar = ((k[]) b9.f3833e)[i17];
                                    float b10 = cVar2.f189d.b(kVar);
                                    if (b10 > f9) {
                                        for (int i18 = 0; i18 < 9; i18++) {
                                            float f11 = kVar.f223g[i18] / b10;
                                            if ((f11 < f10 && i18 == i15) || i18 > i15) {
                                                i15 = i18;
                                                f10 = f11;
                                                i12 = i14;
                                                i13 = i17;
                                            }
                                        }
                                    }
                                    i17++;
                                    f9 = 0.0f;
                                }
                            }
                            i14++;
                            f9 = 0.0f;
                            i10 = 1;
                        }
                        if (i12 != -1) {
                            c cVar3 = this.f197e[i12];
                            cVar3.f186a.f219c = -1;
                            cVar3.f(((k[]) b9.f3833e)[i13]);
                            k kVar2 = cVar3.f186a;
                            kVar2.f219c = i12;
                            kVar2.d(cVar3);
                        } else {
                            z8 = true;
                        }
                        if (i11 > this.f200h / 2) {
                            z8 = true;
                        }
                        f9 = 0.0f;
                        i10 = 1;
                    }
                }
            }
            i9++;
        }
        p(iVar);
        for (int i19 = 0; i19 < this.f201i; i19++) {
            c cVar4 = this.f197e[i19];
            cVar4.f186a.f221e = cVar4.f187b;
        }
    }

    public final void p(c cVar) {
        for (int i9 = 0; i9 < this.f200h; i9++) {
            this.f199g[i9] = false;
        }
        boolean z8 = false;
        int i10 = 0;
        while (!z8) {
            i10++;
            if (i10 >= this.f200h * 2) {
                return;
            }
            k kVar = cVar.f186a;
            if (kVar != null) {
                this.f199g[kVar.f218b] = true;
            }
            k d4 = cVar.d(this.f199g);
            if (d4 != null) {
                boolean[] zArr = this.f199g;
                int i11 = d4.f218b;
                if (zArr[i11]) {
                    return;
                } else {
                    zArr[i11] = true;
                }
            }
            if (d4 != null) {
                float f9 = Float.MAX_VALUE;
                int i12 = -1;
                for (int i13 = 0; i13 < this.f201i; i13++) {
                    c cVar2 = this.f197e[i13];
                    if (cVar2.f186a.l != 1 && !cVar2.f190e && cVar2.f189d.c(d4)) {
                        float b9 = cVar2.f189d.b(d4);
                        if (b9 < 0.0f) {
                            float f10 = (-cVar2.f187b) / b9;
                            if (f10 < f9) {
                                i12 = i13;
                                f9 = f10;
                            }
                        }
                    }
                }
                if (i12 > -1) {
                    c cVar3 = this.f197e[i12];
                    cVar3.f186a.f219c = -1;
                    cVar3.f(d4);
                    k kVar2 = cVar3.f186a;
                    kVar2.f219c = i12;
                    kVar2.d(cVar3);
                }
            } else {
                z8 = true;
            }
        }
    }

    public final void q() {
        boolean z8 = f192p;
        B b9 = this.f203k;
        int i9 = 0;
        if (z8) {
            while (true) {
                c[] cVarArr = this.f197e;
                if (i9 >= cVarArr.length) {
                    return;
                }
                c cVar = cVarArr[i9];
                if (cVar != null) {
                    ((f) b9.f3830b).b(cVar);
                }
                this.f197e[i9] = null;
                i9++;
            }
        } else {
            while (true) {
                c[] cVarArr2 = this.f197e;
                if (i9 >= cVarArr2.length) {
                    return;
                }
                c cVar2 = cVarArr2[i9];
                if (cVar2 != null) {
                    ((f) b9.f3831c).b(cVar2);
                }
                this.f197e[i9] = null;
                i9++;
            }
        }
    }

    public final void r() {
        B b9;
        int i9 = 0;
        while (true) {
            b9 = this.f203k;
            k[] kVarArr = (k[]) b9.f3833e;
            if (i9 >= kVarArr.length) {
                break;
            }
            k kVar = kVarArr[i9];
            if (kVar != null) {
                kVar.c();
            }
            i9++;
        }
        f fVar = (f) b9.f3832d;
        k[] kVarArr2 = this.l;
        int i10 = this.m;
        fVar.getClass();
        if (i10 > kVarArr2.length) {
            i10 = kVarArr2.length;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            k kVar2 = kVarArr2[i11];
            int i12 = fVar.f207c;
            Object[] objArr = fVar.f206b;
            if (i12 < objArr.length) {
                objArr[i12] = kVar2;
                fVar.f207c = i12 + 1;
            }
        }
        this.m = 0;
        Arrays.fill((k[]) b9.f3833e, (Object) null);
        this.f193a = 0;
        i iVar = this.f194b;
        iVar.f214h = 0;
        iVar.f187b = 0.0f;
        this.f200h = 1;
        for (int i13 = 0; i13 < this.f201i; i13++) {
            this.f197e[i13].getClass();
        }
        q();
        this.f201i = 0;
        if (f192p) {
            this.f204n = new d(b9);
        } else {
            this.f204n = new c(b9);
        }
    }
}
