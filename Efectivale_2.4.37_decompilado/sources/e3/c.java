package e3;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import androidx.core.content.res.g;
import t2.k;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final ColorStateList f11704a;

    /* renamed from: b, reason: collision with root package name */
    public final ColorStateList f11705b;

    /* renamed from: c, reason: collision with root package name */
    public final ColorStateList f11706c;

    /* renamed from: d, reason: collision with root package name */
    public final String f11707d;

    /* renamed from: e, reason: collision with root package name */
    public final int f11708e;

    /* renamed from: f, reason: collision with root package name */
    public final int f11709f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f11710g;

    /* renamed from: h, reason: collision with root package name */
    public final float f11711h;

    /* renamed from: i, reason: collision with root package name */
    public final float f11712i;

    /* renamed from: j, reason: collision with root package name */
    public final float f11713j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f11714k;

    /* renamed from: l, reason: collision with root package name */
    public final float f11715l;

    /* renamed from: m, reason: collision with root package name */
    private ColorStateList f11716m;

    /* renamed from: n, reason: collision with root package name */
    private float f11717n;

    /* renamed from: o, reason: collision with root package name */
    private final int f11718o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f11719p = false;

    /* renamed from: q, reason: collision with root package name */
    private Typeface f11720q;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a extends g.e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f11721a;

        a(e eVar) {
            this.f11721a = eVar;
        }

        @Override // androidx.core.content.res.g.e
        public void f(int i6) {
            c.this.f11719p = true;
            this.f11721a.a(i6);
        }

        @Override // androidx.core.content.res.g.e
        public void g(Typeface typeface) {
            c cVar = c.this;
            cVar.f11720q = Typeface.create(typeface, cVar.f11708e);
            c.this.f11719p = true;
            this.f11721a.b(c.this.f11720q, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b extends e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f11723a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ TextPaint f11724b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ e f11725c;

        b(Context context, TextPaint textPaint, e eVar) {
            this.f11723a = context;
            this.f11724b = textPaint;
            this.f11725c = eVar;
        }

        @Override // e3.e
        public void a(int i6) {
            this.f11725c.a(i6);
        }

        @Override // e3.e
        public void b(Typeface typeface, boolean z6) {
            c.this.p(this.f11723a, this.f11724b, typeface);
            this.f11725c.b(typeface, z6);
        }
    }

    public c(Context context, int i6) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i6, k.f14888a6);
        l(obtainStyledAttributes.getDimension(k.f14896b6, 0.0f));
        k(e3.b.a(context, obtainStyledAttributes, k.e6));
        this.f11704a = e3.b.a(context, obtainStyledAttributes, k.f6);
        this.f11705b = e3.b.a(context, obtainStyledAttributes, k.g6);
        this.f11708e = obtainStyledAttributes.getInt(k.d6, 0);
        this.f11709f = obtainStyledAttributes.getInt(k.f14904c6, 1);
        int e6 = e3.b.e(obtainStyledAttributes, k.m6, k.l6);
        this.f11718o = obtainStyledAttributes.getResourceId(e6, 0);
        this.f11707d = obtainStyledAttributes.getString(e6);
        this.f11710g = obtainStyledAttributes.getBoolean(k.n6, false);
        this.f11706c = e3.b.a(context, obtainStyledAttributes, k.h6);
        this.f11711h = obtainStyledAttributes.getFloat(k.i6, 0.0f);
        this.f11712i = obtainStyledAttributes.getFloat(k.j6, 0.0f);
        this.f11713j = obtainStyledAttributes.getFloat(k.k6, 0.0f);
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(i6, k.N3);
        int i7 = k.O3;
        this.f11714k = obtainStyledAttributes2.hasValue(i7);
        this.f11715l = obtainStyledAttributes2.getFloat(i7, 0.0f);
        obtainStyledAttributes2.recycle();
    }

    private void d() {
        String str;
        if (this.f11720q == null && (str = this.f11707d) != null) {
            this.f11720q = Typeface.create(str, this.f11708e);
        }
        if (this.f11720q == null) {
            int i6 = this.f11709f;
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 3) {
                        this.f11720q = Typeface.DEFAULT;
                    } else {
                        this.f11720q = Typeface.MONOSPACE;
                    }
                } else {
                    this.f11720q = Typeface.SERIF;
                }
            } else {
                this.f11720q = Typeface.SANS_SERIF;
            }
            this.f11720q = Typeface.create(this.f11720q, this.f11708e);
        }
    }

    private boolean m(Context context) {
        Typeface typeface;
        if (d.a()) {
            return true;
        }
        int i6 = this.f11718o;
        if (i6 != 0) {
            typeface = androidx.core.content.res.g.c(context, i6);
        } else {
            typeface = null;
        }
        if (typeface != null) {
            return true;
        }
        return false;
    }

    public Typeface e() {
        d();
        return this.f11720q;
    }

    public Typeface f(Context context) {
        if (this.f11719p) {
            return this.f11720q;
        }
        if (!context.isRestricted()) {
            try {
                Typeface g6 = androidx.core.content.res.g.g(context, this.f11718o);
                this.f11720q = g6;
                if (g6 != null) {
                    this.f11720q = Typeface.create(g6, this.f11708e);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException | Exception unused) {
            }
        }
        d();
        this.f11719p = true;
        return this.f11720q;
    }

    public void g(Context context, TextPaint textPaint, e eVar) {
        p(context, textPaint, e());
        h(context, new b(context, textPaint, eVar));
    }

    public void h(Context context, e eVar) {
        if (m(context)) {
            f(context);
        } else {
            d();
        }
        int i6 = this.f11718o;
        if (i6 == 0) {
            this.f11719p = true;
        }
        if (this.f11719p) {
            eVar.b(this.f11720q, true);
            return;
        }
        try {
            androidx.core.content.res.g.i(context, i6, new a(eVar), null);
        } catch (Resources.NotFoundException unused) {
            this.f11719p = true;
            eVar.a(1);
        } catch (Exception unused2) {
            this.f11719p = true;
            eVar.a(-3);
        }
    }

    public ColorStateList i() {
        return this.f11716m;
    }

    public float j() {
        return this.f11717n;
    }

    public void k(ColorStateList colorStateList) {
        this.f11716m = colorStateList;
    }

    public void l(float f6) {
        this.f11717n = f6;
    }

    public void n(Context context, TextPaint textPaint, e eVar) {
        int i6;
        int i7;
        o(context, textPaint, eVar);
        ColorStateList colorStateList = this.f11716m;
        if (colorStateList != null) {
            i6 = colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor());
        } else {
            i6 = -16777216;
        }
        textPaint.setColor(i6);
        float f6 = this.f11713j;
        float f7 = this.f11711h;
        float f8 = this.f11712i;
        ColorStateList colorStateList2 = this.f11706c;
        if (colorStateList2 != null) {
            i7 = colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor());
        } else {
            i7 = 0;
        }
        textPaint.setShadowLayer(f6, f7, f8, i7);
    }

    public void o(Context context, TextPaint textPaint, e eVar) {
        if (m(context)) {
            p(context, textPaint, f(context));
        } else {
            g(context, textPaint, eVar);
        }
    }

    public void p(Context context, TextPaint textPaint, Typeface typeface) {
        boolean z6;
        float f6;
        Typeface a7 = g.a(context, typeface);
        if (a7 != null) {
            typeface = a7;
        }
        textPaint.setTypeface(typeface);
        int i6 = this.f11708e & (~typeface.getStyle());
        if ((i6 & 1) != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        textPaint.setFakeBoldText(z6);
        if ((i6 & 2) != 0) {
            f6 = -0.25f;
        } else {
            f6 = 0.0f;
        }
        textPaint.setTextSkewX(f6);
        textPaint.setTextSize(this.f11717n);
        if (this.f11714k) {
            textPaint.setLetterSpacing(this.f11715l);
        }
    }
}
