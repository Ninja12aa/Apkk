package com.google.android.material.timepicker;

import U.L;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.linn.datcel.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
class ClockHandView extends View {

    /* renamed from: a, reason: collision with root package name */
    public final ValueAnimator f10584a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f10585b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f10586c;

    /* renamed from: d, reason: collision with root package name */
    public final int f10587d;

    /* renamed from: e, reason: collision with root package name */
    public final float f10588e;

    /* renamed from: f, reason: collision with root package name */
    public final Paint f10589f;

    /* renamed from: t, reason: collision with root package name */
    public final RectF f10590t;

    /* renamed from: u, reason: collision with root package name */
    public final int f10591u;

    /* renamed from: v, reason: collision with root package name */
    public float f10592v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f10593w;

    /* renamed from: x, reason: collision with root package name */
    public double f10594x;

    /* renamed from: y, reason: collision with root package name */
    public int f10595y;

    /* renamed from: z, reason: collision with root package name */
    public int f10596z;

    public ClockHandView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        this.f10584a = new ValueAnimator();
        this.f10586c = new ArrayList();
        Paint paint = new Paint();
        this.f10589f = paint;
        this.f10590t = new RectF();
        this.f10596z = 1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, O3.a.f4991e, R.attr.materialClockStyle, R.style.Widget_MaterialComponents_TimePicker_Clock);
        p8.a.x(R.attr.motionDurationLong2, 200, context);
        p8.a.y(context, R.attr.motionEasingEmphasizedInterpolator, P3.a.f5306b);
        this.f10595y = obtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f10587d = obtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.f10591u = getResources().getDimensionPixelSize(R.dimen.material_clock_hand_stroke_width);
        this.f10588e = r4.getDimensionPixelSize(R.dimen.material_clock_hand_center_dot_radius);
        int color = obtainStyledAttributes.getColor(0, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        b(0.0f);
        ViewConfiguration.get(context).getScaledTouchSlop();
        WeakHashMap weakHashMap = L.f6624a;
        setImportantForAccessibility(2);
        obtainStyledAttributes.recycle();
    }

    public final int a(int i9) {
        return i9 == 2 ? Math.round(this.f10595y * 0.66f) : this.f10595y;
    }

    public final void b(float f9) {
        ValueAnimator valueAnimator = this.f10584a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f10 = f9 % 360.0f;
        this.f10592v = f10;
        this.f10594x = Math.toRadians(f10 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float a2 = a(this.f10596z);
        float cos = (((float) Math.cos(this.f10594x)) * a2) + width;
        float sin = (a2 * ((float) Math.sin(this.f10594x))) + height;
        float f11 = this.f10587d;
        this.f10590t.set(cos - f11, sin - f11, cos + f11, sin + f11);
        Iterator it = this.f10586c.iterator();
        while (it.hasNext()) {
            ClockFaceView clockFaceView = (ClockFaceView) ((d) it.next());
            if (Math.abs(clockFaceView.f10582S - f10) > 0.001f) {
                clockFaceView.f10582S = f10;
                clockFaceView.g();
            }
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float f9 = width;
        float a2 = a(this.f10596z);
        float cos = (((float) Math.cos(this.f10594x)) * a2) + f9;
        float f10 = height;
        float sin = (a2 * ((float) Math.sin(this.f10594x))) + f10;
        Paint paint = this.f10589f;
        paint.setStrokeWidth(0.0f);
        canvas.drawCircle(cos, sin, this.f10587d, paint);
        double sin2 = Math.sin(this.f10594x);
        paint.setStrokeWidth(this.f10591u);
        canvas.drawLine(f9, f10, width + ((int) (Math.cos(this.f10594x) * r2)), height + ((int) (r2 * sin2)), paint);
        canvas.drawCircle(f9, f10, this.f10588e, paint);
    }

    @Override // android.view.View
    public final void onLayout(boolean z8, int i9, int i10, int i11, int i12) {
        super.onLayout(z8, i9, i10, i11, i12);
        if (this.f10584a.isRunning()) {
            return;
        }
        b(this.f10592v);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z8;
        boolean z9;
        int actionMasked = motionEvent.getActionMasked();
        float x8 = motionEvent.getX();
        float y8 = motionEvent.getY();
        boolean z10 = false;
        if (actionMasked == 0) {
            this.f10593w = false;
            z8 = true;
            z9 = false;
        } else if (actionMasked == 1 || actionMasked == 2) {
            z9 = this.f10593w;
            if (this.f10585b) {
                this.f10596z = ((float) Math.hypot((double) (x8 - ((float) (getWidth() / 2))), (double) (y8 - ((float) (getHeight() / 2))))) <= ((float) a(2)) + TypedValue.applyDimension(1, (float) 12, getContext().getResources().getDisplayMetrics()) ? 2 : 1;
            }
            z8 = false;
        } else {
            z9 = false;
            z8 = false;
        }
        boolean z11 = this.f10593w;
        int degrees = (int) Math.toDegrees(Math.atan2(y8 - (getHeight() / 2), x8 - (getWidth() / 2)));
        int i9 = degrees + 90;
        if (i9 < 0) {
            i9 = degrees + 450;
        }
        float f9 = i9;
        boolean z12 = this.f10592v != f9;
        if (!z8 || !z12) {
            if (z12 || z9) {
                b(f9);
            }
            this.f10593w = z11 | z10;
            return true;
        }
        z10 = true;
        this.f10593w = z11 | z10;
        return true;
    }
}
