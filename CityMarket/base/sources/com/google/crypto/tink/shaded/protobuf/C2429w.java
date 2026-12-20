package com.google.crypto.tink.shaded.protobuf;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FloatArrayList.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2429w extends AbstractC2410c<Float> implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float[] f21399d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float[] f21400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f21401c;

    static {
        float[] fArr = new float[0];
        f21399d = fArr;
        new C2429w(fArr, 0, false);
    }

    public C2429w() {
        this(f21399d, 0, true);
    }

    private C2429w(float[] fArr, int i10, boolean z10) {
        super(z10);
        this.f21400b = fArr;
        this.f21401c = i10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2410c, java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        float fFloatValue = ((Float) obj).floatValue();
        b();
        if (i10 < 0 || i10 > (i11 = this.f21401c)) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.c.e(i10, this.f21401c, "Index:", ", Size:"));
        }
        float[] fArr = this.f21400b;
        if (i11 < fArr.length) {
            System.arraycopy(fArr, i10, fArr, i10 + 1, i11 - i10);
        } else {
            float[] fArr2 = new float[android.support.v4.media.session.c.a(fArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.f21400b, 0, fArr2, 0, i10);
            System.arraycopy(this.f21400b, i10, fArr2, i10 + 1, this.f21401c - i10);
            this.f21400b = fArr2;
        }
        this.f21400b[i10] = fFloatValue;
        this.f21401c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2410c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        c(((Float) obj).floatValue());
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2410c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Float> collection) {
        b();
        Charset charset = C2432z.f21406a;
        collection.getClass();
        if (!(collection instanceof C2429w)) {
            return super.addAll(collection);
        }
        C2429w c2429w = (C2429w) collection;
        int i10 = c2429w.f21401c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f21401c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        float[] fArr = this.f21400b;
        if (i12 > fArr.length) {
            this.f21400b = Arrays.copyOf(fArr, i12);
        }
        System.arraycopy(c2429w.f21400b, 0, this.f21400b, this.f21401c, c2429w.f21401c);
        this.f21401c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void c(float f10) {
        b();
        int i10 = this.f21401c;
        float[] fArr = this.f21400b;
        if (i10 == fArr.length) {
            float[] fArr2 = new float[android.support.v4.media.session.c.a(fArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.f21400b, 0, fArr2, 0, this.f21401c);
            this.f21400b = fArr2;
        }
        float[] fArr3 = this.f21400b;
        int i11 = this.f21401c;
        this.f21401c = i11 + 1;
        fArr3[i11] = f10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(int i10) {
        if (i10 < 0 || i10 >= this.f21401c) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.c.e(i10, this.f21401c, "Index:", ", Size:"));
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2410c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2429w)) {
            return super.equals(obj);
        }
        C2429w c2429w = (C2429w) obj;
        if (this.f21401c != c2429w.f21401c) {
            return false;
        }
        float[] fArr = c2429w.f21400b;
        for (int i10 = 0; i10 < this.f21401c; i10++) {
            if (Float.floatToIntBits(this.f21400b[i10]) != Float.floatToIntBits(fArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        d(i10);
        return Float.valueOf(this.f21400b[i10]);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2410c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i10 = 0; i10 < this.f21401c; i10++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f21400b[i10]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i10 = this.f21401c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f21400b[i11] == fFloatValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C2432z.d
    public final C2432z.d m(int i10) {
        if (i10 >= this.f21401c) {
            return new C2429w(i10 == 0 ? f21399d : Arrays.copyOf(this.f21400b, i10), this.f21401c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2410c, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        b();
        d(i10);
        float[] fArr = this.f21400b;
        float f10 = fArr[i10];
        int i11 = this.f21401c;
        if (i10 < i11 - 1) {
            System.arraycopy(fArr, i10 + 1, fArr, i10, (i11 - i10) - 1);
        }
        this.f21401c--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        b();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f21400b;
        System.arraycopy(fArr, i11, fArr, i10, this.f21401c - i11);
        this.f21401c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2410c, java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        b();
        d(i10);
        float[] fArr = this.f21400b;
        float f10 = fArr[i10];
        fArr[i10] = fFloatValue;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f21401c;
    }
}
