package n5;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import e3.u;
import p3.v;
import u3.g0;

/* loaded from: classes.dex */
public class b extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    private final Context f31548a;

    /* renamed from: c, reason: collision with root package name */
    private float f31550c;

    /* renamed from: d, reason: collision with root package name */
    private float f31551d;

    /* renamed from: e, reason: collision with root package name */
    private float f31552e;

    /* renamed from: f, reason: collision with root package name */
    private float f31553f;

    /* renamed from: g, reason: collision with root package name */
    private Paint f31554g;

    /* renamed from: h, reason: collision with root package name */
    private Paint f31555h;

    /* renamed from: i, reason: collision with root package name */
    private Paint f31556i;

    /* renamed from: j, reason: collision with root package name */
    private v f31557j;

    /* renamed from: k, reason: collision with root package name */
    private Drawable f31558k;

    /* renamed from: l, reason: collision with root package name */
    private float f31559l = 1.0f;

    /* renamed from: m, reason: collision with root package name */
    private String f31560m = "";

    /* renamed from: n, reason: collision with root package name */
    private boolean f31561n = false;

    /* renamed from: b, reason: collision with root package name */
    private float f31549b = g0.f34458c.f(10);

    public b(Context context) {
        this.f31548a = context;
        Paint paint = new Paint();
        this.f31554g = paint;
        paint.setColor(-65536);
        this.f31554g.setAntiAlias(true);
        this.f31554g.setStyle(Paint.Style.FILL);
        this.f31554g.setFilterBitmap(true);
        this.f31554g.setDither(true);
        Paint paint2 = new Paint();
        this.f31556i = paint2;
        paint2.setColor(-1);
        this.f31556i.setTypeface(Typeface.DEFAULT_BOLD);
        this.f31556i.setTextSize(this.f31549b);
        this.f31556i.setAntiAlias(true);
        this.f31556i.setFilterBitmap(true);
        this.f31556i.setDither(true);
        this.f31556i.setTextAlign(Paint.Align.CENTER);
    }

    private float a(e3.u uVar) {
        if (uVar == null) {
            return 1.0f;
        }
        u.a aVar = uVar.f27218a;
        u.a aVar2 = u.a.PIXELS;
        float f10 = uVar.f27219b;
        return aVar == aVar2 ? f10 : f10 / 100.0f;
    }

    private float b(float f10, e3.u uVar) {
        if (uVar == null) {
            return 0.0f;
        }
        return uVar.f27218a == u.a.PIXELS ? uVar.f27219b : f10 * (uVar.f27219b / 100.0f);
    }

    public void c(String str) {
        this.f31560m = str;
        this.f31561n = g0.f34473r.t(str, -1) >= 0;
        invalidateSelf();
    }

    public void d(p3.j jVar) {
        Paint paint;
        DashPathEffect dashPathEffect;
        if (jVar != null) {
            String W0 = jVar.W0();
            if (W0 != null && W0.length() > 0) {
                this.f31558k = g0.f34462g.o(this.f31548a, W0);
            }
            if (this.f31558k != null) {
                this.f31554g = null;
            } else {
                Integer t10 = t.t(jVar.V0());
                if (t10 != null) {
                    if (t10.intValue() == 0) {
                        this.f31554g = null;
                    } else {
                        this.f31554g.setColor(t10.intValue());
                    }
                }
                Integer t11 = t.t(jVar.Y0());
                if (t11 != null) {
                    Paint paint2 = new Paint();
                    this.f31555h = paint2;
                    paint2.setColor(t11.intValue());
                    this.f31555h.setAntiAlias(true);
                    this.f31555h.setStyle(Paint.Style.STROKE);
                    this.f31555h.setFilterBitmap(true);
                    this.f31555h.setDither(true);
                    this.f31555h.setStrokeWidth(jVar.a1());
                    String Z0 = jVar.Z0();
                    if (Z0 != null) {
                        if (Z0.equalsIgnoreCase("dotted")) {
                            paint = this.f31555h;
                            dashPathEffect = new DashPathEffect(new float[]{3.0f, 8.0f}, 0.0f);
                        } else if (Z0.equalsIgnoreCase("dashed")) {
                            paint = this.f31555h;
                            dashPathEffect = new DashPathEffect(new float[]{12.0f, 12.0f}, 0.0f);
                        }
                        paint.setPathEffect(dashPathEffect);
                    }
                }
            }
            Integer t12 = t.t(jVar.c1());
            if (t12 != null) {
                this.f31556i.setColor(t12.intValue());
            }
            String b10 = jVar.k1().b();
            Typeface a10 = x3.v.d(b10) ? g0.f34460e.a(jVar.Z1(), b10, jVar.k1().h().intValue(), jVar.k1().c(), new z3.b(this.f31556i)) : null;
            Integer g10 = jVar.k1().g();
            if (g10 == null || g10.intValue() == 0) {
                if (a10 != null) {
                    this.f31556i.setTypeface(a10);
                }
            } else if (a10 != null) {
                this.f31556i.setTypeface(Typeface.create(a10, g10.intValue()));
            } else {
                Paint paint3 = this.f31556i;
                paint3.setTypeface(Typeface.create(paint3.getTypeface(), g10.intValue()));
            }
            Integer f10 = jVar.k1().f();
            if (f10 != null) {
                float intValue = f10.intValue();
                this.f31549b = intValue;
                this.f31556i.setTextSize(intValue);
            }
            this.f31550c = Math.max(jVar.H1().f32564a, 2);
            this.f31551d = Math.max(jVar.H1().f32566c, 2);
            this.f31552e = Math.max(jVar.H1().f32565b, 1);
            this.f31553f = Math.max(jVar.H1().f32567d, 1);
            this.f31557j = jVar.m2();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f31561n) {
            Rect bounds = getBounds();
            float f10 = bounds.right - bounds.left;
            float f11 = bounds.bottom - bounds.top;
            Paint.FontMetrics fontMetrics = this.f31556i.getFontMetrics();
            float f12 = (((fontMetrics.bottom - fontMetrics.top) + this.f31552e) + this.f31553f) / 2.0f;
            canvas.save();
            if (this.f31557j != null) {
                float f13 = f12 * 2.0f;
                float b10 = b(Math.max(f10, f13), this.f31557j.j());
                float b11 = b(Math.max(f11, f13), this.f31557j.k());
                if (b10 != 0.0f || b11 != 0.0f) {
                    canvas.translate(b10, b11);
                }
                float a10 = a(this.f31557j.e());
                float a11 = a(this.f31557j.f());
                if (a10 != 1.0f || a11 != 1.0f) {
                    canvas.scale(a10, a11);
                }
            }
            if (this.f31559l != 1.0f) {
                canvas.translate(f10, 0.0f);
                float f14 = this.f31559l;
                canvas.scale(f14, f14);
                canvas.translate(-f10, -0.0f);
            }
            if (this.f31558k != null) {
                float f15 = f10 - f12;
                float f16 = 0.0f - f12;
                float max = (f12 * 2.0f) / Math.max(r0.getIntrinsicWidth(), this.f31558k.getIntrinsicHeight());
                canvas.translate(f15, f16);
                canvas.scale(max, max);
                Drawable drawable = this.f31558k;
                drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), this.f31558k.getIntrinsicHeight());
                this.f31558k.draw(canvas);
                float f17 = 1.0f / max;
                canvas.scale(f17, f17);
                canvas.translate(-f15, -f16);
            }
            Rect rect = new Rect();
            Paint paint = this.f31556i;
            String str = this.f31560m;
            paint.getTextBounds(str, 0, str.length(), rect);
            float f18 = rect.right - rect.left;
            float f19 = rect.bottom - rect.top;
            float f20 = f18 + this.f31550c + this.f31551d;
            if (f20 < f12 * 2.0f) {
                Paint paint2 = this.f31554g;
                if (paint2 != null) {
                    canvas.drawCircle(f10, 0.0f, f12, paint2);
                }
                Paint paint3 = this.f31555h;
                if (paint3 != null) {
                    canvas.drawCircle(f10, 0.0f, f12, paint3);
                }
            } else {
                float f21 = f20 / 2.0f;
                float f22 = f10 - f21;
                float f23 = f21 + f10;
                float f24 = 0.0f - f12;
                float f25 = f12 + 0.0f;
                Paint paint4 = this.f31554g;
                if (paint4 != null) {
                    canvas.drawOval(f22, f24, f23, f25, paint4);
                }
                Paint paint5 = this.f31555h;
                if (paint5 != null) {
                    canvas.drawOval(f22, f24, f23, f25, paint5);
                }
            }
            canvas.drawText(this.f31560m, (f10 + this.f31550c) - this.f31551d, ((0.0f + (f19 / 2.0f)) + this.f31552e) - this.f31553f, this.f31556i);
            canvas.restore();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
