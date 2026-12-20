package com.genexus.android.layout;

import e3.q0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k3.f0;

/* loaded from: classes.dex */
public class a0 implements k3.s {

    /* renamed from: a, reason: collision with root package name */
    private ArrayList f7682a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private boolean f7683b = false;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private k3.l f7684a;

        /* renamed from: b, reason: collision with root package name */
        private q0 f7685b;

        /* renamed from: c, reason: collision with root package name */
        private f0 f7686c;

        private a(q0 q0Var) {
            this.f7685b = q0Var;
        }

        public static List a(List list) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new a((q0) it.next()));
            }
            return arrayList;
        }

        private boolean g() {
            return this.f7686c != null && c().equals("Inline");
        }

        public String b() {
            return g() ? this.f7686c.getCaption() : this.f7685b.getCaption();
        }

        public String c() {
            k3.l lVar = this.f7684a;
            return lVar != null ? lVar.P1() : "Inline";
        }

        public String d() {
            return g() ? this.f7686c.k0() : this.f7685b.k0();
        }

        public String e() {
            return g() ? this.f7686c.N1() : this.f7685b.Y0();
        }

        public q0 f() {
            return this.f7685b;
        }

        public a(k3.l lVar) {
            this.f7684a = lVar;
            q0 q0Var = (q0) n5.d.a(q0.class, lVar.M1());
            this.f7685b = q0Var;
            if (q0Var == null) {
                throw new IllegalArgumentException("Content is not associated to a section.");
            }
            f0 f0Var = (f0) lVar.O0(f0.class);
            if (f0Var != null) {
                this.f7686c = f0Var;
            }
        }
    }

    private List e(String str) {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f7682a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (str.equals(aVar.c())) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    @Override // k3.s
    public void a(k3.w wVar) {
    }

    @Override // k3.s
    public void b(k3.w wVar) {
    }

    @Override // k3.s
    public void c(k3.w wVar) {
        if (wVar.getType().equalsIgnoreCase("OneContent")) {
            k3.l lVar = (k3.l) wVar;
            if (lVar.M1() instanceof q0) {
                this.f7682a.add(new a(lVar));
            }
        }
        if (wVar.getType().equalsIgnoreCase("AllContent")) {
            this.f7683b = true;
        }
    }

    public List d() {
        return e("Inline");
    }

    public boolean f() {
        return !this.f7682a.isEmpty();
    }
}
