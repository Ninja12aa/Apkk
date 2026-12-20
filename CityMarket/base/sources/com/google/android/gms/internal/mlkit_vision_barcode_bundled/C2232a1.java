package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import androidx.datastore.preferences.protobuf.C1443e;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.a1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2232a1 extends AbstractC2330u0 implements RandomAccess, InterfaceC2297n1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C2232a1 f19220d = new C2232a1(new float[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float[] f19221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19222c;

    public C2232a1() {
        this(new float[10], 0, true);
    }

    private C2232a1(float[] fArr, int i10, boolean z10) {
        super(z10);
        this.f19221b = fArr;
        this.f19222c = i10;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2330u0, java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        float fFloatValue = ((Float) obj).floatValue();
        b();
        if (i10 < 0 || i10 > (i11 = this.f19222c)) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.c.e(i10, this.f19222c, "Index:", ", Size:"));
        }
        int i12 = i10 + 1;
        float[] fArr = this.f19221b;
        if (i11 < fArr.length) {
            System.arraycopy(fArr, i10, fArr, i12, i11 - i10);
        } else {
            float[] fArr2 = new float[C1443e.i(i11, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            System.arraycopy(this.f19221b, i10, fArr2, i12, this.f19222c - i10);
            this.f19221b = fArr2;
        }
        this.f19221b[i10] = fFloatValue;
        this.f19222c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2330u0, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        d(((Float) obj).floatValue());
        return true;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2330u0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        b();
        Charset charset = C2312q1.f19299a;
        collection.getClass();
        if (!(collection instanceof C2232a1)) {
            return super.addAll(collection);
        }
        C2232a1 c2232a1 = (C2232a1) collection;
        int i10 = c2232a1.f19222c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f19222c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        float[] fArr = this.f19221b;
        if (i12 > fArr.length) {
            this.f19221b = Arrays.copyOf(fArr, i12);
        }
        System.arraycopy(c2232a1.f19221b, 0, this.f19221b, this.f19222c, c2232a1.f19222c);
        this.f19222c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2307p1
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final C2232a1 u(int i10) {
        if (i10 >= this.f19222c) {
            return new C2232a1(Arrays.copyOf(this.f19221b, i10), this.f19222c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(float f10) {
        b();
        int i10 = this.f19222c;
        float[] fArr = this.f19221b;
        if (i10 == fArr.length) {
            float[] fArr2 = new float[C1443e.i(i10, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            this.f19221b = fArr2;
        }
        float[] fArr3 = this.f19221b;
        int i11 = this.f19222c;
        this.f19222c = i11 + 1;
        fArr3[i11] = f10;
    }

    public final void e(int i10) {
        if (i10 < 0 || i10 >= this.f19222c) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.c.e(i10, this.f19222c, "Index:", ", Size:"));
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2330u0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2232a1)) {
            return super.equals(obj);
        }
        C2232a1 c2232a1 = (C2232a1) obj;
        if (this.f19222c != c2232a1.f19222c) {
            return false;
        }
        float[] fArr = c2232a1.f19221b;
        for (int i10 = 0; i10 < this.f19222c; i10++) {
            if (Float.floatToIntBits(this.f19221b[i10]) != Float.floatToIntBits(fArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        e(i10);
        return Float.valueOf(this.f19221b[i10]);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2330u0, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i10 = 0; i10 < this.f19222c; i10++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f19221b[i10]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i10 = this.f19222c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f19221b[i11] == fFloatValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2330u0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        b();
        e(i10);
        float[] fArr = this.f19221b;
        float f10 = fArr[i10];
        int i11 = this.f19222c;
        if (i10 < i11 - 1) {
            System.arraycopy(fArr, i10 + 1, fArr, i10, (i11 - i10) - 1);
        }
        this.f19222c--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        b();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f19221b;
        System.arraycopy(fArr, i11, fArr, i10, this.f19222c - i11);
        this.f19222c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2330u0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        b();
        e(i10);
        float[] fArr = this.f19221b;
        float f10 = fArr[i10];
        fArr[i10] = fFloatValue;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f19222c;
    }
}
