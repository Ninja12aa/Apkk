package j$.util.stream;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.Comparator;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final class i7 implements j$.util.i1, Consumer {

    /* renamed from: d, reason: collision with root package name */
    public static final Object f12662d = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final j$.util.i1 f12663a;

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f12664b;

    /* renamed from: c, reason: collision with root package name */
    public Object f12665c;

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return j$.com.android.tools.r8.a.e(this, consumer);
    }

    @Override // j$.util.i1
    public final /* synthetic */ long getExactSizeIfKnown() {
        return j$.util.c.d(this);
    }

    @Override // j$.util.i1
    public final /* synthetic */ boolean hasCharacteristics(int i6) {
        return j$.util.c.e(this, i6);
    }

    public i7(j$.util.i1 i1Var, ConcurrentHashMap concurrentHashMap) {
        this.f12663a = i1Var;
        this.f12664b = concurrentHashMap;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void n(Object obj) {
        this.f12665c = obj;
    }

    @Override // j$.util.i1
    public final boolean tryAdvance(Consumer consumer) {
        while (this.f12663a.tryAdvance(this)) {
            Object obj = this.f12665c;
            if (obj == null) {
                obj = f12662d;
            }
            if (this.f12664b.putIfAbsent(obj, Boolean.TRUE) == null) {
                consumer.n(this.f12665c);
                this.f12665c = null;
                return true;
            }
        }
        return false;
    }

    @Override // j$.util.i1
    public final void forEachRemaining(Consumer consumer) {
        this.f12663a.forEachRemaining(new j$.util.concurrent.t(8, this, consumer));
    }

    @Override // j$.util.i1
    public final j$.util.i1 trySplit() {
        j$.util.i1 trySplit = this.f12663a.trySplit();
        if (trySplit != null) {
            return new i7(trySplit, this.f12664b);
        }
        return null;
    }

    @Override // j$.util.i1
    public final long estimateSize() {
        return this.f12663a.estimateSize();
    }

    @Override // j$.util.i1
    public final int characteristics() {
        return (this.f12663a.characteristics() & (-16469)) | 1;
    }

    @Override // j$.util.i1
    public final Comparator getComparator() {
        return this.f12663a.getComparator();
    }
}
