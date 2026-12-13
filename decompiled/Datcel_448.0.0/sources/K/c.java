package K;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import com.linn.datcel.R;
import java.lang.reflect.Array;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f3995a = new ThreadLocal();

    public static ColorStateList a(Resources resources, XmlResourceParser xmlResourceParser, Resources.Theme theme) {
        int next;
        AttributeSet asAttributeSet = Xml.asAttributeSet(xmlResourceParser);
        do {
            next = xmlResourceParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return b(resources, xmlResourceParser, asAttributeSet, theme);
        }
        throw new XmlPullParserException("No start tag found");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0136  */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.content.res.Resources] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r1v23, types: [java.lang.Object, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v5, types: [android.content.res.TypedArray] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ColorStateList b(Resources resources, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) {
        int depth;
        int color;
        float f9;
        int attributeCount;
        int i9;
        char c3;
        int[] iArr;
        int i10;
        int e9;
        float f10;
        int i11;
        float cbrt;
        int i12;
        TypedValue typedValue;
        ?? r02 = resources;
        AttributeSet attributeSet2 = attributeSet;
        Resources.Theme theme2 = theme;
        String name = xmlResourceParser.getName();
        if (!name.equals("selector")) {
            throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": invalid color state list tag " + name);
        }
        boolean z8 = 1;
        int depth2 = xmlResourceParser.getDepth() + 1;
        int[][] iArr2 = new int[20][];
        int[] iArr3 = new int[20];
        int i13 = 0;
        int i14 = 0;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == z8 || ((depth = xmlResourceParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlResourceParser.getName().equals("item")) {
                int[] iArr4 = H.a.f2478a;
                ?? obtainAttributes = theme2 == null ? r02.obtainAttributes(attributeSet2, iArr4) : theme2.obtainStyledAttributes(attributeSet2, iArr4, i13, i13);
                int resourceId = obtainAttributes.getResourceId(i13, -1);
                if (resourceId != -1) {
                    ThreadLocal threadLocal = f3995a;
                    TypedValue typedValue2 = (TypedValue) threadLocal.get();
                    if (typedValue2 == null) {
                        typedValue = new TypedValue();
                        threadLocal.set(typedValue);
                    } else {
                        typedValue = typedValue2;
                    }
                    r02.getValue(resourceId, typedValue, z8);
                    int i15 = typedValue.type;
                    if (i15 < 28 || i15 > 31) {
                        try {
                            color = a(r02, r02.getXml(resourceId), theme2).getDefaultColor();
                        } catch (Exception unused) {
                            color = obtainAttributes.getColor(i13, -65281);
                        }
                        f9 = !obtainAttributes.hasValue(z8) ? obtainAttributes.getFloat(z8, 1.0f) : obtainAttributes.hasValue(3) ? obtainAttributes.getFloat(3, 1.0f) : 1.0f;
                        char c9 = z8;
                        float f11 = (Build.VERSION.SDK_INT >= 31 || !obtainAttributes.hasValue(2)) ? obtainAttributes.getFloat(4, -1.0f) : obtainAttributes.getFloat(2, -1.0f);
                        obtainAttributes.recycle();
                        attributeCount = attributeSet2.getAttributeCount();
                        int[] iArr5 = new int[attributeCount];
                        i9 = i13;
                        int i16 = i9;
                        while (i9 < attributeCount) {
                            int attributeNameResource = attributeSet2.getAttributeNameResource(i9);
                            if (attributeNameResource != 16843173 && attributeNameResource != 16843551 && attributeNameResource != R.attr.alpha && attributeNameResource != R.attr.lStar) {
                                int i17 = i16 + 1;
                                if (!attributeSet2.getAttributeBooleanValue(i9, false)) {
                                    attributeNameResource = -attributeNameResource;
                                }
                                iArr5[i16] = attributeNameResource;
                                i16 = i17;
                            }
                            i9++;
                        }
                        int[] trimStateSet = StateSet.trimStateSet(iArr5, i16);
                        float f12 = 100.0f;
                        c3 = (f11 >= 0.0f || f11 > 100.0f) ? (char) 0 : c9;
                        if (f9 == 1.0f || c3 != 0) {
                            int m = D3.c.m((int) ((Color.alpha(color) * f9) + 0.5f), 0, 255);
                            if (c3 == 0) {
                                a a2 = a.a(color);
                                l lVar = l.f4015k;
                                float f13 = a2.f3983b;
                                if (f13 < 1.0d || Math.round(f11) <= 0.0d || Math.round(f11) >= 100.0d) {
                                    iArr = trimStateSet;
                                    i10 = depth2;
                                    e9 = b.e(f11);
                                } else {
                                    float f14 = a2.f3982a;
                                    float min = f14 < 0.0f ? 0.0f : Math.min(360.0f, f14);
                                    float f15 = 0.0f;
                                    float f16 = f13;
                                    char c10 = c9;
                                    a aVar = null;
                                    while (true) {
                                        if (Math.abs(f15 - f13) >= 0.4f) {
                                            float f17 = 1000.0f;
                                            float f18 = f12;
                                            float f19 = 0.0f;
                                            float f20 = 1000.0f;
                                            a aVar2 = null;
                                            while (true) {
                                                if (Math.abs(f19 - f18) <= 0.01f) {
                                                    iArr = trimStateSet;
                                                    i10 = depth2;
                                                    f10 = f12;
                                                    break;
                                                }
                                                f10 = f12;
                                                float f21 = ((f18 - f19) / 2.0f) + f19;
                                                iArr = trimStateSet;
                                                int c11 = a.b(f21, f16, min).c(l.f4015k);
                                                float f22 = b.f(Color.red(c11));
                                                float f23 = b.f(Color.green(c11));
                                                float f24 = b.f(Color.blue(c11));
                                                float[] fArr = b.f3991d[c9];
                                                float f25 = ((f24 * fArr[2]) + ((f23 * fArr[c9]) + (f22 * fArr[0]))) / f10;
                                                if (f25 <= 0.008856452f) {
                                                    cbrt = f25 * 903.2963f;
                                                    i11 = c11;
                                                } else {
                                                    i11 = c11;
                                                    cbrt = (((float) Math.cbrt(f25)) * 116.0f) - 16.0f;
                                                }
                                                float abs = Math.abs(f11 - cbrt);
                                                if (abs < 0.2f) {
                                                    a a4 = a.a(i11);
                                                    a b9 = a.b(a4.f3984c, a4.f3983b, min);
                                                    float f26 = a4.f3985d - b9.f3985d;
                                                    float f27 = a4.f3986e - b9.f3986e;
                                                    float f28 = a4.f3987f - b9.f3987f;
                                                    i10 = depth2;
                                                    float pow = (float) (Math.pow(Math.sqrt((f28 * f28) + (f27 * f27) + (f26 * f26)), 0.63d) * 1.41d);
                                                    if (pow <= 1.0f) {
                                                        f20 = pow;
                                                        f17 = abs;
                                                        aVar2 = a4;
                                                    }
                                                } else {
                                                    i10 = depth2;
                                                }
                                                if (f17 == 0.0f && f20 == 0.0f) {
                                                    break;
                                                }
                                                if (cbrt < f11) {
                                                    f19 = f21;
                                                } else {
                                                    f18 = f21;
                                                }
                                                f12 = f10;
                                                trimStateSet = iArr;
                                                depth2 = i10;
                                            }
                                            a aVar3 = aVar2;
                                            if (c10 == 0) {
                                                if (aVar3 == null) {
                                                    f13 = f16;
                                                } else {
                                                    aVar = aVar3;
                                                    f15 = f16;
                                                }
                                                f16 = ((f13 - f15) / 2.0f) + f15;
                                                f12 = f10;
                                                trimStateSet = iArr;
                                                depth2 = i10;
                                            } else {
                                                if (aVar3 != null) {
                                                    e9 = aVar3.c(lVar);
                                                    break;
                                                }
                                                f16 = ((f13 - f15) / 2.0f) + f15;
                                                f12 = f10;
                                                trimStateSet = iArr;
                                                depth2 = i10;
                                                c10 = 0;
                                            }
                                        } else {
                                            iArr = trimStateSet;
                                            i10 = depth2;
                                            e9 = aVar == null ? b.e(f11) : aVar.c(lVar);
                                        }
                                    }
                                }
                                color = e9;
                            } else {
                                iArr = trimStateSet;
                                i10 = depth2;
                            }
                            color = (16777215 & color) | (m << 24);
                        } else {
                            iArr = trimStateSet;
                            i10 = depth2;
                        }
                        i12 = i14 + 1;
                        if (i12 > iArr3.length) {
                            int[] iArr6 = new int[i14 <= 4 ? 8 : i14 * 2];
                            System.arraycopy(iArr3, 0, iArr6, 0, i14);
                            iArr3 = iArr6;
                        }
                        iArr3[i14] = color;
                        if (i12 > iArr2.length) {
                            ?? r12 = (Object[]) Array.newInstance(iArr2.getClass().getComponentType(), i14 > 4 ? i14 * 2 : 8);
                            System.arraycopy(iArr2, 0, r12, 0, i14);
                            iArr2 = r12;
                        }
                        iArr2[i14] = iArr;
                        iArr2 = iArr2;
                        attributeSet2 = attributeSet;
                        theme2 = theme;
                        i14 = i12;
                        z8 = c9;
                        depth2 = i10;
                        i13 = 0;
                        r02 = resources;
                    }
                }
                color = obtainAttributes.getColor(i13, -65281);
                if (!obtainAttributes.hasValue(z8)) {
                }
                char c92 = z8;
                if (Build.VERSION.SDK_INT >= 31) {
                }
                obtainAttributes.recycle();
                attributeCount = attributeSet2.getAttributeCount();
                int[] iArr52 = new int[attributeCount];
                i9 = i13;
                int i162 = i9;
                while (i9 < attributeCount) {
                }
                int[] trimStateSet2 = StateSet.trimStateSet(iArr52, i162);
                float f122 = 100.0f;
                if (f11 >= 0.0f) {
                }
                if (f9 == 1.0f) {
                }
                int m2 = D3.c.m((int) ((Color.alpha(color) * f9) + 0.5f), 0, 255);
                if (c3 == 0) {
                }
                color = (16777215 & color) | (m2 << 24);
                i12 = i14 + 1;
                if (i12 > iArr3.length) {
                }
                iArr3[i14] = color;
                if (i12 > iArr2.length) {
                }
                iArr2[i14] = iArr;
                iArr2 = iArr2;
                attributeSet2 = attributeSet;
                theme2 = theme;
                i14 = i12;
                z8 = c92;
                depth2 = i10;
                i13 = 0;
                r02 = resources;
            } else {
                r02 = resources;
                attributeSet2 = attributeSet;
                theme2 = theme;
                z8 = z8;
                depth2 = depth2;
                i13 = 0;
            }
        }
        int[] iArr7 = new int[i14];
        int[][] iArr8 = new int[i14][];
        System.arraycopy(iArr3, 0, iArr7, 0, i14);
        System.arraycopy(iArr2, 0, iArr8, 0, i14);
        return new ColorStateList(iArr8, iArr7);
    }
}
