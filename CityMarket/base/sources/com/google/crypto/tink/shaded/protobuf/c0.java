package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: compiled from: ProtobufArrayList.java */
/* JADX INFO: loaded from: classes.dex */
public final class c0<E> extends AbstractC2410c<E> implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object[] f21261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c0<Object> f21262e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public E[] f21263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f21264c;

    static {
        Object[] objArr = new Object[0];
        f21261d = objArr;
        f21262e = new c0<>(objArr, 0, false);
    }

    public c0() {
        this(f21261d, 0, true);
    }

    private c0(E[] eArr, int i10, boolean z10) {
        super(z10);
        this.f21263b = eArr;
        this.f21264c = i10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2410c, java.util.AbstractList, java.util.List
    public final void add(int i10, E e10) {
        int i11;
        b();
        if (i10 < 0 || i10 > (i11 = this.f21264c)) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.c.e(i10, this.f21264c, "Index:", ", Size:"));
        }
        E[] eArr = this.f21263b;
        if (i11 < eArr.length) {
            System.arraycopy(eArr, i10, eArr, i10 + 1, i11 - i10);
        } else {
            E[] eArr2 = (E[]) new Object[android.support.v4.media.session.c.a(eArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.f21263b, 0, eArr2, 0, i10);
            System.arraycopy(this.f21263b, i10, eArr2, i10 + 1, this.f21264c - i10);
            this.f21263b = eArr2;
        }
        this.f21263b[i10] = e10;
        this.f21264c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2410c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e10) {
        b();
        int i10 = this.f21264c;
        E[] eArr = this.f21263b;
        if (i10 == eArr.length) {
            this.f21263b = (E[]) Arrays.copyOf(this.f21263b, android.support.v4.media.session.c.a(eArr.length, 3, 2, 1, 10));
        }
        E[] eArr2 = this.f21263b;
        int i11 = this.f21264c;
        this.f21264c = i11 + 1;
        eArr2[i11] = e10;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void c(int i10) {
        if (i10 < 0 || i10 >= this.f21264c) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.c.e(i10, this.f21264c, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i10) {
        c(i10);
        return this.f21263b[i10];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C2432z.d
    public final C2432z.d m(int i10) {
        if (i10 >= this.f21264c) {
            return new c0(i10 == 0 ? f21261d : Arrays.copyOf(this.f21263b, i10), this.f21264c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2410c, java.util.AbstractList, java.util.List
    public final E remove(int i10) {
        b();
        c(i10);
        E[] eArr = this.f21263b;
        E e10 = eArr[i10];
        int i11 = this.f21264c;
        if (i10 < i11 - 1) {
            System.arraycopy(eArr, i10 + 1, eArr, i10, (i11 - i10) - 1);
        }
        this.f21264c--;
        ((AbstractList) this).modCount++;
        return e10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2410c, java.util.AbstractList, java.util.List
    public final E set(int i10, E e10) {
        b();
        c(i10);
        E[] eArr = this.f21263b;
        E e11 = eArr[i10];
        eArr[i10] = e10;
        ((AbstractList) this).modCount++;
        return e11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f21264c;
    }
}
