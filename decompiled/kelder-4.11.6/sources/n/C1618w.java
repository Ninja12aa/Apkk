package n;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.TextView;
import g3.J1;
import i.AbstractC1449a;
import java.lang.ref.WeakReference;

/* renamed from: n.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1618w {

    /* renamed from: a, reason: collision with root package name */
    public final TextView f11216a;

    /* renamed from: b, reason: collision with root package name */
    public H1.E f11217b;

    /* renamed from: c, reason: collision with root package name */
    public H1.E f11218c;

    /* renamed from: d, reason: collision with root package name */
    public H1.E f11219d;

    /* renamed from: e, reason: collision with root package name */
    public H1.E f11220e;

    /* renamed from: f, reason: collision with root package name */
    public H1.E f11221f;

    /* renamed from: g, reason: collision with root package name */
    public H1.E f11222g;

    /* renamed from: h, reason: collision with root package name */
    public H1.E f11223h;

    /* renamed from: i, reason: collision with root package name */
    public final C1588F f11224i;
    public int j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f11225k = -1;

    /* renamed from: l, reason: collision with root package name */
    public Typeface f11226l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11227m;

    public C1618w(TextView textView) {
        this.f11216a = textView;
        this.f11224i = new C1588F(textView);
    }

    public static H1.E c(Context context, C1611o c1611o, int i5) {
        ColorStateList f6;
        synchronized (c1611o) {
            f6 = c1611o.f11197a.f(context, i5);
        }
        if (f6 == null) {
            return null;
        }
        H1.E e6 = new H1.E();
        e6.f1832b = true;
        e6.f1833c = f6;
        return e6;
    }

    public final void a(Drawable drawable, H1.E e6) {
        if (drawable == null || e6 == null) {
            return;
        }
        C1611o.c(drawable, e6, this.f11216a.getDrawableState());
    }

    public final void b() {
        H1.E e6 = this.f11217b;
        TextView textView = this.f11216a;
        if (e6 != null || this.f11218c != null || this.f11219d != null || this.f11220e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            a(compoundDrawables[0], this.f11217b);
            a(compoundDrawables[1], this.f11218c);
            a(compoundDrawables[2], this.f11219d);
            a(compoundDrawables[3], this.f11220e);
        }
        if (this.f11221f == null && this.f11222g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f11221f);
        a(compoundDrawablesRelative[2], this.f11222g);
    }

    /* JADX WARN: Removed duplicated region for block: B:174:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:189:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(android.util.AttributeSet r26, int r27) {
        /*
            Method dump skipped, instructions count: 991
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n.C1618w.d(android.util.AttributeSet, int):void");
    }

    public final void e(Context context, int i5) {
        String string;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i5, AbstractC1449a.f9974r);
        J1 j12 = new J1(context, obtainStyledAttributes);
        boolean hasValue = obtainStyledAttributes.hasValue(14);
        TextView textView = this.f11216a;
        if (hasValue) {
            textView.setAllCaps(obtainStyledAttributes.getBoolean(14, false));
        }
        int i6 = Build.VERSION.SDK_INT;
        if (obtainStyledAttributes.hasValue(0) && obtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        f(context, j12);
        if (i6 >= 26 && obtainStyledAttributes.hasValue(13) && (string = obtainStyledAttributes.getString(13)) != null) {
            AbstractC1616u.d(textView, string);
        }
        j12.j();
        Typeface typeface = this.f11226l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.j);
        }
    }

    public final void f(Context context, J1 j12) {
        String string;
        int i5 = this.j;
        TypedArray typedArray = (TypedArray) j12.f9191V;
        this.j = typedArray.getInt(2, i5);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 28) {
            int i7 = typedArray.getInt(11, -1);
            this.f11225k = i7;
            if (i7 != -1) {
                this.j &= 2;
            }
        }
        if (!typedArray.hasValue(10) && !typedArray.hasValue(12)) {
            if (typedArray.hasValue(1)) {
                this.f11227m = false;
                int i8 = typedArray.getInt(1, 1);
                if (i8 == 1) {
                    this.f11226l = Typeface.SANS_SERIF;
                    return;
                } else if (i8 == 2) {
                    this.f11226l = Typeface.SERIF;
                    return;
                } else {
                    if (i8 != 3) {
                        return;
                    }
                    this.f11226l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f11226l = null;
        int i9 = typedArray.hasValue(12) ? 12 : 10;
        int i10 = this.f11225k;
        int i11 = this.j;
        if (!context.isRestricted()) {
            try {
                Typeface f6 = j12.f(i9, this.j, new Z3.b(this, i10, i11, new WeakReference(this.f11216a)));
                if (f6 != null) {
                    if (i6 < 28 || this.f11225k == -1) {
                        this.f11226l = f6;
                    } else {
                        this.f11226l = AbstractC1617v.a(Typeface.create(f6, 0), this.f11225k, (this.j & 2) != 0);
                    }
                }
                this.f11227m = this.f11226l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f11226l != null || (string = typedArray.getString(i9)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f11225k == -1) {
            this.f11226l = Typeface.create(string, this.j);
        } else {
            this.f11226l = AbstractC1617v.a(Typeface.create(string, 0), this.f11225k, (this.j & 2) != 0);
        }
    }
}
