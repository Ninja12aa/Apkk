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
import com.google.android.gms.common.api.Api;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
class g0 {

    /* renamed from: l, reason: collision with root package name */
    private static final RectF f1822l = new RectF();

    /* renamed from: m, reason: collision with root package name */
    private static ConcurrentHashMap f1823m = new ConcurrentHashMap();

    /* renamed from: n, reason: collision with root package name */
    private static ConcurrentHashMap f1824n = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    private int f1825a = 0;

    /* renamed from: b, reason: collision with root package name */
    private boolean f1826b = false;

    /* renamed from: c, reason: collision with root package name */
    private float f1827c = -1.0f;

    /* renamed from: d, reason: collision with root package name */
    private float f1828d = -1.0f;

    /* renamed from: e, reason: collision with root package name */
    private float f1829e = -1.0f;

    /* renamed from: f, reason: collision with root package name */
    private int[] f1830f = new int[0];

    /* renamed from: g, reason: collision with root package name */
    private boolean f1831g = false;

    /* renamed from: h, reason: collision with root package name */
    private TextPaint f1832h;

    /* renamed from: i, reason: collision with root package name */
    private final TextView f1833i;

    /* renamed from: j, reason: collision with root package name */
    private final Context f1834j;

    /* renamed from: k, reason: collision with root package name */
    private final f f1835k;

    private static final class a {
        static StaticLayout a(CharSequence charSequence, Layout.Alignment alignment, int i10, TextView textView, TextPaint textPaint) {
            return new StaticLayout(charSequence, textPaint, i10, alignment, textView.getLineSpacingMultiplier(), textView.getLineSpacingExtra(), textView.getIncludeFontPadding());
        }

        static int b(TextView textView) {
            return textView.getMaxLines();
        }
    }

    private static final class b {
        static boolean a(View view) {
            return view.isInLayout();
        }
    }

    private static final class c {
        static StaticLayout a(CharSequence charSequence, Layout.Alignment alignment, int i10, int i11, TextView textView, TextPaint textPaint, f fVar) {
            StaticLayout.Builder obtain = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i10);
            StaticLayout.Builder hyphenationFrequency = obtain.setAlignment(alignment).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setBreakStrategy(textView.getBreakStrategy()).setHyphenationFrequency(textView.getHyphenationFrequency());
            if (i11 == -1) {
                i11 = Api.BaseClientBuilder.API_PRIORITY_OTHER;
            }
            hyphenationFrequency.setMaxLines(i11);
            try {
                fVar.a(obtain, textView);
            } catch (ClassCastException unused) {
                Log.w("ACTVAutoSizeHelper", "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
            }
            return obtain.build();
        }
    }

    private static class d extends f {
        d() {
        }

