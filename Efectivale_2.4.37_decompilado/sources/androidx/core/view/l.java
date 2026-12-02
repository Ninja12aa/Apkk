package androidx.core.view;

import android.view.View;
import android.view.ViewParent;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    private ViewParent f3040a;

    /* renamed from: b, reason: collision with root package name */
    private ViewParent f3041b;

    /* renamed from: c, reason: collision with root package name */
    private final View f3042c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f3043d;

    /* renamed from: e, reason: collision with root package name */
    private int[] f3044e;

    public l(View view) {
        this.f3042c = view;
    }

    private boolean g(int i6, int i7, int i8, int i9, int[] iArr, int i10, int[] iArr2) {
        ViewParent h6;
        int i11;
        int i12;
        int[] iArr3;
        if (!l() || (h6 = h(i10)) == null) {
            return false;
        }
        if (i6 == 0 && i7 == 0 && i8 == 0 && i9 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        if (iArr != null) {
            this.f3042c.getLocationInWindow(iArr);
            i11 = iArr[0];
            i12 = iArr[1];
        } else {
            i11 = 0;
            i12 = 0;
        }
        if (iArr2 == null) {
            int[] i13 = i();
            i13[0] = 0;
            i13[1] = 0;
            iArr3 = i13;
        } else {
            iArr3 = iArr2;
        }
        s.d(h6, this.f3042c, i6, i7, i8, i9, i10, iArr3);
        if (iArr != null) {
            this.f3042c.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i11;
            iArr[1] = iArr[1] - i12;
        }
        return true;
    }

    private ViewParent h(int i6) {
        if (i6 != 0) {
            if (i6 != 1) {
                return null;
            }
            return this.f3041b;
        }
        return this.f3040a;
    }

    private int[] i() {
        if (this.f3044e == null) {
            this.f3044e = new int[2];
        }
        return this.f3044e;
    }

    private void n(int i6, ViewParent viewParent) {
        if (i6 != 0) {
            if (i6 != 1) {
                return;
            }
            this.f3041b = viewParent;
            return;
        }
        this.f3040a = viewParent;
    }

    public boolean a(float f6, float f7, boolean z6) {
        ViewParent h6;
        if (!l() || (h6 = h(0)) == null) {
            return false;
        }
        return s.a(h6, this.f3042c, f6, f7, z6);
    }

    public boolean b(float f6, float f7) {
        ViewParent h6;
        if (!l() || (h6 = h(0)) == null) {
            return false;
        }
        return s.b(h6, this.f3042c, f6, f7);
    }

    public boolean c(int i6, int i7, int[] iArr, int[] iArr2) {
        return d(i6, i7, iArr, iArr2, 0);
    }

    public boolean d(int i6, int i7, int[] iArr, int[] iArr2, int i8) {
        ViewParent h6;
        int i9;
        int i10;
        if (!l() || (h6 = h(i8)) == null) {
            return false;
        }
        if (i6 == 0 && i7 == 0) {
            if (iArr2 != null) {
                iArr2[0] = 0;
                iArr2[1] = 0;
            }
            return false;
        }
        if (iArr2 != null) {
            this.f3042c.getLocationInWindow(iArr2);
            i9 = iArr2[0];
            i10 = iArr2[1];
        } else {
            i9 = 0;
            i10 = 0;
        }
        if (iArr == null) {
            iArr = i();
        }
        int[] iArr3 = iArr;
        iArr3[0] = 0;
        iArr3[1] = 0;
        s.c(h6, this.f3042c, i6, i7, iArr3, i8);
        if (iArr2 != null) {
            this.f3042c.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i9;
            iArr2[1] = iArr2[1] - i10;
        }
        if (iArr3[0] == 0 && iArr3[1] == 0) {
            return false;
        }
        return true;
    }

    public void e(int i6, int i7, int i8, int i9, int[] iArr, int i10, int[] iArr2) {
        g(i6, i7, i8, i9, iArr, i10, iArr2);
    }

    public boolean f(int i6, int i7, int i8, int i9, int[] iArr) {
        return g(i6, i7, i8, i9, iArr, 0, null);
    }

    public boolean j() {
        return k(0);
    }

    public boolean k(int i6) {
        if (h(i6) != null) {
            return true;
        }
        return false;
    }

    public boolean l() {
        return this.f3043d;
    }

    public void m(boolean z6) {
        if (this.f3043d) {
            ViewCompat.J0(this.f3042c);
        }
        this.f3043d = z6;
    }

    public boolean o(int i6) {
        return p(i6, 0);
    }

    public boolean p(int i6, int i7) {
        if (k(i7)) {
            return true;
        }
        if (l()) {
            View view = this.f3042c;
            for (ViewParent parent = this.f3042c.getParent(); parent != null; parent = parent.getParent()) {
                if (s.f(parent, view, this.f3042c, i6, i7)) {
                    n(i7, parent);
                    s.e(parent, view, this.f3042c, i6, i7);
                    return true;
                }
                if (parent instanceof View) {
                    view = (View) parent;
                }
            }
            return false;
        }
        return false;
    }

    public void q() {
        r(0);
    }

    public void r(int i6) {
        ViewParent h6 = h(i6);
        if (h6 != null) {
            s.g(h6, this.f3042c, i6);
            n(i6, null);
        }
    }
}
