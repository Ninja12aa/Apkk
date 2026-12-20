package p371x6;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;
import android.util.TypedValue;
import androidx.annotation.NonNull;
import p302t0.g;

/* JADX INFO: compiled from: TextAppearance.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorStateList f37360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f37361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f37362c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f37363d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f37364e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f37365f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f37366g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f37367h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f37368i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ColorStateList f37369j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f37370k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f37371l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f37372m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Typeface f37373n;

    /* JADX INFO: compiled from: TextAppearance.java */
    public class a extends g.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ f f37374a;

        public a(f fVar) {
            this.f37374a = fVar;
        }

        @Override // t0.g.e
        public final void b(int i10) {
            d.this.f37372m = true;
            this.f37374a.a(i10);
        }

        @Override // t0.g.e
        public final void c(@NonNull Typeface typeface) {
            d dVar = d.this;
            dVar.f37373n = Typeface.create(typeface, dVar.f37362c);
            dVar.f37372m = true;
            this.f37374a.b(dVar.f37373n, false);
        }
    }

    public d(@NonNull Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, p006a6.a.f10547K);
        this.f37370k = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        this.f37369j = c.a(context, typedArrayObtainStyledAttributes, 3);
        c.a(context, typedArrayObtainStyledAttributes, 4);
        c.a(context, typedArrayObtainStyledAttributes, 5);
        this.f37362c = typedArrayObtainStyledAttributes.getInt(2, 0);
        this.f37363d = typedArrayObtainStyledAttributes.getInt(1, 1);
        int i11 = typedArrayObtainStyledAttributes.hasValue(12) ? 12 : 10;
        this.f37371l = typedArrayObtainStyledAttributes.getResourceId(i11, 0);
        this.f37361b = typedArrayObtainStyledAttributes.getString(i11);
        typedArrayObtainStyledAttributes.getBoolean(14, false);
        this.f37360a = c.a(context, typedArrayObtainStyledAttributes, 6);
        this.f37364e = typedArrayObtainStyledAttributes.getFloat(7, 0.0f);
        this.f37365f = typedArrayObtainStyledAttributes.getFloat(8, 0.0f);
        this.f37366g = typedArrayObtainStyledAttributes.getFloat(9, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i10, p006a6.a.f10537A);
        this.f37367h = typedArrayObtainStyledAttributes2.hasValue(0);
        this.f37368i = typedArrayObtainStyledAttributes2.getFloat(0, 0.0f);
        typedArrayObtainStyledAttributes2.recycle();
    }

    public final void a() {
        String str;
        Typeface typeface = this.f37373n;
        int i10 = this.f37362c;
        if (typeface == null && (str = this.f37361b) != null) {
            this.f37373n = Typeface.create(str, i10);
        }
        if (this.f37373n == null) {
            int i11 = this.f37363d;
            if (i11 == 1) {
                this.f37373n = Typeface.SANS_SERIF;
            } else if (i11 == 2) {
                this.f37373n = Typeface.SERIF;
            } else if (i11 != 3) {
                this.f37373n = Typeface.DEFAULT;
            } else {
                this.f37373n = Typeface.MONOSPACE;
            }
            this.f37373n = Typeface.create(this.f37373n, i10);
        }
    }

    @NonNull
    public final Typeface b(@NonNull Context context) {
        if (this.f37372m) {
            return this.f37373n;
        }
        if (!context.isRestricted()) {
            try {
                Typeface typefaceA = g.a(context, this.f37371l);
                this.f37373n = typefaceA;
                if (typefaceA != null) {
                    this.f37373n = Typeface.create(typefaceA, this.f37362c);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e10) {
                Log.d("TextAppearance", "Error loading font " + this.f37361b, e10);
            }
        }
        a();
        this.f37372m = true;
        return this.f37373n;
    }

    public final void c(@NonNull Context context, @NonNull f fVar) {
        if (d(context)) {
            b(context);
        } else {
            a();
        }
        int i10 = this.f37371l;
        if (i10 == 0) {
            this.f37372m = true;
        }
        if (this.f37372m) {
            fVar.b(this.f37373n, true);
            return;
        }
        try {
            a aVar = new a(fVar);
            ThreadLocal<TypedValue> threadLocal = g.f36002a;
            if (context.isRestricted()) {
                aVar.a(-4);
            } else {
                g.b(context, i10, new TypedValue(), 0, aVar, false, false);
            }
        } catch (Resources.NotFoundException unused) {
            this.f37372m = true;
            fVar.a(1);
        } catch (Exception e10) {
            Log.d("TextAppearance", "Error loading font " + this.f37361b, e10);
            this.f37372m = true;
            fVar.a(-3);
        }
    }

    public final boolean d(Context context) {
        Typeface typefaceB = null;
        int i10 = this.f37371l;
        if (i10 != 0) {
            ThreadLocal<TypedValue> threadLocal = g.f36002a;
            if (!context.isRestricted()) {
                typefaceB = g.b(context, i10, new TypedValue(), 0, null, false, true);
            }
        }
        return typefaceB != null;
    }

    public final void e(@NonNull Context context, @NonNull TextPaint textPaint, @NonNull f fVar) {
        f(context, textPaint, fVar);
        ColorStateList colorStateList = this.f37369j;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        ColorStateList colorStateList2 = this.f37360a;
        textPaint.setShadowLayer(this.f37366g, this.f37364e, this.f37365f, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public final void f(@NonNull Context context, @NonNull TextPaint textPaint, @NonNull f fVar) {
        if (d(context)) {
            g(context, textPaint, b(context));
            return;
        }
        a();
        g(context, textPaint, this.f37373n);
        c(context, new e(this, context, textPaint, fVar));
    }

    public final void g(@NonNull Context context, @NonNull TextPaint textPaint, @NonNull Typeface typeface) {
        Typeface typefaceA = g.a(context.getResources().getConfiguration(), typeface);
        if (typefaceA != null) {
            typeface = typefaceA;
        }
        textPaint.setTypeface(typeface);
        int i10 = (~typeface.getStyle()) & this.f37362c;
        textPaint.setFakeBoldText((i10 & 1) != 0);
        textPaint.setTextSkewX((i10 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f37370k);
        if (this.f37367h) {
            textPaint.setLetterSpacing(this.f37368i);
        }
    }
}
