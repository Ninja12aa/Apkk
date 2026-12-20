package com.google.common.collect;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: renamed from: com.google.common.collect.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: GeneralRange.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2393q<T> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Comparator<? super T> f20865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f20866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final T f20867c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BoundType f20868d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f20869e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final T f20870f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final BoundType f20871g;

    /* JADX WARN: Multi-variable type inference failed */
    private C2393q(Comparator<? super T> comparator, boolean z10, T t10, BoundType boundType, boolean z11, T t11, BoundType boundType2) {
        comparator.getClass();
        this.f20865a = comparator;
        this.f20866b = z10;
        this.f20869e = z11;
        this.f20867c = t10;
        boundType.getClass();
        this.f20868d = boundType;
        this.f20870f = t11;
        boundType2.getClass();
        this.f20871g = boundType2;
        if (z10) {
            comparator.compare(t10, t10);
        }
        if (z11) {
            comparator.compare(t11, t11);
        }
        if (z10 && z11) {
            int iCompare = comparator.compare(t10, t11);
            com.google.common.base.o.f(iCompare <= 0, "lowerEndpoint (%s) > upperEndpoint (%s)", t10, t11);
            if (iCompare == 0) {
                BoundType boundType3 = BoundType.OPEN;
                com.google.common.base.o.e((boundType == boundType3 && boundType2 == boundType3) ? false : true);
            }
        }
    }

    public static <T> C2393q<T> a(Comparator<? super T> comparator) {
        BoundType boundType = BoundType.OPEN;
        return new C2393q<>(comparator, false, null, boundType, false, null, boundType);
    }

    public static <T> C2393q<T> c(Comparator<? super T> comparator, T t10, BoundType boundType) {
        return new C2393q<>(comparator, true, t10, boundType, false, null, BoundType.OPEN);
    }

    public static <T> C2393q<T> g(Comparator<? super T> comparator, T t10, BoundType boundType) {
        return new C2393q<>(comparator, false, null, BoundType.OPEN, true, t10, boundType);
    }

    public final boolean b(T t10) {
        return (f(t10) || e(t10)) ? false : true;
    }

    public final C2393q<T> d(C2393q<T> c2393q) {
        boolean z10;
        int iCompare;
        boolean z11;
        Object obj;
        int iCompare2;
        BoundType boundType;
        Object obj2;
        BoundType boundType2;
        int iCompare3;
        BoundType boundType3;
        Comparator<? super T> comparator = this.f20865a;
        com.google.common.base.o.e(comparator.equals(c2393q.f20865a));
        boolean z12 = c2393q.f20866b;
        BoundType boundType4 = c2393q.f20868d;
        Object obj3 = c2393q.f20867c;
        boolean z13 = this.f20866b;
        if (z13) {
            Object obj4 = this.f20867c;
            if (!z12 || ((iCompare = comparator.compare(obj4, obj3)) >= 0 && !(iCompare == 0 && boundType4 == BoundType.OPEN))) {
                boundType4 = this.f20868d;
                z10 = z13;
                obj3 = obj4;
            } else {
                z10 = z13;
            }
        } else {
            z10 = z12;
        }
        boolean z14 = c2393q.f20869e;
        BoundType boundType5 = c2393q.f20871g;
        Object obj5 = c2393q.f20870f;
        boolean z15 = this.f20869e;
        if (z15) {
            Object obj6 = this.f20870f;
            if (!z14 || ((iCompare2 = comparator.compare(obj6, obj5)) <= 0 && !(iCompare2 == 0 && boundType5 == BoundType.OPEN))) {
                boundType5 = this.f20871g;
                z11 = z15;
                obj = obj6;
            } else {
                obj = obj5;
                z11 = z15;
            }
        } else {
            obj = obj5;
            z11 = z14;
        }
        if (z10 && z11 && ((iCompare3 = comparator.compare(obj3, obj)) > 0 || (iCompare3 == 0 && boundType4 == (boundType3 = BoundType.OPEN) && boundType5 == boundType3))) {
            boundType = BoundType.OPEN;
            boundType2 = BoundType.CLOSED;
            obj2 = obj;
        } else {
            boundType = boundType4;
            obj2 = obj3;
            boundType2 = boundType5;
        }
        return new C2393q<>(this.f20865a, z10, obj2, boundType, z11, obj, boundType2);
    }

    public final boolean e(T t10) {
        if (!this.f20869e) {
            return false;
        }
        int iCompare = this.f20865a.compare(t10, this.f20870f);
        return ((iCompare == 0) & (this.f20871g == BoundType.OPEN)) | (iCompare > 0);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2393q)) {
            return false;
        }
        C2393q c2393q = (C2393q) obj;
        return this.f20865a.equals(c2393q.f20865a) && this.f20866b == c2393q.f20866b && this.f20869e == c2393q.f20869e && this.f20868d.equals(c2393q.f20868d) && this.f20871g.equals(c2393q.f20871g) && com.google.common.base.l.a(this.f20867c, c2393q.f20867c) && com.google.common.base.l.a(this.f20870f, c2393q.f20870f);
    }

    public final boolean f(T t10) {
        if (!this.f20866b) {
            return false;
        }
        int iCompare = this.f20865a.compare(t10, this.f20867c);
        return ((iCompare == 0) & (this.f20868d == BoundType.OPEN)) | (iCompare < 0);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f20865a, this.f20867c, this.f20868d, this.f20870f, this.f20871g});
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f20865a);
        BoundType boundType = BoundType.CLOSED;
        char c10 = this.f20868d == boundType ? '[' : '(';
        String strValueOf2 = String.valueOf(this.f20866b ? this.f20867c : "-∞");
        String strValueOf3 = String.valueOf(this.f20869e ? this.f20870f : "∞");
        char c11 = this.f20871g == boundType ? ']' : ')';
        StringBuilder sb2 = new StringBuilder(strValueOf3.length() + strValueOf2.length() + strValueOf.length() + 4);
        sb2.append(strValueOf);
        sb2.append(":");
        sb2.append(c10);
        sb2.append(strValueOf2);
        sb2.append(',');
        sb2.append(strValueOf3);
        sb2.append(c11);
        return sb2.toString();
    }
}
