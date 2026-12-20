package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import androidx.datastore.preferences.protobuf.C1443e;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class W1 extends AbstractC2330u0 implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final W1 f19202d = new W1(new Object[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f19203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19204c;

    public W1() {
        this(new Object[10], 0, true);
    }

    private W1(Object[] objArr, int i10, boolean z10) {
        super(z10);
        this.f19203b = objArr;
        this.f19204c = i10;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2330u0, java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        b();
        if (i10 < 0 || i10 > (i11 = this.f19204c)) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.c.e(i10, this.f19204c, "Index:", ", Size:"));
        }
        int i12 = i10 + 1;
        Object[] objArr = this.f19203b;
        if (i11 < objArr.length) {
            System.arraycopy(objArr, i10, objArr, i12, i11 - i10);
        } else {
            Object[] objArr2 = new Object[C1443e.i(i11, 3, 2, 1)];
            System.arraycopy(objArr, 0, objArr2, 0, i10);
            System.arraycopy(this.f19203b, i10, objArr2, i12, this.f19204c - i10);
            this.f19203b = objArr2;
        }
        this.f19203b[i10] = obj;
        this.f19204c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2330u0, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        b();
        int i10 = this.f19204c;
        Object[] objArr = this.f19203b;
        if (i10 == objArr.length) {
            this.f19203b = Arrays.copyOf(objArr, ((i10 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f19203b;
        int i11 = this.f19204c;
        this.f19204c = i11 + 1;
        objArr2[i11] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void c(int i10) {
        if (i10 < 0 || i10 >= this.f19204c) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.c.e(i10, this.f19204c, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        c(i10);
        return this.f19203b[i10];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2330u0, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        b();
        c(i10);
        Object[] objArr = this.f19203b;
        Object obj = objArr[i10];
        int i11 = this.f19204c;
        if (i10 < i11 - 1) {
            System.arraycopy(objArr, i10 + 1, objArr, i10, (i11 - i10) - 1);
        }
        this.f19204c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2330u0, java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        b();
        c(i10);
        Object[] objArr = this.f19203b;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f19204c;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2307p1
    public final /* bridge */ /* synthetic */ InterfaceC2307p1 u(int i10) {
        if (i10 >= this.f19204c) {
            return new W1(Arrays.copyOf(this.f19203b, i10), this.f19204c, true);
        }
        throw new IllegalArgumentException();
    }
}
