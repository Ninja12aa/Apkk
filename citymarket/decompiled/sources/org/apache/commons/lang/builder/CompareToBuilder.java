package org.apache.commons.lang.builder;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Collection;
import java.util.Comparator;
import org.apache.commons.lang.ArrayUtils;
import org.apache.commons.lang.math.NumberUtils;

/* loaded from: classes3.dex */
public class CompareToBuilder {
    private int comparison = 0;

    private static void reflectionAppend(Object obj, Object obj2, Class cls, CompareToBuilder compareToBuilder, boolean z10, String[] strArr) {
        Field[] declaredFields = cls.getDeclaredFields();
        AccessibleObject.setAccessible(declaredFields, true);
        for (int i10 = 0; i10 < declaredFields.length && compareToBuilder.comparison == 0; i10++) {
            Field field = declaredFields[i10];
            if (!ArrayUtils.contains(strArr, field.getName()) && field.getName().indexOf(36) == -1 && ((z10 || !Modifier.isTransient(field.getModifiers())) && !Modifier.isStatic(field.getModifiers()))) {
                try {
                    compareToBuilder.append(field.get(obj), field.get(obj2));
                } catch (IllegalAccessException unused) {
                    throw new InternalError("Unexpected IllegalAccessException");
                }
            }
        }
    }

    public static int reflectionCompare(Object obj, Object obj2) {
        return reflectionCompare(obj, obj2, false, null, null);
    }

    public CompareToBuilder append(byte b10, byte b11) {
        if (this.comparison != 0) {
            return this;
        }
        this.comparison = b10 < b11 ? -1 : b10 > b11 ? 1 : 0;
        return this;
    }

    public CompareToBuilder appendSuper(int i10) {
        if (this.comparison != 0) {
            return this;
        }
        this.comparison = i10;
        return this;
    }

    public int toComparison() {
        return this.comparison;
    }

    public static int reflectionCompare(Object obj, Object obj2, Collection collection) {
        return reflectionCompare(obj, obj2, ReflectionToStringBuilder.toNoNullStringArray(collection));
    }

    public CompareToBuilder append(char c10, char c11) {
        if (this.comparison != 0) {
            return this;
        }
        this.comparison = c10 < c11 ? -1 : c10 > c11 ? 1 : 0;
        return this;
    }

    public static int reflectionCompare(Object obj, Object obj2, boolean z10) {
        return reflectionCompare(obj, obj2, z10, null, null);
    }

    public CompareToBuilder append(double d10, double d11) {
        if (this.comparison != 0) {
            return this;
        }
        this.comparison = NumberUtils.compare(d10, d11);
        return this;
    }

    public static int reflectionCompare(Object obj, Object obj2, boolean z10, Class cls) {
        return reflectionCompare(obj, obj2, z10, cls, null);
    }

    public CompareToBuilder append(float f10, float f11) {
        if (this.comparison != 0) {
            return this;
        }
        this.comparison = NumberUtils.compare(f10, f11);
        return this;
    }

    public static int reflectionCompare(Object obj, Object obj2, boolean z10, Class cls, String[] strArr) {
        if (obj == obj2) {
            return 0;
        }
        if (obj == null || obj2 == null) {
            throw null;
        }
        Class<?> cls2 = obj.getClass();
        if (!cls2.isInstance(obj2)) {
            throw new ClassCastException();
        }
        CompareToBuilder compareToBuilder = new CompareToBuilder();
        reflectionAppend(obj, obj2, cls2, compareToBuilder, z10, strArr);
        while (cls2.getSuperclass() != null && cls2 != cls) {
            cls2 = cls2.getSuperclass();
            reflectionAppend(obj, obj2, cls2, compareToBuilder, z10, strArr);
        }
        return compareToBuilder.toComparison();
    }

    public CompareToBuilder append(int i10, int i11) {
        if (this.comparison != 0) {
            return this;
        }
        this.comparison = i10 < i11 ? -1 : i10 > i11 ? 1 : 0;
        return this;
    }

