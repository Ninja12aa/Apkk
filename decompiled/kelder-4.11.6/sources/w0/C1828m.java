package w0;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* renamed from: w0.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1828m {

    /* renamed from: a, reason: collision with root package name */
    public ViewParent f12358a;

    /* renamed from: b, reason: collision with root package name */
    public ViewParent f12359b;

    /* renamed from: c, reason: collision with root package name */
    public final ViewGroup f12360c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f12361d;

    /* renamed from: e, reason: collision with root package name */
    public int[] f12362e;

    public C1828m(ViewGroup viewGroup) {
        this.f12360c = viewGroup;
    }

    public final boolean a(float f6, float f7, boolean z2) {
        ViewParent e6;
        if (this.f12361d && (e6 = e(0)) != null) {
            try {
                return e6.onNestedFling(this.f12360c, f6, f7, z2);
            } catch (AbstractMethodError e7) {
                Log.e("ViewParentCompat", "ViewParent " + e6 + " does not implement interface method onNestedFling", e7);
            }
        }
        return false;
    }

    public final boolean b(float f6, float f7) {
        ViewParent e6;
        if (this.f12361d && (e6 = e(0)) != null) {
            try {
                return e6.onNestedPreFling(this.f12360c, f6, f7);
            } catch (AbstractMethodError e7) {
                Log.e("ViewParentCompat", "ViewParent " + e6 + " does not implement interface method onNestedPreFling", e7);
            }
        }
        return false;
    }

    public final boolean c(int i5, int i6, int i7, int[] iArr, int[] iArr2) {
        ViewParent e6;
        int i8;
        int i9;
        if (!this.f12361d || (e6 = e(i7)) == null) {
            return false;
        }
        if (i5 == 0 && i6 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        ViewGroup viewGroup = this.f12360c;
        if (iArr2 != null) {
            viewGroup.getLocationInWindow(iArr2);
            i8 = iArr2[0];
            i9 = iArr2[1];
        } else {
            i8 = 0;
            i9 = 0;
        }
        if (iArr == null) {
            if (this.f12362e == null) {
                this.f12362e = new int[2];
            }
            iArr = this.f12362e;
        }
        iArr[0] = 0;
        iArr[1] = 0;
        if (e6 instanceof InterfaceC1829n) {
            ((InterfaceC1829n) e6).e(i5, i6, i7, iArr);
        } else if (i7 == 0) {
            try {
                e6.onNestedPreScroll(viewGroup, i5, i6, iArr);
            } catch (AbstractMethodError e7) {
                Log.e("ViewParentCompat", "ViewParent " + e6 + " does not implement interface method onNestedPreScroll", e7);
            }
        }
        if (iArr2 != null) {
            viewGroup.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i8;
            iArr2[1] = iArr2[1] - i9;
        }
        return (iArr[0] == 0 && iArr[1] == 0) ? false : true;
    }

    public final boolean d(int i5, int i6, int i7, int i8, int[] iArr, int i9, int[] iArr2) {
        ViewParent e6;
        int i10;
        int i11;
        int[] iArr3;
        if (this.f12361d && (e6 = e(i9)) != null) {
            if (i5 != 0 || i6 != 0 || i7 != 0 || i8 != 0) {
                ViewGroup viewGroup = this.f12360c;
                if (iArr != null) {
                    viewGroup.getLocationInWindow(iArr);
                    i10 = iArr[0];
                    i11 = iArr[1];
                } else {
                    i10 = 0;
                    i11 = 0;
                }
                if (iArr2 == null) {
                    if (this.f12362e == null) {
                        this.f12362e = new int[2];
                    }
                    int[] iArr4 = this.f12362e;
                    iArr4[0] = 0;
                    iArr4[1] = 0;
                    iArr3 = iArr4;
                } else {
                    iArr3 = iArr2;
                }
                if (e6 instanceof InterfaceC1830o) {
                    ((InterfaceC1830o) e6).d(viewGroup, i5, i6, i7, i8, i9, iArr3);
                } else {
                    iArr3[0] = iArr3[0] + i7;
                    iArr3[1] = iArr3[1] + i8;
                    if (e6 instanceof InterfaceC1829n) {
                        ((InterfaceC1829n) e6).b(viewGroup, i5, i6, i7, i8, i9);
                    } else if (i9 == 0) {
                        try {
                            e6.onNestedScroll(viewGroup, i5, i6, i7, i8);
                        } catch (AbstractMethodError e7) {
                            Log.e("ViewParentCompat", "ViewParent " + e6 + " does not implement interface method onNestedScroll", e7);
                        }
                    }
                }
                if (iArr != null) {
                    viewGroup.getLocationInWindow(iArr);
                    iArr[0] = iArr[0] - i10;
                    iArr[1] = iArr[1] - i11;
                }
                return true;
            }
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
                return false;
            }
        }
        return false;
    }

    public final ViewParent e(int i5) {
        if (i5 == 0) {
            return this.f12358a;
        }
        if (i5 != 1) {
            return null;
        }
        return this.f12359b;
    }

    public final boolean f(int i5) {
        return e(i5) != null;
    }

    public final boolean g(int i5, int i6) {
        boolean onStartNestedScroll;
        if (!f(i6)) {
            if (this.f12361d) {
                View view = this.f12360c;
                View view2 = view;
                for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                    boolean z2 = parent instanceof InterfaceC1829n;
                    if (z2) {
                        onStartNestedScroll = ((InterfaceC1829n) parent).f(view2, view, i5, i6);
                    } else {
                        if (i6 == 0) {
                            try {
                                onStartNestedScroll = parent.onStartNestedScroll(view2, view, i5);
                            } catch (AbstractMethodError e6) {
                                Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onStartNestedScroll", e6);
                            }
                        }
                        onStartNestedScroll = false;
                    }
                    if (onStartNestedScroll) {
                        if (i6 == 0) {
                            this.f12358a = parent;
                        } else if (i6 == 1) {
                            this.f12359b = parent;
                        }
                        if (z2) {
                            ((InterfaceC1829n) parent).a(view2, view, i5, i6);
                        } else if (i6 == 0) {
                            try {
                                parent.onNestedScrollAccepted(view2, view, i5);
                            } catch (AbstractMethodError e7) {
                                Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onNestedScrollAccepted", e7);
                            }
                        }
                    } else {
                        if (parent instanceof View) {
                            view2 = parent;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final void h(int i5) {
        ViewParent e6 = e(i5);
        if (e6 != null) {
            boolean z2 = e6 instanceof InterfaceC1829n;
            ViewGroup viewGroup = this.f12360c;
            if (z2) {
                ((InterfaceC1829n) e6).c(viewGroup, i5);
            } else if (i5 == 0) {
                try {
                    e6.onStopNestedScroll(viewGroup);
                } catch (AbstractMethodError e7) {
                    Log.e("ViewParentCompat", "ViewParent " + e6 + " does not implement interface method onStopNestedScroll", e7);
                }
            }
            if (i5 == 0) {
                this.f12358a = null;
            } else {
                if (i5 != 1) {
                    return;
                }
                this.f12359b = null;
            }
        }
    }
}
