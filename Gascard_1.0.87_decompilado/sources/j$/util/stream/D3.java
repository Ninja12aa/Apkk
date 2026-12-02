package j$.util.stream;

import j$.util.Spliterator;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Comparator;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final class D3 implements Spliterator, Consumer {

    /* renamed from: d, reason: collision with root package name */
    public static final Object f10926d = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final Spliterator f10927a;

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f10928b;

    /* renamed from: c, reason: collision with root package name */
    public Object f10929c;

    public D3(Spliterator spliterator, ConcurrentHashMap concurrentHashMap) {
        this.f10927a = spliterator;
        this.f10928b = concurrentHashMap;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f10929c = obj;
    }

    @Override // j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        while (this.f10927a.tryAdvance(this)) {
            ConcurrentHashMap concurrentHashMap = this.f10928b;
            Object obj = this.f10929c;
            if (obj == null) {
                obj = f10926d;
            }
            if (concurrentHashMap.putIfAbsent(obj, Boolean.TRUE) == null) {
                consumer.accept(this.f10929c);
                this.f10929c = null;
                return true;
            }
        }
        return false;
    }

    @Override // j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        this.f10927a.forEachRemaining(new C1286n(2, this, consumer));
    }

    @Override // j$.util.Spliterator
    public final Spliterator trySplit() {
        Spliterator trySplit = this.f10927a.trySplit();
        if (trySplit != null) {
            return new D3(trySplit, this.f10928b);
        }
        return null;
    }

    @Override // j$.util.Spliterator
    public final long estimateSize() {
        return this.f10927a.estimateSize();
    }

    @Override // j$.util.Spliterator
    public final int characteristics() {
        return (this.f10927a.characteristics() & (-16469)) | 1;
    }

    @Override // j$.util.Spliterator
    public final Comparator getComparator() {
        return this.f10927a.getComparator();
    }
}
