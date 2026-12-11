package n;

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

/* renamed from: n.F, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1588F {

    /* renamed from: l, reason: collision with root package name */
    public static final RectF f11043l = new RectF();

    /* renamed from: m, reason: collision with root package name */
    public static final ConcurrentHashMap f11044m = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public int f11045a = 0;

    /* renamed from: b, reason: collision with root package name */
    public boolean f11046b = false;

    /* renamed from: c, reason: collision with root package name */
    public float f11047c = -1.0f;

    /* renamed from: d, reason: collision with root package name */
    public float f11048d = -1.0f;

    /* renamed from: e, reason: collision with root package name */
    public float f11049e = -1.0f;

    /* renamed from: f, reason: collision with root package name */
    public int[] f11050f = new int[0];

    /* renamed from: g, reason: collision with root package name */
    public boolean f11051g = false;

    /* renamed from: h, reason: collision with root package name */
    public TextPaint f11052h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f11053i;
    public final Context j;

    /* renamed from: k, reason: collision with root package name */
    public final C1585C f11054k;

    public C1588F(TextView textView) {
        this.f11053i = textView;
        this.j = textView.getContext();
        if (Build.VERSION.SDK_INT >= 29) {
            this.f11054k = new C1586D();
        } else {
            this.f11054k = new C1585C();
        }
    }

    public static int[] b(int[] iArr) {
        int length = iArr.length;
        if (length != 0) {
            Arrays.sort(iArr);
            ArrayList arrayList = new ArrayList();
            for (int i5 : iArr) {
                if (i5 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i5)) < 0) {
                    arrayList.add(Integer.valueOf(i5));
                }
            }
            if (length != arrayList.size()) {
                int size = arrayList.size();
                int[] iArr2 = new int[size];
                for (int i6 = 0; i6 < size; i6++) {
                    iArr2[i6] = ((Integer) arrayList.get(i6)).intValue();
                }
                return iArr2;
            }
        }
        return iArr;
    }

    public static Method d(String str) {
        try {
            ConcurrentHashMap concurrentHashMap = f11044m;
            Method method = (Method) concurrentHashMap.get(str);
            if (method != null || (method = TextView.class.getDeclaredMethod(str, new Class[0])) == null) {
                return method;
            }
            method.setAccessible(true);
            concurrentHashMap.put(str, method);
            return method;
        } catch (Exception e6) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e6);
            return null;
        }
    }

    public static Object e(Object obj, String str, Object obj2) {
        try {
            return d(str).invoke(obj, new Object[0]);
        } catch (Exception e6) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e6);
            return obj2;
        }
    }

    public final void a() {
        if (this.f11045a != 0) {
            if (this.f11046b) {
                if (this.f11053i.getMeasuredHeight() <= 0 || this.f11053i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f11054k.b(this.f11053i) ? 1048576 : (this.f11053i.getMeasuredWidth() - this.f11053i.getTotalPaddingLeft()) - this.f11053i.getTotalPaddingRight();
                int height = (this.f11053i.getHeight() - this.f11053i.getCompoundPaddingBottom()) - this.f11053i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f11043l;
                synchronized (rectF) {
                    try {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float c6 = c(rectF);
                        if (c6 != this.f11053i.getTextSize()) {
                            f(c6, 0);
                        }
                    } finally {
                    }
                }
            }
            this.f11046b = true;
        }
    }

    public final int c(RectF rectF) {
        CharSequence transformation;
        int length = this.f11050f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i5 = length - 1;
        int i6 = 0;
        int i7 = 1;
        while (i7 <= i5) {
            int i8 = (i7 + i5) / 2;
            int i9 = this.f11050f[i8];
            TextView textView = this.f11053i;
            CharSequence text = textView.getText();
            TransformationMethod transformationMethod = textView.getTransformationMethod();
            if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, textView)) != null) {
                text = transformation;
            }
            int maxLines = textView.getMaxLines();
            TextPaint textPaint = this.f11052h;
            if (textPaint == null) {
                this.f11052h = new TextPaint();
            } else {
                textPaint.reset();
            }
            this.f11052h.set(textView.getPaint());
            this.f11052h.setTextSize(i9);
            StaticLayout a3 = AbstractC1584B.a(text, (Layout.Alignment) e(textView, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), maxLines, textView, this.f11052h, this.f11054k);
            if ((maxLines == -1 || (a3.getLineCount() <= maxLines && a3.getLineEnd(a3.getLineCount() - 1) == text.length())) && a3.getHeight() <= rectF.bottom) {
                int i10 = i8 + 1;
                i6 = i7;
                i7 = i10;
            } else {
                i6 = i8 - 1;
                i5 = i6;
            }
        }
        return this.f11050f[i6];
    }

    public final void f(float f6, int i5) {
        Context context = this.j;
        float applyDimension = TypedValue.applyDimension(i5, f6, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics());
        TextView textView = this.f11053i;
        if (applyDimension != textView.getPaint().getTextSize()) {
            textView.getPaint().setTextSize(applyDimension);
            boolean isInLayout = textView.isInLayout();
            if (textView.getLayout() != null) {
                this.f11046b = false;
                try {
                    Method d4 = d("nullLayouts");
                    if (d4 != null) {
                        d4.invoke(textView, new Object[0]);
                    }
                } catch (Exception e6) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e6);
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

    public final boolean g() {
        if (this.f11045a == 1) {
            if (!this.f11051g || this.f11050f.length == 0) {
                int floor = ((int) Math.floor((this.f11049e - this.f11048d) / this.f11047c)) + 1;
                int[] iArr = new int[floor];
                for (int i5 = 0; i5 < floor; i5++) {
                    iArr[i5] = Math.round((i5 * this.f11047c) + this.f11048d);
                }
                this.f11050f = b(iArr);
            }
            this.f11046b = true;
        } else {
            this.f11046b = false;
        }
        return this.f11046b;
    }

    public final boolean h() {
        boolean z2 = this.f11050f.length > 0;
        this.f11051g = z2;
        if (z2) {
            this.f11045a = 1;
            this.f11048d = r0[0];
            this.f11049e = r0[r1 - 1];
            this.f11047c = -1.0f;
        }
        return z2;
    }

    public final void i(float f6, float f7, float f8) {
        if (f6 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f6 + "px) is less or equal to (0px)");
        }
        if (f7 <= f6) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f7 + "px) is less or equal to minimum auto-size text size (" + f6 + "px)");
        }
        if (f8 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f8 + "px) is less or equal to (0px)");
        }
        this.f11045a = 1;
        this.f11048d = f6;
        this.f11049e = f7;
        this.f11047c = f8;
        this.f11051g = false;
    }
}
