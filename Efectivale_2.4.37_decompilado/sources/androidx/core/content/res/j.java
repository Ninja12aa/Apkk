package androidx.core.content.res;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class j {
    public static boolean a(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i6, boolean z6) {
        if (!j(xmlPullParser, str)) {
            return z6;
        }
        return typedArray.getBoolean(i6, z6);
    }

    public static int b(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i6, int i7) {
        if (!j(xmlPullParser, str)) {
            return i7;
        }
        return typedArray.getColor(i6, i7);
    }

    public static ColorStateList c(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i6) {
        if (j(xmlPullParser, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i6, typedValue);
            int i7 = typedValue.type;
            if (i7 != 2) {
                if (i7 >= 28 && i7 <= 31) {
                    return d(typedValue);
                }
                return c.d(typedArray.getResources(), typedArray.getResourceId(i6, 0), theme);
            }
            throw new UnsupportedOperationException("Failed to resolve attribute at index " + i6 + ": " + typedValue);
        }
        return null;
    }

    private static ColorStateList d(TypedValue typedValue) {
        return ColorStateList.valueOf(typedValue.data);
    }

    public static d e(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i6, int i7) {
        if (j(xmlPullParser, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i6, typedValue);
            int i8 = typedValue.type;
            if (i8 >= 28 && i8 <= 31) {
                return d.b(typedValue.data);
            }
            d g6 = d.g(typedArray.getResources(), typedArray.getResourceId(i6, 0), theme);
            if (g6 != null) {
                return g6;
            }
        }
        return d.b(i7);
    }

    public static float f(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i6, float f6) {
        if (!j(xmlPullParser, str)) {
            return f6;
        }
        return typedArray.getFloat(i6, f6);
    }

    public static int g(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i6, int i7) {
        if (!j(xmlPullParser, str)) {
            return i7;
        }
        return typedArray.getInt(i6, i7);
    }

    public static int h(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i6, int i7) {
        if (!j(xmlPullParser, str)) {
            return i7;
        }
        return typedArray.getResourceId(i6, i7);
    }

    public static String i(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i6) {
        if (!j(xmlPullParser, str)) {
            return null;
        }
        return typedArray.getString(i6);
    }

    public static boolean j(XmlPullParser xmlPullParser, String str) {
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null) {
            return true;
        }
        return false;
    }

    public static TypedArray k(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        if (theme == null) {
            return resources.obtainAttributes(attributeSet, iArr);
        }
        return theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    public static TypedValue l(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i6) {
        if (!j(xmlPullParser, str)) {
            return null;
        }
        return typedArray.peekValue(i6);
    }
}
