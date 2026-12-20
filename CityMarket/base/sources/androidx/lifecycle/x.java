package androidx.lifecycle;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MediatorLiveData.java */
/* JADX INFO: loaded from: classes.dex */
public class x<T> extends z<T> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p285s.b<AbstractC1499w<?>, a<?>> f15346l;

    /* JADX INFO: compiled from: MediatorLiveData.java */
    public static class a<V> implements A<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AbstractC1499w<V> f15347a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final A<? super V> f15348b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f15349c = -1;

        public a(AbstractC1499w<V> abstractC1499w, A<? super V> a10) {
            this.f15347a = abstractC1499w;
            this.f15348b = a10;
        }

        @Override // androidx.lifecycle.A
        public final void a(V v10) {
            int i10 = this.f15349c;
            int i11 = this.f15347a.f15335g;
            if (i10 != i11) {
                this.f15349c = i11;
                this.f15348b.a(v10);
            }
        }
    }

    public x() {
        this.f15346l = new p285s.b<>();
    }

    public x(T t10) {
        super(t10);
        this.f15346l = new p285s.b<>();
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // androidx.lifecycle.AbstractC1499w
    public final void g() {
        Iterator<Map.Entry<AbstractC1499w<?>, a<?>>> it = this.f15346l.iterator();
        while (true) {
            s.b.e eVar = (s.b.e) it;
            if (!eVar.hasNext()) {
                return;
            }
            a aVar = (a) ((Map.Entry) eVar.next()).getValue();
            aVar.f15347a.f(aVar);
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // androidx.lifecycle.AbstractC1499w
    public final void h() {
        Iterator<Map.Entry<AbstractC1499w<?>, a<?>>> it = this.f15346l.iterator();
        while (true) {
            s.b.e eVar = (s.b.e) it;
            if (!eVar.hasNext()) {
                return;
            }
            a aVar = (a) ((Map.Entry) eVar.next()).getValue();
            aVar.f15347a.i(aVar);
        }
    }
}
