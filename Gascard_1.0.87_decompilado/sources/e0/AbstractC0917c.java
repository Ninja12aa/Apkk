package e0;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import b0.AbstractC0732a;
import com.github.dart_lang.jni.R;
import java.lang.reflect.Array;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: e0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0917c {

    /* renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f7271a = new ThreadLocal();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0142  */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.content.res.Resources] */
    /* JADX WARN: Type inference failed for: r0v47 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r1v24, types: [java.lang.Object[], java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v5, types: [android.content.res.TypedArray] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ColorStateList a(Resources resources, XmlResourceParser xmlResourceParser, Resources.Theme theme) {
        int next;
        int depth;
        ?? r9;
        int color;
        float f2;
        float f6;
        int attributeCount;
        int i6;
        char c6;
        int alpha;
        int i7;
        int[] iArr;
        AttributeSet attributeSet;
        int i8;
        int b6;
        float min;
        float f7;
        int i9;
        float cbrt;
        int i10;
        int i11;
        TypedValue typedValue;
        ?? r02 = resources;
        Resources.Theme theme2 = theme;
        AttributeSet asAttributeSet = Xml.asAttributeSet(xmlResourceParser);
        do {
            next = xmlResourceParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            String name = xmlResourceParser.getName();
            if (name.equals("selector")) {
                boolean z3 = 1;
                int depth2 = xmlResourceParser.getDepth() + 1;
                int[][] iArr2 = new int[20];
                int[] iArr3 = new int[20];
                int i12 = 0;
                int i13 = 0;
                while (true) {
                    int next2 = xmlResourceParser.next();
                    if (next2 == z3 || ((depth = xmlResourceParser.getDepth()) < depth2 && next2 == 3)) {
                        break;
                    }
                    if (next2 == 2 && depth <= depth2 && xmlResourceParser.getName().equals("item")) {
                        int[] iArr4 = AbstractC0732a.f6176a;
                        if (theme2 == null) {
                            r9 = r02.obtainAttributes(asAttributeSet, iArr4);
                        } else {
                            r9 = theme2.obtainStyledAttributes(asAttributeSet, iArr4, i12, i12);
                        }
                        int resourceId = r9.getResourceId(i12, -1);
                        if (resourceId != -1) {
                            ThreadLocal threadLocal = f7271a;
                            TypedValue typedValue2 = (TypedValue) threadLocal.get();
                            if (typedValue2 == null) {
                                typedValue = new TypedValue();
                                threadLocal.set(typedValue);
                            } else {
                                typedValue = typedValue2;
                            }
                            r02.getValue(resourceId, typedValue, z3);
                            int i14 = typedValue.type;
                            if (i14 < 28 || i14 > 31) {
                                try {
                                    color = a(r02, r02.getXml(resourceId), theme2).getDefaultColor();
                                } catch (Exception unused) {
                                    color = r9.getColor(i12, -65281);
                                }
                                if (!r9.hasValue(z3)) {
                                    f2 = r9.getFloat(z3, 1.0f);
                                } else if (r9.hasValue(3)) {
                                    f2 = r9.getFloat(3, 1.0f);
                                } else {
                                    f2 = 1.0f;
                                }
                                char c7 = z3;
                                if (Build.VERSION.SDK_INT < 31 && r9.hasValue(2)) {
                                    f6 = r9.getFloat(2, -1.0f);
                                } else {
                                    f6 = r9.getFloat(4, -1.0f);
                                }
                                r9.recycle();
                                attributeCount = asAttributeSet.getAttributeCount();
                                int[] iArr5 = new int[attributeCount];
                                i6 = i12;
                                int i15 = i6;
                                while (i6 < attributeCount) {
                                    int attributeNameResource = asAttributeSet.getAttributeNameResource(i6);
                                    if (attributeNameResource != 16843173 && attributeNameResource != 16843551 && attributeNameResource != R.attr.alpha && attributeNameResource != R.attr.lStar) {
                                        int i16 = i15 + 1;
                                        if (!asAttributeSet.getAttributeBooleanValue(i6, false)) {
                                            attributeNameResource = -attributeNameResource;
                                        }
                                        iArr5[i15] = attributeNameResource;
                                        i15 = i16;
                                    }
                                    i6++;
                                }
                                int[] trimStateSet = StateSet.trimStateSet(iArr5, i15);
                                float f8 = 100.0f;
                                if (f6 < 0.0f && f6 <= 100.0f) {
                                    c6 = c7;
                                } else {
                                    c6 = 0;
                                }
                                if (f2 != 1.0f && c6 == 0) {
                                    iArr = trimStateSet;
                                    attributeSet = asAttributeSet;
                                    i8 = depth2;
                                } else {
                                    alpha = (int) ((Color.alpha(color) * f2) + 0.5f);
                                    if (alpha >= 0) {
                                        i7 = 0;
                                    } else {
                                        i7 = 255;
                                        if (alpha <= 255) {
                                            i7 = alpha;
                                        }
                                    }
                                    if (c6 == 0) {
                                        C0915a a6 = C0915a.a(color);
                                        float f9 = a6.f7261a;
                                        float f10 = a6.f7262b;
                                        k kVar = k.f7291k;
                                        if (f10 < 1.0d || Math.round(f6) <= 0.0d || Math.round(f6) >= 100.0d) {
                                            iArr = trimStateSet;
                                            attributeSet = asAttributeSet;
                                            i8 = depth2;
                                            b6 = AbstractC0916b.b(f6);
                                        } else {
                                            if (f9 < 0.0f) {
                                                min = 0.0f;
                                            } else {
                                                min = Math.min(360.0f, f9);
                                            }
                                            float f11 = 0.0f;
                                            float f12 = f10;
                                            char c8 = c7;
                                            C0915a c0915a = null;
                                            while (true) {
                                                if (Math.abs(f11 - f10) >= 0.4f) {
                                                    float f13 = 1000.0f;
                                                    float f14 = f8;
                                                    float f15 = 0.0f;
                                                    float f16 = 1000.0f;
                                                    C0915a c0915a2 = null;
                                                    while (true) {
                                                        if (Math.abs(f15 - f14) > 0.01f) {
                                                            f7 = f8;
                                                            float f17 = ((f14 - f15) / 2.0f) + f15;
                                                            iArr = trimStateSet;
                                                            int c9 = C0915a.b(f17, f12, min).c(k.f7291k);
                                                            float c10 = AbstractC0916b.c(Color.red(c9));
                                                            float c11 = AbstractC0916b.c(Color.green(c9));
                                                            float c12 = AbstractC0916b.c(Color.blue(c9));
                                                            float[] fArr = AbstractC0916b.f7270d[c7];
                                                            float f18 = ((c12 * fArr[2]) + ((c11 * fArr[c7]) + (c10 * fArr[0]))) / f7;
                                                            if (f18 <= 0.008856452f) {
                                                                cbrt = f18 * 903.2963f;
                                                                i9 = c9;
                                                            } else {
                                                                i9 = c9;
                                                                cbrt = (((float) Math.cbrt(f18)) * 116.0f) - 16.0f;
                                                            }
                                                            float abs = Math.abs(f6 - cbrt);
                                                            if (abs < 0.2f) {
                                                                C0915a a7 = C0915a.a(i9);
                                                                attributeSet = asAttributeSet;
                                                                C0915a b7 = C0915a.b(a7.f7263c, a7.f7262b, min);
                                                                float f19 = a7.f7264d - b7.f7264d;
                                                                float f20 = a7.f7265e - b7.f7265e;
                                                                float f21 = a7.f7266f - b7.f7266f;
                                                                i8 = depth2;
                                                                float pow = (float) (Math.pow(Math.sqrt((f21 * f21) + (f20 * f20) + (f19 * f19)), 0.63d) * 1.41d);
                                                                if (pow <= 1.0f) {
                                                                    f16 = pow;
                                                                    f13 = abs;
                                                                    c0915a2 = a7;
                                                                }
                                                            } else {
                                                                attributeSet = asAttributeSet;
                                                                i8 = depth2;
                                                            }
                                                            if (f13 == 0.0f && f16 == 0.0f) {
                                                                break;
                                                            }
                                                            if (cbrt < f6) {
                                                                f15 = f17;
                                                            } else {
                                                                f14 = f17;
                                                            }
                                                            f8 = f7;
                                                            trimStateSet = iArr;
                                                            asAttributeSet = attributeSet;
                                                            depth2 = i8;
                                                        } else {
                                                            iArr = trimStateSet;
                                                            attributeSet = asAttributeSet;
                                                            i8 = depth2;
                                                            f7 = f8;
                                                            break;
                                                        }
                                                    }
                                                    C0915a c0915a3 = c0915a2;
                                                    if (c8 != 0) {
                                                        if (c0915a3 != null) {
                                                            b6 = c0915a3.c(kVar);
                                                            break;
                                                        }
                                                        f12 = ((f10 - f11) / 2.0f) + f11;
                                                        f8 = f7;
                                                        trimStateSet = iArr;
                                                        asAttributeSet = attributeSet;
                                                        depth2 = i8;
                                                        c8 = 0;
                                                    } else {
                                                        if (c0915a3 == null) {
                                                            f10 = f12;
                                                        } else {
                                                            c0915a = c0915a3;
                                                            f11 = f12;
                                                        }
                                                        f12 = ((f10 - f11) / 2.0f) + f11;
                                                        f8 = f7;
                                                        trimStateSet = iArr;
                                                        asAttributeSet = attributeSet;
                                                        depth2 = i8;
                                                    }
                                                } else {
                                                    iArr = trimStateSet;
                                                    attributeSet = asAttributeSet;
                                                    i8 = depth2;
                                                    if (c0915a == null) {
                                                        b6 = AbstractC0916b.b(f6);
                                                    } else {
                                                        b6 = c0915a.c(kVar);
                                                    }
                                                }
                                            }
                                        }
                                        color = b6;
                                    } else {
                                        iArr = trimStateSet;
                                        attributeSet = asAttributeSet;
                                        i8 = depth2;
                                    }
                                    color = (16777215 & color) | (i7 << 24);
                                }
                                i10 = i13 + 1;
                                int i17 = 8;
                                if (i10 > iArr3.length) {
                                    if (i13 <= 4) {
                                        i11 = 8;
                                    } else {
                                        i11 = i13 * 2;
                                    }
                                    int[] iArr6 = new int[i11];
                                    System.arraycopy(iArr3, 0, iArr6, 0, i13);
                                    iArr3 = iArr6;
                                }
                                iArr3[i13] = color;
                                if (i10 > iArr2.length) {
                                    Class<?> componentType = iArr2.getClass().getComponentType();
                                    if (i13 > 4) {
                                        i17 = i13 * 2;
                                    }
                                    ?? r12 = (Object[]) Array.newInstance(componentType, i17);
                                    System.arraycopy(iArr2, 0, r12, 0, i13);
                                    iArr2 = r12;
                                }
                                iArr2[i13] = iArr;
                                iArr2 = iArr2;
                                theme2 = theme;
                                i13 = i10;
                                z3 = c7;
                                asAttributeSet = attributeSet;
                                depth2 = i8;
                                i12 = 0;
                                r02 = resources;
                            }
                        }
                        color = r9.getColor(i12, -65281);
                        if (!r9.hasValue(z3)) {
                        }
                        char c72 = z3;
                        if (Build.VERSION.SDK_INT < 31) {
                        }
                        f6 = r9.getFloat(4, -1.0f);
                        r9.recycle();
                        attributeCount = asAttributeSet.getAttributeCount();
                        int[] iArr52 = new int[attributeCount];
                        i6 = i12;
                        int i152 = i6;
                        while (i6 < attributeCount) {
                        }
                        int[] trimStateSet2 = StateSet.trimStateSet(iArr52, i152);
                        float f82 = 100.0f;
                        if (f6 < 0.0f) {
                        }
                        c6 = 0;
                        if (f2 != 1.0f) {
                        }
                        alpha = (int) ((Color.alpha(color) * f2) + 0.5f);
                        if (alpha >= 0) {
                        }
                        if (c6 == 0) {
                        }
                        color = (16777215 & color) | (i7 << 24);
                        i10 = i13 + 1;
                        int i172 = 8;
                        if (i10 > iArr3.length) {
                        }
                        iArr3[i13] = color;
                        if (i10 > iArr2.length) {
                        }
                        iArr2[i13] = iArr;
                        iArr2 = iArr2;
                        theme2 = theme;
                        i13 = i10;
                        z3 = c72;
                        asAttributeSet = attributeSet;
                        depth2 = i8;
                        i12 = 0;
                        r02 = resources;
                    } else {
                        r02 = resources;
                        theme2 = theme;
                        z3 = z3;
                        asAttributeSet = asAttributeSet;
                        depth2 = depth2;
                        i12 = 0;
                    }
                }
                int[] iArr7 = new int[i13];
                int[][] iArr8 = new int[i13];
                System.arraycopy(iArr3, 0, iArr7, 0, i13);
                System.arraycopy(iArr2, 0, iArr8, 0, i13);
                return new ColorStateList(iArr8, iArr7);
            }
            throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": invalid color state list tag " + name);
        }
        throw new XmlPullParserException("No start tag found");
    }
}
