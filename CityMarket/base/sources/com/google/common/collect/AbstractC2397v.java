package com.google.common.collect;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: renamed from: com.google.common.collect.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ImmutableSet.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2397v<E> extends AbstractC2394s<E> implements Set<E> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f20891c = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient AbstractC2395t<E> f20892b;

    /* JADX INFO: renamed from: com.google.common.collect.v$a */
    /* JADX INFO: compiled from: ImmutableSet.java */
    public static class a<E> extends AbstractC2394s.a<E> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Object[] f20893d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f20894e;

        public a() {
            super(4);
        }

        public a(int i10) {
            super(i10);
            this.f20893d = new Object[AbstractC2397v.i(i10)];
        }

        public a<E> d(E e10) {
            e10.getClass();
            if (this.f20893d != null) {
                int i10 = AbstractC2397v.i(this.f20874b);
                Object[] objArr = this.f20893d;
                if (i10 <= objArr.length) {
                    Objects.requireNonNull(objArr);
                    int length = this.f20893d.length - 1;
                    int iHashCode = e10.hashCode();
                    int iA = r.a(iHashCode);
                    while (true) {
                        int i11 = iA & length;
                        Object[] objArr2 = this.f20893d;
                        Object obj = objArr2[i11];
                        if (obj == null) {
                            objArr2[i11] = e10;
                            this.f20894e += iHashCode;
                            super.b(e10);
                            break;
                        }
                        if (obj.equals(e10)) {
                            break;
                        }
                        iA = i11 + 1;
                    }
                    return this;
                }
            }
            this.f20893d = null;
            super.b(e10);
            return this;
        }

        public AbstractC2397v<E> e() {
            AbstractC2397v<E> abstractC2397vP;
            int i10 = this.f20874b;
            if (i10 == 0) {
                int i11 = AbstractC2397v.f20891c;
                return X.f20821j;
            }
            if (i10 == 1) {
                Object obj = this.f20873a[0];
                Objects.requireNonNull(obj);
                int i12 = AbstractC2397v.f20891c;
                return new c0(obj);
            }
            if (this.f20893d == null || AbstractC2397v.i(i10) != this.f20893d.length) {
                abstractC2397vP = AbstractC2397v.p(this.f20874b, this.f20873a);
                this.f20874b = abstractC2397vP.size();
            } else {
                int i13 = this.f20874b;
                Object[] objArrCopyOf = this.f20873a;
                int length = objArrCopyOf.length;
                if (i13 < (length >> 1) + (length >> 2)) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, i13);
                }
                int i14 = this.f20894e;
                Object[] objArr = this.f20893d;
                abstractC2397vP = new X<>(objArrCopyOf, i14, objArr, objArr.length - 1, this.f20874b);
            }
            this.f20875c = true;
            this.f20893d = null;
            return abstractC2397vP;
        }
    }

    public static int i(int i10) {
        int iMax = Math.max(i10, 2);
        if (iMax >= 751619276) {
            com.google.common.base.o.d("collection too large", iMax < 1073741824);
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    public static <E> AbstractC2397v<E> p(int i10, Object... objArr) {
        if (i10 == 0) {
            return X.f20821j;
        }
        if (i10 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new c0(obj);
        }
        int i11 = i(i10);
        Object[] objArr2 = new Object[i11];
        int i12 = i11 - 1;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < i10; i15++) {
            Object obj2 = objArr[i15];
            if (obj2 == null) {
                StringBuilder sb2 = new StringBuilder(20);
                sb2.append("at index ");
                sb2.append(i15);
                throw new NullPointerException(sb2.toString());
            }
            int iHashCode = obj2.hashCode();
            int iA = r.a(iHashCode);
            while (true) {
                int i16 = iA & i12;
                Object obj3 = objArr2[i16];
                if (obj3 == null) {
                    objArr[i14] = obj2;
                    objArr2[i16] = obj2;
                    i13 += iHashCode;
                    i14++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                iA++;
            }
        }
        Arrays.fill(objArr, i14, i10, (Object) null);
        if (i14 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new c0(obj4);
        }
        if (i(i14) < i11 / 2) {
            return p(i14, objArr);
        }
        int length = objArr.length;
        if (i14 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i14);
        }
        return new X(objArr, i13, objArr2, i12, i14);
    }

    @SafeVarargs
    public static AbstractC2397v s(String str, String str2, String str3, String str4, String str5, String str6, Object... objArr) {
        com.google.common.base.o.d("the total number of elements must fit in an int", objArr.length <= 2147483641);
        int length = objArr.length + 6;
        Object[] objArr2 = new Object[length];
        objArr2[0] = str;
        objArr2[1] = str2;
        objArr2[2] = str3;
        objArr2[3] = str4;
        objArr2[4] = str5;
        objArr2[5] = str6;
        System.arraycopy(objArr, 0, objArr2, 6, objArr.length);
        return p(length, objArr2);
    }

    @Override // com.google.common.collect.AbstractC2394s
    public AbstractC2395t<E> b() {
        AbstractC2395t<E> abstractC2395t = this.f20892b;
        if (abstractC2395t != null) {
            return abstractC2395t;
        }
        AbstractC2395t<E> abstractC2395tQ = q();
        this.f20892b = abstractC2395tQ;
        return abstractC2395tQ;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof AbstractC2397v) && (this instanceof X)) {
            AbstractC2397v abstractC2397v = (AbstractC2397v) obj;
            abstractC2397v.getClass();
            if ((abstractC2397v instanceof X) && hashCode() != obj.hashCode()) {
                return false;
            }
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size() && containsAll(set)) {
                    return true;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        Iterator<E> it = iterator();
        int i10 = 0;
        while (it.hasNext()) {
            E next = it.next();
            i10 = ~(~(i10 + (next != null ? next.hashCode() : 0)));
        }
        return i10;
    }

    @Override // com.google.common.collect.AbstractC2394s, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }

    public AbstractC2395t<E> q() {
        Object[] array = toArray(AbstractC2394s.f20872a);
        AbstractC2395t.b bVar = AbstractC2395t.f20876b;
        return AbstractC2395t.i(array.length, array);
    }
}
