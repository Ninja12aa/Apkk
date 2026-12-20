package com.google.common.collect;

/* JADX INFO: compiled from: RegularImmutableSet.java */
/* JADX INFO: loaded from: classes.dex */
public final class X<E> extends AbstractC2397v<E> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Object[] f20820i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final X<Object> f20821j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object[] f20822d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f20823e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient Object[] f20824f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient int f20825g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient int f20826h;

    static {
        Object[] objArr = new Object[0];
        f20820i = objArr;
        f20821j = new X<>(objArr, 0, objArr, 0, 0);
    }

    public X(Object[] objArr, int i10, Object[] objArr2, int i11, int i12) {
        this.f20822d = objArr;
        this.f20823e = i10;
        this.f20824f = objArr2;
        this.f20825g = i11;
        this.f20826h = i12;
    }

    @Override // com.google.common.collect.AbstractC2394s
    public final int c(Object[] objArr) {
        Object[] objArr2 = this.f20822d;
        int i10 = this.f20826h;
        System.arraycopy(objArr2, 0, objArr, 0, i10);
        return i10;
    }

    @Override // com.google.common.collect.AbstractC2394s, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f20824f;
            if (objArr.length != 0) {
                int iA = r.a(obj.hashCode());
                while (true) {
                    int i10 = iA & this.f20825g;
                    Object obj2 = objArr[i10];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iA = i10 + 1;
                }
            }
        }
        return false;
    }

    @Override // com.google.common.collect.AbstractC2394s
    public final Object[] d() {
        return this.f20822d;
    }

    @Override // com.google.common.collect.AbstractC2394s
    public final int e() {
        return this.f20826h;
    }

    @Override // com.google.common.collect.AbstractC2394s
    public final int f() {
        return 0;
    }

    @Override // com.google.common.collect.AbstractC2394s
    public final boolean g() {
        return false;
    }

    @Override // com.google.common.collect.AbstractC2397v, com.google.common.collect.AbstractC2394s, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: h */
    public final l0<E> iterator() {
        return b().listIterator(0);
    }

    @Override // com.google.common.collect.AbstractC2397v, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f20823e;
    }

    @Override // com.google.common.collect.AbstractC2397v
    public final AbstractC2395t<E> q() {
        return AbstractC2395t.i(this.f20826h, this.f20822d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f20826h;
    }
}
