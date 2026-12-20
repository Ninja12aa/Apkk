package s;

import java.util.ArrayList;
import java.util.Iterator;
import s.d;
import s.i;

/* loaded from: classes.dex */
public class b implements d.a {

    /* renamed from: e, reason: collision with root package name */
    public a f33528e;

    /* renamed from: a, reason: collision with root package name */
    i f33524a = null;

    /* renamed from: b, reason: collision with root package name */
    float f33525b = 0.0f;

    /* renamed from: c, reason: collision with root package name */
    boolean f33526c = false;

    /* renamed from: d, reason: collision with root package name */
    ArrayList f33527d = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    boolean f33529f = false;

    public interface a {
        void a(i iVar, float f10);

        int b();

        float c(b bVar, boolean z10);

        void clear();

        float d(i iVar, boolean z10);

        i e(int i10);

        float f(i iVar);

        void g();

        float h(int i10);

        boolean i(i iVar);

        void j(float f10);

        void k(i iVar, float f10, boolean z10);
    }

    public b() {
    }

    private boolean v(i iVar, d dVar) {
        return iVar.f33580m <= 1;
    }

    private i x(boolean[] zArr, i iVar) {
        i.a aVar;
        int b10 = this.f33528e.b();
        i iVar2 = null;
        float f10 = 0.0f;
        for (int i10 = 0; i10 < b10; i10++) {
            float h10 = this.f33528e.h(i10);
            if (h10 < 0.0f) {
                i e10 = this.f33528e.e(i10);
                if ((zArr == null || !zArr[e10.f33570c]) && e10 != iVar && (((aVar = e10.f33577j) == i.a.SLACK || aVar == i.a.ERROR) && h10 < f10)) {
                    f10 = h10;
                    iVar2 = e10;
                }
            }
        }
        return iVar2;
    }

    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
        	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    java.lang.String A() {
        /*
            r10 = this;
            s.i r0 = r10.f33524a
            java.lang.String r1 = ""
            if (r0 != 0) goto L18
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            java.lang.String r1 = "0"
            r0.append(r1)
        L13:
            java.lang.String r0 = r0.toString()
            goto L26
        L18:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            s.i r1 = r10.f33524a
            r0.append(r1)
            goto L13
        L26:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = " = "
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            float r1 = r10.f33525b
            r2 = 0
            r3 = 1
            r4 = 0
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 == 0) goto L53
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            float r0 = r10.f33525b
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = 1
            goto L54
        L53:
            r1 = 0
        L54:
            s.b$a r5 = r10.f33528e
            int r5 = r5.b()
        L5a:
            if (r2 >= r5) goto Ld6
            s.b$a r6 = r10.f33528e
            s.i r6 = r6.e(r2)
            if (r6 != 0) goto L66
            goto Ld3
        L66:
            s.b$a r7 = r10.f33528e
            float r7 = r7.h(r2)
            int r8 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r8 != 0) goto L71
            goto Ld3
        L71:
            java.lang.String r6 = r6.toString()
            r9 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r1 != 0) goto L91
            int r1 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r1 >= 0) goto Lae
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = "- "
        L87:
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            float r7 = r7 * r9
            goto Lae
        L91:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            if (r8 <= 0) goto La5
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = " + "
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            goto Lae
        La5:
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = " - "
            goto L87
        Lae:
            r1 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r1 != 0) goto Lc4
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
        Lb9:
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = r1.toString()
            goto Ld2
        Lc4:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = " "
            goto Lb9
        Ld2:
            r1 = 1
        Ld3:
            int r2 = r2 + 1
            goto L5a
        Ld6:
            if (r1 != 0) goto Le9
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = "0.0"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
        Le9:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: s.b.A():java.lang.String");
    }

    public void B(d dVar, i iVar, boolean z10) {
        if (iVar.f33574g) {
            this.f33525b += iVar.f33573f * this.f33528e.f(iVar);
            this.f33528e.d(iVar, z10);
            if (z10) {
                iVar.c(this);
            }
        }
    }

    public void C(b bVar, boolean z10) {
        this.f33525b += bVar.f33525b * this.f33528e.c(bVar, z10);
        if (z10) {
            bVar.f33524a.c(this);
        }
    }

    public void D(d dVar) {
        if (dVar.f33543f.length == 0) {
            return;
        }
        boolean z10 = false;
        while (!z10) {
            int b10 = this.f33528e.b();
            for (int i10 = 0; i10 < b10; i10++) {
                i e10 = this.f33528e.e(i10);
                if (e10.f33571d != -1 || e10.f33574g) {
                    this.f33527d.add(e10);
                }
            }
            if (this.f33527d.size() > 0) {
                Iterator it = this.f33527d.iterator();
                while (it.hasNext()) {
                    i iVar = (i) it.next();
                    if (iVar.f33574g) {
                        B(dVar, iVar, true);
                    } else {
                        C(dVar.f33543f[iVar.f33571d], true);
                    }
                }
                this.f33527d.clear();
            } else {
                z10 = true;
            }
        }
    }

    @Override // s.d.a
    public void a(i iVar) {
        int i10 = iVar.f33572e;
        float f10 = 1.0f;
        if (i10 != 1) {
            if (i10 == 2) {
                f10 = 1000.0f;
            } else if (i10 == 3) {
                f10 = 1000000.0f;
            } else if (i10 == 4) {
                f10 = 1.0E9f;
            } else if (i10 == 5) {
                f10 = 1.0E12f;
            }
        }
        this.f33528e.a(iVar, f10);
    }

    @Override // s.d.a
    public i b(d dVar, boolean[] zArr) {
        return x(zArr, null);
    }

    @Override // s.d.a
    public void c(d.a aVar) {
        if (aVar instanceof b) {
            b bVar = (b) aVar;
            this.f33524a = null;
            this.f33528e.clear();
            for (int i10 = 0; i10 < bVar.f33528e.b(); i10++) {
                this.f33528e.k(bVar.f33528e.e(i10), bVar.f33528e.h(i10), true);
            }
        }
    }

    @Override // s.d.a
    public void clear() {
        this.f33528e.clear();
        this.f33524a = null;
        this.f33525b = 0.0f;
    }

    public b d(d dVar, int i10) {
        this.f33528e.a(dVar.o(i10, "ep"), 1.0f);
        this.f33528e.a(dVar.o(i10, "em"), -1.0f);
        return this;
    }

    b e(i iVar, int i10) {
        this.f33528e.a(iVar, i10);
        return this;
    }

    boolean f(d dVar) {
        boolean z10;
        i g10 = g(dVar);
        if (g10 == null) {
            z10 = true;
        } else {
            y(g10);
            z10 = false;
        }
        if (this.f33528e.b() == 0) {
            this.f33529f = true;
        }
        return z10;
    }

    i g(d dVar) {
        int b10 = this.f33528e.b();
        i iVar = null;
        i iVar2 = null;
        boolean z10 = false;
        boolean z11 = false;
        float f10 = 0.0f;
        float f11 = 0.0f;
        for (int i10 = 0; i10 < b10; i10++) {
            float h10 = this.f33528e.h(i10);
            i e10 = this.f33528e.e(i10);
            if (e10.f33577j == i.a.UNRESTRICTED) {
                if (iVar == null || f10 > h10) {
                    z10 = v(e10, dVar);
                    f10 = h10;
                    iVar = e10;
                } else if (!z10 && v(e10, dVar)) {
                    f10 = h10;
                    iVar = e10;
                    z10 = true;
                }
            } else if (iVar == null && h10 < 0.0f) {
                if (iVar2 == null || f11 > h10) {
                    z11 = v(e10, dVar);
                    f11 = h10;
                    iVar2 = e10;
                } else if (!z11 && v(e10, dVar)) {
                    f11 = h10;
                    iVar2 = e10;
                    z11 = true;
                }
            }
        }
        return iVar != null ? iVar : iVar2;
    }

    @Override // s.d.a
    public i getKey() {
        return this.f33524a;
    }

    b h(i iVar, i iVar2, int i10, float f10, i iVar3, i iVar4, int i11) {
        float f11;
        int i12;
        if (iVar2 == iVar3) {
            this.f33528e.a(iVar, 1.0f);
            this.f33528e.a(iVar4, 1.0f);
            this.f33528e.a(iVar2, -2.0f);
            return this;
        }
        if (f10 == 0.5f) {
            this.f33528e.a(iVar, 1.0f);
            this.f33528e.a(iVar2, -1.0f);
            this.f33528e.a(iVar3, -1.0f);
            this.f33528e.a(iVar4, 1.0f);
            if (i10 > 0 || i11 > 0) {
                i12 = (-i10) + i11;
                f11 = i12;
            }
            return this;
        }
        if (f10 <= 0.0f) {
            this.f33528e.a(iVar, -1.0f);
            this.f33528e.a(iVar2, 1.0f);
            f11 = i10;
        } else {
            if (f10 < 1.0f) {
                float f12 = 1.0f - f10;
                this.f33528e.a(iVar, f12 * 1.0f);
                this.f33528e.a(iVar2, f12 * (-1.0f));
                this.f33528e.a(iVar3, (-1.0f) * f10);
                this.f33528e.a(iVar4, 1.0f * f10);
                if (i10 > 0 || i11 > 0) {
                    f11 = ((-i10) * f12) + (i11 * f10);
                }
                return this;
            }
            this.f33528e.a(iVar4, -1.0f);
            this.f33528e.a(iVar3, 1.0f);
            i12 = -i11;
            f11 = i12;
        }
        this.f33525b = f11;
        return this;
    }

    b i(i iVar, int i10) {
        this.f33524a = iVar;
        float f10 = i10;
        iVar.f33573f = f10;
        this.f33525b = f10;
        this.f33529f = true;
        return this;
    }

    b j(i iVar, i iVar2, float f10) {
        this.f33528e.a(iVar, -1.0f);
        this.f33528e.a(iVar2, f10);
        return this;
    }

    public b k(i iVar, i iVar2, i iVar3, i iVar4, float f10) {
        this.f33528e.a(iVar, -1.0f);
        this.f33528e.a(iVar2, 1.0f);
        this.f33528e.a(iVar3, f10);
        this.f33528e.a(iVar4, -f10);
        return this;
    }

    public b l(float f10, float f11, float f12, i iVar, i iVar2, i iVar3, i iVar4) {
        this.f33525b = 0.0f;
        if (f11 == 0.0f || f10 == f12) {
            this.f33528e.a(iVar, 1.0f);
            this.f33528e.a(iVar2, -1.0f);
            this.f33528e.a(iVar4, 1.0f);
            this.f33528e.a(iVar3, -1.0f);
        } else if (f10 == 0.0f) {
            this.f33528e.a(iVar, 1.0f);
            this.f33528e.a(iVar2, -1.0f);
        } else if (f12 == 0.0f) {
            this.f33528e.a(iVar3, 1.0f);
            this.f33528e.a(iVar4, -1.0f);
        } else {
            float f13 = (f10 / f11) / (f12 / f11);
            this.f33528e.a(iVar, 1.0f);
            this.f33528e.a(iVar2, -1.0f);
            this.f33528e.a(iVar4, f13);
            this.f33528e.a(iVar3, -f13);
        }
        return this;
    }

    public b m(i iVar, int i10) {
        a aVar;
        float f10;
        if (i10 < 0) {
            this.f33525b = i10 * (-1);
            aVar = this.f33528e;
            f10 = 1.0f;
        } else {
            this.f33525b = i10;
            aVar = this.f33528e;
            f10 = -1.0f;
        }
        aVar.a(iVar, f10);
        return this;
    }

    public b n(i iVar, i iVar2, int i10) {
        boolean z10;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            } else {
                z10 = false;
            }
            this.f33525b = i10;
            if (z10) {
                this.f33528e.a(iVar, 1.0f);
                this.f33528e.a(iVar2, -1.0f);
                return this;
            }
        }
        this.f33528e.a(iVar, -1.0f);
        this.f33528e.a(iVar2, 1.0f);
        return this;
    }

    public b o(i iVar, i iVar2, i iVar3, int i10) {
        boolean z10;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            } else {
                z10 = false;
            }
            this.f33525b = i10;
            if (z10) {
                this.f33528e.a(iVar, 1.0f);
                this.f33528e.a(iVar2, -1.0f);
                this.f33528e.a(iVar3, -1.0f);
                return this;
            }
        }
        this.f33528e.a(iVar, -1.0f);
        this.f33528e.a(iVar2, 1.0f);
        this.f33528e.a(iVar3, 1.0f);
        return this;
    }

    public b p(i iVar, i iVar2, i iVar3, int i10) {
        boolean z10;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            } else {
                z10 = false;
            }
            this.f33525b = i10;
            if (z10) {
                this.f33528e.a(iVar, 1.0f);
                this.f33528e.a(iVar2, -1.0f);
                this.f33528e.a(iVar3, 1.0f);
                return this;
            }
        }
        this.f33528e.a(iVar, -1.0f);
        this.f33528e.a(iVar2, 1.0f);
        this.f33528e.a(iVar3, -1.0f);
        return this;
    }

    public b q(i iVar, i iVar2, i iVar3, i iVar4, float f10) {
        this.f33528e.a(iVar3, 0.5f);
        this.f33528e.a(iVar4, 0.5f);
        this.f33528e.a(iVar, -0.5f);
        this.f33528e.a(iVar2, -0.5f);
        this.f33525b = -f10;
        return this;
    }

    void r() {
        float f10 = this.f33525b;
        if (f10 < 0.0f) {
            this.f33525b = f10 * (-1.0f);
            this.f33528e.g();
        }
    }

    boolean s() {
        i iVar = this.f33524a;
        return iVar != null && (iVar.f33577j == i.a.UNRESTRICTED || this.f33525b >= 0.0f);
    }

    boolean t(i iVar) {
        return this.f33528e.i(iVar);
    }

    public String toString() {
        return A();
    }

    public boolean u() {
        return this.f33524a == null && this.f33525b == 0.0f && this.f33528e.b() == 0;
    }

    public i w(i iVar) {
        return x(null, iVar);
    }

    void y(i iVar) {
        i iVar2 = this.f33524a;
        if (iVar2 != null) {
            this.f33528e.a(iVar2, -1.0f);
            this.f33524a = null;
        }
        float d10 = this.f33528e.d(iVar, true) * (-1.0f);
        this.f33524a = iVar;
        if (d10 == 1.0f) {
            return;
        }
        this.f33525b /= d10;
        this.f33528e.j(d10);
    }

    public void z() {
        this.f33524a = null;
        this.f33528e.clear();
        this.f33525b = 0.0f;
        this.f33529f = false;
    }

    public b(c cVar) {
        this.f33528e = new s.a(this, cVar);
    }
}
