package E0;

import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: NestedScrollingChildHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ViewParent f1606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewParent f1607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f1608c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1609d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f1610e;

    public r(@NonNull View view) {
        this.f1608c = view;
    }

    public final boolean a(float f10, float f11, boolean z10) {
        ViewParent viewParentE;
        if (!this.f1609d || (viewParentE = e(0)) == null) {
            return false;
        }
        try {
            return S.a(viewParentE, this.f1608c, f10, f11, z10);
        } catch (AbstractMethodError e10) {
            Log.e("ViewParentCompat", "ViewParent " + viewParentE + " does not implement interface method onNestedFling", e10);
            return false;
        }
    }

    public final boolean b(float f10, float f11) {
        ViewParent viewParentE;
        if (!this.f1609d || (viewParentE = e(0)) == null) {
            return false;
        }
        try {
            return S.b(viewParentE, this.f1608c, f10, f11);
        } catch (AbstractMethodError e10) {
            Log.e("ViewParentCompat", "ViewParent " + viewParentE + " does not implement interface method onNestedPreFling", e10);
            return false;
        }
    }

    public final boolean c(int i10, int i11, int i12, int[] iArr, int[] iArr2) {
        ViewParent viewParentE;
        int i13;
        int i14;
        int[] iArr3;
        if (!this.f1609d || (viewParentE = e(i12)) == null) {
            return false;
        }
        if (i10 == 0 && i11 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        View view = this.f1608c;
        if (iArr2 != null) {
            view.getLocationInWindow(iArr2);
            i13 = iArr2[0];
            i14 = iArr2[1];
        } else {
            i13 = 0;
            i14 = 0;
        }
        if (iArr == null) {
            if (this.f1610e == null) {
                this.f1610e = new int[2];
            }
            iArr3 = this.f1610e;
        } else {
            iArr3 = iArr;
        }
        iArr3[0] = 0;
        iArr3[1] = 0;
        boolean z10 = viewParentE instanceof InterfaceC0597s;
        View view2 = this.f1608c;
        if (z10) {
            ((InterfaceC0597s) viewParentE).o(view2, i10, i11, iArr3, i12);
        } else if (i12 == 0) {
            try {
                S.c(viewParentE, view2, i10, i11, iArr3);
            } catch (AbstractMethodError e10) {
                Log.e("ViewParentCompat", "ViewParent " + viewParentE + " does not implement interface method onNestedPreScroll", e10);
            }
        }
        if (iArr2 != null) {
            view.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i13;
            iArr2[1] = iArr2[1] - i14;
        }
        return (iArr3[0] == 0 && iArr3[1] == 0) ? false : true;
    }

    public final boolean d(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        ViewParent viewParentE;
        int i15;
        int i16;
        int[] iArr3;
        if (!this.f1609d || (viewParentE = e(i14)) == null) {
            return false;
        }
        if (i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        View view = this.f1608c;
        if (iArr != null) {
            view.getLocationInWindow(iArr);
            i15 = iArr[0];
            i16 = iArr[1];
        } else {
            i15 = 0;
            i16 = 0;
        }
        if (iArr2 == null) {
            if (this.f1610e == null) {
                this.f1610e = new int[2];
            }
            int[] iArr4 = this.f1610e;
            iArr4[0] = 0;
            iArr4[1] = 0;
            iArr3 = iArr4;
        } else {
            iArr3 = iArr2;
        }
        boolean z10 = viewParentE instanceof InterfaceC0598t;
        View view2 = this.f1608c;
        if (z10) {
            ((InterfaceC0598t) viewParentE).k(view2, i10, i11, i12, i13, i14, iArr3);
        } else {
            iArr3[0] = iArr3[0] + i12;
            iArr3[1] = iArr3[1] + i13;
            if (viewParentE instanceof InterfaceC0597s) {
                ((InterfaceC0597s) viewParentE).l(view2, i10, i11, i12, i13, i14);
            } else if (i14 == 0) {
                try {
                    S.d(viewParentE, view2, i10, i11, i12, i13);
                } catch (AbstractMethodError e10) {
                    Log.e("ViewParentCompat", "ViewParent " + viewParentE + " does not implement interface method onNestedScroll", e10);
                }
            }
        }
        if (iArr != null) {
            view.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i15;
            iArr[1] = iArr[1] - i16;
        }
        return true;
    }

    public final ViewParent e(int i10) {
        if (i10 == 0) {
            return this.f1606a;
        }
        if (i10 != 1) {
            return null;
        }
        return this.f1607b;
    }

    public final boolean f(int i10) {
        return e(i10) != null;
    }

    public final boolean g(int i10, int i11) {
        boolean zF;
        if (f(i11)) {
            return true;
        }
        if (this.f1609d) {
            View view = this.f1608c;
            View view2 = view;
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                boolean z10 = parent instanceof InterfaceC0597s;
                if (z10) {
                    zF = ((InterfaceC0597s) parent).m(view2, view, i10, i11);
                } else if (i11 == 0) {
                    try {
                        zF = S.f(parent, view2, view, i10);
                    } catch (AbstractMethodError e10) {
                        Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onStartNestedScroll", e10);
                        zF = false;
                    }
                } else {
                    zF = false;
                }
                if (zF) {
                    if (i11 == 0) {
                        this.f1606a = parent;
                    } else if (i11 == 1) {
                        this.f1607b = parent;
                    }
                    if (z10) {
                        ((InterfaceC0597s) parent).n(view2, view, i10, i11);
                    } else if (i11 == 0) {
                        try {
                            S.e(parent, view2, view, i10);
                        } catch (AbstractMethodError e11) {
                            Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onNestedScrollAccepted", e11);
                        }
                    }
                    return true;
                }
                if (parent instanceof View) {
                    view2 = parent;
                }
            }
        }
        return false;
    }

    public final void h(int i10) {
        ViewParent viewParentE = e(i10);
        if (viewParentE != null) {
            boolean z10 = viewParentE instanceof InterfaceC0597s;
            View view = this.f1608c;
            if (z10) {
                ((InterfaceC0597s) viewParentE).j(i10, view);
            } else if (i10 == 0) {
                try {
                    S.g(viewParentE, view);
                } catch (AbstractMethodError e10) {
                    Log.e("ViewParentCompat", "ViewParent " + viewParentE + " does not implement interface method onStopNestedScroll", e10);
                }
            }
            if (i10 == 0) {
                this.f1606a = null;
            } else {
                if (i10 != 1) {
                    return;
                }
                this.f1607b = null;
            }
        }
    }
}
