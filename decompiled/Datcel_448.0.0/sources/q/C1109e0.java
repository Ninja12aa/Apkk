package q;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: q.e0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1109e0 {
    public static final RectF l = new RectF();
    public static final ConcurrentHashMap m = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public int f15262a = 0;

    /* renamed from: b, reason: collision with root package name */
    public boolean f15263b = false;

    /* renamed from: c, reason: collision with root package name */
    public float f15264c = -1.0f;

    /* renamed from: d, reason: collision with root package name */
    public float f15265d = -1.0f;

    /* renamed from: e, reason: collision with root package name */
    public float f15266e = -1.0f;

    /* renamed from: f, reason: collision with root package name */
    public int[] f15267f = new int[0];

    /* renamed from: g, reason: collision with root package name */
    public boolean f15268g = false;

    /* renamed from: h, reason: collision with root package name */
    public TextPaint f15269h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f15270i;

    /* renamed from: j, reason: collision with root package name */
    public final Context f15271j;

    /* renamed from: k, reason: collision with root package name */
    public final C1103b0 f15272k;

    public C1109e0(TextView textView) {
        this.f15270i = textView;
        this.f15271j = textView.getContext();
        if (Build.VERSION.SDK_INT >= 29) {
            this.f15272k = new C1105c0();
        } else {
            this.f15272k = new C1103b0();
        }
    }

    public static int[] b(int[] iArr) {
        int length = iArr.length;
        if (length != 0) {
            Arrays.sort(iArr);
            ArrayList arrayList = new ArrayList();
            for (int i9 : iArr) {
                if (i9 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i9)) < 0) {
                    arrayList.add(Integer.valueOf(i9));
                }
            }
            if (length != arrayList.size()) {
                int size = arrayList.size();
                int[] iArr2 = new int[size];
                for (int i10 = 0; i10 < size; i10++) {
                    iArr2[i10] = ((Integer) arrayList.get(i10)).intValue();
                }
                return iArr2;
            }
        }
        return iArr;
    }

    public static Method d(String str) {
        try {
            ConcurrentHashMap concurrentHashMap = m;
            Method method = (Method) concurrentHashMap.get(str);
            if (method != null || (method = TextView.class.getDeclaredMethod(str, new Class[0])) == null) {
                return method;
            }
            method.setAccessible(true);
            concurrentHashMap.put(str, method);
            return method;
        } catch (Exception e9) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e9);
            return null;
        }
    }

    public static Object e(Object obj, Object obj2, String str) {
        try {
            return d(str).invoke(obj, new Object[0]);
        } catch (Exception e9) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e9);
            return obj2;
        }
    }

    public final void a() {
        if (f()) {
            if (this.f15263b) {
                if (this.f15270i.getMeasuredHeight() <= 0 || this.f15270i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f15272k.b(this.f15270i) ? 1048576 : (this.f15270i.getMeasuredWidth() - this.f15270i.getTotalPaddingLeft()) - this.f15270i.getTotalPaddingRight();
                int height = (this.f15270i.getHeight() - this.f15270i.getCompoundPaddingBottom()) - this.f15270i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = l;
                synchronized (rectF) {
                    try {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float c3 = c(rectF);
                        if (c3 != this.f15270i.getTextSize()) {
                            g(c3, 0);
                        }
                    } finally {
                    }
                }
            }
            this.f15263b = true;
        }
    }

    public final int c(RectF rectF) {
        CharSequence transformation;
        int length = this.f15267f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i9 = length - 1;
        int i10 = 0;
        int i11 = 1;
        while (i11 <= i9) {
            int i12 = (i11 + i9) / 2;
            int i13 = this.f15267f[i12];
            TextView textView = this.f15270i;
            CharSequence text = textView.getText();
            TransformationMethod transformationMethod = textView.getTransformationMethod();
            CharSequence charSequence = (transformationMethod == null || (transformation = transformationMethod.getTransformation(text, textView)) == null) ? text : transformation;
            int maxLines = textView.getMaxLines();
            TextPaint textPaint = this.f15269h;
            if (textPaint == null) {
                this.f15269h = new TextPaint();
            } else {
                textPaint.reset();
            }
            this.f15269h.set(textView.getPaint());
            this.f15269h.setTextSize(i13);
            StaticLayout a2 = AbstractC1101a0.a(charSequence, (Layout.Alignment) e(textView, Layout.Alignment.ALIGN_NORMAL, "getLayoutAlignment"), Math.round(rectF.right), maxLines, this.f15270i, this.f15269h, this.f15272k);
            if ((maxLines == -1 || (a2.getLineCount() <= maxLines && a2.getLineEnd(a2.getLineCount() - 1) == charSequence.length())) && a2.getHeight() <= rectF.bottom) {
                int i14 = i12 + 1;
                i10 = i11;
                i11 = i14;
            } else {
                i10 = i12 - 1;
                i9 = i10;
            }
        }
        return this.f15267f[i10];
    }

    public final boolean f() {
        return j() && this.f15262a != 0;
    }

    public final void g(float f9, int i9) {
        Context context = this.f15271j;
        float applyDimension = TypedValue.applyDimension(i9, f9, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics());
        TextView textView = this.f15270i;
        if (applyDimension != textView.getPaint().getTextSize()) {
            textView.getPaint().setTextSize(applyDimension);
            boolean isInLayout = textView.isInLayout();
            if (textView.getLayout() != null) {
                this.f15263b = false;
                try {
                    Method d4 = d("nullLayouts");
                    if (d4 != null) {
                        d4.invoke(textView, new Object[0]);
                    }
                } catch (Exception e9) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e9);
                }
                if (isInLayout) {
                    textView.forceLayout();
                } else {
                    textView.requestLayout();
                }
                textView.invalidate();
            }
        }
    }

    public final boolean h() {
        if (j() && this.f15262a == 1) {
            if (!this.f15268g || this.f15267f.length == 0) {
                int floor = ((int) Math.floor((this.f15266e - this.f15265d) / this.f15264c)) + 1;
                int[] iArr = new int[floor];
                for (int i9 = 0; i9 < floor; i9++) {
                    iArr[i9] = Math.round((i9 * this.f15264c) + this.f15265d);
                }
                this.f15267f = b(iArr);
            }
            this.f15263b = true;
        } else {
            this.f15263b = false;
        }
        return this.f15263b;
    }

    public final boolean i() {
        boolean z8 = this.f15267f.length > 0;
        this.f15268g = z8;
        if (z8) {
            this.f15262a = 1;
            this.f15265d = r0[0];
            this.f15266e = r0[r1 - 1];
            this.f15264c = -1.0f;
        }
        return z8;
    }

    public final boolean j() {
        return !(this.f15270i instanceof C1141v);
    }

    public final void k(float f9, float f10, float f11) {
        if (f9 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f9 + "px) is less or equal to (0px)");
        }
        if (f10 <= f9) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f10 + "px) is less or equal to minimum auto-size text size (" + f9 + "px)");
        }
        if (f11 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f11 + "px) is less or equal to (0px)");
        }
        this.f15262a = 1;
        this.f15265d = f9;
        this.f15266e = f10;
        this.f15264c = f11;
        this.f15268g = false;
    }
}
