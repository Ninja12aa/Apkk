package q;

import U.AbstractC0295u;
import Y4.C0327e;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import j.AbstractC0847a;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import o4.C1035e;

/* loaded from: classes.dex */
public final class V {

    /* renamed from: a, reason: collision with root package name */
    public final TextView f15212a;

    /* renamed from: b, reason: collision with root package name */
    public C0327e f15213b;

    /* renamed from: c, reason: collision with root package name */
    public C0327e f15214c;

    /* renamed from: d, reason: collision with root package name */
    public C0327e f15215d;

    /* renamed from: e, reason: collision with root package name */
    public C0327e f15216e;

    /* renamed from: f, reason: collision with root package name */
    public C0327e f15217f;

    /* renamed from: g, reason: collision with root package name */
    public C0327e f15218g;

    /* renamed from: h, reason: collision with root package name */
    public C0327e f15219h;

    /* renamed from: i, reason: collision with root package name */
    public final C1109e0 f15220i;

    /* renamed from: j, reason: collision with root package name */
    public int f15221j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f15222k = -1;
    public Typeface l;
    public boolean m;

    public V(TextView textView) {
        this.f15212a = textView;
        this.f15220i = new C1109e0(textView);
    }

    public static C0327e c(Context context, C1137t c1137t, int i9) {
        ColorStateList f9;
        synchronized (c1137t) {
            f9 = c1137t.f15377a.f(context, i9);
        }
        if (f9 == null) {
            return null;
        }
        C0327e c0327e = new C0327e();
        c0327e.f7962b = true;
        c0327e.f7963c = f9;
        return c0327e;
    }

