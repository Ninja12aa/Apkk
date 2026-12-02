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

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class e {
    private static a a(a aVar, int i6, int i7, boolean z6, int i8) {
        if (aVar != null) {
            return aVar;
        }
        if (z6) {
            return new a(i6, i8, i7);
        }
        return new a(i6, i7);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Shader b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        String name = xmlPullParser.getName();
        if (name.equals("gradient")) {
            TypedArray k6 = j.k(resources, theme, attributeSet, p.d.A);
            float f6 = j.f(k6, xmlPullParser, "startX", p.d.J, 0.0f);
            float f7 = j.f(k6, xmlPullParser, "startY", p.d.K, 0.0f);
            float f8 = j.f(k6, xmlPullParser, "endX", p.d.L, 0.0f);
            float f9 = j.f(k6, xmlPullParser, "endY", p.d.M, 0.0f);
            float f10 = j.f(k6, xmlPullParser, "centerX", p.d.E, 0.0f);
            float f11 = j.f(k6, xmlPullParser, "centerY", p.d.F, 0.0f);
            int g6 = j.g(k6, xmlPullParser, "type", p.d.D, 0);
            int b7 = j.b(k6, xmlPullParser, "startColor", p.d.B, 0);
            boolean j6 = j.j(xmlPullParser, "centerColor");
            int b8 = j.b(k6, xmlPullParser, "centerColor", p.d.I, 0);
            int b9 = j.b(k6, xmlPullParser, "endColor", p.d.C, 0);
            int g7 = j.g(k6, xmlPullParser, "tileMode", p.d.H, 0);
            float f12 = j.f(k6, xmlPullParser, "gradientRadius", p.d.G, 0.0f);
            k6.recycle();
            a a7 = a(c(resources, xmlPullParser, attributeSet, theme), b7, b9, j6, b8);
            if (g6 != 1) {
                if (g6 != 2) {
                    return new LinearGradient(f6, f7, f8, f9, a7.f2706a, a7.f2707b, d(g7));
                }
                return new SweepGradient(f10, f11, a7.f2706a, a7.f2707b);
            }
            if (f12 > 0.0f) {
                return new RadialGradient(f10, f11, f12, a7.f2706a, a7.f2707b, d(g7));
            }
            throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid gradient color tag " + name);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0080, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException(r10.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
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
                TypedArray k6 = j.k(resources, theme, attributeSet, p.d.N);
                int i6 = p.d.O;
                boolean hasValue = k6.hasValue(i6);
                int i7 = p.d.P;
                boolean hasValue2 = k6.hasValue(i7);
                if (!hasValue || !hasValue2) {
                    break;
                }
                int color = k6.getColor(i6, 0);
                float f6 = k6.getFloat(i7, 0.0f);
                k6.recycle();
                arrayList2.add(Integer.valueOf(color));
                arrayList.add(Float.valueOf(f6));
            }
        }
        if (arrayList2.size() > 0) {
            return new a(arrayList2, arrayList);
        }
        return null;
    }

    private static Shader.TileMode d(int i6) {
        if (i6 != 1) {
            if (i6 != 2) {
                return Shader.TileMode.CLAMP;
            }
            return Shader.TileMode.MIRROR;
        }
        return Shader.TileMode.REPEAT;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        final int[] f2706a;

        /* renamed from: b, reason: collision with root package name */
        final float[] f2707b;

        a(List list, List list2) {
            int size = list.size();
            this.f2706a = new int[size];
            this.f2707b = new float[size];
            for (int i6 = 0; i6 < size; i6++) {
                this.f2706a[i6] = ((Integer) list.get(i6)).intValue();
                this.f2707b[i6] = ((Float) list2.get(i6)).floatValue();
            }
        }

        a(int i6, int i7) {
            this.f2706a = new int[]{i6, i7};
            this.f2707b = new float[]{0.0f, 1.0f};
        }

        a(int i6, int i7, int i8) {
            this.f2706a = new int[]{i6, i7, i8};
            this.f2707b = new float[]{0.0f, 0.5f, 1.0f};
        }
    }
}
