package n;

import O2.AbstractC0192d7;
import O2.AbstractC0371v7;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.TextView;
import i.AbstractC1040a;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: n.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1441w {

    /* renamed from: a, reason: collision with root package name */
    public final TextView f12013a;

    /* renamed from: b, reason: collision with root package name */
    public t0 f12014b;

    /* renamed from: c, reason: collision with root package name */
    public t0 f12015c;

    /* renamed from: d, reason: collision with root package name */
    public t0 f12016d;

    /* renamed from: e, reason: collision with root package name */
    public t0 f12017e;

    /* renamed from: f, reason: collision with root package name */
    public t0 f12018f;

    /* renamed from: g, reason: collision with root package name */
    public t0 f12019g;

    /* renamed from: h, reason: collision with root package name */
    public t0 f12020h;

    /* renamed from: i, reason: collision with root package name */
    public final F f12021i;
    public int j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f12022k = -1;

    /* renamed from: l, reason: collision with root package name */
    public Typeface f12023l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12024m;

    public C1441w(TextView textView) {
        this.f12013a = textView;
        this.f12021i = new F(textView);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, n.t0] */
    public static t0 c(Context context, C1434o c1434o, int i6) {
        ColorStateList f2;
        synchronized (c1434o) {
            f2 = c1434o.f11991a.f(context, i6);
        }
        if (f2 != null) {
            ?? obj = new Object();
            obj.f12008b = true;
            obj.f12009c = f2;
            return obj;
        }
        return null;
    }

    public final void a(Drawable drawable, t0 t0Var) {
        if (drawable != null && t0Var != null) {
            C1434o.c(drawable, t0Var, this.f12013a.getDrawableState());
        }
    }

    public final void b() {
        t0 t0Var = this.f12014b;
        TextView textView = this.f12013a;
        if (t0Var != null || this.f12015c != null || this.f12016d != null || this.f12017e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            a(compoundDrawables[0], this.f12014b);
            a(compoundDrawables[1], this.f12015c);
            a(compoundDrawables[2], this.f12016d);
            a(compoundDrawables[3], this.f12017e);
        }
        if (this.f12018f == null && this.f12019g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f12018f);
        a(compoundDrawablesRelative[2], this.f12019g);
    }

    /* JADX WARN: Removed duplicated region for block: B:177:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:192:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(AttributeSet attributeSet, int i6) {
        C1434o c1434o;
        boolean z3;
        boolean z4;
        String str;
        String str2;
        float f2;
        float f6;
        float f7;
        float f8;
        char c6;
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        Drawable drawable4;
        Drawable drawable5;
        Drawable drawable6;
        int i7;
        float f9;
        int i8;
        ColorStateList colorStateList;
        int resourceId;
        int i9;
        int resourceId2;
        int[] iArr = AbstractC1040a.f7688g;
        int[] iArr2 = AbstractC1040a.f7698r;
        F f10 = this.f12021i;
        TextView textView = this.f12013a;
        Context context = textView.getContext();
        PorterDuff.Mode mode = C1434o.f11989b;
        synchronized (C1434o.class) {
            try {
                if (C1434o.f11990c == null) {
                    C1434o.b();
                }
                c1434o = C1434o.f11990c;
            } catch (Throwable th) {
                throw th;
            }
        }
        int[] iArr3 = AbstractC1040a.f7687f;
        e3.m O6 = e3.m.O(context, attributeSet, iArr3, i6);
        TextView textView2 = this.f12013a;
        n0.z.d(textView2, textView2.getContext(), iArr3, attributeSet, (TypedArray) O6.f7338Q, i6);
        TypedArray typedArray = (TypedArray) O6.f7338Q;
        int resourceId3 = typedArray.getResourceId(0, -1);
        if (typedArray.hasValue(3)) {
            this.f12014b = c(context, c1434o, typedArray.getResourceId(3, 0));
        }
        if (typedArray.hasValue(1)) {
            this.f12015c = c(context, c1434o, typedArray.getResourceId(1, 0));
        }
        if (typedArray.hasValue(4)) {
            this.f12016d = c(context, c1434o, typedArray.getResourceId(4, 0));
        }
        if (typedArray.hasValue(2)) {
            this.f12017e = c(context, c1434o, typedArray.getResourceId(2, 0));
        }
        if (typedArray.hasValue(5)) {
            this.f12018f = c(context, c1434o, typedArray.getResourceId(5, 0));
        }
        if (typedArray.hasValue(6)) {
            this.f12019g = c(context, c1434o, typedArray.getResourceId(6, 0));
        }
        O6.R();
        boolean z6 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (resourceId3 != -1) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(resourceId3, iArr2);
            e3.m mVar = new e3.m(context, obtainStyledAttributes);
            if (!z6 && obtainStyledAttributes.hasValue(14)) {
                z3 = obtainStyledAttributes.getBoolean(14, false);
                z4 = true;
            } else {
                z3 = false;
                z4 = false;
            }
            f(context, mVar);
            int i10 = Build.VERSION.SDK_INT;
            if (obtainStyledAttributes.hasValue(15)) {
                str2 = obtainStyledAttributes.getString(15);
            } else {
                str2 = null;
            }
            if (i10 >= 26 && obtainStyledAttributes.hasValue(13)) {
                str = obtainStyledAttributes.getString(13);
            } else {
                str = null;
            }
            mVar.R();
        } else {
            z3 = false;
            z4 = false;
            str = null;
            str2 = null;
        }
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i6, 0);
        e3.m mVar2 = new e3.m(context, obtainStyledAttributes2);
        if (!z6 && obtainStyledAttributes2.hasValue(14)) {
            z3 = obtainStyledAttributes2.getBoolean(14, false);
            z4 = true;
        }
        boolean z7 = z3;
        int i11 = Build.VERSION.SDK_INT;
        if (obtainStyledAttributes2.hasValue(15)) {
            str2 = obtainStyledAttributes2.getString(15);
        }
        if (i11 >= 26 && obtainStyledAttributes2.hasValue(13)) {
            str = obtainStyledAttributes2.getString(13);
        }
        if (i11 >= 28 && obtainStyledAttributes2.hasValue(0) && obtainStyledAttributes2.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        f(context, mVar2);
        mVar2.R();
        if (!z6 && z4) {
            this.f12013a.setAllCaps(z7);
        }
        Typeface typeface = this.f12023l;
        if (typeface != null) {
            if (this.f12022k == -1) {
                textView.setTypeface(typeface, this.j);
            } else {
                textView.setTypeface(typeface);
            }
        }
        if (str != null) {
            AbstractC1439u.d(textView, str);
        }
        if (str2 != null) {
            AbstractC1438t.b(textView, AbstractC1438t.a(str2));
        }
        Context context2 = f10.j;
        TypedArray obtainStyledAttributes3 = context2.obtainStyledAttributes(attributeSet, iArr, i6, 0);
        TextView textView3 = f10.f11831i;
        n0.z.d(textView3, textView3.getContext(), iArr, attributeSet, obtainStyledAttributes3, i6);
        if (obtainStyledAttributes3.hasValue(5)) {
            f10.f11823a = obtainStyledAttributes3.getInt(5, 0);
        }
        if (obtainStyledAttributes3.hasValue(4)) {
            f2 = obtainStyledAttributes3.getDimension(4, -1.0f);
        } else {
            f2 = -1.0f;
        }
        if (obtainStyledAttributes3.hasValue(2)) {
            f6 = obtainStyledAttributes3.getDimension(2, -1.0f);
        } else {
            f6 = -1.0f;
        }
        if (obtainStyledAttributes3.hasValue(1)) {
            f8 = obtainStyledAttributes3.getDimension(1, -1.0f);
            f7 = -1.0f;
        } else {
            f7 = -1.0f;
            f8 = -1.0f;
        }
        if (obtainStyledAttributes3.hasValue(3) && (resourceId2 = obtainStyledAttributes3.getResourceId(3, 0)) > 0) {
            c6 = 3;
            TypedArray obtainTypedArray = obtainStyledAttributes3.getResources().obtainTypedArray(resourceId2);
            int length = obtainTypedArray.length();
            int[] iArr4 = new int[length];
            if (length > 0) {
                for (int i12 = 0; i12 < length; i12++) {
                    iArr4[i12] = obtainTypedArray.getDimensionPixelSize(i12, -1);
                }
                f10.f11828f = F.b(iArr4);
                f10.h();
            }
            obtainTypedArray.recycle();
        } else {
            c6 = 3;
        }
        obtainStyledAttributes3.recycle();
        if (f10.f11823a == 1) {
            if (!f10.f11829g) {
                DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                if (f6 == f7) {
                    i9 = 2;
                    f6 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                } else {
                    i9 = 2;
                }
                if (f8 == f7) {
                    f8 = TypedValue.applyDimension(i9, 112.0f, displayMetrics);
                }
                float f11 = f8;
                if (f2 == f7) {
                    f2 = 1.0f;
                }
                f10.i(f6, f11, f2);
            }
            f10.g();
        }
        if (K0.f11864a && f10.f11823a != 0) {
            int[] iArr5 = f10.f11828f;
            if (iArr5.length > 0) {
                if (AbstractC1439u.a(textView) != f7) {
                    AbstractC1439u.b(textView, Math.round(f10.f11826d), Math.round(f10.f11827e), Math.round(f10.f11825c), 0);
                } else {
                    AbstractC1439u.c(textView, iArr5, 0);
                }
            }
        }
        TypedArray obtainStyledAttributes4 = context.obtainStyledAttributes(attributeSet, iArr);
        int resourceId4 = obtainStyledAttributes4.getResourceId(8, -1);
        if (resourceId4 != -1) {
            drawable = c1434o.a(context, resourceId4);
        } else {
            drawable = null;
        }
        int resourceId5 = obtainStyledAttributes4.getResourceId(13, -1);
        if (resourceId5 != -1) {
            drawable2 = c1434o.a(context, resourceId5);
        } else {
            drawable2 = null;
        }
        int resourceId6 = obtainStyledAttributes4.getResourceId(9, -1);
        if (resourceId6 != -1) {
            drawable3 = c1434o.a(context, resourceId6);
        } else {
            drawable3 = null;
        }
        int resourceId7 = obtainStyledAttributes4.getResourceId(6, -1);
        if (resourceId7 != -1) {
            drawable4 = c1434o.a(context, resourceId7);
        } else {
            drawable4 = null;
        }
        int resourceId8 = obtainStyledAttributes4.getResourceId(10, -1);
        if (resourceId8 != -1) {
            drawable5 = c1434o.a(context, resourceId8);
        } else {
            drawable5 = null;
        }
        int resourceId9 = obtainStyledAttributes4.getResourceId(7, -1);
        if (resourceId9 != -1) {
            drawable6 = c1434o.a(context, resourceId9);
        } else {
            drawable6 = null;
        }
        if (drawable5 == null && drawable6 == null) {
            if (drawable != null || drawable2 != null || drawable3 != null || drawable4 != null) {
                Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
                Drawable drawable7 = compoundDrawablesRelative[0];
                if (drawable7 == null && compoundDrawablesRelative[2] == null) {
                    Drawable[] compoundDrawables = textView.getCompoundDrawables();
                    if (drawable == null) {
                        drawable = compoundDrawables[0];
                    }
                    if (drawable2 == null) {
                        drawable2 = compoundDrawables[1];
                    }
                    if (drawable3 == null) {
                        drawable3 = compoundDrawables[2];
                    }
                    if (drawable4 == null) {
                        drawable4 = compoundDrawables[c6];
                    }
                    textView.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
                } else {
                    if (drawable2 == null) {
                        drawable2 = compoundDrawablesRelative[1];
                    }
                    if (drawable4 == null) {
                        drawable4 = compoundDrawablesRelative[c6];
                    }
                    textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, compoundDrawablesRelative[2], drawable4);
                }
            }
        } else {
            Drawable[] compoundDrawablesRelative2 = textView.getCompoundDrawablesRelative();
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative2[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative2[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative2[2];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative2[c6];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
        }
        if (obtainStyledAttributes4.hasValue(11)) {
            if (!obtainStyledAttributes4.hasValue(11) || (resourceId = obtainStyledAttributes4.getResourceId(11, 0)) == 0 || (colorStateList = AbstractC0192d7.a(context, resourceId)) == null) {
                colorStateList = obtainStyledAttributes4.getColorStateList(11);
            }
            textView.setCompoundDrawableTintList(colorStateList);
        }
        if (obtainStyledAttributes4.hasValue(12)) {
            textView.setCompoundDrawableTintMode(K.c(obtainStyledAttributes4.getInt(12, -1), null));
        }
        int dimensionPixelSize = obtainStyledAttributes4.getDimensionPixelSize(15, -1);
        int dimensionPixelSize2 = obtainStyledAttributes4.getDimensionPixelSize(18, -1);
        if (obtainStyledAttributes4.hasValue(19)) {
            TypedValue peekValue = obtainStyledAttributes4.peekValue(19);
            if (peekValue != null && peekValue.type == 5) {
                int i13 = peekValue.data;
                int i14 = i13 & 15;
                f9 = TypedValue.complexToFloat(i13);
                i8 = i14;
                i7 = -1;
                obtainStyledAttributes4.recycle();
                if (dimensionPixelSize != i7) {
                    AbstractC0371v7.b(textView, dimensionPixelSize);
                }
                if (dimensionPixelSize2 != i7) {
                    AbstractC0371v7.c(textView, dimensionPixelSize2);
                }
                if (f9 == f7) {
                    if (i8 == i7) {
                        AbstractC0371v7.d(textView, (int) f9);
                        return;
                    } else if (Build.VERSION.SDK_INT >= 34) {
                        H.O.k(textView, i8, f9);
                        return;
                    } else {
                        AbstractC0371v7.d(textView, Math.round(TypedValue.applyDimension(i8, f9, textView.getResources().getDisplayMetrics())));
                        return;
                    }
                }
                return;
            }
            i7 = -1;
            f9 = obtainStyledAttributes4.getDimensionPixelSize(19, -1);
        } else {
            i7 = -1;
            f9 = f7;
        }
        i8 = i7;
        obtainStyledAttributes4.recycle();
        if (dimensionPixelSize != i7) {
        }
        if (dimensionPixelSize2 != i7) {
        }
        if (f9 == f7) {
        }
    }

    public final void e(Context context, int i6) {
        String string;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i6, AbstractC1040a.f7698r);
        e3.m mVar = new e3.m(context, obtainStyledAttributes);
        boolean hasValue = obtainStyledAttributes.hasValue(14);
        TextView textView = this.f12013a;
        if (hasValue) {
            textView.setAllCaps(obtainStyledAttributes.getBoolean(14, false));
        }
        int i7 = Build.VERSION.SDK_INT;
        if (obtainStyledAttributes.hasValue(0) && obtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        f(context, mVar);
        if (i7 >= 26 && obtainStyledAttributes.hasValue(13) && (string = obtainStyledAttributes.getString(13)) != null) {
            AbstractC1439u.d(textView, string);
        }
        mVar.R();
        Typeface typeface = this.f12023l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.j);
        }
    }

    public final void f(Context context, e3.m mVar) {
        String string;
        boolean z3;
        boolean z4;
        int i6 = this.j;
        TypedArray typedArray = (TypedArray) mVar.f7338Q;
        this.j = typedArray.getInt(2, i6);
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 28) {
            int i8 = typedArray.getInt(11, -1);
            this.f12022k = i8;
            if (i8 != -1) {
                this.j &= 2;
            }
        }
        int i9 = 10;
        boolean z6 = false;
        if (!typedArray.hasValue(10) && !typedArray.hasValue(12)) {
            if (typedArray.hasValue(1)) {
                this.f12024m = false;
                int i10 = typedArray.getInt(1, 1);
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 == 3) {
                            this.f12023l = Typeface.MONOSPACE;
                            return;
                        }
                        return;
                    }
                    this.f12023l = Typeface.SERIF;
                    return;
                }
                this.f12023l = Typeface.SANS_SERIF;
                return;
            }
            return;
        }
        this.f12023l = null;
        if (typedArray.hasValue(12)) {
            i9 = 12;
        }
        int i11 = this.f12022k;
        int i12 = this.j;
        if (!context.isRestricted()) {
            try {
                Typeface K6 = mVar.K(i9, this.j, new E4.b(this, i11, i12, new WeakReference(this.f12013a)));
                if (K6 != null) {
                    if (i7 >= 28 && this.f12022k != -1) {
                        Typeface create = Typeface.create(K6, 0);
                        int i13 = this.f12022k;
                        if ((this.j & 2) != 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        this.f12023l = AbstractC1440v.a(create, i13, z4);
                    } else {
                        this.f12023l = K6;
                    }
                }
                if (this.f12023l == null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.f12024m = z3;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f12023l == null && (string = typedArray.getString(i9)) != null) {
            if (Build.VERSION.SDK_INT >= 28 && this.f12022k != -1) {
                Typeface create2 = Typeface.create(string, 0);
                int i14 = this.f12022k;
                if ((this.j & 2) != 0) {
                    z6 = true;
                }
                this.f12023l = AbstractC1440v.a(create2, i14, z6);
                return;
            }
            this.f12023l = Typeface.create(string, this.j);
        }
    }
}
