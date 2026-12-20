package s4;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.Window;
import androidx.appcompat.app.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k3.d0;
import k3.v;
import u3.g0;
import x2.h1;

/* loaded from: classes.dex */
public abstract class a extends z implements d5.a, m {

    /* renamed from: b, reason: collision with root package name */
    private d5.b f33696b;

    /* renamed from: c, reason: collision with root package name */
    private d0 f33697c;

    /* renamed from: a, reason: collision with root package name */
    private final ArrayList f33695a = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    private boolean f33698d = false;

    private void H() {
        Drawable background;
        p3.j x10 = x();
        if (x10 == null || x10.E1() <= 0 || (background = getDialog().getWindow().getDecorView().getBackground()) == null) {
            return;
        }
        background.setAlpha(0);
    }

    private n v() {
        if (this instanceof n) {
            return (n) this;
        }
        return null;
    }

    private v w() {
        n v10 = v();
        if (v10 != null) {
            return v10.O();
        }
        return null;
    }

    private p3.j x() {
        n v10 = v();
        if (v10 == null || v10.O() == null || v10.O().r() == null) {
            return null;
        }
        return v10.O().r().getThemeClass();
    }

    public abstract void A(t tVar);

    public void B(e3.a aVar, d5.b bVar, boolean z10) {
        if (getActivity() == null) {
            this.f33695a.add(aVar);
            return;
        }
        if (!d5.e.k(aVar.getName())) {
            s();
        }
        h1 p10 = p();
        p10.o(bVar);
        ((com.genexus.android.core.activities.z) getActivity()).n().c(p10, aVar, m(), z10);
    }

    public abstract void C(t tVar);

    public void E(boolean z10) {
        this.f33698d = z10;
    }

    public void F(d0 d0Var) {
        this.f33697c = d0Var;
    }

    public void G(d5.b bVar) {
        this.f33696b = bVar;
    }

    public abstract void L(boolean z10);

    @Override // d5.a
    public void a(e3.a aVar, d5.b bVar) {
        B(aVar, bVar, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (this.f33695a.size() != 0) {
            ArrayList arrayList = new ArrayList(this.f33695a);
            this.f33695a.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                B((e3.a) it.next(), null, false);
            }
        }
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        if (getDialog() == null) {
            return;
        }
        if (this.f33696b != null) {
            getDialog().setCanceledOnTouchOutside(true);
        } else {
            getDialog().setCanceledOnTouchOutside(false);
            H();
        }
        if (this.f33697c != null) {
            int f10 = g0.f34458c.f(16) * 2;
            int c10 = this.f33697c.c() + f10;
            int a10 = this.f33697c.a() + f10;
            v w10 = w();
            if (w10 == null || !(p3.e.g(w10) || p3.e.h(w10))) {
                window = getDialog().getWindow();
            } else {
                window = getDialog().getWindow();
                a10 = -1;
            }
            window.setLayout(c10, a10);
        }
    }

    public abstract h1 p();

    public void s() {
        d3.f fVar = getDialog() != null ? (d3.f) n5.d.a(d3.f.class, getDialog().getCurrentFocus()) : null;
        if (fVar == null && getActivity() != null) {
            fVar = (d3.f) n5.d.a(d3.f.class, getActivity().getCurrentFocus());
        }
        if (fVar != null) {
            fVar.F();
        }
    }

    public abstract List t();

    protected d0 u() {
        return this.f33697c;
    }

    public abstract String y();

    public boolean z() {
        return this.f33698d;
    }
}
