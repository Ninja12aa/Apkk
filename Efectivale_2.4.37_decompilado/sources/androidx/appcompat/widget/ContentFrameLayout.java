package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@RestrictTo
/* loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* renamed from: b, reason: collision with root package name */
    private TypedValue f1262b;

    /* renamed from: e, reason: collision with root package name */
    private TypedValue f1263e;

    /* renamed from: f, reason: collision with root package name */
    private TypedValue f1264f;

    /* renamed from: g, reason: collision with root package name */
    private TypedValue f1265g;

    /* renamed from: h, reason: collision with root package name */
    private TypedValue f1266h;

    /* renamed from: i, reason: collision with root package name */
    private TypedValue f1267i;

    /* renamed from: j, reason: collision with root package name */
    private final Rect f1268j;

    /* renamed from: k, reason: collision with root package name */
    private OnAttachListener f1269k;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface OnAttachListener {
        void a();

        void onDetachedFromWindow();
    }

    public ContentFrameLayout(Context context) {
        this(context, null);
    }

    public void a(int i6, int i7, int i8, int i9) {
        this.f1268j.set(i6, i7, i8, i9);
        if (ViewCompat.U(this)) {
            requestLayout();
        }
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f1266h == null) {
            this.f1266h = new TypedValue();
        }
        return this.f1266h;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f1267i == null) {
            this.f1267i = new TypedValue();
        }
        return this.f1267i;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f1264f == null) {
            this.f1264f = new TypedValue();
        }
        return this.f1264f;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f1265g == null) {
            this.f1265g = new TypedValue();
        }
        return this.f1265g;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f1262b == null) {
            this.f1262b = new TypedValue();
        }
        return this.f1262b;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f1263e == null) {
            this.f1263e = new TypedValue();
        }
        return this.f1263e;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        OnAttachListener onAttachListener = this.f1269k;
        if (onAttachListener != null) {
            onAttachListener.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        OnAttachListener onAttachListener = this.f1269k;
        if (onAttachListener != null) {
            onAttachListener.onDetachedFromWindow();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ae  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onMeasure(int i6, int i7) {
        boolean z6;
        boolean z7;
        int measuredWidth;
        TypedValue typedValue;
        int i8;
        int i9;
        float fraction;
        TypedValue typedValue2;
        int i10;
        int i11;
        float fraction2;
        TypedValue typedValue3;
        int i12;
        int i13;
        float fraction3;
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        boolean z8 = true;
        if (displayMetrics.widthPixels < displayMetrics.heightPixels) {
            z6 = true;
        } else {
            z6 = false;
        }
        int mode = View.MeasureSpec.getMode(i6);
        int mode2 = View.MeasureSpec.getMode(i7);
        if (mode == Integer.MIN_VALUE) {
            if (z6) {
                typedValue3 = this.f1265g;
            } else {
                typedValue3 = this.f1264f;
            }
            if (typedValue3 != null && (i12 = typedValue3.type) != 0) {
                if (i12 == 5) {
                    fraction3 = typedValue3.getDimension(displayMetrics);
                } else if (i12 == 6) {
                    int i14 = displayMetrics.widthPixels;
                    fraction3 = typedValue3.getFraction(i14, i14);
                } else {
                    i13 = 0;
                    if (i13 > 0) {
                        Rect rect = this.f1268j;
                        i6 = View.MeasureSpec.makeMeasureSpec(Math.min(i13 - (rect.left + rect.right), View.MeasureSpec.getSize(i6)), 1073741824);
                        z7 = true;
                        if (mode2 == Integer.MIN_VALUE) {
                            if (z6) {
                                typedValue2 = this.f1266h;
                            } else {
                                typedValue2 = this.f1267i;
                            }
                            if (typedValue2 != null && (i10 = typedValue2.type) != 0) {
                                if (i10 == 5) {
                                    fraction2 = typedValue2.getDimension(displayMetrics);
                                } else if (i10 == 6) {
                                    int i15 = displayMetrics.heightPixels;
                                    fraction2 = typedValue2.getFraction(i15, i15);
                                } else {
                                    i11 = 0;
                                    if (i11 > 0) {
                                        Rect rect2 = this.f1268j;
                                        i7 = View.MeasureSpec.makeMeasureSpec(Math.min(i11 - (rect2.top + rect2.bottom), View.MeasureSpec.getSize(i7)), 1073741824);
                                    }
                                }
                                i11 = (int) fraction2;
                                if (i11 > 0) {
                                }
                            }
                        }
                        super.onMeasure(i6, i7);
                        measuredWidth = getMeasuredWidth();
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                        if (!z7 && mode == Integer.MIN_VALUE) {
                            if (!z6) {
                                typedValue = this.f1263e;
                            } else {
                                typedValue = this.f1262b;
                            }
                            if (typedValue != null && (i8 = typedValue.type) != 0) {
                                if (i8 != 5) {
                                    fraction = typedValue.getDimension(displayMetrics);
                                } else if (i8 == 6) {
                                    int i16 = displayMetrics.widthPixels;
                                    fraction = typedValue.getFraction(i16, i16);
                                } else {
                                    i9 = 0;
                                    if (i9 > 0) {
                                        Rect rect3 = this.f1268j;
                                        i9 -= rect3.left + rect3.right;
                                    }
                                    if (measuredWidth < i9) {
                                        makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i9, 1073741824);
                                        if (z8) {
                                            super.onMeasure(makeMeasureSpec, i7);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                i9 = (int) fraction;
                                if (i9 > 0) {
                                }
                                if (measuredWidth < i9) {
                                }
                            }
                        }
                        z8 = false;
                        if (z8) {
                        }
                    }
                }
                i13 = (int) fraction3;
                if (i13 > 0) {
                }
            }
        }
        z7 = false;
        if (mode2 == Integer.MIN_VALUE) {
        }
        super.onMeasure(i6, i7);
        measuredWidth = getMeasuredWidth();
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        if (!z7) {
            if (!z6) {
            }
            if (typedValue != null) {
                if (i8 != 5) {
                }
                i9 = (int) fraction;
                if (i9 > 0) {
                }
                if (measuredWidth < i9) {
                }
            }
        }
        z8 = false;
        if (z8) {
        }
    }

    public void setAttachListener(OnAttachListener onAttachListener) {
        this.f1269k = onAttachListener;
    }

    public ContentFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f1268j = new Rect();
    }
}
