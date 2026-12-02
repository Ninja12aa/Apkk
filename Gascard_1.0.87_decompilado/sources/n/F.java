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
import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class F {

    /* renamed from: l, reason: collision with root package name */
    public static final RectF f11821l = new RectF();

    /* renamed from: m, reason: collision with root package name */
    public static final ConcurrentHashMap f11822m = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public int f11823a = 0;

    /* renamed from: b, reason: collision with root package name */
    public boolean f11824b = false;

    /* renamed from: c, reason: collision with root package name */
    public float f11825c = -1.0f;

    /* renamed from: d, reason: collision with root package name */
    public float f11826d = -1.0f;

    /* renamed from: e, reason: collision with root package name */
    public float f11827e = -1.0f;

    /* renamed from: f, reason: collision with root package name */
    public int[] f11828f = new int[0];

    /* renamed from: g, reason: collision with root package name */
    public boolean f11829g = false;

    /* renamed from: h, reason: collision with root package name */
    public TextPaint f11830h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f11831i;
    public final Context j;

    /* renamed from: k, reason: collision with root package name */
    public final C f11832k;

    public F(TextView textView) {
        this.f11831i = textView;
        this.j = textView.getContext();
        if (Build.VERSION.SDK_INT >= 29) {
            this.f11832k = new D();
        } else {
            this.f11832k = new C();
        }
    }

    public static int[] b(int[] iArr) {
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

    public static Method d(String str) {
        try {
            ConcurrentHashMap concurrentHashMap = f11822m;
            Method method = (Method) concurrentHashMap.get(str);
            if (method == null && (method = TextView.class.getDeclaredMethod(str, null)) != null) {
                method.setAccessible(true);
                concurrentHashMap.put(str, method);
                return method;
            }
            return method;
        } catch (Exception e5) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e5);
            return null;
        }
    }

    public static Object e(Object obj, String str, Object obj2) {
        try {
            return d(str).invoke(obj, null);
        } catch (Exception e5) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e5);
            return obj2;
        }
    }

    public final void a() {
        int measuredWidth;
        if (this.f11823a != 0) {
            if (this.f11824b) {
                if (this.f11831i.getMeasuredHeight() > 0 && this.f11831i.getMeasuredWidth() > 0) {
                    if (this.f11832k.b(this.f11831i)) {
                        measuredWidth = 1048576;
                    } else {
                        measuredWidth = (this.f11831i.getMeasuredWidth() - this.f11831i.getTotalPaddingLeft()) - this.f11831i.getTotalPaddingRight();
                    }
                    int height = (this.f11831i.getHeight() - this.f11831i.getCompoundPaddingBottom()) - this.f11831i.getCompoundPaddingTop();
                    if (measuredWidth > 0 && height > 0) {
                        RectF rectF = f11821l;
                        synchronized (rectF) {
                            try {
                                rectF.setEmpty();
                                rectF.right = measuredWidth;
                                rectF.bottom = height;
                                float c6 = c(rectF);
                                if (c6 != this.f11831i.getTextSize()) {
                                    f(c6, 0);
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
            this.f11824b = true;
        }
    }

    public final int c(RectF rectF) {
        CharSequence transformation;
        int length = this.f11828f.length;
        if (length != 0) {
            int i6 = length - 1;
            int i7 = 0;
            int i8 = 1;
            while (i8 <= i6) {
                int i9 = (i8 + i6) / 2;
                int i10 = this.f11828f[i9];
                TextView textView = this.f11831i;
                CharSequence text = textView.getText();
                TransformationMethod transformationMethod = textView.getTransformationMethod();
                if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, textView)) != null) {
                    text = transformation;
                }
                int maxLines = textView.getMaxLines();
                TextPaint textPaint = this.f11830h;
                if (textPaint == null) {
                    this.f11830h = new TextPaint();
                } else {
                    textPaint.reset();
                }
                this.f11830h.set(textView.getPaint());
                this.f11830h.setTextSize(i10);
                StaticLayout a6 = AbstractC1408B.a(text, (Layout.Alignment) e(textView, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), maxLines, textView, this.f11830h, this.f11832k);
                if ((maxLines != -1 && (a6.getLineCount() > maxLines || a6.getLineEnd(a6.getLineCount() - 1) != text.length())) || a6.getHeight() > rectF.bottom) {
                    i7 = i9 - 1;
                    i6 = i7;
                } else {
                    int i11 = i9 + 1;
                    i7 = i8;
                    i8 = i11;
                }
            }
            return this.f11828f[i7];
        }
        throw new IllegalStateException("No available text sizes to choose from.");
    }

    public final void f(float f2, int i6) {
        Resources resources;
        Context context = this.j;
        if (context == null) {
            resources = Resources.getSystem();
        } else {
            resources = context.getResources();
        }
        float applyDimension = TypedValue.applyDimension(i6, f2, resources.getDisplayMetrics());
        TextView textView = this.f11831i;
        if (applyDimension != textView.getPaint().getTextSize()) {
            textView.getPaint().setTextSize(applyDimension);
            boolean isInLayout = textView.isInLayout();
            if (textView.getLayout() != null) {
                this.f11824b = false;
                try {
                    Method d6 = d("nullLayouts");
                    if (d6 != null) {
                        d6.invoke(textView, null);
                    }
                } catch (Exception e5) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e5);
                }
                if (!isInLayout) {
                    textView.requestLayout();
                } else {
                    textView.forceLayout();
                }
                textView.invalidate();
            }
        }
    }

    public final boolean g() {
        if (this.f11823a == 1) {
            if (!this.f11829g || this.f11828f.length == 0) {
                int floor = ((int) Math.floor((this.f11827e - this.f11826d) / this.f11825c)) + 1;
                int[] iArr = new int[floor];
                for (int i6 = 0; i6 < floor; i6++) {
                    iArr[i6] = Math.round((i6 * this.f11825c) + this.f11826d);
                }
                this.f11828f = b(iArr);
            }
            this.f11824b = true;
        } else {
            this.f11824b = false;
        }
        return this.f11824b;
    }

    public final boolean h() {
        boolean z3;
        if (this.f11828f.length > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f11829g = z3;
        if (z3) {
            this.f11823a = 1;
            this.f11826d = r0[0];
            this.f11827e = r0[r1 - 1];
            this.f11825c = -1.0f;
        }
        return z3;
    }

    public final void i(float f2, float f6, float f7) {
        if (f2 > 0.0f) {
            if (f6 > f2) {
                if (f7 > 0.0f) {
                    this.f11823a = 1;
                    this.f11826d = f2;
                    this.f11827e = f6;
                    this.f11825c = f7;
                    this.f11829g = false;
                    return;
                }
                throw new IllegalArgumentException("The auto-size step granularity (" + f7 + "px) is less or equal to (0px)");
            }
            throw new IllegalArgumentException("Maximum auto-size text size (" + f6 + "px) is less or equal to minimum auto-size text size (" + f2 + "px)");
        }
        throw new IllegalArgumentException("Minimum auto-size text size (" + f2 + "px) is less or equal to (0px)");
    }
}
