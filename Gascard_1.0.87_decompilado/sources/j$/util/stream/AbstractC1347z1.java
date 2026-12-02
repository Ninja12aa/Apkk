package j$.util.stream;

import j$.util.Spliterator;
import java.util.Deque;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.LongConsumer;

/* renamed from: j$.util.stream.z1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC1347z1 extends B1 implements j$.util.E {
    @Override // j$.util.E
    public final boolean tryAdvance(Object obj) {
        V0 v02;
        if (!c()) {
            return false;
        }
        boolean tryAdvance = ((j$.util.E) this.f10911d).tryAdvance(obj);
        if (!tryAdvance) {
            if (this.f10910c == null && (v02 = (V0) B1.a(this.f10912e)) != null) {
                j$.util.E spliterator = v02.spliterator();
                this.f10911d = spliterator;
                return spliterator.tryAdvance(obj);
            }
            this.f10908a = null;
        }
        return tryAdvance;
    }

    @Override // j$.util.E
    public final void forEachRemaining(Object obj) {
        if (this.f10908a == null) {
            return;
        }
        if (this.f10911d == null) {
            Spliterator spliterator = this.f10910c;
            if (spliterator == null) {
                Deque b6 = b();
                while (true) {
                    V0 v02 = (V0) B1.a(b6);
                    if (v02 != null) {
                        v02.j(obj);
                    } else {
                        this.f10908a = null;
                        return;
                    }
                }
            } else {
                ((j$.util.E) spliterator).forEachRemaining(obj);
                return;
            }
        }
        do {
        } while (tryAdvance(obj));
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(IntConsumer intConsumer) {
        forEachRemaining((Object) intConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(IntConsumer intConsumer) {
        return tryAdvance((Object) intConsumer);
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(LongConsumer longConsumer) {
        forEachRemaining((Object) longConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(LongConsumer longConsumer) {
        return tryAdvance((Object) longConsumer);
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(DoubleConsumer doubleConsumer) {
        forEachRemaining((Object) doubleConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(DoubleConsumer doubleConsumer) {
        return tryAdvance((Object) doubleConsumer);
    }
}
