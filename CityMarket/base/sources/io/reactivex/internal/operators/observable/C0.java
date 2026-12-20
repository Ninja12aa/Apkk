package io.reactivex.internal.operators.observable;

import java.util.List;

/* JADX INFO: compiled from: ObservableInternalHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C0<T, R> implements Ic.n<List<Fc.o<? extends T>>, Fc.o<? extends R>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ic.n<? super Object[], ? extends R> f29259a;

    public C0(Ic.n<? super Object[], ? extends R> nVar) {
        this.f29259a = nVar;
    }

    @Override // Ic.n
    public final Object apply(Object obj) {
        return Fc.k.zipIterable((List) obj, this.f29259a, false, Fc.k.bufferSize());
    }
}
