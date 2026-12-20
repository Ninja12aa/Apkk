package p253q;

import E0.L;
import K0.h;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.medallia.digital.mobilesdk.C2606t1;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import p302t0.g;

/* JADX INFO: compiled from: AppCompatTextHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f34559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b0 f34560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b0 f34561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b0 f34562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b0 f34563e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b0 f34564f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b0 f34565g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b0 f34566h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final E f34567i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f34568j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f34569k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Typeface f34570l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f34571m;

    /* JADX INFO: compiled from: AppCompatTextHelper.java */
    public class a extends g.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f34572a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f34573b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ WeakReference f34574c;

        public a(int i10, int i11, WeakReference weakReference) {
            this.f34572a = i10;
            this.f34573b = i11;
            this.f34574c = weakReference;
        }

        @Override // t0.g.e
        public final void b(int i10) {
        }

        @Override // t0.g.e
        public final void c(@NonNull Typeface typeface) {
            int i10;
            if (Build.VERSION.SDK_INT >= 28 && (i10 = this.f34572a) != -1) {
                typeface = d.a(typeface, i10, (this.f34573b & 2) != 0);
            }
            B b10 = B.this;
            if (b10.f34571m) {
                b10.f34570l = typeface;
                TextView textView = (TextView) this.f34574c.get();
                if (textView != null) {
                    if (textView.isAttachedToWindow()) {
                        textView.post(new C(b10, textView, typeface, b10.f34568j));
                    } else {
                        textView.setTypeface(typeface, b10.f34568j);
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: AppCompatTextHelper.java */
    public static class b {
        private b() {
        }

        public static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }

        public static void b(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }
    }

    /* JADX INFO: compiled from: AppCompatTextHelper.java */
    public static class c {
        private c() {
        }

        public static int a(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        public static void b(TextView textView, int i10, int i11, int i12, int i13) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
        }

        public static void c(TextView textView, int[] iArr, int i10) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
        }

        public static boolean d(TextView textView, String str) {
            return textView.setFontVariationSettings(str);
        }
    }

    /* JADX INFO: compiled from: AppCompatTextHelper.java */
    public static class d {
        private d() {
        }

        public static Typeface a(Typeface typeface, int i10, boolean z10) {
            return Typeface.create(typeface, i10, z10);
        }
    }

    public B(@NonNull TextView textView) {
        this.f34559a = textView;
        this.f34567i = new E(textView);
    }

    public static b0 c(Context context, C3165j c3165j, int i10) {
        ColorStateList colorStateListF;
        synchronized (c3165j) {
            colorStateListF = c3165j.f34790a.f(context, i10);
        }
        if (colorStateListF == null) {
            return null;
        }
        b0 b0Var = new b0();
        b0Var.f34747d = true;
        b0Var.f34744a = colorStateListF;
        return b0Var;
    }

    public static void h(@NonNull TextView textView, InputConnection inputConnection, @NonNull EditorInfo editorInfo) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30 || inputConnection == null) {
            return;
        }
        CharSequence text = textView.getText();
        if (i10 >= 30) {
            J0.a.C0044a.a(editorInfo, text);
            return;
        }
        text.getClass();
        if (i10 >= 30) {
            J0.a.C0044a.a(editorInfo, text);
            return;
        }
        int i11 = editorInfo.initialSelStart;
        int i12 = editorInfo.initialSelEnd;
        int i13 = i11 > i12 ? i12 : i11;
        if (i11 <= i12) {
            i11 = i12;
        }
        int length = text.length();
        if (i13 < 0 || i11 > length) {
            J0.a.a(editorInfo, null, 0, 0);
            return;
        }
        int i14 = editorInfo.inputType & C2606t1.f25308b;
        if (i14 == 129 || i14 == 225 || i14 == 18) {
            J0.a.a(editorInfo, null, 0, 0);
            return;
        }
        if (length <= 2048) {
            J0.a.a(editorInfo, text, i13, i11);
            return;
        }
        int i15 = i11 - i13;
        int i16 = i15 > 1024 ? 0 : i15;
        int i17 = 2048 - i16;
        int iMin = Math.min(text.length() - i11, i17 - Math.min(i13, (int) (((double) i17) * 0.8d)));
        int iMin2 = Math.min(i13, i17 - iMin);
        int i18 = i13 - iMin2;
        if (Character.isLowSurrogate(text.charAt(i18))) {
            i18++;
            iMin2--;
        }
        if (Character.isHighSurrogate(text.charAt((i11 + iMin) - 1))) {
            iMin--;
        }
        int i19 = iMin2 + i16;
        J0.a.a(editorInfo, i16 != i15 ? TextUtils.concat(text.subSequence(i18, i18 + iMin2), text.subSequence(i11, iMin + i11)) : text.subSequence(i18, i19 + iMin + i18), iMin2, i19);
    }

    public final void a(Drawable drawable, b0 b0Var) {
        if (drawable == null || b0Var == null) {
            return;
        }
        C3165j.e(drawable, b0Var, this.f34559a.getDrawableState());
    }

    public final void b() {
        b0 b0Var = this.f34560b;
        TextView textView = this.f34559a;
        if (b0Var != null || this.f34561c != null || this.f34562d != null || this.f34563e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            a(compoundDrawables[0], this.f34560b);
            a(compoundDrawables[1], this.f34561c);
            a(compoundDrawables[2], this.f34562d);
            a(compoundDrawables[3], this.f34563e);
        }
        if (this.f34564f == null && this.f34565g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f34564f);
        a(compoundDrawablesRelative[2], this.f34565g);
    }

    public final ColorStateList d() {
        b0 b0Var = this.f34566h;
        if (b0Var != null) {
            return b0Var.f34744a;
        }
        return null;
    }

    public final PorterDuff.Mode e() {
        b0 b0Var = this.f34566h;
        if (b0Var != null) {
            return b0Var.f34745b;
        }
        return null;
    }

    @SuppressLint({"NewApi"})
    public final void f(AttributeSet attributeSet, int i10) {
        boolean z10;
        boolean z11;
        String string;
        String string2;
        int i11;
        int i12;
        int i13;
        float dimensionPixelSize;
        int i14;
        int resourceId;
        int i15;
        TextView textView = this.f34559a;
        Context context = textView.getContext();
        C3165j c3165jA = C3165j.a();
        int[] iArr = p142j.a.f30494h;
        d0 d0VarG = d0.g(context, attributeSet, iArr, i10, 0);
        L.m(textView, textView.getContext(), iArr, attributeSet, d0VarG.f34760b, i10);
        TypedArray typedArray = d0VarG.f34760b;
        int resourceId2 = typedArray.getResourceId(0, -1);
        if (typedArray.hasValue(3)) {
            this.f34560b = c(context, c3165jA, typedArray.getResourceId(3, 0));
        }
        if (typedArray.hasValue(1)) {
            this.f34561c = c(context, c3165jA, typedArray.getResourceId(1, 0));
        }
        if (typedArray.hasValue(4)) {
            this.f34562d = c(context, c3165jA, typedArray.getResourceId(4, 0));
        }
        if (typedArray.hasValue(2)) {
            this.f34563e = c(context, c3165jA, typedArray.getResourceId(2, 0));
        }
        if (typedArray.hasValue(5)) {
            this.f34564f = c(context, c3165jA, typedArray.getResourceId(5, 0));
        }
        if (typedArray.hasValue(6)) {
            this.f34565g = c(context, c3165jA, typedArray.getResourceId(6, 0));
        }
        d0VarG.h();
        boolean z12 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        int[] iArr2 = p142j.a.f30511y;
        if (resourceId2 != -1) {
            d0 d0VarE = d0.e(context, resourceId2, iArr2);
            TypedArray typedArray2 = d0VarE.f34760b;
            if (z12 || !typedArray2.hasValue(14)) {
                z10 = false;
                z11 = false;
            } else {
                z10 = typedArray2.getBoolean(14, false);
                z11 = true;
            }
            n(context, d0VarE);
            if (typedArray2.hasValue(15)) {
                string2 = typedArray2.getString(15);
                i15 = 13;
            } else {
                i15 = 13;
                string2 = null;
            }
            string = typedArray2.hasValue(i15) ? typedArray2.getString(i15) : null;
            d0VarE.h();
        } else {
            z10 = false;
            z11 = false;
            string = null;
            string2 = null;
        }
        d0 d0VarG2 = d0.g(context, attributeSet, iArr2, i10, 0);
        TypedArray typedArray3 = d0VarG2.f34760b;
        if (!z12 && typedArray3.hasValue(14)) {
            z10 = typedArray3.getBoolean(14, false);
            z11 = true;
        }
        boolean z13 = z10;
        int i16 = Build.VERSION.SDK_INT;
        if (typedArray3.hasValue(15)) {
            string2 = typedArray3.getString(15);
        }
        if (typedArray3.hasValue(13)) {
            string = typedArray3.getString(13);
        }
        if (i16 >= 28 && typedArray3.hasValue(0) && typedArray3.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        n(context, d0VarG2);
        d0VarG2.h();
        if (!z12 && z11) {
            textView.setAllCaps(z13);
        }
        Typeface typeface = this.f34570l;
        if (typeface != null) {
            if (this.f34569k == -1) {
                textView.setTypeface(typeface, this.f34568j);
            } else {
                textView.setTypeface(typeface);
            }
        }
        if (string != null) {
            c.d(textView, string);
        }
        if (string2 != null) {
            b.b(textView, b.a(string2));
        }
        int[] iArr3 = p142j.a.f30495i;
        E e10 = this.f34567i;
        Context context2 = e10.f34600j;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr3, i10, 0);
        TextView textView2 = e10.f34599i;
        L.m(textView2, textView2.getContext(), iArr3, attributeSet, typedArrayObtainStyledAttributes, i10);
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            e10.f34591a = typedArrayObtainStyledAttributes.getInt(5, 0);
        }
        float dimension = typedArrayObtainStyledAttributes.hasValue(4) ? typedArrayObtainStyledAttributes.getDimension(4, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes.hasValue(2) ? typedArrayObtainStyledAttributes.getDimension(2, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes.hasValue(1) ? typedArrayObtainStyledAttributes.getDimension(1, -1.0f) : -1.0f;
        if (typedArrayObtainStyledAttributes.hasValue(3) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(3, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            int length = typedArrayObtainTypedArray.length();
            int[] iArr4 = new int[length];
            if (length > 0) {
                for (int i17 = 0; i17 < length; i17++) {
                    iArr4[i17] = typedArrayObtainTypedArray.getDimensionPixelSize(i17, -1);
                }
                e10.f34596f = E.b(iArr4);
                e10.i();
            }
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!e10.j()) {
            e10.f34591a = 0;
        } else if (e10.f34591a == 1) {
            if (!e10.f34597g) {
                DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    i14 = 2;
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                } else {
                    i14 = 2;
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(i14, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                e10.k(dimension2, dimension3, dimension);
            }
            e10.h();
        }
        if (h0.f34781c && e10.f34591a != 0) {
            int[] iArr5 = e10.f34596f;
            if (iArr5.length > 0) {
                if (c.a(textView) != -1.0f) {
                    c.b(textView, Math.round(e10.f34594d), Math.round(e10.f34595e), Math.round(e10.f34593c), 0);
                } else {
                    c.c(textView, iArr5, 0);
                }
            }
        }
        d0 d0VarF = d0.f(context, attributeSet, iArr3);
        TypedArray typedArray4 = d0VarF.f34760b;
        int resourceId3 = typedArray4.getResourceId(8, -1);
        Drawable drawableB = resourceId3 != -1 ? c3165jA.b(context, resourceId3) : null;
        int resourceId4 = typedArray4.getResourceId(13, -1);
        Drawable drawableB2 = resourceId4 != -1 ? c3165jA.b(context, resourceId4) : null;
        int resourceId5 = typedArray4.getResourceId(9, -1);
        Drawable drawableB3 = resourceId5 != -1 ? c3165jA.b(context, resourceId5) : null;
        int resourceId6 = typedArray4.getResourceId(6, -1);
        Drawable drawableB4 = resourceId6 != -1 ? c3165jA.b(context, resourceId6) : null;
        int resourceId7 = typedArray4.getResourceId(10, -1);
        Drawable drawableB5 = resourceId7 != -1 ? c3165jA.b(context, resourceId7) : null;
        int resourceId8 = typedArray4.getResourceId(7, -1);
        Drawable drawableB6 = resourceId8 != -1 ? c3165jA.b(context, resourceId8) : null;
        if (drawableB5 != null || drawableB6 != null) {
            Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
            if (drawableB5 == null) {
                drawableB5 = compoundDrawablesRelative[0];
            }
            if (drawableB2 == null) {
                drawableB2 = compoundDrawablesRelative[1];
            }
            if (drawableB6 == null) {
                drawableB6 = compoundDrawablesRelative[2];
            }
            if (drawableB4 == null) {
                drawableB4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawableB5, drawableB2, drawableB6, drawableB4);
        } else if (drawableB != null || drawableB2 != null || drawableB3 != null || drawableB4 != null) {
            Drawable[] compoundDrawablesRelative2 = textView.getCompoundDrawablesRelative();
            Drawable drawable = compoundDrawablesRelative2[0];
            if (drawable == null && compoundDrawablesRelative2[2] == null) {
                Drawable[] compoundDrawables = textView.getCompoundDrawables();
                if (drawableB == null) {
                    drawableB = compoundDrawables[0];
                }
                if (drawableB2 == null) {
                    drawableB2 = compoundDrawables[1];
                }
                if (drawableB3 == null) {
                    drawableB3 = compoundDrawables[2];
                }
                if (drawableB4 == null) {
                    drawableB4 = compoundDrawables[3];
                }
                textView.setCompoundDrawablesWithIntrinsicBounds(drawableB, drawableB2, drawableB3, drawableB4);
            } else {
                if (drawableB2 == null) {
                    drawableB2 = compoundDrawablesRelative2[1];
                }
                if (drawableB4 == null) {
                    drawableB4 = compoundDrawablesRelative2[3];
                }
                textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawableB2, compoundDrawablesRelative2[2], drawableB4);
            }
        }
        if (typedArray4.hasValue(11)) {
            h.a.f(textView, d0VarF.a(11));
        }
        if (typedArray4.hasValue(12)) {
            i11 = -1;
            h.a.g(textView, J.c(typedArray4.getInt(12, -1), null));
        } else {
            i11 = -1;
        }
        int dimensionPixelSize2 = typedArray4.getDimensionPixelSize(15, i11);
        int dimensionPixelSize3 = typedArray4.getDimensionPixelSize(18, i11);
        if (typedArray4.hasValue(19)) {
            TypedValue typedValuePeekValue = typedArray4.peekValue(19);
            if (typedValuePeekValue == null || typedValuePeekValue.type != 5) {
                i12 = -1;
                dimensionPixelSize = typedArray4.getDimensionPixelSize(19, -1);
                i13 = -1;
            } else {
                int i18 = typedValuePeekValue.data;
                i13 = i18 & 15;
                dimensionPixelSize = TypedValue.complexToFloat(i18);
                i12 = -1;
            }
        } else {
            i12 = -1;
            i13 = -1;
            dimensionPixelSize = -1.0f;
        }
        d0VarF.h();
        if (dimensionPixelSize2 != i12) {
            h.b(textView, dimensionPixelSize2);
        }
        if (dimensionPixelSize3 != i12) {
            h.c(textView, dimensionPixelSize3);
        }
        if (dimensionPixelSize != -1.0f) {
            if (i13 == i12) {
                h.d(textView, (int) dimensionPixelSize);
            } else if (Build.VERSION.SDK_INT >= 34) {
                h.d.a(textView, i13, dimensionPixelSize);
            } else {
                h.d(textView, Math.round(TypedValue.applyDimension(i13, dimensionPixelSize, textView.getResources().getDisplayMetrics())));
            }
        }
    }

    public final void g(Context context, int i10) {
        String string;
        d0 d0VarE = d0.e(context, i10, p142j.a.f30511y);
        TypedArray typedArray = d0VarE.f34760b;
        boolean zHasValue = typedArray.hasValue(14);
        TextView textView = this.f34559a;
        if (zHasValue) {
            textView.setAllCaps(typedArray.getBoolean(14, false));
        }
        if (typedArray.hasValue(0) && typedArray.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        n(context, d0VarE);
        if (typedArray.hasValue(13) && (string = typedArray.getString(13)) != null) {
            c.d(textView, string);
        }
        d0VarE.h();
        Typeface typeface = this.f34570l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.f34568j);
        }
    }

    public final void i(int i10, int i11, int i12, int i13) {
        E e10 = this.f34567i;
        if (e10.j()) {
            DisplayMetrics displayMetrics = e10.f34600j.getResources().getDisplayMetrics();
            e10.k(TypedValue.applyDimension(i13, i10, displayMetrics), TypedValue.applyDimension(i13, i11, displayMetrics), TypedValue.applyDimension(i13, i12, displayMetrics));
            if (e10.h()) {
                e10.a();
            }
        }
    }

    public final void j(@NonNull int[] iArr, int i10) {
        E e10 = this.f34567i;
        if (e10.j()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i10 == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = e10.f34600j.getResources().getDisplayMetrics();
                    for (int i11 = 0; i11 < length; i11++) {
                        iArrCopyOf[i11] = Math.round(TypedValue.applyDimension(i10, iArr[i11], displayMetrics));
                    }
                }
                e10.f34596f = E.b(iArrCopyOf);
                if (!e10.i()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                e10.f34597g = false;
            }
            if (e10.h()) {
                e10.a();
            }
        }
    }

    public final void k(int i10) {
        E e10 = this.f34567i;
        if (e10.j()) {
            if (i10 == 0) {
                e10.f34591a = 0;
                e10.f34594d = -1.0f;
                e10.f34595e = -1.0f;
                e10.f34593c = -1.0f;
                e10.f34596f = new int[0];
                e10.f34592b = false;
                return;
            }
            if (i10 != 1) {
                throw new IllegalArgumentException(Dc.a.k(i10, "Unknown auto-size text type: "));
            }
            DisplayMetrics displayMetrics = e10.f34600j.getResources().getDisplayMetrics();
            e10.k(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (e10.h()) {
                e10.a();
            }
        }
    }

    public final void l(ColorStateList colorStateList) {
        if (this.f34566h == null) {
            this.f34566h = new b0();
        }
        b0 b0Var = this.f34566h;
        b0Var.f34744a = colorStateList;
        b0Var.f34747d = colorStateList != null;
        this.f34560b = b0Var;
        this.f34561c = b0Var;
        this.f34562d = b0Var;
        this.f34563e = b0Var;
        this.f34564f = b0Var;
        this.f34565g = b0Var;
    }

    public final void m(PorterDuff.Mode mode) {
        if (this.f34566h == null) {
            this.f34566h = new b0();
        }
        b0 b0Var = this.f34566h;
        b0Var.f34745b = mode;
        b0Var.f34746c = mode != null;
        this.f34560b = b0Var;
        this.f34561c = b0Var;
        this.f34562d = b0Var;
        this.f34563e = b0Var;
        this.f34564f = b0Var;
        this.f34565g = b0Var;
    }

    public final void n(Context context, d0 d0Var) {
        String string;
        int i10 = this.f34568j;
        TypedArray typedArray = d0Var.f34760b;
        this.f34568j = typedArray.getInt(2, i10);
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 28) {
            int i12 = typedArray.getInt(11, -1);
            this.f34569k = i12;
            if (i12 != -1) {
                this.f34568j &= 2;
            }
        }
        if (!typedArray.hasValue(10) && !typedArray.hasValue(12)) {
            if (typedArray.hasValue(1)) {
                this.f34571m = false;
                int i13 = typedArray.getInt(1, 1);
                if (i13 == 1) {
                    this.f34570l = Typeface.SANS_SERIF;
                    return;
                } else if (i13 == 2) {
                    this.f34570l = Typeface.SERIF;
                    return;
                } else {
                    if (i13 != 3) {
                        return;
                    }
                    this.f34570l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f34570l = null;
        int i14 = typedArray.hasValue(12) ? 12 : 10;
        int i15 = this.f34569k;
        int i16 = this.f34568j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceD = d0Var.d(i14, this.f34568j, new a(i15, i16, new WeakReference(this.f34559a)));
                if (typefaceD != null) {
                    if (i11 < 28 || this.f34569k == -1) {
                        this.f34570l = typefaceD;
                    } else {
                        this.f34570l = d.a(Typeface.create(typefaceD, 0), this.f34569k, (this.f34568j & 2) != 0);
                    }
                }
                this.f34571m = this.f34570l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f34570l != null || (string = typedArray.getString(i14)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f34569k == -1) {
            this.f34570l = Typeface.create(string, this.f34568j);
        } else {
            this.f34570l = d.a(Typeface.create(string, 0), this.f34569k, (this.f34568j & 2) != 0);
        }
    }
}
