package j$.util.stream;

import j$.util.InterfaceC1352v;
import j$.util.Spliterator;
import java.util.ArrayDeque;
import java.util.Deque;

/* loaded from: classes2.dex */
public abstract class B1 implements Spliterator {

    /* renamed from: a, reason: collision with root package name */
    public W0 f10908a;

    /* renamed from: b, reason: collision with root package name */
    public int f10909b;

    /* renamed from: c, reason: collision with root package name */
    public Spliterator f10910c;

    /* renamed from: d, reason: collision with root package name */
    public Spliterator f10911d;

    /* renamed from: e, reason: collision with root package name */
    public Deque f10912e;

    @Override // j$.util.Spliterator
    public final int characteristics() {
        return 64;
    }

    public B1(W0 w02) {
        this.f10908a = w02;
    }

    public final Deque b() {
        ArrayDeque arrayDeque = new ArrayDeque(8);
        int o6 = this.f10908a.o();
        while (true) {
            o6--;
            if (o6 < this.f10909b) {
                return arrayDeque;
            }
            arrayDeque.addFirst(this.f10908a.c(o6));
        }
    }

    public static W0 a(Deque deque) {
        while (true) {
            ArrayDeque arrayDeque = (ArrayDeque) deque;
            W0 w02 = (W0) arrayDeque.pollFirst();
            if (w02 == null) {
                return null;
            }
            if (w02.o() != 0) {
                for (int o6 = w02.o() - 1; o6 >= 0; o6--) {
                    arrayDeque.addFirst(w02.c(o6));
                }
            } else if (w02.count() > 0) {
                return w02;
            }
        }
    }

    public final boolean c() {
        if (this.f10908a == null) {
            return false;
        }
        if (this.f10911d != null) {
            return true;
        }
        Spliterator spliterator = this.f10910c;
        if (spliterator == null) {
            Deque b6 = b();
            this.f10912e = b6;
            W0 a6 = a(b6);
            if (a6 != null) {
                this.f10911d = a6.spliterator();
                return true;
            }
            this.f10908a = null;
            return false;
        }
        this.f10911d = spliterator;
        return true;
    }

    @Override // j$.util.Spliterator
    public final Spliterator trySplit() {
        W0 w02 = this.f10908a;
        if (w02 == null || this.f10911d != null) {
            return null;
        }
        Spliterator spliterator = this.f10910c;
        if (spliterator != null) {
            return spliterator.trySplit();
        }
        if (this.f10909b < w02.o() - 1) {
            W0 w03 = this.f10908a;
            int i6 = this.f10909b;
            this.f10909b = i6 + 1;
            return w03.c(i6).spliterator();
        }
        W0 c6 = this.f10908a.c(this.f10909b);
        this.f10908a = c6;
        if (c6.o() == 0) {
            Spliterator spliterator2 = this.f10908a.spliterator();
            this.f10910c = spliterator2;
            return spliterator2.trySplit();
        }
        W0 w04 = this.f10908a;
        this.f10909b = 1;
        return w04.c(0).spliterator();
    }

    @Override // j$.util.Spliterator
    public final long estimateSize() {
        long j = 0;
        if (this.f10908a == null) {
            return 0L;
        }
        Spliterator spliterator = this.f10910c;
        if (spliterator != null) {
            return spliterator.estimateSize();
        }
        for (int i6 = this.f10909b; i6 < this.f10908a.o(); i6++) {
            j += this.f10908a.c(i6).count();
        }
        return j;
    }

    @Override // j$.util.Spliterator
    public /* bridge */ /* synthetic */ j$.util.E trySplit() {
        return (j$.util.E) trySplit();
    }

    @Override // j$.util.Spliterator
    public /* bridge */ /* synthetic */ j$.util.y trySplit() {
        return (j$.util.y) trySplit();
    }

    @Override // j$.util.Spliterator
    public /* bridge */ /* synthetic */ j$.util.B trySplit() {
        return (j$.util.B) trySplit();
    }

    @Override // j$.util.Spliterator
    public /* bridge */ /* synthetic */ InterfaceC1352v trySplit() {
        return (InterfaceC1352v) trySplit();
    }
}
