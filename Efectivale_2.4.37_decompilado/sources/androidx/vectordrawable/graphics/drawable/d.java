package androidx.vectordrawable.graphics.drawable;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import android.view.InflateException;
import androidx.core.content.res.j;
import androidx.core.graphics.h;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a implements TypeEvaluator {

        /* renamed from: a, reason: collision with root package name */
        private h.b[] f4696a;

        a() {
        }

        @Override // android.animation.TypeEvaluator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public h.b[] evaluate(float f6, h.b[] bVarArr, h.b[] bVarArr2) {
            if (h.b(bVarArr, bVarArr2)) {
                if (!h.b(this.f4696a, bVarArr)) {
                    this.f4696a = h.f(bVarArr);
                }
                for (int i6 = 0; i6 < bVarArr.length; i6++) {
                    this.f4696a[i6].d(bVarArr[i6], bVarArr2[i6], f6);
                }
                return this.f4696a;
            }
            throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
        }
    }

    private static Animator a(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, float f6) {
        return b(context, resources, theme, xmlPullParser, Xml.asAttributeSet(xmlPullParser), null, 0, f6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static Animator b(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, AttributeSet attributeSet, AnimatorSet animatorSet, int i6, float f6) {
        int i7;
        int depth = xmlPullParser.getDepth();
        ValueAnimator valueAnimator = null;
        ArrayList arrayList = null;
        while (true) {
            int next = xmlPullParser.next();
            i7 = 0;
            if ((next != 3 || xmlPullParser.getDepth() > depth) && next != 1) {
                if (next == 2) {
                    String name = xmlPullParser.getName();
                    if (name.equals("objectAnimator")) {
                        valueAnimator = n(context, resources, theme, attributeSet, f6, xmlPullParser);
                    } else if (name.equals("animator")) {
                        valueAnimator = l(context, resources, theme, attributeSet, null, f6, xmlPullParser);
                    } else if (name.equals("set")) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        TypedArray k6 = j.k(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f4676h);
                        b(context, resources, theme, xmlPullParser, attributeSet, animatorSet2, j.g(k6, xmlPullParser, "ordering", 0, 0), f6);
                        k6.recycle();
                        valueAnimator = animatorSet2;
                    } else if (name.equals("propertyValuesHolder")) {
                        PropertyValuesHolder[] p6 = p(context, resources, theme, xmlPullParser, Xml.asAttributeSet(xmlPullParser));
                        if (p6 != null && (valueAnimator instanceof ValueAnimator)) {
                            valueAnimator.setValues(p6);
                        }
                        i7 = 1;
                    } else {
                        throw new RuntimeException("Unknown animator name: " + xmlPullParser.getName());
                    }
                    if (animatorSet != null && i7 == 0) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(valueAnimator);
                    }
                }
            }
        }
        if (animatorSet != null && arrayList != null) {
            Animator[] animatorArr = new Animator[arrayList.size()];
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                animatorArr[i7] = (Animator) obj;
                i7++;
            }
            if (i6 == 0) {
                animatorSet.playTogether(animatorArr);
                return valueAnimator;
            }
            animatorSet.playSequentially(animatorArr);
        }
        return valueAnimator;
    }

    private static Keyframe c(Keyframe keyframe, float f6) {
        if (keyframe.getType() == Float.TYPE) {
            return Keyframe.ofFloat(f6);
        }
        if (keyframe.getType() == Integer.TYPE) {
            return Keyframe.ofInt(f6);
        }
        return Keyframe.ofObject(f6);
    }

    private static void d(Keyframe[] keyframeArr, float f6, int i6, int i7) {
        float f7 = f6 / ((i7 - i6) + 2);
        while (i6 <= i7) {
            keyframeArr[i6].setFraction(keyframeArr[i6 - 1].getFraction() + f7);
            i6++;
        }
    }

    private static PropertyValuesHolder e(TypedArray typedArray, int i6, int i7, int i8, String str) {
        boolean z6;
        int i9;
        boolean z7;
        int i10;
        boolean z8;
        e eVar;
        int i11;
        int i12;
        int i13;
        float f6;
        PropertyValuesHolder ofFloat;
        float f7;
        float f8;
        TypedValue peekValue = typedArray.peekValue(i7);
        if (peekValue != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z6) {
            i9 = peekValue.type;
        } else {
            i9 = 0;
        }
        TypedValue peekValue2 = typedArray.peekValue(i8);
        if (peekValue2 != null) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (z7) {
            i10 = peekValue2.type;
        } else {
            i10 = 0;
        }
        if (i6 == 4) {
            if ((z6 && h(i9)) || (z7 && h(i10))) {
                i6 = 3;
            } else {
                i6 = 0;
            }
        }
        if (i6 == 0) {
            z8 = true;
        } else {
            z8 = false;
        }
        PropertyValuesHolder propertyValuesHolder = null;
        if (i6 == 2) {
            String string = typedArray.getString(i7);
            String string2 = typedArray.getString(i8);
            h.b[] d6 = h.d(string);
            h.b[] d7 = h.d(string2);
            if (d6 != null || d7 != null) {
                if (d6 != null) {
                    a aVar = new a();
                    if (d7 != null) {
                        if (h.b(d6, d7)) {
                            return PropertyValuesHolder.ofObject(str, aVar, d6, d7);
                        }
                        throw new InflateException(" Can't morph from " + string + " to " + string2);
                    }
                    return PropertyValuesHolder.ofObject(str, aVar, d6);
                }
                if (d7 != null) {
                    return PropertyValuesHolder.ofObject(str, new a(), d7);
                }
            }
            return null;
        }
        if (i6 == 3) {
            eVar = e.a();
        } else {
            eVar = null;
        }
        if (z8) {
            if (z6) {
                if (i9 == 5) {
                    f7 = typedArray.getDimension(i7, 0.0f);
                } else {
                    f7 = typedArray.getFloat(i7, 0.0f);
                }
                if (z7) {
                    if (i10 == 5) {
                        f8 = typedArray.getDimension(i8, 0.0f);
                    } else {
                        f8 = typedArray.getFloat(i8, 0.0f);
                    }
                    ofFloat = PropertyValuesHolder.ofFloat(str, f7, f8);
                } else {
                    ofFloat = PropertyValuesHolder.ofFloat(str, f7);
                }
            } else {
                if (i10 == 5) {
                    f6 = typedArray.getDimension(i8, 0.0f);
                } else {
                    f6 = typedArray.getFloat(i8, 0.0f);
                }
                ofFloat = PropertyValuesHolder.ofFloat(str, f6);
            }
            propertyValuesHolder = ofFloat;
        } else if (z6) {
            if (i9 == 5) {
                i12 = (int) typedArray.getDimension(i7, 0.0f);
            } else if (h(i9)) {
                i12 = typedArray.getColor(i7, 0);
            } else {
                i12 = typedArray.getInt(i7, 0);
            }
            if (z7) {
                if (i10 == 5) {
                    i13 = (int) typedArray.getDimension(i8, 0.0f);
                } else if (h(i10)) {
                    i13 = typedArray.getColor(i8, 0);
                } else {
                    i13 = typedArray.getInt(i8, 0);
                }
                propertyValuesHolder = PropertyValuesHolder.ofInt(str, i12, i13);
            } else {
                propertyValuesHolder = PropertyValuesHolder.ofInt(str, i12);
            }
        } else if (z7) {
            if (i10 == 5) {
                i11 = (int) typedArray.getDimension(i8, 0.0f);
            } else if (h(i10)) {
                i11 = typedArray.getColor(i8, 0);
            } else {
                i11 = typedArray.getInt(i8, 0);
            }
            propertyValuesHolder = PropertyValuesHolder.ofInt(str, i11);
        }
        if (propertyValuesHolder != null && eVar != null) {
            propertyValuesHolder.setEvaluator(eVar);
        }
        return propertyValuesHolder;
    }

    private static int f(TypedArray typedArray, int i6, int i7) {
        boolean z6;
        int i8;
        int i9;
        TypedValue peekValue = typedArray.peekValue(i6);
        boolean z7 = true;
        if (peekValue != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z6) {
            i8 = peekValue.type;
        } else {
            i8 = 0;
        }
        TypedValue peekValue2 = typedArray.peekValue(i7);
        if (peekValue2 == null) {
            z7 = false;
        }
        if (z7) {
            i9 = peekValue2.type;
        } else {
            i9 = 0;
        }
        if (!z6 || !h(i8)) {
            if (!z7 || !h(i9)) {
                return 0;
            }
            return 3;
        }
        return 3;
    }

    private static int g(Resources resources, Resources.Theme theme, AttributeSet attributeSet, XmlPullParser xmlPullParser) {
        TypedArray k6 = j.k(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f4678j);
        int i6 = 0;
        TypedValue l6 = j.l(k6, xmlPullParser, "value", 0);
        if (l6 != null && h(l6.type)) {
            i6 = 3;
        }
        k6.recycle();
        return i6;
    }

    private static boolean h(int i6) {
        if (i6 >= 28 && i6 <= 31) {
            return true;
        }
        return false;
    }

    public static Animator i(Context context, int i6) {
        if (Build.VERSION.SDK_INT >= 24) {
            return AnimatorInflater.loadAnimator(context, i6);
        }
        return j(context, context.getResources(), context.getTheme(), i6);
    }

    public static Animator j(Context context, Resources resources, Resources.Theme theme, int i6) {
        return k(context, resources, theme, i6, 1.0f);
    }

    public static Animator k(Context context, Resources resources, Resources.Theme theme, int i6, float f6) {
        XmlResourceParser xmlResourceParser = null;
        try {
            try {
                try {
                    xmlResourceParser = resources.getAnimation(i6);
                    return a(context, resources, theme, xmlResourceParser, f6);
                } catch (IOException e6) {
                    Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(i6));
                    notFoundException.initCause(e6);
                    throw notFoundException;
                }
            } catch (XmlPullParserException e7) {
                Resources.NotFoundException notFoundException2 = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(i6));
                notFoundException2.initCause(e7);
                throw notFoundException2;
            }
        } finally {
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
        }
    }

    private static ValueAnimator l(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, ValueAnimator valueAnimator, float f6, XmlPullParser xmlPullParser) {
        TypedArray k6 = j.k(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f4675g);
        TypedArray k7 = j.k(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f4679k);
        if (valueAnimator == null) {
            valueAnimator = new ValueAnimator();
        }
        q(valueAnimator, k6, k7, f6, xmlPullParser);
        int h6 = j.h(k6, xmlPullParser, "interpolator", 0, 0);
        if (h6 > 0) {
            valueAnimator.setInterpolator(c.a(context, h6));
        }
        k6.recycle();
        if (k7 != null) {
            k7.recycle();
        }
        return valueAnimator;
    }

    private static Keyframe m(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, int i6, XmlPullParser xmlPullParser) {
        boolean z6;
        Keyframe ofInt;
        TypedArray k6 = j.k(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f4678j);
        float f6 = j.f(k6, xmlPullParser, "fraction", 3, -1.0f);
        TypedValue l6 = j.l(k6, xmlPullParser, "value", 0);
        if (l6 != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (i6 == 4) {
            if (z6 && h(l6.type)) {
                i6 = 3;
            } else {
                i6 = 0;
            }
        }
        if (z6) {
            if (i6 != 0) {
                if (i6 != 1 && i6 != 3) {
                    ofInt = null;
                } else {
                    ofInt = Keyframe.ofInt(f6, j.g(k6, xmlPullParser, "value", 0, 0));
                }
            } else {
                ofInt = Keyframe.ofFloat(f6, j.f(k6, xmlPullParser, "value", 0, 0.0f));
            }
        } else if (i6 == 0) {
            ofInt = Keyframe.ofFloat(f6);
        } else {
            ofInt = Keyframe.ofInt(f6);
        }
        int h6 = j.h(k6, xmlPullParser, "interpolator", 1, 0);
        if (h6 > 0) {
            ofInt.setInterpolator(c.a(context, h6));
        }
        k6.recycle();
        return ofInt;
    }

    private static ObjectAnimator n(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, float f6, XmlPullParser xmlPullParser) {
        ObjectAnimator objectAnimator = new ObjectAnimator();
        l(context, resources, theme, attributeSet, objectAnimator, f6, xmlPullParser);
        return objectAnimator;
    }

    private static PropertyValuesHolder o(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, String str, int i6) {
        int size;
        Context context2;
        Resources.Theme theme2;
        XmlPullParser xmlPullParser2;
        ArrayList arrayList = null;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 3 || next == 1) {
                break;
            }
            if (xmlPullParser.getName().equals("keyframe")) {
                if (i6 == 4) {
                    i6 = g(resources, theme, Xml.asAttributeSet(xmlPullParser), xmlPullParser);
                }
                int i7 = i6;
                context2 = context;
                theme2 = theme;
                xmlPullParser2 = xmlPullParser;
                Keyframe m6 = m(context2, resources, theme2, Xml.asAttributeSet(xmlPullParser), i7, xmlPullParser2);
                if (m6 != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(m6);
                }
                xmlPullParser2.next();
                i6 = i7;
            } else {
                context2 = context;
                theme2 = theme;
                xmlPullParser2 = xmlPullParser;
            }
            context = context2;
            theme = theme2;
            xmlPullParser = xmlPullParser2;
        }
        if (arrayList == null || (size = arrayList.size()) <= 0) {
            return null;
        }
        Keyframe keyframe = (Keyframe) arrayList.get(0);
        Keyframe keyframe2 = (Keyframe) arrayList.get(size - 1);
        float fraction = keyframe2.getFraction();
        if (fraction < 1.0f) {
            if (fraction < 0.0f) {
                keyframe2.setFraction(1.0f);
            } else {
                arrayList.add(arrayList.size(), c(keyframe2, 1.0f));
                size++;
            }
        }
        float fraction2 = keyframe.getFraction();
        if (fraction2 != 0.0f) {
            if (fraction2 < 0.0f) {
                keyframe.setFraction(0.0f);
            } else {
                arrayList.add(0, c(keyframe, 0.0f));
                size++;
            }
        }
        Keyframe[] keyframeArr = new Keyframe[size];
        arrayList.toArray(keyframeArr);
        for (int i8 = 0; i8 < size; i8++) {
            Keyframe keyframe3 = keyframeArr[i8];
            if (keyframe3.getFraction() < 0.0f) {
                if (i8 == 0) {
                    keyframe3.setFraction(0.0f);
                } else {
                    int i9 = size - 1;
                    if (i8 == i9) {
                        keyframe3.setFraction(1.0f);
                    } else {
                        int i10 = i8;
                        for (int i11 = i8 + 1; i11 < i9 && keyframeArr[i11].getFraction() < 0.0f; i11++) {
                            i10 = i11;
                        }
                        d(keyframeArr, keyframeArr[i10 + 1].getFraction() - keyframeArr[i8 - 1].getFraction(), i8, i10);
                    }
                }
            }
        }
        PropertyValuesHolder ofKeyframe = PropertyValuesHolder.ofKeyframe(str, keyframeArr);
        if (i6 == 3) {
            ofKeyframe.setEvaluator(e.a());
        }
        return ofKeyframe;
    }

    private static PropertyValuesHolder[] p(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        int i6;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        ArrayList arrayList = null;
        while (true) {
            int eventType = xmlPullParser2.getEventType();
            if (eventType == 3 || eventType == 1) {
                break;
            }
            if (eventType != 2) {
                xmlPullParser2.next();
            } else {
                if (xmlPullParser2.getName().equals("propertyValuesHolder")) {
                    TypedArray k6 = j.k(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f4677i);
                    String i7 = j.i(k6, xmlPullParser2, "propertyName", 3);
                    int g6 = j.g(k6, xmlPullParser2, "valueType", 2, 4);
                    PropertyValuesHolder o6 = o(context, resources, theme, xmlPullParser2, i7, g6);
                    if (o6 == null) {
                        o6 = e(k6, g6, 0, 1, i7);
                    }
                    if (o6 != null) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(o6);
                    }
                    k6.recycle();
                }
                xmlPullParser.next();
                xmlPullParser2 = xmlPullParser;
            }
        }
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        PropertyValuesHolder[] propertyValuesHolderArr = new PropertyValuesHolder[size];
        for (i6 = 0; i6 < size; i6++) {
            propertyValuesHolderArr[i6] = (PropertyValuesHolder) arrayList.get(i6);
        }
        return propertyValuesHolderArr;
    }

    private static void q(ValueAnimator valueAnimator, TypedArray typedArray, TypedArray typedArray2, float f6, XmlPullParser xmlPullParser) {
        long g6 = j.g(typedArray, xmlPullParser, "duration", 1, 300);
        long g7 = j.g(typedArray, xmlPullParser, "startOffset", 2, 0);
        int g8 = j.g(typedArray, xmlPullParser, "valueType", 7, 4);
        if (j.j(xmlPullParser, "valueFrom") && j.j(xmlPullParser, "valueTo")) {
            if (g8 == 4) {
                g8 = f(typedArray, 5, 6);
            }
            PropertyValuesHolder e6 = e(typedArray, g8, 5, 6, "");
            if (e6 != null) {
                valueAnimator.setValues(e6);
            }
        }
        valueAnimator.setDuration(g6);
        valueAnimator.setStartDelay(g7);
        valueAnimator.setRepeatCount(j.g(typedArray, xmlPullParser, "repeatCount", 3, 0));
        valueAnimator.setRepeatMode(j.g(typedArray, xmlPullParser, "repeatMode", 4, 1));
        if (typedArray2 != null) {
            r(valueAnimator, typedArray2, g8, f6, xmlPullParser);
        }
    }

    private static void r(ValueAnimator valueAnimator, TypedArray typedArray, int i6, float f6, XmlPullParser xmlPullParser) {
        ObjectAnimator objectAnimator = (ObjectAnimator) valueAnimator;
        String i7 = j.i(typedArray, xmlPullParser, "pathData", 1);
        if (i7 != null) {
            String i8 = j.i(typedArray, xmlPullParser, "propertyXName", 2);
            String i9 = j.i(typedArray, xmlPullParser, "propertyYName", 3);
            if (i6 != 2) {
            }
            if (i8 == null && i9 == null) {
                throw new InflateException(typedArray.getPositionDescription() + " propertyXName or propertyYName is needed for PathData");
            }
            s(h.e(i7), objectAnimator, f6 * 0.5f, i8, i9);
            return;
        }
        objectAnimator.setPropertyName(j.i(typedArray, xmlPullParser, "propertyName", 0));
    }

    private static void s(Path path, ObjectAnimator objectAnimator, float f6, String str, String str2) {
        PropertyValuesHolder propertyValuesHolder;
        PropertyValuesHolder propertyValuesHolder2;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        ArrayList arrayList = new ArrayList();
        float f7 = 0.0f;
        arrayList.add(Float.valueOf(0.0f));
        float f8 = 0.0f;
        do {
            f8 += pathMeasure.getLength();
            arrayList.add(Float.valueOf(f8));
        } while (pathMeasure.nextContour());
        PathMeasure pathMeasure2 = new PathMeasure(path, false);
        int min = Math.min(100, ((int) (f8 / f6)) + 1);
        float[] fArr = new float[min];
        float[] fArr2 = new float[min];
        float[] fArr3 = new float[2];
        float f9 = f8 / (min - 1);
        int i6 = 0;
        int i7 = 0;
        while (true) {
            propertyValuesHolder = null;
            if (i6 >= min) {
                break;
            }
            pathMeasure2.getPosTan(f7 - ((Float) arrayList.get(i7)).floatValue(), fArr3, null);
            fArr[i6] = fArr3[0];
            fArr2[i6] = fArr3[1];
            f7 += f9;
            int i8 = i7 + 1;
            if (i8 < arrayList.size() && f7 > ((Float) arrayList.get(i8)).floatValue()) {
                pathMeasure2.nextContour();
                i7 = i8;
            }
            i6++;
        }
        if (str != null) {
            propertyValuesHolder2 = PropertyValuesHolder.ofFloat(str, fArr);
        } else {
            propertyValuesHolder2 = null;
        }
        if (str2 != null) {
            propertyValuesHolder = PropertyValuesHolder.ofFloat(str2, fArr2);
        }
        if (propertyValuesHolder2 == null) {
            objectAnimator.setValues(propertyValuesHolder);
        } else if (propertyValuesHolder == null) {
            objectAnimator.setValues(propertyValuesHolder2);
        } else {
            objectAnimator.setValues(propertyValuesHolder2, propertyValuesHolder);
        }
    }
}