        @Override // androidx.appcompat.widget.g0.f
        void a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection((TextDirectionHeuristic) g0.m(textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR));
        }
    }

    private static class e extends d {
        e() {
        }

        @Override // androidx.appcompat.widget.g0.d, androidx.appcompat.widget.g0.f
        void a(StaticLayout.Builder builder, TextView textView) {
            TextDirectionHeuristic textDirectionHeuristic;
            textDirectionHeuristic = textView.getTextDirectionHeuristic();
            builder.setTextDirection(textDirectionHeuristic);
        }

        @Override // androidx.appcompat.widget.g0.f
        boolean b(TextView textView) {
            boolean isHorizontallyScrollable;
            isHorizontallyScrollable = textView.isHorizontallyScrollable();
            return isHorizontallyScrollable;
        }
    }

    private static class f {
        f() {
        }

        void a(StaticLayout.Builder builder, TextView textView) {
        }

        boolean b(TextView textView) {
            return ((Boolean) g0.m(textView, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue();
        }
    }

    g0(TextView textView) {
        this.f1833i = textView;
        this.f1834j = textView.getContext();
        int i10 = Build.VERSION.SDK_INT;
        this.f1835k = i10 >= 29 ? new e() : i10 >= 23 ? new d() : new f();
    }

    private int[] b(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            return iArr;
        }
        Arrays.sort(iArr);
        ArrayList arrayList = new ArrayList();
        for (int i10 : iArr) {
            if (i10 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i10)) < 0) {
                arrayList.add(Integer.valueOf(i10));
            }
        }
        if (length == arrayList.size()) {
            return iArr;
        }
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        for (int i11 = 0; i11 < size; i11++) {
            iArr2[i11] = ((Integer) arrayList.get(i11)).intValue();
        }
        return iArr2;
    }

    private void c() {
        this.f1825a = 0;
        this.f1828d = -1.0f;
        this.f1829e = -1.0f;
        this.f1827c = -1.0f;
        this.f1830f = new int[0];
        this.f1826b = false;
    }

    private int e(RectF rectF) {
        int length = this.f1830f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i10 = 1;
        int i11 = length - 1;
        int i12 = 0;
        while (i10 <= i11) {
            int i13 = (i10 + i11) / 2;
            if (x(this.f1830f[i13], rectF)) {
                int i14 = i13 + 1;
                i12 = i10;
                i10 = i14;
            } else {
                i12 = i13 - 1;
                i11 = i12;
            }
        }
        return this.f1830f[i12];
    }

    private static Method k(String str) {
        try {
            Method method = (Method) f1823m.get(str);
            if (method == null && (method = TextView.class.getDeclaredMethod(str, new Class[0])) != null) {
                method.setAccessible(true);
                f1823m.put(str, method);
            }
            return method;
        } catch (Exception e10) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e10);
            return null;
        }
    }

    static Object m(Object obj, String str, Object obj2) {
        try {
            return k(str).invoke(obj, new Object[0]);
        } catch (Exception e10) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e10);
            return obj2;
        }
    }

    private void s(float f10) {
        if (f10 != this.f1833i.getPaint().getTextSize()) {
            this.f1833i.getPaint().setTextSize(f10);
            boolean a10 = b.a(this.f1833i);
            if (this.f1833i.getLayout() != null) {
                this.f1826b = false;
                try {
                    Method k10 = k("nullLayouts");
                    if (k10 != null) {
                        k10.invoke(this.f1833i, new Object[0]);
                    }
                } catch (Exception e10) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e10);
                }
                if (a10) {
                    this.f1833i.forceLayout();
                } else {
                    this.f1833i.requestLayout();
                }
                this.f1833i.invalidate();
            }
        }
    }

    private boolean u() {
        if (y() && this.f1825a == 1) {
            if (!this.f1831g || this.f1830f.length == 0) {
                int floor = ((int) Math.floor((this.f1829e - this.f1828d) / this.f1827c)) + 1;
                int[] iArr = new int[floor];
                for (int i10 = 0; i10 < floor; i10++) {
                    iArr[i10] = Math.round(this.f1828d + (i10 * this.f1827c));
                }
                this.f1830f = b(iArr);
            }
            this.f1826b = true;
        } else {
            this.f1826b = false;
        }
        return this.f1826b;
    }

    private void v(TypedArray typedArray) {
        int length = typedArray.length();
        int[] iArr = new int[length];
        if (length > 0) {
            for (int i10 = 0; i10 < length; i10++) {
                iArr[i10] = typedArray.getDimensionPixelSize(i10, -1);
            }
            this.f1830f = b(iArr);
            w();
        }
    }

    private boolean w() {
        boolean z10 = this.f1830f.length > 0;
        this.f1831g = z10;
        if (z10) {
            this.f1825a = 1;
            this.f1828d = r0[0];
            this.f1829e = r0[r1 - 1];
            this.f1827c = -1.0f;
        }
        return z10;
    }

    private boolean x(int i10, RectF rectF) {
        CharSequence transformation;
        CharSequence text = this.f1833i.getText();
        TransformationMethod transformationMethod = this.f1833i.getTransformationMethod();
        if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, this.f1833i)) != null) {
            text = transformation;
        }
        int b10 = a.b(this.f1833i);
        l(i10);
        StaticLayout d10 = d(text, (Layout.Alignment) m(this.f1833i, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), b10);
        return (b10 == -1 || (d10.getLineCount() <= b10 && d10.getLineEnd(d10.getLineCount() - 1) == text.length())) && ((float) d10.getHeight()) <= rectF.bottom;
    }

    private boolean y() {
        return !(this.f1833i instanceof m);
    }

    private void z(float f10, float f11, float f12) {
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f10 + "px) is less or equal to (0px)");
        }
        if (f11 <= f10) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f11 + "px) is less or equal to minimum auto-size text size (" + f10 + "px)");
        }
        if (f12 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f12 + "px) is less or equal to (0px)");
        }
        this.f1825a = 1;
        this.f1828d = f10;
        this.f1829e = f11;
        this.f1827c = f12;
        this.f1831g = false;
    }

    void a() {
        if (n()) {
            if (this.f1826b) {
                if (this.f1833i.getMeasuredHeight() <= 0 || this.f1833i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f1835k.b(this.f1833i) ? 1048576 : (this.f1833i.getMeasuredWidth() - this.f1833i.getTotalPaddingLeft()) - this.f1833i.getTotalPaddingRight();
                int height = (this.f1833i.getHeight() - this.f1833i.getCompoundPaddingBottom()) - this.f1833i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f1822l;
                synchronized (rectF) {
                    try {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float e10 = e(rectF);
                        if (e10 != this.f1833i.getTextSize()) {
                            t(0, e10);
                        }
                    } finally {
                    }
                }
            }
            this.f1826b = true;
        }
    }

    StaticLayout d(CharSequence charSequence, Layout.Alignment alignment, int i10, int i11) {
        return Build.VERSION.SDK_INT >= 23 ? c.a(charSequence, alignment, i10, i11, this.f1833i, this.f1832h, this.f1835k) : a.a(charSequence, alignment, i10, this.f1833i, this.f1832h);
    }

    int f() {
        return Math.round(this.f1829e);
    }

    int g() {
        return Math.round(this.f1828d);
    }

    int h() {
        return Math.round(this.f1827c);
    }

    int[] i() {
        return this.f1830f;
    }

    int j() {
        return this.f1825a;
    }

    void l(int i10) {
        TextPaint textPaint = this.f1832h;
        if (textPaint == null) {
            this.f1832h = new TextPaint();
        } else {
            textPaint.reset();
        }
        this.f1832h.set(this.f1833i.getPaint());
        this.f1832h.setTextSize(i10);
    }

    boolean n() {
        return y() && this.f1825a != 0;
    }

    void o(AttributeSet attributeSet, int i10) {
        int resourceId;
        TypedArray obtainStyledAttributes = this.f1834j.obtainStyledAttributes(attributeSet, f.j.f27643i0, i10, 0);
        TextView textView = this.f1833i;
        androidx.core.view.k0.q0(textView, textView.getContext(), f.j.f27643i0, attributeSet, obtainStyledAttributes, i10, 0);
        if (obtainStyledAttributes.hasValue(f.j.f27668n0)) {
            this.f1825a = obtainStyledAttributes.getInt(f.j.f27668n0, 0);
        }
        float dimension = obtainStyledAttributes.hasValue(f.j.f27663m0) ? obtainStyledAttributes.getDimension(f.j.f27663m0, -1.0f) : -1.0f;
        float dimension2 = obtainStyledAttributes.hasValue(f.j.f27653k0) ? obtainStyledAttributes.getDimension(f.j.f27653k0, -1.0f) : -1.0f;
        float dimension3 = obtainStyledAttributes.hasValue(f.j.f27648j0) ? obtainStyledAttributes.getDimension(f.j.f27648j0, -1.0f) : -1.0f;
        if (obtainStyledAttributes.hasValue(f.j.f27658l0) && (resourceId = obtainStyledAttributes.getResourceId(f.j.f27658l0, 0)) > 0) {
            TypedArray obtainTypedArray = obtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            v(obtainTypedArray);
            obtainTypedArray.recycle();
        }
        obtainStyledAttributes.recycle();
        if (!y()) {
            this.f1825a = 0;
            return;
        }
        if (this.f1825a == 1) {
            if (!this.f1831g) {
                DisplayMetrics displayMetrics = this.f1834j.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                z(dimension2, dimension3, dimension);
            }
            u();
        }
    }

    void p(int i10, int i11, int i12, int i13) {
        if (y()) {
            DisplayMetrics displayMetrics = this.f1834j.getResources().getDisplayMetrics();
            z(TypedValue.applyDimension(i13, i10, displayMetrics), TypedValue.applyDimension(i13, i11, displayMetrics), TypedValue.applyDimension(i13, i12, displayMetrics));
            if (u()) {
                a();
            }
        }
    }

    void q(int[] iArr, int i10) {
        if (y()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArr2 = new int[length];
                if (i10 == 0) {
                    iArr2 = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = this.f1834j.getResources().getDisplayMetrics();
                    for (int i11 = 0; i11 < length; i11++) {
                        iArr2[i11] = Math.round(TypedValue.applyDimension(i10, iArr[i11], displayMetrics));
                    }
                }
                this.f1830f = b(iArr2);
                if (!w()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                this.f1831g = false;
            }
            if (u()) {
                a();
            }
        }
    }

    void r(int i10) {
        if (y()) {
            if (i10 == 0) {
                c();
                return;
            }
            if (i10 != 1) {
                throw new IllegalArgumentException("Unknown auto-size text type: " + i10);
            }
            DisplayMetrics displayMetrics = this.f1834j.getResources().getDisplayMetrics();
            z(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (u()) {
                a();
            }
        }
    }

    void t(int i10, float f10) {
        Context context = this.f1834j;
        s(TypedValue.applyDimension(i10, f10, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics()));
    }
}
