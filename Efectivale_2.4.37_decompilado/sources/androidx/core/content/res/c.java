package androidx.core.content.res;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    private static final ThreadLocal f2702a = new ThreadLocal();

    public static ColorStateList a(Resources resources, XmlPullParser xmlPullParser, Resources.Theme theme) {
        int next;
        AttributeSet asAttributeSet = Xml.asAttributeSet(xmlPullParser);
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return b(resources, xmlPullParser, asAttributeSet, theme);
        }
        throw new XmlPullParserException("No start tag found");
    }

    public static ColorStateList b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        String name = xmlPullParser.getName();
        if (name.equals("selector")) {
            return e(resources, xmlPullParser, attributeSet, theme);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid color state list tag " + name);
    }

    private static TypedValue c() {
        ThreadLocal threadLocal = f2702a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            TypedValue typedValue2 = new TypedValue();
            threadLocal.set(typedValue2);
            return typedValue2;
        }
        return typedValue;
    }

    public static ColorStateList d(Resources resources, int i6, Resources.Theme theme) {
        try {
            return a(resources, resources.getXml(i6), theme);
        } catch (Exception e6) {
            Log.e("CSLCompat", "Failed to inflate ColorStateList.", e6);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static ColorStateList e(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int depth;
        int color;
        float f6;
        int attributeCount;
        int i6;
        Resources resources2 = resources;
        int i7 = 1;
        int depth2 = xmlPullParser.getDepth() + 1;
        int[][] iArr = new int[20];
        int[] iArr2 = new int[20];
        int i8 = 0;
        while (true) {
            int next = xmlPullParser.next();
            if (next == i7 || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                TypedArray h6 = h(resources2, theme, attributeSet, p.d.f14300b);
                int i9 = p.d.f14301c;
                int resourceId = h6.getResourceId(i9, -1);
                if (resourceId != -1 && !f(resources2, resourceId)) {
                    try {
                        color = a(resources2, resources2.getXml(resourceId), theme).getDefaultColor();
                    } catch (Exception unused) {
                        color = h6.getColor(p.d.f14301c, -65281);
                    }
                } else {
                    color = h6.getColor(i9, -65281);
                }
                int i10 = p.d.f14302d;
                float f7 = 1.0f;
                if (h6.hasValue(i10)) {
                    f7 = h6.getFloat(i10, 1.0f);
                } else {
                    int i11 = p.d.f14304f;
                    if (h6.hasValue(i11)) {
                        f7 = h6.getFloat(i11, 1.0f);
                    }
                }
                if (Build.VERSION.SDK_INT >= 31) {
                    int i12 = p.d.f14303e;
                    if (h6.hasValue(i12)) {
                        f6 = h6.getFloat(i12, -1.0f);
                        h6.recycle();
                        attributeCount = attributeSet.getAttributeCount();
                        int[] iArr3 = new int[attributeCount];
                        int i13 = 0;
                        for (i6 = 0; i6 < attributeCount; i6++) {
                            int attributeNameResource = attributeSet.getAttributeNameResource(i6);
                            if (attributeNameResource != 16843173 && attributeNameResource != 16843551 && attributeNameResource != p.a.f14268a && attributeNameResource != p.a.f14269b) {
                                int i14 = i13 + 1;
                                if (!attributeSet.getAttributeBooleanValue(i6, false)) {
                                    attributeNameResource = -attributeNameResource;
                                }
                                iArr3[i13] = attributeNameResource;
                                i13 = i14;
                            }
                        }
                        int[] trimStateSet = StateSet.trimStateSet(iArr3, i13);
                        iArr2 = f.a(iArr2, i8, g(color, f7, f6));
                        iArr = (int[][]) f.b(iArr, i8, trimStateSet);
                        i8++;
                    }
                }
                f6 = h6.getFloat(p.d.f14305g, -1.0f);
                h6.recycle();
                attributeCount = attributeSet.getAttributeCount();
                int[] iArr32 = new int[attributeCount];
                int i132 = 0;
                while (i6 < attributeCount) {
                }
                int[] trimStateSet2 = StateSet.trimStateSet(iArr32, i132);
                iArr2 = f.a(iArr2, i8, g(color, f7, f6));
                iArr = (int[][]) f.b(iArr, i8, trimStateSet2);
                i8++;
            }
            i7 = 1;
            resources2 = resources;
        }
        int[] iArr4 = new int[i8];
        int[][] iArr5 = new int[i8];
        System.arraycopy(iArr2, 0, iArr4, 0, i8);
        System.arraycopy(iArr, 0, iArr5, 0, i8);
        return new ColorStateList(iArr5, iArr4);
    }

    private static boolean f(Resources resources, int i6) {
        TypedValue c7 = c();
        resources.getValue(i6, c7, true);
        int i7 = c7.type;
        if (i7 >= 28 && i7 <= 31) {
            return true;
        }
        return false;
    }

    private static int g(int i6, float f6, float f7) {
        boolean z6;
        if (f7 >= 0.0f && f7 <= 100.0f) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (f6 == 1.0f && !z6) {
            return i6;
        }
        int b7 = q.a.b((int) ((Color.alpha(i6) * f6) + 0.5f), 0, 255);
        if (z6) {
            a c7 = a.c(i6);
            i6 = a.m(c7.j(), c7.i(), f7);
        }
        return (i6 & 16777215) | (b7 << 24);
    }

    private static TypedArray h(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        if (theme == null) {
            return resources.obtainAttributes(attributeSet, iArr);
        }
        return theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }
}
