package j$.util.stream;

import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.function.DoublePredicate;

/* loaded from: classes2.dex */
public final class u8 extends y8 implements DoubleConsumer, j$.util.w0 {

    /* renamed from: e, reason: collision with root package name */
    public double f12854e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f12855f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u8(j$.util.i1 i1Var, int i6) {
        super(i1Var);
        this.f12855f = i6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u8(j$.util.i1 i1Var, y8 y8Var, int i6) {
        super(i1Var, y8Var);
        this.f12855f = i6;
    }

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return j$.com.android.tools.r8.a.f(this, doubleConsumer);
    }

    @Override // j$.util.stream.y8, j$.util.i1
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        j$.util.c.a(this, consumer);
    }

    @Override // j$.util.i1
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return j$.util.c.h(this, consumer);
    }

    @Override // j$.util.f1
    public final void forEachRemaining(DoubleConsumer doubleConsumer) {
        do {
        } while (tryAdvance(doubleConsumer));
    }

    @Override // java.util.function.DoubleConsumer
    public final void accept(double d6) {
        this.f12897d = (this.f12897d + 1) & 63;
        this.f12854e = d6;
    }

    @Override // j$.util.stream.y8
    public final j$.util.i1 b(j$.util.i1 i1Var) {
        switch (this.f12855f) {
            case 0:
                return new u8((j$.util.w0) i1Var, this, 0);
            default:
                return new u8((j$.util.w0) i1Var, this, 1);
        }
    }

    @Override // j$.util.stream.y8, j$.util.i1
    public /* bridge */ /* synthetic */ j$.util.f1 trySplit() {
        switch (this.f12855f) {
            case 1:
                return trySplit();
            default:
                return super.trySplit();
        }
    }

    @Override // j$.util.stream.y8, j$.util.i1
    public /* bridge */ /* synthetic */ j$.util.i1 trySplit() {
        switch (this.f12855f) {
            case 1:
                return trySplit();
            default:
                return super.trySplit();
        }
    }

    @Override // j$.util.w0
    public final boolean tryAdvance(DoubleConsumer doubleConsumer) {
        switch (this.f12855f) {
            case 0:
                boolean z6 = this.f12896c;
                j$.util.i1 i1Var = this.f12894a;
                if (z6) {
                    this.f12896c = false;
                    boolean tryAdvance = ((j$.util.w0) i1Var).tryAdvance((DoubleConsumer) this);
                    if (tryAdvance && a()) {
                        DoublePredicate doublePredicate = null;
                        doublePredicate.test(this.f12854e);
                        throw null;
                    }
                    if (!tryAdvance) {
                        return tryAdvance;
                    }
                    doubleConsumer.accept(this.f12854e);
                    return tryAdvance;
                }
                return ((j$.util.w0) i1Var).tryAdvance(doubleConsumer);
            default:
                if (this.f12896c && a() && ((j$.util.w0) this.f12894a).tryAdvance((DoubleConsumer) this)) {
                    DoublePredicate doublePredicate2 = null;
                    doublePredicate2.test(this.f12854e);
                    throw null;
                }
                this.f12896c = false;
                return false;
        }
    }

    @Override // j$.util.stream.y8, j$.util.i1
    public j$.util.w0 trySplit() {
        switch (this.f12855f) {
            case 1:
                if (this.f12895b.get()) {
                    return null;
                }
                return (j$.util.w0) super.trySplit();
            default:
                return super.trySplit();
        }
    }

    @Override // j$.util.f1
    public /* bridge */ /* synthetic */ boolean tryAdvance(Object obj) {
        switch (this.f12855f) {
            case 1:
                tryAdvance((DoubleConsumer) obj);
                return false;
            default:
                return tryAdvance((DoubleConsumer) obj);
        }
    }
}
