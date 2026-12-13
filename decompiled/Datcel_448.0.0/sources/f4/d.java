package f4;

import E2.e;
import K.k;
import P7.i;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;
import android.util.TypedValue;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final ColorStateList f11977a;

    /* renamed from: b, reason: collision with root package name */
    public final String f11978b;

    /* renamed from: c, reason: collision with root package name */
    public final int f11979c;

    /* renamed from: d, reason: collision with root package name */
    public final int f11980d;

    /* renamed from: e, reason: collision with root package name */
    public final float f11981e;

    /* renamed from: f, reason: collision with root package name */
    public final float f11982f;

    /* renamed from: g, reason: collision with root package name */
    public final float f11983g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f11984h;

    /* renamed from: i, reason: collision with root package name */
    public final float f11985i;

    /* renamed from: j, reason: collision with root package name */
    public final ColorStateList f11986j;

    /* renamed from: k, reason: collision with root package name */
    public float f11987k;
    public final int l;
    public boolean m = false;

    /* renamed from: n, reason: collision with root package name */
    public Typeface f11988n;

    public d(Context context, int i9) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i9, O3.a.f5009y);
        this.f11987k = obtainStyledAttributes.getDimension(0, 0.0f);
        this.f11986j = D3.c.E(context, obtainStyledAttributes, 3);
        D3.c.E(context, obtainStyledAttributes, 4);
        D3.c.E(context, obtainStyledAttributes, 5);
        this.f11979c = obtainStyledAttributes.getInt(2, 0);
        this.f11980d = obtainStyledAttributes.getInt(1, 1);
        int i10 = obtainStyledAttributes.hasValue(12) ? 12 : 10;
        this.l = obtainStyledAttributes.getResourceId(i10, 0);
        this.f11978b = obtainStyledAttributes.getString(i10);
        obtainStyledAttributes.getBoolean(14, false);
        this.f11977a = D3.c.E(context, obtainStyledAttributes, 6);
        this.f11981e = obtainStyledAttributes.getFloat(7, 0.0f);
        this.f11982f = obtainStyledAttributes.getFloat(8, 0.0f);
        this.f11983g = obtainStyledAttributes.getFloat(9, 0.0f);
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(i9, O3.a.f5001q);
        this.f11984h = obtainStyledAttributes2.hasValue(0);
        this.f11985i = obtainStyledAttributes2.getFloat(0, 0.0f);
        obtainStyledAttributes2.recycle();
    }

    public final void a() {
        String str;
        Typeface typeface = this.f11988n;
        int i9 = this.f11979c;
        if (typeface == null && (str = this.f11978b) != null) {
            this.f11988n = Typeface.create(str, i9);
        }
        if (this.f11988n == null) {
            int i10 = this.f11980d;
            if (i10 == 1) {
                this.f11988n = Typeface.SANS_SERIF;
            } else if (i10 == 2) {
                this.f11988n = Typeface.SERIF;
            } else if (i10 != 3) {
                this.f11988n = Typeface.DEFAULT;
            } else {
                this.f11988n = Typeface.MONOSPACE;
            }
            this.f11988n = Typeface.create(this.f11988n, i9);
        }
    }

    public final Typeface b(Context context) {
        if (this.m) {
            return this.f11988n;
        }
        if (!context.isRestricted()) {
            try {
                Typeface a2 = k.a(context, this.l);
                this.f11988n = a2;
                if (a2 != null) {
                    this.f11988n = Typeface.create(a2, this.f11979c);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e9) {
                Log.d("TextAppearance", "Error loading font " + this.f11978b, e9);
            }
        }
        a();
        this.m = true;
        return this.f11988n;
    }

    public final void c(Context context, e eVar) {
        if (d(context)) {
            b(context);
        } else {
            a();
        }
        int i9 = this.l;
        if (i9 == 0) {
            this.m = true;
        }
        if (this.m) {
            eVar.A(this.f11988n, true);
            return;
        }
        try {
            b bVar = new b(this, eVar);
            ThreadLocal threadLocal = k.f4012a;
            if (context.isRestricted()) {
                bVar.a(-4);
            } else {
                k.b(context, i9, new TypedValue(), 0, bVar, false, false);
            }
        } catch (Resources.NotFoundException unused) {
            this.m = true;
            eVar.z(1);
        } catch (Exception e9) {
            Log.d("TextAppearance", "Error loading font " + this.f11978b, e9);
            this.m = true;
            eVar.z(-3);
        }
    }

    public final boolean d(Context context) {
        Typeface typeface = null;
        int i9 = this.l;
        if (i9 != 0) {
            ThreadLocal threadLocal = k.f4012a;
            if (!context.isRestricted()) {
                typeface = k.b(context, i9, new TypedValue(), 0, null, false, true);
            }
        }
        return typeface != null;
    }

    public final void e(Context context, TextPaint textPaint, e eVar) {
        f(context, textPaint, eVar);
        ColorStateList colorStateList = this.f11986j;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        ColorStateList colorStateList2 = this.f11977a;
        textPaint.setShadowLayer(this.f11983g, this.f11981e, this.f11982f, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public final void f(Context context, TextPaint textPaint, e eVar) {
        if (d(context)) {
            g(context, textPaint, b(context));
            return;
        }
        a();
        g(context, textPaint, this.f11988n);
        c(context, new c(this, context, textPaint, eVar));
    }

    public final void g(Context context, TextPaint textPaint, Typeface typeface) {
        Typeface q4 = i.q(context.getResources().getConfiguration(), typeface);
        if (q4 != null) {
            typeface = q4;
        }
        textPaint.setTypeface(typeface);
        int i9 = (~typeface.getStyle()) & this.f11979c;
        textPaint.setFakeBoldText((i9 & 1) != 0);
        textPaint.setTextSkewX((i9 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f11987k);
        if (this.f11984h) {
            textPaint.setLetterSpacing(this.f11985i);
        }
    }
}
