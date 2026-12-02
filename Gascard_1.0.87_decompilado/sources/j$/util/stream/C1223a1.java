package j$.util.stream;

import j$.util.Spliterator;
import java.util.Collection;
import java.util.Iterator;
import java.util.function.Consumer;
import java.util.function.IntFunction;

/* renamed from: j$.util.stream.a1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1223a1 implements W0 {

    /* renamed from: a, reason: collision with root package name */
    public final Collection f11105a;

    public C1223a1(Collection collection) {
        this.f11105a = collection;
    }

    @Override // j$.util.stream.W0
    public final Spliterator spliterator() {
        return C1300p3.a(this.f11105a.stream()).spliterator();
    }

    @Override // j$.util.stream.W0
    public final void b(Object[] objArr, int i6) {
        Iterator it = this.f11105a.iterator();
        while (it.hasNext()) {
            objArr[i6] = it.next();
            i6++;
        }
    }

    @Override // j$.util.stream.W0
    public final Object[] d(IntFunction intFunction) {
        Collection collection = this.f11105a;
        return collection.toArray((Object[]) intFunction.apply(collection.size()));
    }

    @Override // j$.util.stream.W0
    public final long count() {
        return this.f11105a.size();
    }

    @Override // j$.util.stream.W0
    public final void forEach(Consumer consumer) {
        this.f11105a.forEach(consumer);
    }

    public final String toString() {
        return String.format("CollectionNode[%d][%s]", Integer.valueOf(this.f11105a.size()), this.f11105a);
    }
}
