package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import n.G;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* renamed from: H, reason: collision with root package name */
    public TypedValue f5646H;

    /* renamed from: L, reason: collision with root package name */
    public TypedValue f5647L;

    /* renamed from: M, reason: collision with root package name */
    public TypedValue f5648M;

    /* renamed from: Q, reason: collision with root package name */
    public TypedValue f5649Q;

    /* renamed from: a0, reason: collision with root package name */
    public TypedValue f5650a0;

    /* renamed from: b0, reason: collision with root package name */
    public TypedValue f5651b0;

    /* renamed from: c0, reason: collision with root package name */
    public final Rect f5652c0;

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f5652c0 = new Rect();
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f5650a0 == null) {
            this.f5650a0 = new TypedValue();
        }
        return this.f5650a0;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f5651b0 == null) {
            this.f5651b0 = new TypedValue();
        }
        return this.f5651b0;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f5648M == null) {
            this.f5648M = new TypedValue();
        }
        return this.f5648M;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f5649Q == null) {
            this.f5649Q = new TypedValue();
        }
        return this.f5649Q;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f5646H == null) {
            this.f5646H = new TypedValue();
        }
        return this.f5646H;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f5647L == null) {
            this.f5647L = new TypedValue();
        }
        return this.f5647L;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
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
    public final void onMeasure(int i6, int i7) {
        boolean z3;
        int i8;
        boolean z4;
        int i9;
        int measuredWidth;
        TypedValue typedValue;
        int i10;
        int i11;
        float fraction;
        TypedValue typedValue2;
        int i12;
        int i13;
        float fraction2;
        TypedValue typedValue3;
        int i14;
        int i15;
        float fraction3;
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        boolean z6 = true;
        if (displayMetrics.widthPixels < displayMetrics.heightPixels) {
            z3 = true;
        } else {
            z3 = false;
        }
        int mode = View.MeasureSpec.getMode(i6);
        int mode2 = View.MeasureSpec.getMode(i7);
        Rect rect = this.f5652c0;
        if (mode == Integer.MIN_VALUE) {
            if (z3) {
                typedValue3 = this.f5649Q;
            } else {
                typedValue3 = this.f5648M;
            }
            if (typedValue3 != null && (i14 = typedValue3.type) != 0) {
                if (i14 == 5) {
                    fraction3 = typedValue3.getDimension(displayMetrics);
                } else if (i14 == 6) {
                    int i16 = displayMetrics.widthPixels;
                    fraction3 = typedValue3.getFraction(i16, i16);
                } else {
                    i15 = 0;
                    if (i15 > 0) {
                        i8 = View.MeasureSpec.makeMeasureSpec(Math.min(i15 - (rect.left + rect.right), View.MeasureSpec.getSize(i6)), 1073741824);
                        z4 = true;
                        if (mode2 == Integer.MIN_VALUE) {
                            if (z3) {
                                typedValue2 = this.f5650a0;
                            } else {
                                typedValue2 = this.f5651b0;
                            }
                            if (typedValue2 != null && (i12 = typedValue2.type) != 0) {
                                if (i12 == 5) {
                                    fraction2 = typedValue2.getDimension(displayMetrics);
                                } else if (i12 == 6) {
                                    int i17 = displayMetrics.heightPixels;
                                    fraction2 = typedValue2.getFraction(i17, i17);
                                } else {
                                    i13 = 0;
                                    if (i13 > 0) {
                                        i9 = View.MeasureSpec.makeMeasureSpec(Math.min(i13 - (rect.top + rect.bottom), View.MeasureSpec.getSize(i7)), 1073741824);
                                        super.onMeasure(i8, i9);
                                        measuredWidth = getMeasuredWidth();
                                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                                        if (!z4 && mode == Integer.MIN_VALUE) {
                                            if (!z3) {
                                                typedValue = this.f5647L;
                                            } else {
                                                typedValue = this.f5646H;
                                            }
                                            if (typedValue != null && (i10 = typedValue.type) != 0) {
                                                if (i10 != 5) {
                                                    fraction = typedValue.getDimension(displayMetrics);
                                                } else if (i10 == 6) {
                                                    int i18 = displayMetrics.widthPixels;
                                                    fraction = typedValue.getFraction(i18, i18);
                                                } else {
                                                    i11 = 0;
                                                    if (i11 > 0) {
                                                        i11 -= rect.left + rect.right;
                                                    }
                                                    if (measuredWidth < i11) {
                                                        makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
                                                        if (!z6) {
                                                            super.onMeasure(makeMeasureSpec, i9);
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                }
                                                i11 = (int) fraction;
                                                if (i11 > 0) {
                                                }
                                                if (measuredWidth < i11) {
                                                }
                                            }
                                        }
                                        z6 = false;
                                        if (!z6) {
                                        }
                                    }
                                }
                                i13 = (int) fraction2;
                                if (i13 > 0) {
                                }
                            }
                        }
                        i9 = i7;
                        super.onMeasure(i8, i9);
                        measuredWidth = getMeasuredWidth();
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                        if (!z4) {
                            if (!z3) {
                            }
                            if (typedValue != null) {
                                if (i10 != 5) {
                                }
                                i11 = (int) fraction;
                                if (i11 > 0) {
                                }
                                if (measuredWidth < i11) {
                                }
                            }
                        }
                        z6 = false;
                        if (!z6) {
                        }
                    }
                }
                i15 = (int) fraction3;
                if (i15 > 0) {
                }
            }
        }
        i8 = i6;
        z4 = false;
        if (mode2 == Integer.MIN_VALUE) {
        }
        i9 = i7;
        super.onMeasure(i8, i9);
        measuredWidth = getMeasuredWidth();
        int makeMeasureSpec22 = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        if (!z4) {
        }
        z6 = false;
        if (!z6) {
        }
    }

    public void setAttachListener(G g6) {
    }
}
