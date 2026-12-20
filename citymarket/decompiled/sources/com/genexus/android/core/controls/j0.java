package com.genexus.android.core.controls;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;

/* loaded from: classes.dex */
public final class j0 extends androidx.appcompat.widget.s implements f1 {

    /* renamed from: a, reason: collision with root package name */
    private final int f6818a;

    /* renamed from: b, reason: collision with root package name */
    private f3.f f6819b;

    /* renamed from: c, reason: collision with root package name */
    private Integer f6820c;

    /* renamed from: d, reason: collision with root package name */
    private Integer f6821d;

    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f6822a;

        static {
            int[] iArr = new int[f3.f.values().length];
            iArr[f3.f.NO_SCALE.ordinal()] = 1;
            iArr[f3.f.FILL.ordinal()] = 2;
            iArr[f3.f.FILL_KEEPING_ASPECT.ordinal()] = 3;
            iArr[f3.f.FIT.ordinal()] = 4;
            iArr[f3.f.TILE.ordinal()] = 5;
            f6822a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(Context context, d5.c cVar, k3.w wVar) {
        super(context);
        aa.k.f(context, "context");
        this.f6819b = f3.f.FIT;
        super.setScaleType(ImageView.ScaleType.MATRIX);
        this.f6818a = wVar != null ? l0.e(wVar.Q0()) : 0;
    }

    @Override // com.genexus.android.core.controls.f1
    public void f(int i10, int i11) {
        Integer num;
        Integer num2 = this.f6820c;
        if (num2 != null && i10 == num2.intValue() && (num = this.f6821d) != null && i11 == num.intValue()) {
            return;
        }
        this.f6820c = Integer.valueOf(i10);
        this.f6821d = Integer.valueOf(i11);
        n();
    }

    @Override // com.genexus.android.core.controls.f1
    public boolean h() {
        return false;
    }

    public final void j() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        if (g0.a(drawable)) {
            h0.a(drawable).start();
        }
        n();
    }

    public final void n() {
        if (getDrawable() == null) {
            return;
        }
        Integer num = this.f6820c;
        int intValue = num != null ? num.intValue() : getWidth();
        Integer num2 = this.f6821d;
        int intValue2 = num2 != null ? num2.intValue() : getHeight();
        if (intValue == 0 || intValue2 == 0) {
            return;
        }
        float intrinsicWidth = intValue / r0.getIntrinsicWidth();
        float intrinsicHeight = intValue2 / r0.getIntrinsicHeight();
        Matrix matrix = new Matrix();
        int i10 = a.f6822a[this.f6819b.ordinal()];
        if (i10 != 1) {
            if (i10 == 3) {
                intrinsicWidth = Math.max(intrinsicWidth, intrinsicHeight);
            } else if (i10 == 4 || i10 == 5) {
                intrinsicWidth = Math.min(intrinsicWidth, intrinsicHeight);
            }
            intrinsicHeight = intrinsicWidth;
        } else {
            intrinsicWidth = 1.0f;
            intrinsicHeight = 1.0f;
        }
        matrix.setScale(intrinsicWidth, intrinsicHeight);
        float width = (getWidth() / intrinsicWidth) - r0.getIntrinsicWidth();
        float height = (getHeight() / intrinsicHeight) - r0.getIntrinsicHeight();
        int i11 = this.f6818a;
        if ((i11 & 7) == 1) {
            width /= 2;
        } else if ((i11 & 7) != 5) {
            width = 0.0f;
        }
        if ((i11 & 112) == 16) {
            height /= 2;
        } else if ((i11 & 112) != 80) {
            height = 0.0f;
        }
        matrix.preTranslate(width, height);
        setImageMatrix(matrix);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i10, int i11) {
        if (getDrawable() == null || View.MeasureSpec.getMode(i10) != 1073741824) {
            super.onMeasure(i10, i11);
            return;
        }
        int size = View.MeasureSpec.getSize(i10);
        int intrinsicHeight = (getDrawable().getIntrinsicHeight() * size) / getDrawable().getIntrinsicWidth();
        int mode = View.MeasureSpec.getMode(i11);
        if (mode == Integer.MIN_VALUE) {
            int size2 = View.MeasureSpec.getSize(i11);
            if (1 <= size2 && size2 < intrinsicHeight) {
                intrinsicHeight = size2;
            }
        } else if (mode == 1073741824) {
            intrinsicHeight = View.MeasureSpec.getSize(i11);
        }
        setMeasuredDimension(size, intrinsicHeight);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        n();
    }

    @Override // com.genexus.android.core.controls.f1
    public void setImagePropertiesFromThemeClass(p3.j jVar) {
        aa.k.f(jVar, "themeClass");
        f3.f u12 = jVar.u1();
        aa.k.e(u12, "themeClass.imageScaleType");
        this.f6819b = u12;
        this.f6820c = jVar.v1();
        this.f6821d = jVar.s1();
        n();
    }

    @Override // com.genexus.android.core.controls.f1
    public void setImageScaleType(f3.f fVar) {
        aa.k.f(fVar, "type");
        if (this.f6819b != fVar) {
            this.f6819b = fVar;
            n();
        }
    }
}
