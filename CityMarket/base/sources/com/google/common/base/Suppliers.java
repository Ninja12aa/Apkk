package com.google.common.base;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class Suppliers {

    public enum SupplierFunctionImpl implements g {
        INSTANCE;

        @Override // com.google.common.base.g
        public Object apply(A<Object> a10) {
            return a10.get();
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Suppliers.supplierFunction()";
        }
    }

    public static class a<T> implements A<T>, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final A<T> f20509a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile transient boolean f20510b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public transient T f20511c;

        public a(A<T> a10) {
            a10.getClass();
            this.f20509a = a10;
        }

        @Override // com.google.common.base.A
        public final T get() {
            if (!this.f20510b) {
                synchronized (this) {
                    try {
                        if (!this.f20510b) {
                            T t10 = this.f20509a.get();
                            this.f20511c = t10;
                            this.f20510b = true;
                            return t10;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return this.f20511c;
        }

        public final String toString() {
            Object objK;
            if (this.f20510b) {
                String strValueOf = String.valueOf(this.f20511c);
                objK = androidx.camera.camera2.pipe.internal.j.k(strValueOf.length() + 25, "<supplier that returned ", strValueOf, ">");
            } else {
                objK = this.f20509a;
            }
            String strValueOf2 = String.valueOf(objK);
            return androidx.camera.camera2.pipe.internal.j.k(strValueOf2.length() + 19, "Suppliers.memoize(", strValueOf2, ")");
        }
    }

    public static class b<T> implements A<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile A<T> f20512a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile boolean f20513b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public T f20514c;

        public b(A<T> a10) {
            a10.getClass();
            this.f20512a = a10;
        }

        @Override // com.google.common.base.A
        public final T get() {
            if (!this.f20513b) {
                synchronized (this) {
                    try {
                        if (!this.f20513b) {
                            A<T> a10 = this.f20512a;
                            Objects.requireNonNull(a10);
                            T t10 = a10.get();
                            this.f20514c = t10;
                            this.f20513b = true;
                            this.f20512a = null;
                            return t10;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return this.f20514c;
        }

        public final String toString() {
            Object objK = this.f20512a;
            if (objK == null) {
                String strValueOf = String.valueOf(this.f20514c);
                objK = androidx.camera.camera2.pipe.internal.j.k(strValueOf.length() + 25, "<supplier that returned ", strValueOf, ">");
            }
            String strValueOf2 = String.valueOf(objK);
            return androidx.camera.camera2.pipe.internal.j.k(strValueOf2.length() + 19, "Suppliers.memoize(", strValueOf2, ")");
        }
    }

    public static class c<T> implements A<T>, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f20515a;

        public c(T t10) {
            this.f20515a = t10;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof c) {
                return l.a(this.f20515a, ((c) obj).f20515a);
            }
            return false;
        }

        @Override // com.google.common.base.A
        public final T get() {
            return this.f20515a;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{this.f20515a});
        }

        public final String toString() {
            String strValueOf = String.valueOf(this.f20515a);
            return androidx.camera.camera2.pipe.internal.j.k(strValueOf.length() + 22, "Suppliers.ofInstance(", strValueOf, ")");
        }
    }

    private Suppliers() {
    }

    public static <T> A<T> a(A<T> a10) {
        if ((a10 instanceof b) || (a10 instanceof a)) {
            return a10;
        }
        return a10 instanceof Serializable ? new a(a10) : new b(a10);
    }
}
