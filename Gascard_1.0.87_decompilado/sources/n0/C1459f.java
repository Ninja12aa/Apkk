package n0;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: n0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1459f {

    /* renamed from: a, reason: collision with root package name */
    public ViewParent f12079a;

    /* renamed from: b, reason: collision with root package name */
    public ViewParent f12080b;

    /* renamed from: c, reason: collision with root package name */
    public final ViewGroup f12081c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f12082d;

    /* renamed from: e, reason: collision with root package name */
    public int[] f12083e;

    public C1459f(ViewGroup viewGroup) {
        this.f12081c = viewGroup;
    }

    public final boolean a(float f2, float f6, boolean z3) {
        ViewParent e5;
        if (this.f12082d && (e5 = e(0)) != null) {
            try {
                return e5.onNestedFling(this.f12081c, f2, f6, z3);
            } catch (AbstractMethodError e6) {
                Log.e("ViewParentCompat", "ViewParent " + e5 + " does not implement interface method onNestedFling", e6);
            }
        }
        return false;
    }

    public final boolean b(float f2, float f6) {
        ViewParent e5;
        if (this.f12082d && (e5 = e(0)) != null) {
            try {
                return e5.onNestedPreFling(this.f12081c, f2, f6);
            } catch (AbstractMethodError e6) {
                Log.e("ViewParentCompat", "ViewParent " + e5 + " does not implement interface method onNestedPreFling", e6);
            }
        }
        return false;
    }

    public final boolean c(int i6, int i7, int i8, int[] iArr, int[] iArr2) {
        ViewParent e5;
        int i9;
        int i10;
        if (!this.f12082d || (e5 = e(i8)) == null) {
            return false;
        }
        if (i6 == 0 && i7 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        ViewGroup viewGroup = this.f12081c;
        if (iArr2 != null) {
            viewGroup.getLocationInWindow(iArr2);
            i9 = iArr2[0];
            i10 = iArr2[1];
        } else {
            i9 = 0;
            i10 = 0;
        }
        if (iArr == null) {
            if (this.f12083e == null) {
                this.f12083e = new int[2];
            }
            iArr = this.f12083e;
        }
        iArr[0] = 0;
        iArr[1] = 0;
        if (e5 instanceof InterfaceC1460g) {
            ((InterfaceC1460g) e5).e(i6, i7, i8, iArr);
        } else if (i8 == 0) {
            try {
                e5.onNestedPreScroll(viewGroup, i6, i7, iArr);
            } catch (AbstractMethodError e6) {
                Log.e("ViewParentCompat", "ViewParent " + e5 + " does not implement interface method onNestedPreScroll", e6);
            }
        }
        if (iArr2 != null) {
            viewGroup.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i9;
            iArr2[1] = iArr2[1] - i10;
        }
        if (iArr[0] == 0 && iArr[1] == 0) {
            return false;
        }
        return true;
    }

    public final boolean d(int i6, int i7, int i8, int i9, int[] iArr, int i10, int[] iArr2) {
        ViewParent e5;
        int i11;
        int i12;
        int[] iArr3;
        if (this.f12082d && (e5 = e(i10)) != null) {
            if (i6 == 0 && i7 == 0 && i8 == 0 && i9 == 0) {
                if (iArr != null) {
                    iArr[0] = 0;
                    iArr[1] = 0;
                    return false;
                }
            } else {
                ViewGroup viewGroup = this.f12081c;
                if (iArr != null) {
                    viewGroup.getLocationInWindow(iArr);
                    i11 = iArr[0];
                    i12 = iArr[1];
                } else {
                    i11 = 0;
                    i12 = 0;
                }
                if (iArr2 == null) {
                    if (this.f12083e == null) {
                        this.f12083e = new int[2];
                    }
                    int[] iArr4 = this.f12083e;
                    iArr4[0] = 0;
                    iArr4[1] = 0;
                    iArr3 = iArr4;
                } else {
                    iArr3 = iArr2;
                }
                if (e5 instanceof InterfaceC1461h) {
                    ((InterfaceC1461h) e5).d(viewGroup, i6, i7, i8, i9, i10, iArr3);
                } else {
                    iArr3[0] = iArr3[0] + i8;
                    iArr3[1] = iArr3[1] + i9;
                    if (e5 instanceof InterfaceC1460g) {
                        ((InterfaceC1460g) e5).b(viewGroup, i6, i7, i8, i9, i10);
                    } else if (i10 == 0) {
                        try {
                            e5.onNestedScroll(viewGroup, i6, i7, i8, i9);
                        } catch (AbstractMethodError e6) {
                            Log.e("ViewParentCompat", "ViewParent " + e5 + " does not implement interface method onNestedScroll", e6);
                        }
                    }
                }
                if (iArr != null) {
                    viewGroup.getLocationInWindow(iArr);
                    iArr[0] = iArr[0] - i11;
                    iArr[1] = iArr[1] - i12;
                }
                return true;
            }
        }
        return false;
    }

    public final ViewParent e(int i6) {
        if (i6 != 0) {
            if (i6 != 1) {
                return null;
            }
            return this.f12080b;
        }
        return this.f12079a;
    }

    public final boolean f(int i6) {
        if (e(i6) != null) {
            return true;
        }
        return false;
    }

    public final boolean g(int i6, int i7) {
        boolean onStartNestedScroll;
        if (!f(i7)) {
            if (this.f12082d) {
                View view = this.f12081c;
                View view2 = view;
                for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                    boolean z3 = parent instanceof InterfaceC1460g;
                    if (z3) {
                        onStartNestedScroll = ((InterfaceC1460g) parent).f(view2, view, i6, i7);
                    } else {
                        if (i7 == 0) {
                            try {
                                onStartNestedScroll = parent.onStartNestedScroll(view2, view, i6);
                            } catch (AbstractMethodError e5) {
                                Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onStartNestedScroll", e5);
                            }
                        }
                        onStartNestedScroll = false;
                    }
                    if (onStartNestedScroll) {
                        if (i7 != 0) {
                            if (i7 == 1) {
                                this.f12080b = parent;
                            }
                        } else {
                            this.f12079a = parent;
                        }
                        if (z3) {
                            ((InterfaceC1460g) parent).a(view2, view, i6, i7);
                        } else if (i7 == 0) {
                            try {
                                parent.onNestedScrollAccepted(view2, view, i6);
                            } catch (AbstractMethodError e6) {
                                Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onNestedScrollAccepted", e6);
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

    public final void h(int i6) {
        ViewParent e5 = e(i6);
        if (e5 != null) {
            boolean z3 = e5 instanceof InterfaceC1460g;
            ViewGroup viewGroup = this.f12081c;
            if (z3) {
                ((InterfaceC1460g) e5).c(viewGroup, i6);
            } else if (i6 == 0) {
                try {
                    e5.onStopNestedScroll(viewGroup);
                } catch (AbstractMethodError e6) {
                    Log.e("ViewParentCompat", "ViewParent " + e5 + " does not implement interface method onStopNestedScroll", e6);
                }
            }
            if (i6 != 0) {
                if (i6 == 1) {
                    this.f12080b = null;
                    return;
                }
                return;
            }
            this.f12079a = null;
        }
    }
}
