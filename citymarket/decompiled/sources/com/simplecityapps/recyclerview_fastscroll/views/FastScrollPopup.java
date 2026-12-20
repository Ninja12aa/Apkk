package com.simplecityapps.recyclerview_fastscroll.views;

import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextUtils;
import androidx.annotation.Keep;

/* loaded from: classes3.dex */
public class FastScrollPopup {

    /* renamed from: a, reason: collision with root package name */
    private a f25755a;

    /* renamed from: b, reason: collision with root package name */
    private Resources f25756b;

    /* renamed from: c, reason: collision with root package name */
    private int f25757c;

    /* renamed from: d, reason: collision with root package name */
    private int f25758d;

    /* renamed from: l, reason: collision with root package name */
    private String f25766l;

    /* renamed from: m, reason: collision with root package name */
    private Paint f25767m;

    /* renamed from: p, reason: collision with root package name */
    private ObjectAnimator f25770p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f25771q;

    /* renamed from: r, reason: collision with root package name */
    private int f25772r;

    /* renamed from: s, reason: collision with root package name */
    private int f25773s;

    /* renamed from: e, reason: collision with root package name */
    private Path f25759e = new Path();

    /* renamed from: f, reason: collision with root package name */
    private RectF f25760f = new RectF();

    /* renamed from: h, reason: collision with root package name */
    private int f25762h = -16777216;

    /* renamed from: i, reason: collision with root package name */
    private Rect f25763i = new Rect();

    /* renamed from: j, reason: collision with root package name */
    private Rect f25764j = new Rect();

    /* renamed from: k, reason: collision with root package name */
    private Rect f25765k = new Rect();

    /* renamed from: n, reason: collision with root package name */
    private Rect f25768n = new Rect();

    /* renamed from: o, reason: collision with root package name */
    private float f25769o = 1.0f;

    /* renamed from: g, reason: collision with root package name */
    private Paint f25761g = new Paint(1);

    FastScrollPopup(Resources resources, a aVar) {
        this.f25756b = resources;
        this.f25755a = aVar;
        Paint paint = new Paint(1);
        this.f25767m = paint;
        paint.setAlpha(0);
        k(t7.a.c(this.f25756b, 32.0f));
        e(t7.a.b(this.f25756b, 62.0f));
    }

    private float[] b() {
        if (this.f25773s == 1) {
            int i10 = this.f25758d;
            return new float[]{i10, i10, i10, i10, i10, i10, i10, i10};
        }
        if (t7.a.a(this.f25756b)) {
            int i11 = this.f25758d;
            return new float[]{i11, i11, i11, i11, i11, i11, 0.0f, 0.0f};
        }
        int i12 = this.f25758d;
        return new float[]{i12, i12, i12, i12, 0.0f, 0.0f, i12, i12};
    }

    public void a(boolean z10) {
        if (this.f25771q != z10) {
            this.f25771q = z10;
            ObjectAnimator objectAnimator = this.f25770p;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            float[] fArr = new float[1];
            fArr[0] = z10 ? 1.0f : 0.0f;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "alpha", fArr);
            this.f25770p = ofFloat;
            ofFloat.setDuration(z10 ? 200L : 150L);
            this.f25770p.start();
        }
    }

    public void c(Canvas canvas) {
        float height;
        if (d()) {
            int save = canvas.save();
            Rect rect = this.f25765k;
            canvas.translate(rect.left, rect.top);
            this.f25764j.set(this.f25765k);
            this.f25764j.offsetTo(0, 0);
            this.f25759e.reset();
            this.f25760f.set(this.f25764j);
            float[] b10 = b();
            if (this.f25772r == 1) {
                Paint.FontMetrics fontMetrics = this.f25767m.getFontMetrics();
                height = ((this.f25765k.height() - fontMetrics.ascent) - fontMetrics.descent) / 2.0f;
            } else {
                height = (this.f25765k.height() + this.f25768n.height()) / 2.0f;
            }
            this.f25759e.addRoundRect(this.f25760f, b10, Path.Direction.CW);
            this.f25761g.setAlpha((int) (Color.alpha(this.f25762h) * this.f25769o));
            this.f25767m.setAlpha((int) (this.f25769o * 255.0f));
            canvas.drawPath(this.f25759e, this.f25761g);
            canvas.drawText(this.f25766l, (this.f25765k.width() - this.f25768n.width()) / 2.0f, height, this.f25767m);
            canvas.restoreToCount(save);
        }
    }

    public boolean d() {
        return this.f25769o > 0.0f && !TextUtils.isEmpty(this.f25766l);
    }

    public void e(int i10) {
        this.f25757c = i10;
        this.f25758d = i10 / 2;
        this.f25755a.invalidate(this.f25765k);
    }

    public void f(int i10) {
        this.f25762h = i10;
        this.f25761g.setColor(i10);
        this.f25755a.invalidate(this.f25765k);
    }

    public void g(int i10) {
        this.f25773s = i10;
    }

    @Keep
    public float getAlpha() {
        return this.f25769o;
    }

    public void h(int i10) {
        this.f25772r = i10;
    }

    public void i(String str) {
        if (str.equals(this.f25766l)) {
            return;
        }
        this.f25766l = str;
        this.f25767m.getTextBounds(str, 0, str.length(), this.f25768n);
        this.f25768n.right = (int) (r0.left + this.f25767m.measureText(str));
    }

    public void j(int i10) {
        this.f25767m.setColor(i10);
        this.f25755a.invalidate(this.f25765k);
    }

    public void k(int i10) {
        this.f25767m.setTextSize(i10);
        this.f25755a.invalidate(this.f25765k);
    }

    public void l(Typeface typeface) {
        this.f25767m.setTypeface(typeface);
        this.f25755a.invalidate(this.f25765k);
    }

    public Rect m(a aVar, int i10) {
        Rect rect;
        int max;
        this.f25763i.set(this.f25765k);
        if (d()) {
            int scrollBarWidth = aVar.getScrollBarWidth();
            int round = Math.round((this.f25757c - this.f25768n.height()) / 10.0f);
            int i11 = this.f25757c;
            int max2 = Math.max(i11, this.f25768n.width() + (round * 10));
            if (this.f25773s == 1) {
                this.f25765k.left = (aVar.getWidth() - max2) / 2;
                rect = this.f25765k;
                rect.right = rect.left + max2;
                max = (aVar.getHeight() - i11) / 2;
            } else {
                if (t7.a.a(this.f25756b)) {
                    this.f25765k.left = aVar.getScrollBarWidth() * 2;
                    Rect rect2 = this.f25765k;
                    rect2.right = rect2.left + max2;
                } else {
                    this.f25765k.right = aVar.getWidth() - (aVar.getScrollBarWidth() * 2);
                    Rect rect3 = this.f25765k;
                    rect3.left = rect3.right - max2;
                }
                this.f25765k.top = (((aVar.getPaddingTop() - aVar.getPaddingBottom()) + i10) - i11) + (aVar.getScrollBarThumbHeight() / 2);
                rect = this.f25765k;
                max = Math.max(aVar.getPaddingTop() + scrollBarWidth, Math.min(this.f25765k.top, ((aVar.getPaddingTop() + aVar.getHeight()) - scrollBarWidth) - i11));
            }
            rect.top = max;
            Rect rect4 = this.f25765k;
            rect4.bottom = rect4.top + i11;
        } else {
            this.f25765k.setEmpty();
        }
        this.f25763i.union(this.f25765k);
        return this.f25763i;
    }

    @Keep
    public void setAlpha(float f10) {
        this.f25769o = f10;
        this.f25755a.invalidate(this.f25765k);
    }
}
