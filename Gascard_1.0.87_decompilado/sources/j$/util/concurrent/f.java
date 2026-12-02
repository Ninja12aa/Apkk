package j$.util.concurrent;

import j$.util.Spliterator;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final class f extends p implements Spliterator {

    /* renamed from: i, reason: collision with root package name */
    public final ConcurrentHashMap f10834i;
    public long j;

    @Override // j$.util.Spliterator
    public final int characteristics() {
        return 4353;
    }

    public f(l[] lVarArr, int i6, int i7, int i8, long j, ConcurrentHashMap concurrentHashMap) {
        super(lVarArr, i6, i7, i8);
        this.f10834i = concurrentHashMap;
        this.j = j;
    }

    @Override // j$.util.Spliterator
    public final Spliterator trySplit() {
        int i6 = this.f10854f;
        int i7 = this.f10855g;
        int i8 = (i6 + i7) >>> 1;
        if (i8 <= i6) {
            return null;
        }
        l[] lVarArr = this.f10849a;
        this.f10855g = i8;
        long j = this.j >>> 1;
        this.j = j;
        return new f(lVarArr, this.f10856h, i8, i7, j, this.f10834i);
    }

    @Override // j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        consumer.getClass();
        while (true) {
            l a6 = a();
            if (a6 == null) {
                return;
            } else {
                consumer.accept(new k(a6.f10842b, a6.f10843c, this.f10834i));
            }
        }
    }

    @Override // j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        consumer.getClass();
        l a6 = a();
        if (a6 == null) {
            return false;
        }
        consumer.accept(new k(a6.f10842b, a6.f10843c, this.f10834i));
        return true;
    }

    @Override // j$.util.Spliterator
    public final long estimateSize() {
        return this.j;
    }
}
