package j$.util.stream;

import java.util.function.Consumer;
import java.util.function.IntConsumer;
import java.util.function.IntPredicate;

/* loaded from: classes2.dex */
public final class v8 extends y8 implements IntConsumer, j$.util.z0 {

    /* renamed from: e, reason: collision with root package name */
    public int f12865e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f12866f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v8(j$.util.i1 i1Var, int i6) {
        super(i1Var);
        this.f12866f = i6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v8(j$.util.i1 i1Var, y8 y8Var, int i6) {
        super(i1Var, y8Var);
        this.f12866f = i6;
    }

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return j$.com.android.tools.r8.a.g(this, intConsumer);
    }

    @Override // j$.util.stream.y8, j$.util.i1
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        j$.util.c.b(this, consumer);
    }

    @Override // j$.util.i1
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return j$.util.c.i(this, consumer);
    }

    @Override // j$.util.f1
    public final void forEachRemaining(IntConsumer intConsumer) {
        do {
        } while (tryAdvance(intConsumer));
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i6) {
        this.f12897d = (this.f12897d + 1) & 63;
        this.f12865e = i6;
    }

    @Override // j$.util.stream.y8
    public final j$.util.i1 b(j$.util.i1 i1Var) {
        switch (this.f12866f) {
            case 0:
                return new v8((j$.util.z0) i1Var, this, 0);
            default:
                return new v8((j$.util.z0) i1Var, this, 1);
        }
    }

    @Override // j$.util.stream.y8, j$.util.i1
    public /* bridge */ /* synthetic */ j$.util.f1 trySplit() {
        switch (this.f12866f) {
            case 1:
                return trySplit();
            default:
                return super.trySplit();
        }
    }

    @Override // j$.util.stream.y8, j$.util.i1
    public /* bridge */ /* synthetic */ j$.util.i1 trySplit() {
        switch (this.f12866f) {
            case 1:
                return trySplit();
            default:
                return super.trySplit();
        }
    }

    @Override // j$.util.z0
    public final boolean tryAdvance(IntConsumer intConsumer) {
        switch (this.f12866f) {
            case 0:
                boolean z6 = this.f12896c;
                j$.util.i1 i1Var = this.f12894a;
                if (z6) {
                    this.f12896c = false;
                    boolean tryAdvance = ((j$.util.z0) i1Var).tryAdvance((IntConsumer) this);
                    if (tryAdvance && a()) {
                        IntPredicate intPredicate = null;
                        intPredicate.test(this.f12865e);
                        throw null;
                    }
                    if (!tryAdvance) {
                        return tryAdvance;
                    }
                    intConsumer.accept(this.f12865e);
                    return tryAdvance;
                }
                return ((j$.util.z0) i1Var).tryAdvance(intConsumer);
            default:
                if (this.f12896c && a() && ((j$.util.z0) this.f12894a).tryAdvance((IntConsumer) this)) {
                    IntPredicate intPredicate2 = null;
                    intPredicate2.test(this.f12865e);
                    throw null;
                }
                this.f12896c = false;
                return false;
        }
    }

    @Override // j$.util.stream.y8, j$.util.i1
    public j$.util.z0 trySplit() {
        switch (this.f12866f) {
            case 1:
                if (this.f12895b.get()) {
                    return null;
                }
                return (j$.util.z0) super.trySplit();
            default:
                return super.trySplit();
        }
    }

    @Override // j$.util.f1
    public /* bridge */ /* synthetic */ boolean tryAdvance(Object obj) {
        switch (this.f12866f) {
            case 1:
                tryAdvance((IntConsumer) obj);
                return false;
            default:
                return tryAdvance((IntConsumer) obj);
        }
    }
}