    public static int reflectionCompare(Object obj, Object obj2, String[] strArr) {
        return reflectionCompare(obj, obj2, false, null, strArr);
    }

    public CompareToBuilder append(long j10, long j11) {
        if (this.comparison != 0) {
            return this;
        }
        this.comparison = j10 < j11 ? -1 : j10 > j11 ? 1 : 0;
        return this;
    }

    public CompareToBuilder append(Object obj, Object obj2) {
        return append(obj, obj2, (Comparator) null);
    }

    public CompareToBuilder append(Object obj, Object obj2, Comparator comparator) {
        int i10;
        if (this.comparison != 0 || obj == obj2) {
            return this;
        }
        if (obj == null) {
            i10 = -1;
        } else {
            if (obj2 != null) {
                if (!obj.getClass().isArray()) {
                    this.comparison = comparator == null ? ((Comparable) obj).compareTo(obj2) : comparator.compare(obj, obj2);
                } else if (obj instanceof long[]) {
                    append((long[]) obj, (long[]) obj2);
                } else if (obj instanceof int[]) {
                    append((int[]) obj, (int[]) obj2);
                } else if (obj instanceof short[]) {
                    append((short[]) obj, (short[]) obj2);
                } else if (obj instanceof char[]) {
                    append((char[]) obj, (char[]) obj2);
                } else if (obj instanceof byte[]) {
                    append((byte[]) obj, (byte[]) obj2);
                } else if (obj instanceof double[]) {
                    append((double[]) obj, (double[]) obj2);
                } else if (obj instanceof float[]) {
                    append((float[]) obj, (float[]) obj2);
                } else if (obj instanceof boolean[]) {
                    append((boolean[]) obj, (boolean[]) obj2);
                } else {
                    append((Object[]) obj, (Object[]) obj2, comparator);
                }
                return this;
            }
            i10 = 1;
        }
        this.comparison = i10;
        return this;
    }

    public CompareToBuilder append(short s10, short s11) {
        if (this.comparison != 0) {
            return this;
        }
        this.comparison = s10 < s11 ? -1 : s10 > s11 ? 1 : 0;
        return this;
    }

    public CompareToBuilder append(boolean z10, boolean z11) {
        if (this.comparison != 0 || z10 == z11) {
            return this;
        }
        this.comparison = !z10 ? -1 : 1;
        return this;
    }

    public CompareToBuilder append(byte[] bArr, byte[] bArr2) {
        if (this.comparison != 0 || bArr == bArr2) {
            return this;
        }
        if (bArr == null) {
            this.comparison = -1;
            return this;
        }
        if (bArr2 == null) {
            this.comparison = 1;
            return this;
        }
        if (bArr.length != bArr2.length) {
            this.comparison = bArr.length >= bArr2.length ? 1 : -1;
            return this;
        }
        for (int i10 = 0; i10 < bArr.length && this.comparison == 0; i10++) {
            append(bArr[i10], bArr2[i10]);
        }
        return this;
    }

    public CompareToBuilder append(char[] cArr, char[] cArr2) {
        if (this.comparison != 0 || cArr == cArr2) {
            return this;
        }
        if (cArr == null) {
            this.comparison = -1;
            return this;
        }
        if (cArr2 == null) {
            this.comparison = 1;
            return this;
        }
        if (cArr.length != cArr2.length) {
            this.comparison = cArr.length >= cArr2.length ? 1 : -1;
            return this;
        }
        for (int i10 = 0; i10 < cArr.length && this.comparison == 0; i10++) {
            append(cArr[i10], cArr2[i10]);
        }
        return this;
    }

    public CompareToBuilder append(double[] dArr, double[] dArr2) {
        if (this.comparison != 0 || dArr == dArr2) {
            return this;
        }
        if (dArr == null) {
            this.comparison = -1;
            return this;
        }
        if (dArr2 == null) {
            this.comparison = 1;
            return this;
        }
        if (dArr.length != dArr2.length) {
            this.comparison = dArr.length >= dArr2.length ? 1 : -1;
            return this;
        }
        for (int i10 = 0; i10 < dArr.length && this.comparison == 0; i10++) {
            append(dArr[i10], dArr2[i10]);
        }
        return this;
    }

