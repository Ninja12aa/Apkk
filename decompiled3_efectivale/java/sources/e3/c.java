package e3;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import androidx.core.content.res.g;
import t2.k;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final ColorStateList f11701a;

    /* renamed from: b, reason: collision with root package name */
    public final ColorStateList f11702b;

    /* renamed from: c, reason: collision with root package name */
    public final ColorStateList f11703c;

    /* renamed from: d, reason: collision with root package name */
    public final String f11704d;

    /* renamed from: e, reason: collision with root package name */
    public final int f11705e;

    /* renamed from: f, reason: collision with root package name */
    public final int f11706f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f11707g;

    /* renamed from: h, reason: collision with root package name */
    public final float f11708h;

    /* renamed from: i, reason: collision with root package name */
    public final float f11709i;

    /* renamed from: j, reason: collision with root package name */
    public final float f11710j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f11711k;

    /* renamed from: l, reason: collision with root package name */
    public final float f11712l;

    /* renamed from: m, reason: collision with root package name */
    private ColorStateList f11713m;

    /* renamed from: n, reason: collision with root package name */
    private float f11714n;

    /* renamed from: o, reason: collision with root package name */
    private final int f11715o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f11716p = false;

    /* renamed from: q, reason: collision with root package name */
    private Typeface f11717q;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public class a extends g.e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f11718a;

        a(e eVar) {
            this.f11718a = eVar;
        }

        @Override // androidx.core.content.res.g.e
        public void f(int i6) {
            c.this.f11716p = true;
            this.f11718a.a(i6);
        }

        @Override // androidx.core.content.res.g.e
        public void g(Typeface typeface) {
            c cVar = c.this;
            cVar.f11717q = Typeface.create(typeface, cVar.f11705e);
            c.this.f11716p = true;
            this.f11718a.b(c.this.f11717q, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public class b extends e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f11720a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ TextPaint f11721b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ e f11722c;

        b(Context context, TextPaint textPaint, e eVar) {
            this.f11720a = context;
            this.f11721b = textPaint;
            this.f11722c = eVar;
        }

        @Override // e3.e
        public void a(int i6) {
            this.f11722c.a(i6);
        }

        @Override // e3.e
        public void b(Typeface typeface, boolean z6) {
            c.this.p(this.f11720a, this.f11721b, typeface);
            this.f11722c.b(typeface, z6);
        }
    }

    public c(Context context, int i6) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i6, k.f14886a6);
        l(obtainStyledAttributes.getDimension(k.f14894b6, 0.0f));
        k(e3.b.a(context, obtainStyledAttributes, k.e6));
        this.f11701a = e3.b.a(context, obtainStyledAttributes, k.f6);
        this.f11702b = e3.b.a(context, obtainStyledAttributes, k.g6);
        this.f11705e = obtainStyledAttributes.getInt(k.d6, 0);
        this.f11706f = obtainStyledAttributes.getInt(k.f14902c6, 1);
        int e6 = e3.b.e(obtainStyledAttributes, k.m6, k.l6);
        this.f11715o = obtainStyledAttributes.getResourceId(e6, 0);
        this.f11704d = obtainStyledAttributes.getString(e6);
        this.f11707g = obtainStyledAttributes.getBoolean(k.n6, false);
        this.f11703c = e3.b.a(context, obtainStyledAttributes, k.h6);
        this.f11708h = obtainStyledAttributes.getFloat(k.i6, 0.0f);
        this.f11709i = obtainStyledAttributes.getFloat(k.j6, 0.0f);
        this.f11710j = obtainStyledAttributes.getFloat(k.k6, 0.0f);
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(i6, k.N3);
        int i7 = k.O3;
        this.f11711k = obtainStyledAttributes2.hasValue(i7);
        this.f11712l = obtainStyledAttributes2.getFloat(i7, 0.0f);
        obtainStyledAttributes2.recycle();
    }

    private void d() {
        String str;
        if (this.f11717q == null && (str = this.f11704d) != null) {
            this.f11717q = Typeface.create(str, this.f11705e);
        }
        if (this.f11717q == null) {
            int i6 = this.f11706f;
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 3) {
                        this.f11717q = Typeface.DEFAULT;
                    } else {
                        this.f11717q = Typeface.MONOSPACE;
                    }
                } else {
                    this.f11717q = Typeface.SERIF;
                }
            } else {
                this.f11717q = Typeface.SANS_SERIF;
            }
            this.f11717q = Typeface.create(this.f11717q, this.f11705e);
        }
    }

    private boolean m(Context context) {
        Typeface typeface;
        if (d.a()) {
            return true;
        }
        int i6 = this.f11715o;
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
        return this.f11717q;
    }

    public Typeface f(Context context) {
        if (this.f11716p) {
            return this.f11717q;
        }
        if (!context.isRestricted()) {
            try {
                Typeface g6 = androidx.core.content.res.g.g(context, this.f11715o);
                this.f11717q = g6;
                if (g6 != null) {
                    this.f11717q = Typeface.create(g6, this.f11705e);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException | Exception unused) {
            }
        }
        d();
        this.f11716p = true;
        return this.f11717q;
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
        int i6 = this.f11715o;
        if (i6 == 0) {
            this.f11716p = true;
        }
        if (this.f11716p) {
            eVar.b(this.f11717q, true);
            return;
        }
        try {
            androidx.core.content.res.g.i(context, i6, new a(eVar), null);
        } catch (Resources.NotFoundException unused) {
            this.f11716p = true;
            eVar.a(1);
        } catch (Exception unused2) {
            this.f11716p = true;
            eVar.a(-3);
        }
    }

    public ColorStateList i() {
        return this.f11713m;
    }

    public float j() {
        return this.f11714n;
    }

    public void k(ColorStateList colorStateList) {
        this.f11713m = colorStateList;
    }

    public void l(float f6) {
        this.f11714n = f6;
    }

    public void n(Context context, TextPaint textPaint, e eVar) {
        int i6;
        int i7;
        o(context, textPaint, eVar);
        ColorStateList colorStateList = this.f11713m;
        if (colorStateList != null) {
            i6 = colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor());
        } else {
            i6 = -16777216;
        }
        textPaint.setColor(i6);
        float f6 = this.f11710j;
        float f7 = this.f11708h;
        float f8 = this.f11709i;
        ColorStateList colorStateList2 = this.f11703c;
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
        int i6 = this.f11705e & (~typeface.getStyle());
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
        textPaint.setTextSize(this.f11714n);
        if (this.f11711k) {
            textPaint.setLetterSpacing(this.f11712l);
        }
    }
}
