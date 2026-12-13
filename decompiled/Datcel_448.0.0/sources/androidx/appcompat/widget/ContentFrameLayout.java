package androidx.appcompat.widget;

import U.P;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.G;
import k.x;
import p.l;
import q.C1112g;
import q.C1120k;
import q.InterfaceC1113g0;
import q.InterfaceC1115h0;
import q.b1;

/* loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    public TypedValue f8659a;

    /* renamed from: b, reason: collision with root package name */
    public TypedValue f8660b;

    /* renamed from: c, reason: collision with root package name */
    public TypedValue f8661c;

    /* renamed from: d, reason: collision with root package name */
    public TypedValue f8662d;

    /* renamed from: e, reason: collision with root package name */
    public TypedValue f8663e;

    /* renamed from: f, reason: collision with root package name */
    public TypedValue f8664f;

    /* renamed from: t, reason: collision with root package name */
    public final Rect f8665t;

    /* renamed from: u, reason: collision with root package name */
    public InterfaceC1113g0 f8666u;

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f8665t = new Rect();
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f8663e == null) {
            this.f8663e = new TypedValue();
        }
        return this.f8663e;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f8664f == null) {
            this.f8664f = new TypedValue();
        }
        return this.f8664f;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f8661c == null) {
            this.f8661c = new TypedValue();
        }
        return this.f8661c;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f8662d == null) {
            this.f8662d = new TypedValue();
        }
        return this.f8662d;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f8659a == null) {
            this.f8659a = new TypedValue();
        }
        return this.f8659a;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f8660b == null) {
            this.f8660b = new TypedValue();
        }
        return this.f8660b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC1113g0 interfaceC1113g0 = this.f8666u;
        if (interfaceC1113g0 != null) {
            interfaceC1113g0.getClass();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        C1120k c1120k;
        super.onDetachedFromWindow();
        InterfaceC1113g0 interfaceC1113g0 = this.f8666u;
        if (interfaceC1113g0 != null) {
            x xVar = (x) ((G) interfaceC1113g0).f9048b;
            InterfaceC1115h0 interfaceC1115h0 = xVar.f13615E;
            if (interfaceC1115h0 != null) {
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC1115h0;
                actionBarOverlayLayout.k();
                ActionMenuView actionMenuView = ((b1) actionBarOverlayLayout.f8632e).f15245a.f8735a;
                if (actionMenuView != null && (c1120k = actionMenuView.f8645G) != null) {
                    c1120k.c();
                    C1112g c1112g = c1120k.f15309G;
                    if (c1112g != null && c1112g.b()) {
                        c1112g.f14889i.dismiss();
                    }
                }
            }
            if (xVar.f13620J != null) {
                xVar.f13657y.getDecorView().removeCallbacks(xVar.f13621K);
                if (xVar.f13620J.isShowing()) {
                    try {
                        xVar.f13620J.dismiss();
                    } catch (IllegalArgumentException unused) {
                    }
                }
                xVar.f13620J = null;
            }
            P p9 = xVar.f13622L;
            if (p9 != null) {
                p9.b();
            }
            l lVar = xVar.y(0).f13601h;
            if (lVar != null) {
                lVar.c(true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ac A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b3  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i9, int i10) {
        int i11;
        boolean z8;
        int i12;
        int measuredWidth;
        TypedValue typedValue;
        int i13;
        int i14;
        float fraction;
        int i15;
        int i16;
        float fraction2;
        int i17;
        int i18;
        float fraction3;
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        boolean z9 = true;
        boolean z10 = displayMetrics.widthPixels < displayMetrics.heightPixels;
        int mode = View.MeasureSpec.getMode(i9);
        int mode2 = View.MeasureSpec.getMode(i10);
        Rect rect = this.f8665t;
        if (mode == Integer.MIN_VALUE) {
            TypedValue typedValue2 = z10 ? this.f8662d : this.f8661c;
            if (typedValue2 != null && (i17 = typedValue2.type) != 0) {
                if (i17 == 5) {
                    fraction3 = typedValue2.getDimension(displayMetrics);
                } else if (i17 == 6) {
                    int i19 = displayMetrics.widthPixels;
                    fraction3 = typedValue2.getFraction(i19, i19);
                } else {
                    i18 = 0;
                    if (i18 > 0) {
                        i11 = View.MeasureSpec.makeMeasureSpec(Math.min(i18 - (rect.left + rect.right), View.MeasureSpec.getSize(i9)), 1073741824);
                        z8 = true;
                        if (mode2 == Integer.MIN_VALUE) {
                            TypedValue typedValue3 = z10 ? this.f8663e : this.f8664f;
                            if (typedValue3 != null && (i15 = typedValue3.type) != 0) {
                                if (i15 == 5) {
                                    fraction2 = typedValue3.getDimension(displayMetrics);
                                } else if (i15 == 6) {
                                    int i20 = displayMetrics.heightPixels;
                                    fraction2 = typedValue3.getFraction(i20, i20);
                                } else {
                                    i16 = 0;
                                    if (i16 > 0) {
                                        i12 = View.MeasureSpec.makeMeasureSpec(Math.min(i16 - (rect.top + rect.bottom), View.MeasureSpec.getSize(i10)), 1073741824);
                                        super.onMeasure(i11, i12);
                                        measuredWidth = getMeasuredWidth();
                                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                                        if (!z8 && mode == Integer.MIN_VALUE) {
                                            typedValue = !z10 ? this.f8660b : this.f8659a;
                                            if (typedValue != null && (i13 = typedValue.type) != 0) {
                                                if (i13 != 5) {
                                                    fraction = typedValue.getDimension(displayMetrics);
                                                } else if (i13 == 6) {
                                                    int i21 = displayMetrics.widthPixels;
                                                    fraction = typedValue.getFraction(i21, i21);
                                                } else {
                                                    i14 = 0;
                                                    if (i14 > 0) {
                                                        i14 -= rect.left + rect.right;
                                                    }
                                                    if (measuredWidth < i14) {
                                                        makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i14, 1073741824);
                                                        if (z9) {
                                                            return;
                                                        }
                                                        super.onMeasure(makeMeasureSpec, i12);
                                                        return;
                                                    }
                                                }
                                                i14 = (int) fraction;
                                                if (i14 > 0) {
                                                }
                                                if (measuredWidth < i14) {
                                                }
                                            }
                                        }
                                        z9 = false;
                                        if (z9) {
                                        }
                                    }
                                }
                                i16 = (int) fraction2;
                                if (i16 > 0) {
                                }
                            }
                        }
                        i12 = i10;
                        super.onMeasure(i11, i12);
                        measuredWidth = getMeasuredWidth();
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                        if (!z8) {
                            if (!z10) {
                            }
                            if (typedValue != null) {
                                if (i13 != 5) {
                                }
                                i14 = (int) fraction;
                                if (i14 > 0) {
                                }
                                if (measuredWidth < i14) {
                                }
                            }
                        }
                        z9 = false;
                        if (z9) {
                        }
                    }
                }
                i18 = (int) fraction3;
                if (i18 > 0) {
                }
            }
        }
        i11 = i9;
        z8 = false;
        if (mode2 == Integer.MIN_VALUE) {
        }
        i12 = i10;
        super.onMeasure(i11, i12);
        measuredWidth = getMeasuredWidth();
        int makeMeasureSpec22 = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        if (!z8) {
        }
        z9 = false;
        if (z9) {
        }
    }

    public void setAttachListener(InterfaceC1113g0 interfaceC1113g0) {
        this.f8666u = interfaceC1113g0;
    }
}