    public CompareToBuilder append(float[] fArr, float[] fArr2) {
        if (this.comparison != 0 || fArr == fArr2) {
            return this;
        }
        if (fArr == null) {
            this.comparison = -1;
            return this;
        }
        if (fArr2 == null) {
            this.comparison = 1;
            return this;
        }
        if (fArr.length != fArr2.length) {
            this.comparison = fArr.length >= fArr2.length ? 1 : -1;
            return this;
        }
        for (int i10 = 0; i10 < fArr.length && this.comparison == 0; i10++) {
            append(fArr[i10], fArr2[i10]);
        }
        return this;
    }

    public CompareToBuilder append(int[] iArr, int[] iArr2) {
        if (this.comparison != 0 || iArr == iArr2) {
            return this;
        }
        if (iArr == null) {
            this.comparison = -1;
            return this;
        }
        if (iArr2 == null) {
            this.comparison = 1;
            return this;
        }
        if (iArr.length != iArr2.length) {
            this.comparison = iArr.length >= iArr2.length ? 1 : -1;
            return this;
        }
        for (int i10 = 0; i10 < iArr.length && this.comparison == 0; i10++) {
            append(iArr[i10], iArr2[i10]);
        }
        return this;
    }

    public CompareToBuilder append(long[] jArr, long[] jArr2) {
        if (this.comparison != 0 || jArr == jArr2) {
            return this;
        }
        if (jArr == null) {
            this.comparison = -1;
            return this;
        }
        if (jArr2 == null) {
            this.comparison = 1;
            return this;
        }
        if (jArr.length != jArr2.length) {
            this.comparison = jArr.length >= jArr2.length ? 1 : -1;
            return this;
        }
        for (int i10 = 0; i10 < jArr.length && this.comparison == 0; i10++) {
            append(jArr[i10], jArr2[i10]);
        }
        return this;
    }

    public CompareToBuilder append(Object[] objArr, Object[] objArr2) {
        return append(objArr, objArr2, (Comparator) null);
    }

    public CompareToBuilder append(Object[] objArr, Object[] objArr2, Comparator comparator) {
        if (this.comparison != 0 || objArr == objArr2) {
            return this;
        }
        if (objArr == null) {
            this.comparison = -1;
            return this;
        }
        if (objArr2 == null) {
            this.comparison = 1;
            return this;
        }
        if (objArr.length != objArr2.length) {
            this.comparison = objArr.length >= objArr2.length ? 1 : -1;
            return this;
        }
        for (int i10 = 0; i10 < objArr.length && this.comparison == 0; i10++) {
            append(objArr[i10], objArr2[i10], comparator);
        }
        return this;
    }

    public CompareToBuilder append(short[] sArr, short[] sArr2) {
        if (this.comparison != 0 || sArr == sArr2) {
            return this;
        }
        if (sArr == null) {
            this.comparison = -1;
            return this;
        }
        if (sArr2 == null) {
            this.comparison = 1;
            return this;
        }
        if (sArr.length != sArr2.length) {
            this.comparison = sArr.length >= sArr2.length ? 1 : -1;
            return this;
        }
        for (int i10 = 0; i10 < sArr.length && this.comparison == 0; i10++) {
            append(sArr[i10], sArr2[i10]);
        }
        return this;
    }

    public CompareToBuilder append(boolean[] zArr, boolean[] zArr2) {
        if (this.comparison != 0 || zArr == zArr2) {
            return this;
        }
        if (zArr == null) {
            this.comparison = -1;
            return this;
        }
        if (zArr2 == null) {
            this.comparison = 1;
            return this;
        }
        if (zArr.length != zArr2.length) {
            this.comparison = zArr.length >= zArr2.length ? 1 : -1;
            return this;
        }
        for (int i10 = 0; i10 < zArr.length && this.comparison == 0; i10++) {
            append(zArr[i10], zArr2[i10]);
        }
        return this;
    }
}
