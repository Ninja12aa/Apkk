package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import B.AbstractC0025m0;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0823b0 extends K implements RandomAccess, InterfaceC0845l0 {

    /* renamed from: Q, reason: collision with root package name */
    public static final C0823b0 f6792Q = new C0823b0(new float[0], 0, false);

    /* renamed from: L, reason: collision with root package name */
    public float[] f6793L;

    /* renamed from: M, reason: collision with root package name */
    public int f6794M;

    public C0823b0(float[] fArr, int i6, boolean z3) {
        super(z3);
        this.f6793L = fArr;
        this.f6794M = i6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i6, Object obj) {
        int i7;
        float floatValue = ((Float) obj).floatValue();
        d();
        if (i6 >= 0 && i6 <= (i7 = this.f6794M)) {
            int i8 = i6 + 1;
            float[] fArr = this.f6793L;
            if (i7 < fArr.length) {
                System.arraycopy(fArr, i6, fArr, i8, i7 - i6);
            } else {
                float[] fArr2 = new float[((i7 * 3) / 2) + 1];
                System.arraycopy(fArr, 0, fArr2, 0, i6);
                System.arraycopy(this.f6793L, i6, fArr2, i8, this.f6794M - i6);
                this.f6793L = fArr2;
            }
            this.f6793L[i6] = floatValue;
            this.f6794M++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(AbstractC0025m0.h(i6, this.f6794M, "Index:", ", Size:"));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        d();
        Charset charset = AbstractC0851o0.f6879a;
        collection.getClass();
        if (!(collection instanceof C0823b0)) {
            return super.addAll(collection);
        }
        C0823b0 c0823b0 = (C0823b0) collection;
        int i6 = c0823b0.f6794M;
        if (i6 == 0) {
            return false;
        }
        int i7 = this.f6794M;
        if (Integer.MAX_VALUE - i7 >= i6) {
            int i8 = i7 + i6;
            float[] fArr = this.f6793L;
            if (i8 > fArr.length) {
                this.f6793L = Arrays.copyOf(fArr, i8);
            }
            System.arraycopy(c0823b0.f6793L, 0, this.f6793L, this.f6794M, c0823b0.f6794M);
            this.f6794M = i8;
            ((AbstractList) this).modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC0849n0
    public final InterfaceC0849n0 b(int i6) {
        if (i6 >= this.f6794M) {
            return new C0823b0(Arrays.copyOf(this.f6793L, i6), this.f6794M, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (indexOf(obj) != -1) {
            return true;
        }
        return false;
    }

    public final void e(float f2) {
        d();
        int i6 = this.f6794M;
        float[] fArr = this.f6793L;
        if (i6 == fArr.length) {
            float[] fArr2 = new float[((i6 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i6);
            this.f6793L = fArr2;
        }
        float[] fArr3 = this.f6793L;
        int i7 = this.f6794M;
        this.f6794M = i7 + 1;
        fArr3[i7] = f2;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0823b0)) {
            return super.equals(obj);
        }
        C0823b0 c0823b0 = (C0823b0) obj;
        if (this.f6794M != c0823b0.f6794M) {
            return false;
        }
        float[] fArr = c0823b0.f6793L;
        for (int i6 = 0; i6 < this.f6794M; i6++) {
            if (Float.floatToIntBits(this.f6793L[i6]) != Float.floatToIntBits(fArr[i6])) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i6) {
        if (i6 >= 0 && i6 < this.f6794M) {
        } else {
            throw new IndexOutOfBoundsException(AbstractC0025m0.h(i6, this.f6794M, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i6) {
        f(i6);
        return Float.valueOf(this.f6793L[i6]);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i6 = 1;
        for (int i7 = 0; i7 < this.f6794M; i7++) {
            i6 = (i6 * 31) + Float.floatToIntBits(this.f6793L[i7]);
        }
        return i6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float floatValue = ((Float) obj).floatValue();
        int i6 = this.f6794M;
        for (int i7 = 0; i7 < i6; i7++) {
            if (this.f6793L[i7] == floatValue) {
                return i7;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i6) {
        d();
        f(i6);
        float[] fArr = this.f6793L;
        float f2 = fArr[i6];
        if (i6 < this.f6794M - 1) {
            System.arraycopy(fArr, i6 + 1, fArr, i6, (r2 - i6) - 1);
        }
        this.f6794M--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f2);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i6, int i7) {
        d();
        if (i7 >= i6) {
            float[] fArr = this.f6793L;
            System.arraycopy(fArr, i7, fArr, i6, this.f6794M - i7);
            this.f6794M -= i7 - i6;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i6, Object obj) {
        float floatValue = ((Float) obj).floatValue();
        d();
        f(i6);
        float[] fArr = this.f6793L;
        float f2 = fArr[i6];
        fArr[i6] = floatValue;
        return Float.valueOf(f2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6794M;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        e(((Float) obj).floatValue());
        return true;
    }
}
