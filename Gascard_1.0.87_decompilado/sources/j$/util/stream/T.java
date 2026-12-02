package j$.util.stream;

import j$.util.Spliterator;
import java.util.concurrent.CountedCompleter;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class T extends AbstractC1236d {
    public final L j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f11045k;

    public T(L l4, boolean z3, AbstractC1231c abstractC1231c, Spliterator spliterator) {
        super(abstractC1231c, spliterator);
        this.f11045k = z3;
        this.j = l4;
    }

    public T(T t6, Spliterator spliterator) {
        super(t6, spliterator);
        this.f11045k = t6.f11045k;
        this.j = t6.j;
    }

    @Override // j$.util.stream.AbstractC1246f
    public final AbstractC1246f c(Spliterator spliterator) {
        return new T(this, spliterator);
    }

    @Override // j$.util.stream.AbstractC1236d
    public final Object h() {
        return this.j.f10984b;
    }

    @Override // j$.util.stream.AbstractC1246f
    public final Object a() {
        N1 n12 = this.f11160a;
        c4 c4Var = (c4) this.j.f10986d.get();
        n12.M(this.f11161b, c4Var);
        Object obj = c4Var.get();
        if (this.f11045k) {
            if (obj != null) {
                AbstractC1246f abstractC1246f = this;
                while (abstractC1246f != null) {
                    AbstractC1246f abstractC1246f2 = (AbstractC1246f) abstractC1246f.getCompleter();
                    if (abstractC1246f2 != null && abstractC1246f2.f11163d != abstractC1246f) {
                        g();
                        return obj;
                    }
                    abstractC1246f = abstractC1246f2;
                }
                AtomicReference atomicReference = this.f11135h;
                while (!atomicReference.compareAndSet(null, obj) && atomicReference.get() == null) {
                }
                return obj;
            }
        } else if (obj != null) {
            AtomicReference atomicReference2 = this.f11135h;
            while (!atomicReference2.compareAndSet(null, obj) && atomicReference2.get() == null) {
            }
        }
        return null;
    }

    @Override // j$.util.stream.AbstractC1246f, java.util.concurrent.CountedCompleter
    public final void onCompletion(CountedCompleter countedCompleter) {
        if (this.f11045k) {
            T t6 = (T) this.f11163d;
            T t7 = null;
            while (true) {
                if (t6 != t7) {
                    Object i6 = t6.i();
                    if (i6 == null || !this.j.f10985c.test(i6)) {
                        t7 = t6;
                        t6 = (T) this.f11164e;
                    } else {
                        d(i6);
                        AbstractC1246f abstractC1246f = this;
                        while (true) {
                            if (abstractC1246f == null) {
                                AtomicReference atomicReference = this.f11135h;
                                while (!atomicReference.compareAndSet(null, i6) && atomicReference.get() == null) {
                                }
                            } else {
                                AbstractC1246f abstractC1246f2 = (AbstractC1246f) abstractC1246f.getCompleter();
                                if (abstractC1246f2 != null && abstractC1246f2.f11163d != abstractC1246f) {
                                    g();
                                    break;
                                }
                                abstractC1246f = abstractC1246f2;
                            }
                        }
                    }
                } else {
                    break;
                }
            }
        }
        super.onCompletion(countedCompleter);
    }
}
