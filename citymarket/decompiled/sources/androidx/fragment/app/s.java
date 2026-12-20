package androidx.fragment.app;

import android.os.Parcelable;
import android.view.ViewGroup;
import androidx.lifecycle.i;

/* loaded from: classes.dex */
public abstract class s extends androidx.viewpager.widget.a {

    /* renamed from: c, reason: collision with root package name */
    private final n f3689c;

    /* renamed from: d, reason: collision with root package name */
    private final int f3690d;

    /* renamed from: e, reason: collision with root package name */
    private w f3691e;

    /* renamed from: f, reason: collision with root package name */
    private Fragment f3692f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f3693g;

    public s(n nVar) {
        this(nVar, 0);
    }

    private static String y(int i10, long j10) {
        return "android:switcher:" + i10 + ":" + j10;
    }

    @Override // androidx.viewpager.widget.a
    public void c(ViewGroup viewGroup, int i10, Object obj) {
        Fragment fragment = (Fragment) obj;
        if (this.f3691e == null) {
            this.f3691e = this.f3689c.m();
        }
        this.f3691e.l(fragment);
        if (fragment.equals(this.f3692f)) {
            this.f3692f = null;
        }
    }

    @Override // androidx.viewpager.widget.a
    public void e(ViewGroup viewGroup) {
        w wVar = this.f3691e;
        if (wVar != null) {
            if (!this.f3693g) {
                try {
                    this.f3693g = true;
                    wVar.k();
                } finally {
                    this.f3693g = false;
                }
            }
            this.f3691e = null;
        }
    }

    @Override // androidx.viewpager.widget.a
    public Object k(ViewGroup viewGroup, int i10) {
        if (this.f3691e == null) {
            this.f3691e = this.f3689c.m();
        }
        long x10 = x(i10);
        Fragment i02 = this.f3689c.i0(y(viewGroup.getId(), x10));
        if (i02 != null) {
            this.f3691e.g(i02);
        } else {
            i02 = w(i10);
            this.f3691e.c(viewGroup.getId(), i02, y(viewGroup.getId(), x10));
        }
        if (i02 != this.f3692f) {
            i02.setMenuVisibility(false);
            if (this.f3690d == 1) {
                this.f3691e.t(i02, i.b.STARTED);
            } else {
                i02.setUserVisibleHint(false);
            }
        }
        return i02;
    }

    @Override // androidx.viewpager.widget.a
    public void o(Parcelable parcelable, ClassLoader classLoader) {
    }

    @Override // androidx.viewpager.widget.a
    public Parcelable p() {
        return null;
    }

    @Override // androidx.viewpager.widget.a
    public void r(ViewGroup viewGroup, int i10, Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.f3692f;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
                if (this.f3690d == 1) {
                    if (this.f3691e == null) {
                        this.f3691e = this.f3689c.m();
                    }
                    this.f3691e.t(this.f3692f, i.b.STARTED);
                } else {
                    this.f3692f.setUserVisibleHint(false);
                }
            }
            fragment.setMenuVisibility(true);
            if (this.f3690d == 1) {
                if (this.f3691e == null) {
                    this.f3691e = this.f3689c.m();
                }
                this.f3691e.t(fragment, i.b.RESUMED);
            } else {
                fragment.setUserVisibleHint(true);
            }
            this.f3692f = fragment;
        }
    }

    @Override // androidx.viewpager.widget.a
    public void u(ViewGroup viewGroup) {
        if (viewGroup.getId() != -1) {
            return;
        }
        throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
    }

    public abstract Fragment w(int i10);

    public abstract long x(int i10);

    public s(n nVar, int i10) {
        this.f3691e = null;
        this.f3692f = null;
        this.f3689c = nVar;
        this.f3690d = i10;
    }
}
