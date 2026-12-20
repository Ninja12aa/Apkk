package e3;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class j0 extends h {

    /* renamed from: q, reason: collision with root package name */
    private String f27140q;

    /* renamed from: r, reason: collision with root package name */
    private j0 f27141r;

    /* renamed from: s, reason: collision with root package name */
    public List f27142s;

    /* renamed from: t, reason: collision with root package name */
    public List f27143t;

    /* renamed from: u, reason: collision with root package name */
    private List f27144u;

    /* renamed from: v, reason: collision with root package name */
    private String f27145v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f27146w;

    /* renamed from: x, reason: collision with root package name */
    private t0 f27147x;

    public j0(g0 g0Var) {
        super(g0Var);
        this.f27140q = "";
        this.f27142s = new ArrayList();
        this.f27143t = new ArrayList();
    }

    public t0 i() {
        return this.f27147x;
    }

    public h k1(String str) {
        q3.c cVar;
        for (int i10 = 0; i10 < this.f27142s.size(); i10++) {
            h hVar = (h) this.f27142s.get(i10);
            if (hVar.getName().equalsIgnoreCase(str)) {
                return hVar;
            }
        }
        for (int i11 = 0; i11 < this.f27143t.size(); i11++) {
            h k12 = ((j0) this.f27143t.get(i11)).k1(str);
            if (k12 != null) {
                return k12;
            }
        }
        int indexOf = str.indexOf(".");
        if (indexOf == -1) {
            return null;
        }
        String substring = str.substring(0, indexOf);
        String substring2 = str.substring(indexOf + 1, str.length());
        h k13 = k1(substring);
        if (k13 == null || (cVar = (q3.c) k13.a1(q3.c.class)) == null) {
            return null;
        }
        return cVar.h(substring2);
    }

    public List l1() {
        return this.f27142s;
    }

    public String m1() {
        return this.f27145v;
    }

    public h n1() {
        for (int i10 = 0; i10 < this.f27142s.size(); i10++) {
            h hVar = (h) this.f27142s.get(i10);
            if (hVar.b1()) {
                return hVar;
            }
        }
        return null;
    }

    public List o1() {
        if (this.f27144u == null) {
            this.f27144u = new ArrayList();
            for (int i10 = 0; i10 < this.f27142s.size(); i10++) {
                h hVar = (h) this.f27142s.get(i10);
                if (hVar.c1()) {
                    this.f27144u.add(hVar);
                }
            }
        }
        return this.f27144u;
    }

    public j0 p1(String str) {
        String str2;
        if (this.f27141r == null && d() && (str2 = this.f27145v) != null && str2.equalsIgnoreCase(str)) {
            return this;
        }
        for (j0 j0Var : this.f27143t) {
            String name = j0Var.getName();
            String m12 = j0Var.m1();
            if (name.equalsIgnoreCase(str) || (u3.g0.f34473r.i(m12) && m12.equalsIgnoreCase(str))) {
                return j0Var;
            }
        }
        return null;
    }

    public boolean q1() {
        return this.f27146w;
    }

    public j0 r1() {
        return this.f27141r;
    }

    public void s1(j0 j0Var) {
        ArrayList arrayList = new ArrayList();
        for (h hVar : j0Var.f27142s) {
            h k12 = k1(hVar.getName());
            if (k12 != null) {
                k12.f1(hVar);
            } else {
                k12 = hVar.P0();
            }
            arrayList.add(k12);
        }
        for (h hVar2 : this.f27142s) {
            if (!arrayList.contains(hVar2)) {
                arrayList.add(hVar2);
            }
        }
        this.f27142s = arrayList;
        this.f27143t = j0Var.f27143t;
    }

    public void t1(String str) {
        this.f27145v = str;
    }

    public void u1(String str) {
        this.f27140q = str;
    }

    public void v1(boolean z10) {
        this.f27146w = z10;
    }

    public void w1(j0 j0Var) {
        this.f27141r = j0Var;
    }

    public void x1(t0 t0Var) {
        this.f27147x = t0Var;
    }
}
