package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: LazyField.java */
/* JADX INFO: loaded from: classes.dex */
public class B extends C {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Q f14605e;

    /* JADX INFO: compiled from: LazyField.java */
    public static class b<K> implements Map.Entry<K, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Map.Entry<K, B> f14606a;

        private b(Map.Entry<K, B> entry) {
            this.f14606a = entry;
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.f14606a.getKey();
        }

        @Override // java.util.Map.Entry
        public final Object getValue() {
            B value = this.f14606a.getValue();
            if (value == null) {
                return null;
            }
            return value.a(value.f14605e);
        }

        @Override // java.util.Map.Entry
        public final Object setValue(Object obj) {
            if (!(obj instanceof Q)) {
                throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
            }
            B value = this.f14606a.getValue();
            Q q10 = value.f14610c;
            value.f14608a = null;
            value.f14611d = null;
            value.f14610c = (Q) obj;
            return q10;
        }
    }

    /* JADX INFO: compiled from: LazyField.java */
    public static class c<K> implements Iterator<Map.Entry<K, Object>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Iterator<Map.Entry<K, Object>> f14607a;

        public c(Iterator<Map.Entry<K, Object>> it) {
            this.f14607a = it;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f14607a.hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            Map.Entry<K, Object> next = this.f14607a.next();
            return next.getValue() instanceof B ? new b(next) : next;
        }

        @Override // java.util.Iterator
        public final void remove() {
            this.f14607a.remove();
        }
    }

    public B(Q q10, C1455q c1455q, AbstractC1447i abstractC1447i) {
        super(c1455q, abstractC1447i);
        this.f14605e = q10;
    }

    @Override // androidx.datastore.preferences.protobuf.C
    public final boolean equals(Object obj) {
        return a(this.f14605e).equals(obj);
    }

    @Override // androidx.datastore.preferences.protobuf.C
    public final int hashCode() {
        return a(this.f14605e).hashCode();
    }

    public final String toString() {
        return a(this.f14605e).toString();
    }
}
