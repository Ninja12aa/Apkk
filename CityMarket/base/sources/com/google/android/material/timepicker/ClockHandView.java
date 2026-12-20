package com.google.android.material.timepicker;

import E0.L;
import E0.V;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.citymarket.nuevaapp.R;
import com.google.mlkit.common.MlKitException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import p340v6.i;

/* JADX INFO: loaded from: classes.dex */
class ClockHandView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ValueAnimator f20445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f20446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f20447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f20448d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f20449e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f20450f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RectF f20451g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f20452h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f20453i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f20454j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public double f20455k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f20456l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f20457m;

    public interface a {
        void a(float f10);
    }

    public ClockHandView(Context context) {
        this(context, null);
    }

    public ClockHandView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialClockStyle);
    }

    public ClockHandView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f20445a = new ValueAnimator();
        this.f20447c = new ArrayList();
        Paint paint = new Paint();
        this.f20450f = paint;
        this.f20451g = new RectF();
        this.f20457m = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p006a6.a.f10560j, i10, R.style.Widget_MaterialComponents_TimePicker_Clock);
        i.c(context, R.attr.motionDurationLong2, MlKitException.CODE_SCANNER_UNAVAILABLE);
        i.d(context, R.attr.motionEasingEmphasizedInterpolator, p022b6.b.f16264b);
        this.f20456l = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f20448d = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        Resources resources = getResources();
        this.f20452h = resources.getDimensionPixelSize(R.dimen.material_clock_hand_stroke_width);
        this.f20449e = resources.getDimensionPixelSize(R.dimen.material_clock_hand_center_dot_radius);
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        b(0.0f);
        ViewConfiguration.get(context).getScaledTouchSlop();
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        setImportantForAccessibility(2);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final int a(int i10) {
        return i10 == 2 ? Math.round(this.f20456l * 0.66f) : this.f20456l;
    }

    public final void b(float f10) {
        ValueAnimator valueAnimator = this.f20445a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f11 = f10 % 360.0f;
        this.f20453i = f11;
        this.f20455k = Math.toRadians(f11 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float fA = a(this.f20457m);
        float fCos = (((float) Math.cos(this.f20455k)) * fA) + width;
        float fSin = (fA * ((float) Math.sin(this.f20455k))) + height;
        float f12 = this.f20448d;
        this.f20451g.set(fCos - f12, fSin - f12, fCos + f12, fSin + f12);
        Iterator it = this.f20447c.iterator();
        while (it.hasNext()) {
            ((a) it.next()).a(f11);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        int iA = a(this.f20457m);
        float f10 = width;
        float f11 = iA;
        float fCos = (((float) Math.cos(this.f20455k)) * f11) + f10;
        float f12 = height;
        float fSin = (f11 * ((float) Math.sin(this.f20455k))) + f12;
        Paint paint = this.f20450f;
        paint.setStrokeWidth(0.0f);
        int i10 = this.f20448d;
        canvas.drawCircle(fCos, fSin, i10, paint);
        double dSin = Math.sin(this.f20455k);
        double d10 = iA - i10;
        paint.setStrokeWidth(this.f20452h);
        canvas.drawLine(f10, f12, width + ((int) (Math.cos(this.f20455k) * d10)), height + ((int) (d10 * dSin)), paint);
        canvas.drawCircle(f10, f12, this.f20449e, paint);
    }

    @Override // android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (this.f20445a.isRunning()) {
            return;
        }
        b(this.f20453i);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        boolean z11;
        int actionMasked = motionEvent.getActionMasked();
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        boolean z12 = false;
        if (actionMasked == 0) {
            this.f20454j = false;
            z10 = true;
            z11 = false;
        } else if (actionMasked == 1 || actionMasked == 2) {
            z11 = this.f20454j;
            if (this.f20446b) {
                this.f20457m = p324u6.a.a((float) (getWidth() / 2), (float) (getHeight() / 2), x10, y10) <= ((float) a(2)) + TypedValue.applyDimension(1, (float) 12, getContext().getResources().getDisplayMetrics()) ? 2 : 1;
            }
            z10 = false;
        } else {
            z11 = false;
            z10 = false;
        }
        boolean z13 = this.f20454j;
        int degrees = (int) Math.toDegrees(Math.atan2(y10 - (getHeight() / 2), x10 - (getWidth() / 2)));
        int i10 = degrees + 90;
        if (i10 < 0) {
            i10 = degrees + 450;
        }
        float f10 = i10;
        boolean z14 = this.f20453i != f10;
        if (z10 && z14) {
            z12 = true;
        } else if (z14 || z11) {
            b(f10);
            z12 = true;
        }
        this.f20454j = z13 | z12;
        return true;
    }
}
