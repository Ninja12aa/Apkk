package p253q;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import androidx.annotation.NonNull;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: AppCompatTextViewAutoSizeHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class E {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final RectF f34589l = new RectF();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @SuppressLint({"BanConcurrentHashMap"})
    public static final ConcurrentHashMap<String, Method> f34590m = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34591a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f34592b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f34593c = -1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f34594d = -1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f34595e = -1.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f34596f = new int[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f34597g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TextPaint f34598h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f34599i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Context f34600j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b f34601k;

    /* JADX INFO: compiled from: AppCompatTextViewAutoSizeHelper.java */
    public static final class a {
        private a() {
        }

        @NonNull
        public static StaticLayout a(@NonNull CharSequence charSequence, @NonNull Layout.Alignment alignment, int i10, int i11, @NonNull TextView textView, @NonNull TextPaint textPaint, @NonNull d dVar) {
            StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i10);
            StaticLayout.Builder hyphenationFrequency = builderObtain.setAlignment(alignment).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setBreakStrategy(textView.getBreakStrategy()).setHyphenationFrequency(textView.getHyphenationFrequency());
            if (i11 == -1) {
                i11 = Integer.MAX_VALUE;
            }
            hyphenationFrequency.setMaxLines(i11);
            try {
                dVar.a(builderObtain, textView);
            } catch (ClassCastException unused) {
                Log.w("ACTVAutoSizeHelper", "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
            }
            return builderObtain.build();
        }
    }

    /* JADX INFO: compiled from: AppCompatTextViewAutoSizeHelper.java */
    public static class b extends d {
        @Override // q.E.d
        public void a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection((TextDirectionHeuristic) E.e(textView, TextDirectionHeuristics.FIRSTSTRONG_LTR, "getTextDirectionHeuristic"));
        }
    }

    /* JADX INFO: compiled from: AppCompatTextViewAutoSizeHelper.java */
    public static class c extends b {
        @Override // q.E.b, q.E.d
        public void a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection(textView.getTextDirectionHeuristic());
        }

        @Override // q.E.d
        public boolean b(TextView textView) {
            return textView.isHorizontallyScrollable();
        }
    }

    /* JADX INFO: compiled from: AppCompatTextViewAutoSizeHelper.java */
    public static class d {
        public void a(StaticLayout.Builder builder, TextView textView) {
        }

        public boolean b(TextView textView) {
            return ((Boolean) E.e(textView, Boolean.FALSE, "getHorizontallyScrolling")).booleanValue();
        }
    }

    public E(@NonNull TextView textView) {
        this.f34599i = textView;
        this.f34600j = textView.getContext();
        if (Build.VERSION.SDK_INT >= 29) {
            this.f34601k = new c();
        } else {
            this.f34601k = new b();
        }
    }

    public static int[] b(int[] iArr) {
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

    public static Method d(@NonNull String str) {
        try {
            ConcurrentHashMap<String, Method> concurrentHashMap = f34590m;
            Method declaredMethod = concurrentHashMap.get(str);
            if (declaredMethod == null && (declaredMethod = TextView.class.getDeclaredMethod(str, null)) != null) {
                declaredMethod.setAccessible(true);
                concurrentHashMap.put(str, declaredMethod);
            }
            return declaredMethod;
        } catch (Exception e10) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e10);
            return null;
        }
    }

    @SuppressLint({"BanUncheckedReflection"})
    public static Object e(@NonNull Object obj, @NonNull Object obj2, @NonNull String str) {
        try {
            return d(str).invoke(obj, null);
        } catch (Exception e10) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e10);
            return obj2;
        }
    }

    public final void a() {
        if (f()) {
            if (this.f34592b) {
                if (this.f34599i.getMeasuredHeight() <= 0 || this.f34599i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f34601k.b(this.f34599i) ? 1048576 : (this.f34599i.getMeasuredWidth() - this.f34599i.getTotalPaddingLeft()) - this.f34599i.getTotalPaddingRight();
                int height = (this.f34599i.getHeight() - this.f34599i.getCompoundPaddingBottom()) - this.f34599i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f34589l;
                synchronized (rectF) {
                    try {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float fC = c(rectF);
                        if (fC != this.f34599i.getTextSize()) {
                            g(0, fC);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            this.f34592b = true;
        }
    }

    public final int c(RectF rectF) {
        CharSequence transformation;
        int length = this.f34596f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i10 = length - 1;
        int i11 = 0;
        int i12 = 1;
        while (i12 <= i10) {
            int i13 = (i12 + i10) / 2;
            int i14 = this.f34596f[i13];
            TextView textView = this.f34599i;
            CharSequence text = textView.getText();
            TransformationMethod transformationMethod = textView.getTransformationMethod();
            if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, textView)) != null) {
                text = transformation;
            }
            int maxLines = textView.getMaxLines();
            TextPaint textPaint = this.f34598h;
            if (textPaint == null) {
                this.f34598h = new TextPaint();
            } else {
                textPaint.reset();
            }
            this.f34598h.set(textView.getPaint());
            this.f34598h.setTextSize(i14);
            StaticLayout staticLayoutA = a.a(text, (Layout.Alignment) e(textView, Layout.Alignment.ALIGN_NORMAL, "getLayoutAlignment"), Math.round(rectF.right), maxLines, this.f34599i, this.f34598h, this.f34601k);
            if ((maxLines == -1 || (staticLayoutA.getLineCount() <= maxLines && staticLayoutA.getLineEnd(staticLayoutA.getLineCount() - 1) == text.length())) && staticLayoutA.getHeight() <= rectF.bottom) {
                int i15 = i13 + 1;
                i11 = i12;
                i12 = i15;
            } else {
                i11 = i13 - 1;
                i10 = i11;
            }
        }
        return this.f34596f[i11];
    }

    public final boolean f() {
        return j() && this.f34591a != 0;
    }

    public final void g(int i10, float f10) {
        Context context = this.f34600j;
        float fApplyDimension = TypedValue.applyDimension(i10, f10, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics());
        TextView textView = this.f34599i;
        if (fApplyDimension != textView.getPaint().getTextSize()) {
            textView.getPaint().setTextSize(fApplyDimension);
            boolean zIsInLayout = textView.isInLayout();
            if (textView.getLayout() != null) {
                this.f34592b = false;
                try {
                    Method methodD = d("nullLayouts");
                    if (methodD != null) {
                        methodD.invoke(textView, null);
                    }
                } catch (Exception e10) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e10);
                }
                if (zIsInLayout) {
                    textView.forceLayout();
                } else {
                    textView.requestLayout();
                }
                textView.invalidate();
            }
        }
    }

    public final boolean h() {
        if (j() && this.f34591a == 1) {
            if (!this.f34597g || this.f34596f.length == 0) {
                int iFloor = ((int) Math.floor((this.f34595e - this.f34594d) / this.f34593c)) + 1;
                int[] iArr = new int[iFloor];
                for (int i10 = 0; i10 < iFloor; i10++) {
                    iArr[i10] = Math.round((i10 * this.f34593c) + this.f34594d);
                }
                this.f34596f = b(iArr);
            }
            this.f34592b = true;
        } else {
            this.f34592b = false;
        }
        return this.f34592b;
    }

    public final boolean i() {
        int[] iArr = this.f34596f;
        int length = iArr.length;
        boolean z10 = length > 0;
        this.f34597g = z10;
        if (z10) {
            this.f34591a = 1;
            this.f34594d = iArr[0];
            this.f34595e = iArr[length - 1];
            this.f34593c = -1.0f;
        }
        return z10;
    }

    public final boolean j() {
        return !(this.f34599i instanceof C3166k);
    }

    public final void k(float f10, float f11, float f12) {
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f10 + "px) is less or equal to (0px)");
        }
        if (f11 <= f10) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f11 + "px) is less or equal to minimum auto-size text size (" + f10 + "px)");
        }
        if (f12 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f12 + "px) is less or equal to (0px)");
        }
        this.f34591a = 1;
        this.f34594d = f10;
        this.f34595e = f11;
        this.f34593c = f12;
        this.f34597g = false;
    }
}