    public static void h(EditorInfo editorInfo, InputConnection inputConnection, TextView textView) {
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 30 || inputConnection == null) {
            return;
        }
        CharSequence text = textView.getText();
        if (i9 >= 30) {
            W.b.a(editorInfo, text);
            return;
        }
        text.getClass();
        if (i9 >= 30) {
            W.b.a(editorInfo, text);
            return;
        }
        int i10 = editorInfo.initialSelStart;
        int i11 = editorInfo.initialSelEnd;
        int i12 = i10 > i11 ? i11 : i10;
        if (i10 <= i11) {
            i10 = i11;
        }
        int length = text.length();
        if (i12 < 0 || i10 > length) {
            W.d.b(editorInfo, null, 0, 0);
            return;
        }
        int i13 = editorInfo.inputType & 4095;
        if (i13 == 129 || i13 == 225 || i13 == 18) {
            W.d.b(editorInfo, null, 0, 0);
            return;
        }
        if (length <= 2048) {
            W.d.b(editorInfo, text, i12, i10);
            return;
        }
        int i14 = i10 - i12;
        int i15 = i14 > 1024 ? 0 : i14;
        int i16 = 2048 - i15;
        int min = Math.min(text.length() - i10, i16 - Math.min(i12, (int) (i16 * 0.8d)));
        int min2 = Math.min(i12, i16 - min);
        int i17 = i12 - min2;
        if (Character.isLowSurrogate(text.charAt(i17))) {
            i17++;
            min2--;
        }
        if (Character.isHighSurrogate(text.charAt((i10 + min) - 1))) {
            min--;
        }
        int i18 = min2 + i15;
        W.d.b(editorInfo, i15 != i14 ? TextUtils.concat(text.subSequence(i17, i17 + min2), text.subSequence(i10, min + i10)) : text.subSequence(i17, i18 + min + i17), min2, i18);
    }

    public final void a(Drawable drawable, C0327e c0327e) {
        if (drawable == null || c0327e == null) {
            return;
        }
        C1137t.e(drawable, c0327e, this.f15212a.getDrawableState());
    }

    public final void b() {
        C0327e c0327e = this.f15213b;
        TextView textView = this.f15212a;
        if (c0327e != null || this.f15214c != null || this.f15215d != null || this.f15216e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            a(compoundDrawables[0], this.f15213b);
            a(compoundDrawables[1], this.f15214c);
            a(compoundDrawables[2], this.f15215d);
            a(compoundDrawables[3], this.f15216e);
        }
        if (this.f15217f == null && this.f15218g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f15217f);
        a(compoundDrawablesRelative[2], this.f15218g);
    }

    public final ColorStateList d() {
        C0327e c0327e = this.f15219h;
        if (c0327e != null) {
            return (ColorStateList) c0327e.f7963c;
        }
        return null;
    }

    public final PorterDuff.Mode e() {
        C0327e c0327e = this.f15219h;
        if (c0327e != null) {
            return (PorterDuff.Mode) c0327e.f7964d;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:168:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:183:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(AttributeSet attributeSet, int i9) {
        boolean z8;
        boolean z9;
        String str;
        String str2;
        int i10;
        float f9;
        int i11;
        ColorStateList colorStateList;
        int resourceId;
        int i12;
        int resourceId2;
        TextView textView = this.f15212a;
        Context context = textView.getContext();
        C1137t a2 = C1137t.a();
        int[] iArr = AbstractC0847a.f13283h;
        C1035e z10 = C1035e.z(context, attributeSet, iArr, i9);
        U.L.l(textView, textView.getContext(), iArr, attributeSet, (TypedArray) z10.f14638b, i9);
        TypedArray typedArray = (TypedArray) z10.f14638b;
        int resourceId3 = typedArray.getResourceId(0, -1);
        if (typedArray.hasValue(3)) {
            this.f15213b = c(context, a2, typedArray.getResourceId(3, 0));
        }
        if (typedArray.hasValue(1)) {
            this.f15214c = c(context, a2, typedArray.getResourceId(1, 0));
        }
        if (typedArray.hasValue(4)) {
            this.f15215d = c(context, a2, typedArray.getResourceId(4, 0));
        }
        if (typedArray.hasValue(2)) {
            this.f15216e = c(context, a2, typedArray.getResourceId(2, 0));
        }
        if (typedArray.hasValue(5)) {
            this.f15217f = c(context, a2, typedArray.getResourceId(5, 0));
        }
        if (typedArray.hasValue(6)) {
            this.f15218g = c(context, a2, typedArray.getResourceId(6, 0));
        }
        z10.A();
        boolean z11 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        int[] iArr2 = AbstractC0847a.f13296w;
        if (resourceId3 != -1) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(resourceId3, iArr2);
            C1035e c1035e = new C1035e(context, obtainStyledAttributes);
            if (z11 || !obtainStyledAttributes.hasValue(14)) {
                z8 = false;
                z9 = false;
            } else {
                z9 = obtainStyledAttributes.getBoolean(14, false);
                z8 = true;
            }
            n(context, c1035e);
            int i13 = Build.VERSION.SDK_INT;
            str2 = obtainStyledAttributes.hasValue(15) ? obtainStyledAttributes.getString(15) : null;
            str = (i13 < 26 || !obtainStyledAttributes.hasValue(13)) ? null : obtainStyledAttributes.getString(13);
            c1035e.A();
        } else {
            z8 = false;
            z9 = false;
            str = null;
            str2 = null;
        }
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i9, 0);
        C1035e c1035e2 = new C1035e(context, obtainStyledAttributes2);
        if (!z11 && obtainStyledAttributes2.hasValue(14)) {
            z9 = obtainStyledAttributes2.getBoolean(14, false);
            z8 = true;
        }
        boolean z12 = z9;
        int i14 = Build.VERSION.SDK_INT;
        if (obtainStyledAttributes2.hasValue(15)) {
            str2 = obtainStyledAttributes2.getString(15);
        }
        if (i14 >= 26 && obtainStyledAttributes2.hasValue(13)) {
            str = obtainStyledAttributes2.getString(13);
        }
        if (i14 >= 28 && obtainStyledAttributes2.hasValue(0) && obtainStyledAttributes2.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        n(context, c1035e2);
        c1035e2.A();
        if (!z11 && z8) {
            textView.setAllCaps(z12);
        }
        Typeface typeface = this.l;
        if (typeface != null) {
            if (this.f15222k == -1) {
                textView.setTypeface(typeface, this.f15221j);
            } else {
                textView.setTypeface(typeface);
            }
        }
        if (str != null) {
            T.d(textView, str);
        }
        if (str2 != null) {
            S.b(textView, S.a(str2));
        }
        int[] iArr3 = AbstractC0847a.f13284i;
        C1109e0 c1109e0 = this.f15220i;
        Context context2 = c1109e0.f15271j;
        TypedArray obtainStyledAttributes3 = context2.obtainStyledAttributes(attributeSet, iArr3, i9, 0);
        TextView textView2 = c1109e0.f15270i;
        U.L.l(textView2, textView2.getContext(), iArr3, attributeSet, obtainStyledAttributes3, i9);
        if (obtainStyledAttributes3.hasValue(5)) {
            c1109e0.f15262a = obtainStyledAttributes3.getInt(5, 0);
        }
        float dimension = obtainStyledAttributes3.hasValue(4) ? obtainStyledAttributes3.getDimension(4, -1.0f) : -1.0f;
        float dimension2 = obtainStyledAttributes3.hasValue(2) ? obtainStyledAttributes3.getDimension(2, -1.0f) : -1.0f;
        float dimension3 = obtainStyledAttributes3.hasValue(1) ? obtainStyledAttributes3.getDimension(1, -1.0f) : -1.0f;
        if (obtainStyledAttributes3.hasValue(3) && (resourceId2 = obtainStyledAttributes3.getResourceId(3, 0)) > 0) {
            TypedArray obtainTypedArray = obtainStyledAttributes3.getResources().obtainTypedArray(resourceId2);
            int length = obtainTypedArray.length();
            int[] iArr4 = new int[length];
            if (length > 0) {
                for (int i15 = 0; i15 < length; i15++) {
                    iArr4[i15] = obtainTypedArray.getDimensionPixelSize(i15, -1);
                }
                c1109e0.f15267f = C1109e0.b(iArr4);
                c1109e0.i();
            }
            obtainTypedArray.recycle();
        }
        obtainStyledAttributes3.recycle();
        if (!c1109e0.j()) {
            c1109e0.f15262a = 0;
        } else if (c1109e0.f15262a == 1) {
            if (!c1109e0.f15268g) {
                DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    i12 = 2;
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                } else {
                    i12 = 2;
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(i12, 112.0f, displayMetrics);
                }
                float f10 = dimension3;
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                c1109e0.k(dimension2, f10, dimension);
            }
            c1109e0.h();
        }
        if (j1.f15302c && c1109e0.f15262a != 0) {
            int[] iArr5 = c1109e0.f15267f;
            if (iArr5.length > 0) {
                if (T.a(textView) != -1.0f) {
                    T.b(textView, Math.round(c1109e0.f15265d), Math.round(c1109e0.f15266e), Math.round(c1109e0.f15264c), 0);
                } else {
                    T.c(textView, iArr5, 0);
                }
            }
        }
        TypedArray obtainStyledAttributes4 = context.obtainStyledAttributes(attributeSet, iArr3);
        int resourceId4 = obtainStyledAttributes4.getResourceId(8, -1);
        Drawable b9 = resourceId4 != -1 ? a2.b(context, resourceId4) : null;
        int resourceId5 = obtainStyledAttributes4.getResourceId(13, -1);
        Drawable b10 = resourceId5 != -1 ? a2.b(context, resourceId5) : null;
        int resourceId6 = obtainStyledAttributes4.getResourceId(9, -1);
        Drawable b11 = resourceId6 != -1 ? a2.b(context, resourceId6) : null;
        int resourceId7 = obtainStyledAttributes4.getResourceId(6, -1);
        Drawable b12 = resourceId7 != -1 ? a2.b(context, resourceId7) : null;
        int resourceId8 = obtainStyledAttributes4.getResourceId(10, -1);
        Drawable b13 = resourceId8 != -1 ? a2.b(context, resourceId8) : null;
        int resourceId9 = obtainStyledAttributes4.getResourceId(7, -1);
        Drawable b14 = resourceId9 != -1 ? a2.b(context, resourceId9) : null;
        if (b13 != null || b14 != null) {
            Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
            if (b13 == null) {
                b13 = compoundDrawablesRelative[0];
            }
            if (b10 == null) {
                b10 = compoundDrawablesRelative[1];
            }
            if (b14 == null) {
                b14 = compoundDrawablesRelative[2];
            }
            if (b12 == null) {
                b12 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(b13, b10, b14, b12);
        } else if (b9 != null || b10 != null || b11 != null || b12 != null) {
            Drawable[] compoundDrawablesRelative2 = textView.getCompoundDrawablesRelative();
            Drawable drawable = compoundDrawablesRelative2[0];
            if (drawable == null && compoundDrawablesRelative2[2] == null) {
                Drawable[] compoundDrawables = textView.getCompoundDrawables();
                if (b9 == null) {
                    b9 = compoundDrawables[0];
                }
                if (b10 == null) {
                    b10 = compoundDrawables[1];
                }
                if (b11 == null) {
                    b11 = compoundDrawables[2];
                }
                if (b12 == null) {
                    b12 = compoundDrawables[3];
                }
                textView.setCompoundDrawablesWithIntrinsicBounds(b9, b10, b11, b12);
            } else {
                if (b10 == null) {
                    b10 = compoundDrawablesRelative2[1];
                }
                if (b12 == null) {
                    b12 = compoundDrawablesRelative2[3];
                }
                textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, b10, compoundDrawablesRelative2[2], b12);
            }
        }
        if (obtainStyledAttributes4.hasValue(11)) {
            if (!obtainStyledAttributes4.hasValue(11) || (resourceId = obtainStyledAttributes4.getResourceId(11, 0)) == 0 || (colorStateList = J.d.c(context, resourceId)) == null) {
                colorStateList = obtainStyledAttributes4.getColorStateList(11);
            }
            textView.setCompoundDrawableTintList(colorStateList);
        }
        if (obtainStyledAttributes4.hasValue(12)) {
            textView.setCompoundDrawableTintMode(AbstractC1125m0.c(obtainStyledAttributes4.getInt(12, -1), null));
        }
        int dimensionPixelSize = obtainStyledAttributes4.getDimensionPixelSize(15, -1);
        int dimensionPixelSize2 = obtainStyledAttributes4.getDimensionPixelSize(18, -1);
        if (obtainStyledAttributes4.hasValue(19)) {
            TypedValue peekValue = obtainStyledAttributes4.peekValue(19);
            if (peekValue != null && peekValue.type == 5) {
                int i16 = peekValue.data;
                i11 = i16 & 15;
                f9 = TypedValue.complexToFloat(i16);
                i10 = -1;
                obtainStyledAttributes4.recycle();
                if (dimensionPixelSize != i10) {
                    D2.e.C(textView, dimensionPixelSize);
                }
                if (dimensionPixelSize2 != i10) {
                    D2.e.D(textView, dimensionPixelSize2);
                }
                if (f9 == -1.0f) {
                    if (i11 == i10) {
                        D2.e.E(textView, (int) f9);
                        return;
                    } else if (Build.VERSION.SDK_INT >= 34) {
                        AbstractC0295u.i(textView, i11, f9);
                        return;
                    } else {
                        D2.e.E(textView, Math.round(TypedValue.applyDimension(i11, f9, textView.getResources().getDisplayMetrics())));
                        return;
                    }
                }
                return;
            }
            i10 = -1;
            f9 = obtainStyledAttributes4.getDimensionPixelSize(19, -1);
        } else {
            i10 = -1;
            f9 = -1.0f;
        }
        i11 = i10;
        obtainStyledAttributes4.recycle();
        if (dimensionPixelSize != i10) {
        }
        if (dimensionPixelSize2 != i10) {
        }
        if (f9 == -1.0f) {
        }
    }

    public final void g(Context context, int i9) {
        String string;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i9, AbstractC0847a.f13296w);
        C1035e c1035e = new C1035e(context, obtainStyledAttributes);
        boolean hasValue = obtainStyledAttributes.hasValue(14);
        TextView textView = this.f15212a;
        if (hasValue) {
            textView.setAllCaps(obtainStyledAttributes.getBoolean(14, false));
        }
        int i10 = Build.VERSION.SDK_INT;
        if (obtainStyledAttributes.hasValue(0) && obtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        n(context, c1035e);
        if (i10 >= 26 && obtainStyledAttributes.hasValue(13) && (string = obtainStyledAttributes.getString(13)) != null) {
            T.d(textView, string);
        }
        c1035e.A();
        Typeface typeface = this.l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.f15221j);
        }
    }

    public final void i(int i9, int i10, int i11, int i12) {
        C1109e0 c1109e0 = this.f15220i;
        if (c1109e0.j()) {
            DisplayMetrics displayMetrics = c1109e0.f15271j.getResources().getDisplayMetrics();
            c1109e0.k(TypedValue.applyDimension(i12, i9, displayMetrics), TypedValue.applyDimension(i12, i10, displayMetrics), TypedValue.applyDimension(i12, i11, displayMetrics));
            if (c1109e0.h()) {
                c1109e0.a();
            }
        }
    }

    public final void j(int[] iArr, int i9) {
        C1109e0 c1109e0 = this.f15220i;
        if (c1109e0.j()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArr2 = new int[length];
                if (i9 == 0) {
                    iArr2 = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = c1109e0.f15271j.getResources().getDisplayMetrics();
                    for (int i10 = 0; i10 < length; i10++) {
                        iArr2[i10] = Math.round(TypedValue.applyDimension(i9, iArr[i10], displayMetrics));
                    }
                }
                c1109e0.f15267f = C1109e0.b(iArr2);
                if (!c1109e0.i()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                c1109e0.f15268g = false;
            }
            if (c1109e0.h()) {
                c1109e0.a();
            }
        }
    }

    public final void k(int i9) {
        C1109e0 c1109e0 = this.f15220i;
        if (c1109e0.j()) {
            if (i9 == 0) {
                c1109e0.f15262a = 0;
                c1109e0.f15265d = -1.0f;
                c1109e0.f15266e = -1.0f;
                c1109e0.f15264c = -1.0f;
                c1109e0.f15267f = new int[0];
                c1109e0.f15263b = false;
                return;
            }
            if (i9 != 1) {
                throw new IllegalArgumentException(h.e.i(i9, "Unknown auto-size text type: "));
            }
            DisplayMetrics displayMetrics = c1109e0.f15271j.getResources().getDisplayMetrics();
            c1109e0.k(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (c1109e0.h()) {
                c1109e0.a();
            }
        }
    }

    public final void l(ColorStateList colorStateList) {
        if (this.f15219h == null) {
            this.f15219h = new C0327e();
        }
        C0327e c0327e = this.f15219h;
        c0327e.f7963c = colorStateList;
        c0327e.f7962b = colorStateList != null;
        this.f15213b = c0327e;
        this.f15214c = c0327e;
        this.f15215d = c0327e;
        this.f15216e = c0327e;
        this.f15217f = c0327e;
        this.f15218g = c0327e;
    }

    public final void m(PorterDuff.Mode mode) {
        if (this.f15219h == null) {
            this.f15219h = new C0327e();
        }
        C0327e c0327e = this.f15219h;
        c0327e.f7964d = mode;
        c0327e.f7961a = mode != null;
        this.f15213b = c0327e;
        this.f15214c = c0327e;
        this.f15215d = c0327e;
        this.f15216e = c0327e;
        this.f15217f = c0327e;
        this.f15218g = c0327e;
    }

    public final void n(Context context, C1035e c1035e) {
        String string;
        int i9 = this.f15221j;
        TypedArray typedArray = (TypedArray) c1035e.f14638b;
        this.f15221j = typedArray.getInt(2, i9);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            int i11 = typedArray.getInt(11, -1);
            this.f15222k = i11;
            if (i11 != -1) {
                this.f15221j &= 2;
            }
        }
        if (!typedArray.hasValue(10) && !typedArray.hasValue(12)) {
            if (typedArray.hasValue(1)) {
                this.m = false;
                int i12 = typedArray.getInt(1, 1);
                if (i12 == 1) {
                    this.l = Typeface.SANS_SERIF;
                    return;
                } else if (i12 == 2) {
                    this.l = Typeface.SERIF;
                    return;
                } else {
                    if (i12 != 3) {
                        return;
                    }
                    this.l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.l = null;
        int i13 = typedArray.hasValue(12) ? 12 : 10;
        int i14 = this.f15222k;
        int i15 = this.f15221j;
        if (!context.isRestricted()) {
            try {
                Typeface w9 = c1035e.w(i13, this.f15221j, new Q(this, i14, i15, new WeakReference(this.f15212a)));
                if (w9 != null) {
                    if (i10 < 28 || this.f15222k == -1) {
                        this.l = w9;
                    } else {
                        this.l = U.a(Typeface.create(w9, 0), this.f15222k, (this.f15221j & 2) != 0);
                    }
                }
                this.m = this.l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.l != null || (string = typedArray.getString(i13)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f15222k == -1) {
            this.l = Typeface.create(string, this.f15221j);
        } else {
            this.l = U.a(Typeface.create(string, 0), this.f15222k, (this.f15221j & 2) != 0);
        }
    }
}
