package N1;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;

/* renamed from: N1.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0147h extends F {

    /* renamed from: s, reason: collision with root package name */
    public static TimeInterpolator f4581s;

    /* renamed from: g, reason: collision with root package name */
    public boolean f4582g;

    /* renamed from: h, reason: collision with root package name */
    public ArrayList f4583h;

    /* renamed from: i, reason: collision with root package name */
    public ArrayList f4584i;

    /* renamed from: j, reason: collision with root package name */
    public ArrayList f4585j;

    /* renamed from: k, reason: collision with root package name */
    public ArrayList f4586k;
    public ArrayList l;
    public ArrayList m;

    /* renamed from: n, reason: collision with root package name */
    public ArrayList f4587n;

    /* renamed from: o, reason: collision with root package name */
    public ArrayList f4588o;

    /* renamed from: p, reason: collision with root package name */
    public ArrayList f4589p;

    /* renamed from: q, reason: collision with root package name */
    public ArrayList f4590q;

    /* renamed from: r, reason: collision with root package name */
    public ArrayList f4591r;

    public static void h(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((X) arrayList.get(size)).f4492a.animate().cancel();
        }
    }

    @Override // N1.F
    public final boolean a(X x8, X x9, D0.j jVar, D0.j jVar2) {
        int i9;
        int i10;
        int i11 = jVar.f1282b;
        int i12 = jVar.f1283c;
        if (x9.o()) {
            int i13 = jVar.f1282b;
            i10 = jVar.f1283c;
            i9 = i13;
        } else {
            i9 = jVar2.f1282b;
            i10 = jVar2.f1283c;
        }
        if (x8 == x9) {
            return g(x8, i11, i12, i9, i10);
        }
        View view = x8.f4492a;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        l(x8);
        view.setTranslationX(translationX);
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        l(x9);
        float f9 = -((int) ((i9 - i11) - translationX));
        View view2 = x9.f4492a;
        view2.setTranslationX(f9);
        view2.setTranslationY(-((int) ((i10 - i12) - translationY)));
        view2.setAlpha(0.0f);
        ArrayList arrayList = this.f4586k;
        C0145f c0145f = new C0145f();
        c0145f.f4558a = x8;
        c0145f.f4559b = x9;
        c0145f.f4560c = i11;
        c0145f.f4561d = i12;
        c0145f.f4562e = i9;
        c0145f.f4563f = i10;
        arrayList.add(c0145f);
        return true;
    }

    @Override // N1.F
    public final void d(X x8) {
        View view = x8.f4492a;
        view.animate().cancel();
        ArrayList arrayList = this.f4585j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((C0146g) arrayList.get(size)).f4570a == x8) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                c(x8);
                arrayList.remove(size);
            }
        }
        j(this.f4586k, x8);
        if (this.f4583h.remove(x8)) {
            view.setAlpha(1.0f);
            c(x8);
        }
        if (this.f4584i.remove(x8)) {
            view.setAlpha(1.0f);
            c(x8);
        }
        ArrayList arrayList2 = this.f4587n;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            j(arrayList3, x8);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList arrayList4 = this.m;
        for (int size3 = arrayList4.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList5 = (ArrayList) arrayList4.get(size3);
            int size4 = arrayList5.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                }
                if (((C0146g) arrayList5.get(size4)).f4570a == x8) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    c(x8);
                    arrayList5.remove(size4);
                    if (arrayList5.isEmpty()) {
                        arrayList4.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        ArrayList arrayList6 = this.l;
        for (int size5 = arrayList6.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size5);
            if (arrayList7.remove(x8)) {
                view.setAlpha(1.0f);
                c(x8);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.f4590q.remove(x8);
        this.f4588o.remove(x8);
        this.f4591r.remove(x8);
        this.f4589p.remove(x8);
        i();
    }

    @Override // N1.F
    public final void e() {
        ArrayList arrayList = this.f4585j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            C0146g c0146g = (C0146g) arrayList.get(size);
            View view = c0146g.f4570a.f4492a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            c(c0146g.f4570a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.f4583h;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            c((X) arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.f4584i;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            X x8 = (X) arrayList3.get(size3);
            x8.f4492a.setAlpha(1.0f);
            c(x8);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.f4586k;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            C0145f c0145f = (C0145f) arrayList4.get(size4);
            X x9 = c0145f.f4558a;
            if (x9 != null) {
                k(c0145f, x9);
            }
            X x10 = c0145f.f4559b;
            if (x10 != null) {
                k(c0145f, x10);
            }
        }
        arrayList4.clear();
        if (f()) {
            ArrayList arrayList5 = this.m;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
                for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                    C0146g c0146g2 = (C0146g) arrayList6.get(size6);
                    View view2 = c0146g2.f4570a.f4492a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    c(c0146g2.f4570a);
                    arrayList6.remove(size6);
                    if (arrayList6.isEmpty()) {
                        arrayList5.remove(arrayList6);
                    }
                }
            }
            ArrayList arrayList7 = this.l;
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList8 = (ArrayList) arrayList7.get(size7);
                for (int size8 = arrayList8.size() - 1; size8 >= 0; size8--) {
                    X x11 = (X) arrayList8.get(size8);
                    x11.f4492a.setAlpha(1.0f);
                    c(x11);
                    arrayList8.remove(size8);
                    if (arrayList8.isEmpty()) {
                        arrayList7.remove(arrayList8);
                    }
                }
            }
            ArrayList arrayList9 = this.f4587n;
            for (int size9 = arrayList9.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList9.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    C0145f c0145f2 = (C0145f) arrayList10.get(size10);
                    X x12 = c0145f2.f4558a;
                    if (x12 != null) {
                        k(c0145f2, x12);
                    }
                    X x13 = c0145f2.f4559b;
                    if (x13 != null) {
                        k(c0145f2, x13);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList9.remove(arrayList10);
                    }
                }
            }
            h(this.f4590q);
            h(this.f4589p);
            h(this.f4588o);
            h(this.f4591r);
            ArrayList arrayList11 = this.f4424b;
            if (arrayList11.size() > 0) {
                arrayList11.get(0).getClass();
                throw new ClassCastException();
            }
            arrayList11.clear();
        }
    }

    @Override // N1.F
    public final boolean f() {
        return (this.f4584i.isEmpty() && this.f4586k.isEmpty() && this.f4585j.isEmpty() && this.f4583h.isEmpty() && this.f4589p.isEmpty() && this.f4590q.isEmpty() && this.f4588o.isEmpty() && this.f4591r.isEmpty() && this.m.isEmpty() && this.l.isEmpty() && this.f4587n.isEmpty()) ? false : true;
    }

    public final boolean g(X x8, int i9, int i10, int i11, int i12) {
        View view = x8.f4492a;
        int translationX = i9 + ((int) view.getTranslationX());
        int translationY = i10 + ((int) x8.f4492a.getTranslationY());
        l(x8);
        int i13 = i11 - translationX;
        int i14 = i12 - translationY;
        if (i13 == 0 && i14 == 0) {
            c(x8);
            return false;
        }
        if (i13 != 0) {
            view.setTranslationX(-i13);
        }
        if (i14 != 0) {
            view.setTranslationY(-i14);
        }
        ArrayList arrayList = this.f4585j;
        C0146g c0146g = new C0146g();
        c0146g.f4570a = x8;
        c0146g.f4571b = translationX;
        c0146g.f4572c = translationY;
        c0146g.f4573d = i11;
        c0146g.f4574e = i12;
        arrayList.add(c0146g);
        return true;
    }

    public final void i() {
        if (f()) {
            return;
        }
        ArrayList arrayList = this.f4424b;
        if (arrayList.size() <= 0) {
            arrayList.clear();
        } else {
            arrayList.get(0).getClass();
            throw new ClassCastException();
        }
    }

    public final void j(ArrayList arrayList, X x8) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C0145f c0145f = (C0145f) arrayList.get(size);
            if (k(c0145f, x8) && c0145f.f4558a == null && c0145f.f4559b == null) {
                arrayList.remove(c0145f);
            }
        }
    }

    public final boolean k(C0145f c0145f, X x8) {
        if (c0145f.f4559b == x8) {
            c0145f.f4559b = null;
        } else {
            if (c0145f.f4558a != x8) {
                return false;
            }
            c0145f.f4558a = null;
        }
        x8.f4492a.setAlpha(1.0f);
        View view = x8.f4492a;
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        c(x8);
        return true;
    }

    public final void l(X x8) {
        if (f4581s == null) {
            f4581s = new ValueAnimator().getInterpolator();
        }
        x8.f4492a.animate().setInterpolator(f4581s);
        d(x8);
    }
}
