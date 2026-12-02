package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a0 {

    /* renamed from: l, reason: collision with root package name */
    private static final RectF f1399l = new RectF();

    /* renamed from: m, reason: collision with root package name */
    private static ConcurrentHashMap f1400m = new ConcurrentHashMap();

    /* renamed from: n, reason: collision with root package name */
    private static ConcurrentHashMap f1401n = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    private int f1402a = 0;

    /* renamed from: b, reason: collision with root package name */
    private boolean f1403b = false;

    /* renamed from: c, reason: collision with root package name */
    private float f1404c = -1.0f;

    /* renamed from: d, reason: collision with root package name */
    private float f1405d = -1.0f;

    /* renamed from: e, reason: collision with root package name */
    private float f1406e = -1.0f;

    /* renamed from: f, reason: collision with root package name */
    private int[] f1407f = new int[0];

    /* renamed from: g, reason: collision with root package name */
    private boolean f1408g = false;

    /* renamed from: h, reason: collision with root package name */
    private TextPaint f1409h;

    /* renamed from: i, reason: collision with root package name */
    private final TextView f1410i;

    /* renamed from: j, reason: collision with root package name */
    private final Context f1411j;

    /* renamed from: k, reason: collision with root package name */
    private final f f1412k;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {
        @NonNull
        @DoNotInline
        static StaticLayout a(@NonNull CharSequence charSequence, @NonNull Layout.Alignment alignment, int i6, @NonNull TextView textView, @NonNull TextPaint textPaint) {
            return new StaticLayout(charSequence, textPaint, i6, alignment, textView.getLineSpacingMultiplier(), textView.getLineSpacingExtra(), textView.getIncludeFontPadding());
        }

        @DoNotInline
        static int b(@NonNull TextView textView) {
            return textView.getMaxLines();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b {
        @DoNotInline
        static boolean a(@NonNull View view) {
            return view.isInLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class c {
        @NonNull
        @DoNotInline
        static StaticLayout a(@NonNull CharSequence charSequence, @NonNull Layout.Alignment alignment, int i6, int i7, @NonNull TextView textView, @NonNull TextPaint textPaint, @NonNull f fVar) {
            StaticLayout.Builder obtain = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i6);
            StaticLayout.Builder hyphenationFrequency = obtain.setAlignment(alignment).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setBreakStrategy(textView.getBreakStrategy()).setHyphenationFrequency(textView.getHyphenationFrequency());
            if (i7 == -1) {
                i7 = Integer.MAX_VALUE;
            }
            hyphenationFrequency.setMaxLines(i7);
            try {
                fVar.a(obtain, textView);
            } catch (ClassCastException unused) {
                Log.w("ACTVAutoSizeHelper", "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
            }
            return obtain.build();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class d extends f {
        d() {
        }

        @Override // androidx.appcompat.widget.a0.f
        void a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection((TextDirectionHeuristic) a0.m(textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR));
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class e extends d {
        e() {
        }

        @Override // androidx.appcompat.widget.a0.d, androidx.appcompat.widget.a0.f
        void a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection(textView.getTextDirectionHeuristic());
        }

        @Override // androidx.appcompat.widget.a0.f
        boolean b(TextView textView) {
            return textView.isHorizontallyScrollable();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class f {
        f() {
        }

        abstract void a(StaticLayout.Builder builder, TextView textView);

        boolean b(TextView textView) {
            return ((Boolean) a0.m(textView, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a0(TextView textView) {
        this.f1410i = textView;
        this.f1411j = textView.getContext();
        if (Build.VERSION.SDK_INT >= 29) {
            this.f1412k = new e();
        } else {
            this.f1412k = new d();
        }
    }

    private int[] b(int[] iArr) {
        int length = iArr.length;
        if (length != 0) {
            Arrays.sort(iArr);
            ArrayList arrayList = new ArrayList();
            for (int i6 : iArr) {
                if (i6 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i6)) < 0) {
                    arrayList.add(Integer.valueOf(i6));
                }
            }
            if (length != arrayList.size()) {
                int size = arrayList.size();
                int[] iArr2 = new int[size];
                for (int i7 = 0; i7 < size; i7++) {
                    iArr2[i7] = ((Integer) arrayList.get(i7)).intValue();
                }
                return iArr2;
            }
        }
        return iArr;
    }

    private void c() {
        this.f1402a = 0;
        this.f1405d = -1.0f;
        this.f1406e = -1.0f;
        this.f1404c = -1.0f;
        this.f1407f = new int[0];
        this.f1403b = false;
    }

    private int e(RectF rectF) {
        int length = this.f1407f.length;
        if (length != 0) {
            int i6 = 1;
            int i7 = length - 1;
            int i8 = 0;
            while (i6 <= i7) {
                int i9 = (i6 + i7) / 2;
                if (x(this.f1407f[i9], rectF)) {
                    int i10 = i9 + 1;
                    i8 = i6;
                    i6 = i10;
                } else {
                    i8 = i9 - 1;
                    i7 = i8;
                }
            }
            return this.f1407f[i8];
        }
        throw new IllegalStateException("No available text sizes to choose from.");
    }

    private static Method k(String str) {
        try {
            Method method = (Method) f1400m.get(str);
            if (method == null && (method = TextView.class.getDeclaredMethod(str, null)) != null) {
                method.setAccessible(true);
                f1400m.put(str, method);
                return method;
            }
            return method;
        } catch (Exception e6) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e6);
            return null;
        }
    }

    static Object m(Object obj, String str, Object obj2) {
        try {
            return k(str).invoke(obj, null);
        } catch (Exception e6) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e6);
            return obj2;
        }
    }

    private void s(float f6) {
        if (f6 != this.f1410i.getPaint().getTextSize()) {
            this.f1410i.getPaint().setTextSize(f6);
            boolean a7 = b.a(this.f1410i);
            if (this.f1410i.getLayout() != null) {
                this.f1403b = false;
                try {
                    Method k6 = k("nullLayouts");
                    if (k6 != null) {
                        k6.invoke(this.f1410i, null);
                    }
                } catch (Exception e6) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e6);
                }
                if (!a7) {
                    this.f1410i.requestLayout();
                } else {
                    this.f1410i.forceLayout();
                }
                this.f1410i.invalidate();
            }
        }
    }

    private boolean u() {
        if (y() && this.f1402a == 1) {
            if (!this.f1408g || this.f1407f.length == 0) {
                int floor = ((int) Math.floor((this.f1406e - this.f1405d) / this.f1404c)) + 1;
                int[] iArr = new int[floor];
                for (int i6 = 0; i6 < floor; i6++) {
                    iArr[i6] = Math.round(this.f1405d + (i6 * this.f1404c));
                }
                this.f1407f = b(iArr);
            }
            this.f1403b = true;
        } else {
            this.f1403b = false;
        }
        return this.f1403b;
    }

    private void v(TypedArray typedArray) {
        int length = typedArray.length();
        int[] iArr = new int[length];
        if (length > 0) {
            for (int i6 = 0; i6 < length; i6++) {
                iArr[i6] = typedArray.getDimensionPixelSize(i6, -1);
            }
            this.f1407f = b(iArr);
            w();
        }
    }

    private boolean w() {
        boolean z6;
        if (this.f1407f.length > 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.f1408g = z6;
        if (z6) {
            this.f1402a = 1;
            this.f1405d = r0[0];
            this.f1406e = r0[r1 - 1];
            this.f1404c = -1.0f;
        }
        return z6;
    }

    private boolean x(int i6, RectF rectF) {
        CharSequence transformation;
        CharSequence text = this.f1410i.getText();
        TransformationMethod transformationMethod = this.f1410i.getTransformationMethod();
        if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, this.f1410i)) != null) {
            text = transformation;
        }
        int b7 = a.b(this.f1410i);
        l(i6);
        StaticLayout d6 = d(text, (Layout.Alignment) m(this.f1410i, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), b7);
        if ((b7 != -1 && (d6.getLineCount() > b7 || d6.getLineEnd(d6.getLineCount() - 1) != text.length())) || d6.getHeight() > rectF.bottom) {
            return false;
        }
        return true;
    }

    private boolean y() {
        return !(this.f1410i instanceof k);
    }

    private void z(float f6, float f7, float f8) {
        if (f6 > 0.0f) {
            if (f7 > f6) {
                if (f8 > 0.0f) {
                    this.f1402a = 1;
                    this.f1405d = f6;
                    this.f1406e = f7;
                    this.f1404c = f8;
                    this.f1408g = false;
                    return;
                }
                throw new IllegalArgumentException("The auto-size step granularity (" + f8 + "px) is less or equal to (0px)");
            }
            throw new IllegalArgumentException("Maximum auto-size text size (" + f7 + "px) is less or equal to minimum auto-size text size (" + f6 + "px)");
        }
        throw new IllegalArgumentException("Minimum auto-size text size (" + f6 + "px) is less or equal to (0px)");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        int measuredWidth;
        if (n()) {
            if (this.f1403b) {
                if (this.f1410i.getMeasuredHeight() > 0 && this.f1410i.getMeasuredWidth() > 0) {
                    if (this.f1412k.b(this.f1410i)) {
                        measuredWidth = 1048576;
                    } else {
                        measuredWidth = (this.f1410i.getMeasuredWidth() - this.f1410i.getTotalPaddingLeft()) - this.f1410i.getTotalPaddingRight();
                    }
                    int height = (this.f1410i.getHeight() - this.f1410i.getCompoundPaddingBottom()) - this.f1410i.getCompoundPaddingTop();
                    if (measuredWidth > 0 && height > 0) {
                        RectF rectF = f1399l;
                        synchronized (rectF) {
                            try {
                                rectF.setEmpty();
                                rectF.right = measuredWidth;
                                rectF.bottom = height;
                                float e6 = e(rectF);
                                if (e6 != this.f1410i.getTextSize()) {
                                    t(0, e6);
                                }
                            } finally {
                            }
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f1403b = true;
        }
    }

    StaticLayout d(CharSequence charSequence, Layout.Alignment alignment, int i6, int i7) {
        return c.a(charSequence, alignment, i6, i7, this.f1410i, this.f1409h, this.f1412k);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int f() {
        return Math.round(this.f1406e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int g() {
        return Math.round(this.f1405d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int h() {
        return Math.round(this.f1404c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int[] i() {
        return this.f1407f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int j() {
        return this.f1402a;
    }

    void l(int i6) {
        TextPaint textPaint = this.f1409h;
        if (textPaint == null) {
            this.f1409h = new TextPaint();
        } else {
            textPaint.reset();
        }
        this.f1409h.set(this.f1410i.getPaint());
        this.f1409h.setTextSize(i6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean n() {
        if (y() && this.f1402a != 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(AttributeSet attributeSet, int i6) {
        float f6;
        float f7;
        float f8;
        int resourceId;
        Context context = this.f1411j;
        int[] iArr = c.j.f5591g0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i6, 0);
        TextView textView = this.f1410i;
        ViewCompat.n0(textView, textView.getContext(), iArr, attributeSet, obtainStyledAttributes, i6, 0);
        int i7 = c.j.f5616l0;
        if (obtainStyledAttributes.hasValue(i7)) {
            this.f1402a = obtainStyledAttributes.getInt(i7, 0);
        }
        int i8 = c.j.f5611k0;
        if (obtainStyledAttributes.hasValue(i8)) {
            f6 = obtainStyledAttributes.getDimension(i8, -1.0f);
        } else {
            f6 = -1.0f;
        }
        int i9 = c.j.f5601i0;
        if (obtainStyledAttributes.hasValue(i9)) {
            f7 = obtainStyledAttributes.getDimension(i9, -1.0f);
        } else {
            f7 = -1.0f;
        }
        int i10 = c.j.f5596h0;
        if (obtainStyledAttributes.hasValue(i10)) {
            f8 = obtainStyledAttributes.getDimension(i10, -1.0f);
        } else {
            f8 = -1.0f;
        }
        int i11 = c.j.f5606j0;
        if (obtainStyledAttributes.hasValue(i11) && (resourceId = obtainStyledAttributes.getResourceId(i11, 0)) > 0) {
            TypedArray obtainTypedArray = obtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            v(obtainTypedArray);
            obtainTypedArray.recycle();
        }
        obtainStyledAttributes.recycle();
        if (y()) {
            if (this.f1402a == 1) {
                if (!this.f1408g) {
                    DisplayMetrics displayMetrics = this.f1411j.getResources().getDisplayMetrics();
                    if (f7 == -1.0f) {
                        f7 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                    }
                    if (f8 == -1.0f) {
                        f8 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                    }
                    if (f6 == -1.0f) {
                        f6 = 1.0f;
                    }
                    z(f7, f8, f6);
                }
                u();
                return;
            }
            return;
        }
        this.f1402a = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p(int i6, int i7, int i8, int i9) {
        if (y()) {
            DisplayMetrics displayMetrics = this.f1411j.getResources().getDisplayMetrics();
            z(TypedValue.applyDimension(i9, i6, displayMetrics), TypedValue.applyDimension(i9, i7, displayMetrics), TypedValue.applyDimension(i9, i8, displayMetrics));
            if (u()) {
                a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q(int[] iArr, int i6) {
        if (y()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArr2 = new int[length];
                if (i6 == 0) {
                    iArr2 = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = this.f1411j.getResources().getDisplayMetrics();
                    for (int i7 = 0; i7 < length; i7++) {
                        iArr2[i7] = Math.round(TypedValue.applyDimension(i6, iArr[i7], displayMetrics));
                    }
                }
                this.f1407f = b(iArr2);
                if (!w()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                this.f1408g = false;
            }
            if (u()) {
                a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(int i6) {
        if (y()) {
            if (i6 != 0) {
                if (i6 == 1) {
                    DisplayMetrics displayMetrics = this.f1411j.getResources().getDisplayMetrics();
                    z(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
                    if (u()) {
                        a();
                        return;
                    }
                    return;
                }
                throw new IllegalArgumentException("Unknown auto-size text type: " + i6);
            }
            c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void t(int i6, float f6) {
        Resources resources;
        Context context = this.f1411j;
        if (context == null) {
            resources = Resources.getSystem();
        } else {
            resources = context.getResources();
        }
        s(TypedValue.applyDimension(i6, f6, resources.getDisplayMetrics()));
    }
}
