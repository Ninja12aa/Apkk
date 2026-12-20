package com.genexus.android.core.usercontrols.gauge;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.view.View;
import com.medallia.digital.mobilesdk.j3;
import n5.t;
import p3.j;
import u3.g0;
import x3.v;

/* loaded from: classes.dex */
public abstract class a extends View {

    /* renamed from: a, reason: collision with root package name */
    private c f7372a;

    /* renamed from: b, reason: collision with root package name */
    private int f7373b;

    /* renamed from: c, reason: collision with root package name */
    private int f7374c;

    /* renamed from: d, reason: collision with root package name */
    private int f7375d;

    /* renamed from: e, reason: collision with root package name */
    private int f7376e;

    /* renamed from: f, reason: collision with root package name */
    protected j f7377f;

    /* renamed from: g, reason: collision with root package name */
    private float f7378g;

    /* renamed from: com.genexus.android.core.usercontrols.gauge.a$a, reason: collision with other inner class name */
    class C0118a extends Paint {
        C0118a() {
            setStyle(Paint.Style.STROKE);
            setAntiAlias(true);
        }
    }

    public a(Context context) {
        super(context);
        this.f7374c = g0.f34458c.f(5);
        this.f7375d = g0.f34458c.f(4);
        this.f7376e = g0.f34458c.f(5);
        this.f7378g = 1.0f;
        n();
    }

    private void d(Canvas canvas) {
        if (this.f7372a == null) {
            return;
        }
        Integer r10 = t.r(getContext(), R.attr.textColorPrimary);
        if (r10 == null) {
            r10 = Integer.valueOf(Color.argb(j3.f23711c, 192, 92, 0));
        }
        this.f7373b = getWidth() - this.f7374c;
        int f10 = g0.f34458c.f(this.f7372a.f7387a);
        if (f10 == 0) {
            f10 = getHeight() / 2;
        }
        if (this.f7373b == 0) {
            return;
        }
        j jVar = this.f7377f;
        if (jVar == null) {
            jVar = g0.f34475t.i("Attribute.SDLinearGaugeText");
        }
        String str = this.f7372a.f7389c;
        if (str == null || !str.equalsIgnoreCase("Circular")) {
            j(canvas, r10, jVar, f10);
        } else {
            f(canvas, r10, jVar);
        }
    }

    private void f(Canvas canvas, Integer num, j jVar) {
        int i10;
        int i11;
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        int f10 = g0.f34458c.f(this.f7372a.f7388b);
        paint.setStrokeWidth(f10);
        int min = Math.min(getWidth(), getHeight()) - f10;
        if (this.f7372a.f7397k.size() > 0) {
            int i12 = 0;
            int i13 = -90;
            int i14 = 0;
            while (i14 < this.f7372a.f7397k.size()) {
                f fVar = (f) this.f7372a.f7397k.get(i14);
                int k10 = k(fVar.f7402c, 360);
                if (i14 == this.f7372a.f7397k.size() - 1) {
                    i10 = i12;
                    i11 = k10 + i12;
                } else {
                    int i15 = (int) (k10 * this.f7378g);
                    i10 = i12 + (k10 - i15);
                    i11 = i15;
                }
                i13 = h(canvas, paint, fVar.f7400a, i11, min, i13);
                i14++;
                i12 = i10;
            }
        }
        if (g0.f34473r.i(this.f7372a.f7390d)) {
            C0118a c0118a = new C0118a();
            c0118a.setColor(num.intValue());
            float f11 = g0.f34458c.f(12);
            if (jVar != null) {
                Integer f12 = jVar.k1().f();
                if (f12 != null && f12.intValue() > 0) {
                    f11 = f12.intValue();
                }
                Integer t10 = t.t(jVar.c1());
                if (t10 != null) {
                    c0118a.setColor(t10.intValue());
                }
            }
            c0118a.setTextSize(f11);
            String trim = this.f7372a.f7390d.trim();
            canvas.drawText(trim, Math.max((getWidth() - c0118a.measureText(trim)) / 2.0f, 0.0f), (getHeight() - (c0118a.descent() + c0118a.ascent())) / 2.0f, c0118a);
        }
    }

    private int h(Canvas canvas, Paint paint, int i10, int i11, int i12, int i13) {
        paint.setColor(i10);
        Path path = new Path();
        path.addArc(new RectF((getWidth() - i12) / 2, (getHeight() - i12) / 2, r0 + i12, r1 + i12), i13, i11);
        int i14 = i13 + i11;
        canvas.drawPath(path, paint);
        return i14;
    }

