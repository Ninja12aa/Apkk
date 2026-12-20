package Qc;

import Kc.e;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MpscLinkedQueue.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a<T> implements e<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference<C0099a<T>> f6338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference<C0099a<T>> f6339b;

    /* JADX INFO: renamed from: Qc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MpscLinkedQueue.java */
    public static final class C0099a<E> extends AtomicReference<C0099a<E>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public E f6340a;

        public C0099a() {
        }

        public C0099a(E e10) {
            this.f6340a = e10;
        }
    }

    public a() {
        AtomicReference<C0099a<T>> atomicReference = new AtomicReference<>();
        this.f6338a = atomicReference;
        AtomicReference<C0099a<T>> atomicReference2 = new AtomicReference<>();
        this.f6339b = atomicReference2;
        C0099a<T> c0099a = new C0099a<>();
        atomicReference2.lazySet(c0099a);
        atomicReference.getAndSet(c0099a);
    }

    @Override // Kc.f
    public final void clear() {
        while (poll() != null && !isEmpty()) {
        }
    }

    @Override // Kc.f
    public final boolean isEmpty() {
        return this.f6339b.get() == this.f6338a.get();
    }

    @Override // Kc.f
    public final boolean offer(T t10) {
        if (t10 == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        C0099a<T> c0099a = new C0099a<>(t10);
        this.f6338a.getAndSet(c0099a).lazySet(c0099a);
        return true;
    }

    @Override // Kc.f
    public final T poll() {
        C0099a<T> c0099a;
        AtomicReference<C0099a<T>> atomicReference = this.f6339b;
        C0099a<T> c0099a2 = atomicReference.get();
        C0099a<T> c0099a3 = (C0099a) c0099a2.get();
        if (c0099a3 != null) {
            T t10 = c0099a3.f6340a;
            c0099a3.f6340a = null;
            atomicReference.lazySet(c0099a3);
            return t10;
        }
        if (c0099a2 == this.f6338a.get()) {
            return null;
        }
        do {
            c0099a = (C0099a) c0099a2.get();
        } while (c0099a == null);
        T t11 = c0099a.f6340a;
        c0099a.f6340a = null;
        atomicReference.lazySet(c0099a);
        return t11;
    }
}
