package androidx.core.content.res;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import java.util.ArrayList;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
abstract class f {

    static final class a {

        /* renamed from: a, reason: collision with root package name */
        final int[] f2768a;

        /* renamed from: b, reason: collision with root package name */
        final float[] f2769b;

        a(int i10, int i11) {
            this.f2768a = new int[]{i10, i11};
            this.f2769b = new float[]{0.0f, 1.0f};
        }

        a(int i10, int i11, int i12) {
            this.f2768a = new int[]{i10, i11, i12};
            this.f2769b = new float[]{0.0f, 0.5f, 1.0f};
        }

        a(List list, List list2) {
            int size = list.size();
            this.f2768a = new int[size];
            this.f2769b = new float[size];
            for (int i10 = 0; i10 < size; i10++) {
                this.f2768a[i10] = ((Integer) list.get(i10)).intValue();
                this.f2769b[i10] = ((Float) list2.get(i10)).floatValue();
            }
        }
    }

    private static a a(a aVar, int i10, int i11, boolean z10, int i12) {
        return aVar != null ? aVar : z10 ? new a(i10, i12, i11) : new a(i10, i11);
    }

    static Shader b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        String name = xmlPullParser.getName();
        if (!name.equals("gradient")) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid gradient color tag " + name);
        }
        TypedArray s10 = k.s(resources, theme, attributeSet, w.d.A);
        float j10 = k.j(s10, xmlPullParser, "startX", w.d.J, 0.0f);
        float j11 = k.j(s10, xmlPullParser, "startY", w.d.K, 0.0f);
        float j12 = k.j(s10, xmlPullParser, "endX", w.d.L, 0.0f);
        float j13 = k.j(s10, xmlPullParser, "endY", w.d.M, 0.0f);
        float j14 = k.j(s10, xmlPullParser, "centerX", w.d.E, 0.0f);
        float j15 = k.j(s10, xmlPullParser, "centerY", w.d.F, 0.0f);
        int k10 = k.k(s10, xmlPullParser, "type", w.d.D, 0);
        int f10 = k.f(s10, xmlPullParser, "startColor", w.d.B, 0);
        boolean r10 = k.r(xmlPullParser, "centerColor");
        int f11 = k.f(s10, xmlPullParser, "centerColor", w.d.I, 0);
        int f12 = k.f(s10, xmlPullParser, "endColor", w.d.C, 0);
        int k11 = k.k(s10, xmlPullParser, "tileMode", w.d.H, 0);
        float j16 = k.j(s10, xmlPullParser, "gradientRadius", w.d.G, 0.0f);
        s10.recycle();
        a a10 = a(c(resources, xmlPullParser, attributeSet, theme), f10, f12, r10, f11);
        if (k10 != 1) {
            return k10 != 2 ? new LinearGradient(j10, j11, j12, j13, a10.f2768a, a10.f2769b, d(k11)) : new SweepGradient(j14, j15, a10.f2768a, a10.f2769b);
        }
        if (j16 > 0.0f) {
            return new RadialGradient(j14, j15, j16, a10.f2768a, a10.f2769b, d(k11));
        }
        throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0084, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException(r9.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static a c(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int depth;
        int depth2 = xmlPullParser.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1 || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                TypedArray s10 = k.s(resources, theme, attributeSet, w.d.N);
                boolean hasValue = s10.hasValue(w.d.O);
                boolean hasValue2 = s10.hasValue(w.d.P);
                if (!hasValue || !hasValue2) {
                    break;
                }
                int color = s10.getColor(w.d.O, 0);
                float f10 = s10.getFloat(w.d.P, 0.0f);
                s10.recycle();
                arrayList2.add(Integer.valueOf(color));
                arrayList.add(Float.valueOf(f10));
            }
        }
        if (arrayList2.size() > 0) {
            return new a(arrayList2, arrayList);
        }
        return null;
    }

    private static Shader.TileMode d(int i10) {
        return i10 != 1 ? i10 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR : Shader.TileMode.REPEAT;
    }
}