    private void j(Canvas canvas, Integer num, j jVar, int i10) {
        Integer t10;
        int i11;
        int i12;
        Paint paint = new Paint();
        int i13 = 1;
        paint.setAntiAlias(true);
        paint.setColor(num.intValue());
        if (jVar != null) {
            Integer f10 = jVar.k1().f();
            paint.setTextSize((f10 == null || f10.intValue() <= 0) ? g0.f34458c.f(12) : f10.intValue());
            Integer t11 = t.t(jVar.c1());
            if (t11 != null) {
                paint.setColor(t11.intValue());
            }
        } else {
            paint.setTextSize(g0.f34458c.f(12));
        }
        float textSize = paint.getTextSize();
        float textSize2 = paint.getTextSize() + this.f7374c;
        c cVar = this.f7372a;
        if (cVar.f7394h) {
            float f11 = !cVar.f7396j ? i10 + textSize + textSize2 : textSize2;
            new Paint().setTypeface(Typeface.DEFAULT_BOLD);
            canvas.drawText(String.valueOf(this.f7372a.f7392f), 0.0f, f11, paint);
            canvas.drawText(String.valueOf(this.f7372a.f7391e), this.f7373b - ((int) paint.measureText(r3)), f11, paint);
        }
        boolean z10 = false;
        for (int i14 = 0; i14 < this.f7372a.f7397k.size(); i14++) {
            if (v.d(((f) this.f7372a.f7397k.get(i14)).f7401b)) {
                z10 = true;
            }
        }
        int argb = Color.argb(j3.f23711c, 192, 92, 0);
        float f12 = this.f7372a.f7392f;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        while (i16 < this.f7372a.f7397k.size()) {
            f fVar = (f) this.f7372a.f7397k.get(i16);
            int m10 = m(fVar.f7402c);
            if (i16 == this.f7372a.f7397k.size() - i13) {
                i11 = i15;
                i12 = m10 + i15;
            } else {
                int i18 = (int) (m10 * this.f7378g);
                i11 = i15 + (m10 - i18);
                i12 = i18;
            }
            int i19 = i16;
            int i20 = i11;
            int i21 = argb;
            new b(i17, ((this.f7372a.f7394h || z10) ? Math.round(textSize2) + i10 : i10) + 5, i10, i12, fVar.f7400a).b(canvas);
            int measureText = (i17 + (i12 / 2)) - (((int) paint.measureText(fVar.f7401b.trim())) / 2);
            int i22 = this.f7372a.f7396j ? (int) (i10 + textSize) : 0;
            paint.setColor(fVar.f7400a);
            canvas.drawText(fVar.f7401b.trim(), measureText, i22 + textSize2, paint);
            i17 += i12;
            float f13 = this.f7372a.f7393g;
            argb = (f12 > f13 || f13 > f12 + fVar.f7402c) ? i21 : fVar.f7400a;
            f12 += fVar.f7402c;
            i16 = i19 + 1;
            i15 = i20;
            i13 = 1;
        }
        int i23 = argb;
        if (this.f7372a.f7395i) {
            paint.setStyle(Paint.Style.FILL_AND_STROKE);
            paint.setStrokeWidth(2.0f);
            paint.setColor(-256);
            Path path = new Path();
            path.moveTo(0.0f, this.f7376e * (-2));
            path.lineTo(this.f7376e, 0.0f);
            path.lineTo(this.f7376e * (-1), 0.0f);
            path.close();
            c cVar2 = this.f7372a;
            int m11 = m(cVar2.f7393g - cVar2.f7392f);
            int i24 = (int) (i10 + textSize);
            if (this.f7372a.f7394h || z10) {
                i24 += Math.round(textSize2);
            }
            int i25 = this.f7375d;
            paint.setShader(b.c(i23, new Rect(m11, i24, m11 + i25, i25 + i24)));
            float f14 = m11;
            path.offset(f14, i24);
            canvas.drawPath(path, paint);
            paint.setStrokeWidth(1.0f);
            String valueOf = String.valueOf(this.f7372a.f7393g);
            float measureText2 = paint.measureText(valueOf);
            float f15 = f14 + measureText2;
            int i26 = this.f7373b;
            if (f15 > i26) {
                m11 = (int) (i26 - measureText2);
            }
            Paint paint2 = new Paint();
            paint2.setAntiAlias(true);
            paint2.setColor(num.intValue());
            paint2.setTextSize(textSize);
            if (jVar != null && (t10 = t.t(jVar.c1())) != null) {
                paint2.setColor(t10.intValue());
            }
            canvas.drawText(valueOf, Math.max(m11 - (measureText2 / 2.0f), 0.0f), i24 + this.f7375d + textSize, paint2);
        }
    }

    private int k(float f10, int i10) {
        c cVar = this.f7372a;
        float f11 = cVar.f7391e;
        float f12 = cVar.f7392f;
        float f13 = f10 * i10;
        if (f11 > f12) {
            f11 -= f12;
        }
        return (int) (f13 / f11);
    }

    private int m(float f10) {
        return k(f10, this.f7373b);
    }

    private void n() {
        setSpec(null);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        d(canvas);
    }

    protected void setPercentage(float f10) {
        this.f7378g = f10;
    }

    public void setSpec(c cVar) {
        this.f7372a = cVar;
    }
}
