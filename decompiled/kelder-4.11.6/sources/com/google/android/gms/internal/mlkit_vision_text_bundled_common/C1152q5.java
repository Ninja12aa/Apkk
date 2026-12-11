package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.q5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1152q5 extends AbstractC1040c5 implements RandomAccess, B5 {

    /* renamed from: V, reason: collision with root package name */
    public static final C1152q5 f7950V = new C1152q5(new float[0], 0, false);

    /* renamed from: T, reason: collision with root package name */
    public float[] f7951T;

    /* renamed from: U, reason: collision with root package name */
    public int f7952U;

    public C1152q5(float[] fArr, int i5, boolean z2) {
        super(z2);
        this.f7951T = fArr;
        this.f7952U = i5;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i5, Object obj) {
        int i6;
        float floatValue = ((Float) obj).floatValue();
        a();
        if (i5 < 0 || i5 > (i6 = this.f7952U)) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.a.k(i5, this.f7952U, "Index:", ", Size:"));
        }
        int i7 = i5 + 1;
        float[] fArr = this.f7951T;
        if (i6 < fArr.length) {
            System.arraycopy(fArr, i5, fArr, i7, i6 - i5);
        } else {
            float[] fArr2 = new float[android.support.v4.media.session.a.f(i6, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i5);
            System.arraycopy(this.f7951T, i5, fArr2, i7, this.f7952U - i5);
            this.f7951T = fArr2;
        }
        this.f7951T[i5] = floatValue;
        this.f7952U++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1040c5, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        Charset charset = F5.f7706a;
        collection.getClass();
        if (!(collection instanceof C1152q5)) {
            return super.addAll(collection);
        }
        C1152q5 c1152q5 = (C1152q5) collection;
        int i5 = c1152q5.f7952U;
        if (i5 == 0) {
            return false;
        }
        int i6 = this.f7952U;
        if (Integer.MAX_VALUE - i6 < i5) {
            throw new OutOfMemoryError();
        }
        int i7 = i6 + i5;
        float[] fArr = this.f7951T;
        if (i7 > fArr.length) {
            this.f7951T = Arrays.copyOf(fArr, i7);
        }
        System.arraycopy(c1152q5.f7951T, 0, this.f7951T, this.f7952U, c1152q5.f7952U);
        this.f7952U = i7;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void b(float f6) {
        a();
        int i5 = this.f7952U;
        float[] fArr = this.f7951T;
        if (i5 == fArr.length) {
            float[] fArr2 = new float[android.support.v4.media.session.a.f(i5, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i5);
            this.f7951T = fArr2;
        }
        float[] fArr3 = this.f7951T;
        int i6 = this.f7952U;
        this.f7952U = i6 + 1;
        fArr3[i6] = f6;
    }

    public final void c(int i5) {
        if (i5 < 0 || i5 >= this.f7952U) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.a.k(i5, this.f7952U, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1040c5, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1152q5)) {
            return super.equals(obj);
        }
        C1152q5 c1152q5 = (C1152q5) obj;
        if (this.f7952U != c1152q5.f7952U) {
            return false;
        }
        float[] fArr = c1152q5.f7951T;
        for (int i5 = 0; i5 < this.f7952U; i5++) {
            if (Float.floatToIntBits(this.f7951T[i5]) != Float.floatToIntBits(fArr[i5])) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.E5
    public final /* bridge */ /* synthetic */ E5 g(int i5) {
        if (i5 >= this.f7952U) {
            return new C1152q5(Arrays.copyOf(this.f7951T, i5), this.f7952U, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i5) {
        c(i5);
        return Float.valueOf(this.f7951T[i5]);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1040c5, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i5 = 1;
        for (int i6 = 0; i6 < this.f7952U; i6++) {
            i5 = (i5 * 31) + Float.floatToIntBits(this.f7951T[i6]);
        }
        return i5;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float floatValue = ((Float) obj).floatValue();
        int i5 = this.f7952U;
        for (int i6 = 0; i6 < i5; i6++) {
            if (this.f7951T[i6] == floatValue) {
                return i6;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1040c5, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i5) {
        a();
        c(i5);
        float[] fArr = this.f7951T;
        float f6 = fArr[i5];
        if (i5 < this.f7952U - 1) {
            System.arraycopy(fArr, i5 + 1, fArr, i5, (r2 - i5) - 1);
        }
        this.f7952U--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f6);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i5, int i6) {
        a();
        if (i6 < i5) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f7951T;
        System.arraycopy(fArr, i6, fArr, i5, this.f7952U - i6);
        this.f7952U -= i6 - i5;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i5, Object obj) {
        float floatValue = ((Float) obj).floatValue();
        a();
        c(i5);
        float[] fArr = this.f7951T;
        float f6 = fArr[i5];
        fArr[i5] = floatValue;
        return Float.valueOf(f6);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f7952U;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        b(((Float) obj).floatValue());
        return true;
    }
}
