package j$.util.stream;

import java.util.Collection;
import java.util.Iterator;
import java.util.function.Consumer;
import java.util.function.IntFunction;

/* loaded from: classes2.dex */
public final class j2 implements e2 {

    /* renamed from: a, reason: collision with root package name */
    public final Collection f12675a;

    @Override // j$.util.stream.e2
    public final /* synthetic */ e2 j(long j6, long j7, IntFunction intFunction) {
        return u3.W(this, j6, j7, intFunction);
    }

    @Override // j$.util.stream.e2
    public final /* synthetic */ int o() {
        return 0;
    }

    @Override // j$.util.stream.e2
    public final e2 a(int i6) {
        throw new IndexOutOfBoundsException();
    }

    public j2(Collection collection) {
        this.f12675a = collection;
    }

    @Override // j$.util.stream.e2
    public final j$.util.i1 spliterator() {
        return j$.util.c.A(this.f12675a).spliterator();
    }

    @Override // j$.util.stream.e2
    public final void k(Object[] objArr, int i6) {
        Iterator it = this.f12675a.iterator();
        while (it.hasNext()) {
            objArr[i6] = it.next();
            i6++;
        }
    }

    @Override // j$.util.stream.e2
    public final Object[] m(IntFunction intFunction) {
        Collection collection = this.f12675a;
        return collection.toArray((Object[]) intFunction.apply(collection.size()));
    }

    @Override // j$.util.stream.e2
    public final long count() {
        return this.f12675a.size();
    }

    @Override // j$.util.stream.e2
    public final void forEach(Consumer consumer) {
        j$.util.c.s(this.f12675a, consumer);
    }

    public final String toString() {
        return String.format("CollectionNode[%d][%s]", Integer.valueOf(this.f12675a.size()), this.f12675a);
    }
}
