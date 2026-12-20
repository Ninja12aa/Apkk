package p174kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: LazyField.java */
/* JADX INFO: loaded from: classes3.dex */
public final class k extends l {

    /* JADX INFO: compiled from: LazyField.java */
    public static class b<K> implements Map.Entry<K, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Map.Entry<K, k> f32486a;

        private b(Map.Entry<K, k> entry) {
            this.f32486a = entry;
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.f32486a.getKey();
        }

        @Override // java.util.Map.Entry
        public final Object getValue() {
            k value = this.f32486a.getValue();
            if (value == null) {
                return null;
            }
            return value.a();
        }

        @Override // java.util.Map.Entry
        public final Object setValue(Object obj) {
            if (!(obj instanceof p)) {
                throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
            }
            k value = this.f32486a.getValue();
            p pVar = value.f32488a;
            value.f32488a = (p) obj;
            return pVar;
        }
    }

    /* JADX INFO: compiled from: LazyField.java */
    public static class c<K> implements Iterator<Map.Entry<K, Object>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Iterator<Map.Entry<K, Object>> f32487a;

        public c(Iterator<Map.Entry<K, Object>> it) {
            this.f32487a = it;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f32487a.hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            Map.Entry<K, Object> next = this.f32487a.next();
            return next.getValue() instanceof k ? new b(next) : next;
        }

        @Override // java.util.Iterator
        public final void remove() {
            this.f32487a.remove();
        }
    }

    public final p a() {
        if (this.f32488a == null) {
            synchronized (this) {
                if (this.f32488a == null) {
                    try {
                        this.f32488a = null;
                    } catch (IOException unused) {
                    }
                }
            }
        }
        return this.f32488a;
    }

    public final boolean equals(Object obj) {
        return a().equals(obj);
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        return a().toString();
    }
}
