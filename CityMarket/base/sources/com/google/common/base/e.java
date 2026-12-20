package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: compiled from: Equivalence.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class e<T> {

    /* JADX INFO: compiled from: Equivalence.java */
    public static final class a extends e<Object> implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f20523a = new a();

        @Override // com.google.common.base.e
        public final boolean a(Object obj, Object obj2) {
            return obj.equals(obj2);
        }

        @Override // com.google.common.base.e
        public final int b(Object obj) {
            return obj.hashCode();
        }
    }

    /* JADX INFO: compiled from: Equivalence.java */
    public static final class b extends e<Object> implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f20524a = new b();

        @Override // com.google.common.base.e
        public final boolean a(Object obj, Object obj2) {
            return false;
        }

        @Override // com.google.common.base.e
        public final int b(Object obj) {
            return System.identityHashCode(obj);
        }
    }

    public abstract boolean a(T t10, T t11);

    public abstract int b(T t10);

    public final boolean c(T t10, T t11) {
        if (t10 == t11) {
            return true;
        }
        if (t10 == null || t11 == null) {
            return false;
        }
        return a(t10, t11);
    }
}
