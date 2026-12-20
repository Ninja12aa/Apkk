package com.google.crypto.tink.shaded.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: LazyField.java */
/* JADX INFO: loaded from: classes.dex */
public class B extends C {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Q f21162e;

    /* JADX INFO: compiled from: LazyField.java */
    public static class a<K> implements Map.Entry<K, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Map.Entry<K, B> f21163a;

        private a(Map.Entry<K, B> entry) {
            this.f21163a = entry;
        }

        public /* synthetic */ a(Map.Entry entry, int i10) {
            this(entry);
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.f21163a.getKey();
        }

        @Override // java.util.Map.Entry
        public final Object getValue() {
            B value = this.f21163a.getValue();
            if (value == null) {
                return null;
            }
            return value.a(value.f21162e);
        }

        @Override // java.util.Map.Entry
        public final Object setValue(Object obj) {
            if (!(obj instanceof Q)) {
                throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
            }
            B value = this.f21163a.getValue();
            Q q10 = value.f21167c;
            value.f21165a = null;
            value.f21168d = null;
            value.f21167c = (Q) obj;
            return q10;
        }
    }

    /* JADX INFO: compiled from: LazyField.java */
    public static class b<K> implements Iterator<Map.Entry<K, Object>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Iterator<Map.Entry<K, Object>> f21164a;

        public b(Iterator<Map.Entry<K, Object>> it) {
            this.f21164a = it;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f21164a.hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            Map.Entry<K, Object> next = this.f21164a.next();
            return next.getValue() instanceof B ? new a(next, 0) : next;
        }

        @Override // java.util.Iterator
        public final void remove() {
            this.f21164a.remove();
        }
    }

    public B(Q q10, C2424q c2424q, AbstractC2416i abstractC2416i) {
        super(c2424q, abstractC2416i);
        this.f21162e = q10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C
    public final boolean equals(Object obj) {
        return a(this.f21162e).equals(obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C
    public final int hashCode() {
        return a(this.f21162e).hashCode();
    }

    public final String toString() {
        return a(this.f21162e).toString();
    }
}
