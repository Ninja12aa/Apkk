package j$.util.stream;

import java.util.function.Consumer;
import java.util.function.LongConsumer;
import java.util.function.LongPredicate;

/* loaded from: classes2.dex */
public final class w8 extends y8 implements LongConsumer, j$.util.c1 {

    /* renamed from: e, reason: collision with root package name */
    public long f12874e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f12875f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w8(j$.util.i1 i1Var, int i6) {
        super(i1Var);
        this.f12875f = i6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w8(j$.util.i1 i1Var, y8 y8Var, int i6) {
        super(i1Var, y8Var);
        this.f12875f = i6;
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return j$.com.android.tools.r8.a.h(this, longConsumer);
    }

    @Override // j$.util.stream.y8, j$.util.i1
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        j$.util.c.c(this, consumer);
    }

    @Override // j$.util.i1
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return j$.util.c.j(this, consumer);
    }

    @Override // j$.util.f1
    public final void forEachRemaining(LongConsumer longConsumer) {
        do {
        } while (tryAdvance(longConsumer));
    }

    @Override // java.util.function.LongConsumer
    public final void accept(long j6) {
        this.f12897d = (this.f12897d + 1) & 63;
        this.f12874e = j6;
    }

    @Override // j$.util.stream.y8
    public final j$.util.i1 b(j$.util.i1 i1Var) {
        switch (this.f12875f) {
            case 0:
                return new w8((j$.util.c1) i1Var, this, 0);
            default:
                return new w8((j$.util.c1) i1Var, this, 1);
        }
    }

    @Override // j$.util.stream.y8, j$.util.i1
    public /* bridge */ /* synthetic */ j$.util.f1 trySplit() {
        switch (this.f12875f) {
            case 1:
                return trySplit();
            default:
                return super.trySplit();
        }
    }

    @Override // j$.util.stream.y8, j$.util.i1
    public /* bridge */ /* synthetic */ j$.util.i1 trySplit() {
        switch (this.f12875f) {
            case 1:
                return trySplit();
            default:
                return super.trySplit();
        }
    }

    @Override // j$.util.c1
    public final boolean tryAdvance(LongConsumer longConsumer) {
        switch (this.f12875f) {
            case 0:
                boolean z6 = this.f12896c;
                j$.util.i1 i1Var = this.f12894a;
                if (z6) {
                    this.f12896c = false;
                    boolean tryAdvance = ((j$.util.c1) i1Var).tryAdvance((LongConsumer) this);
                    if (tryAdvance && a()) {
                        LongPredicate longPredicate = null;
                        longPredicate.test(this.f12874e);
                        throw null;
                    }
                    if (!tryAdvance) {
                        return tryAdvance;
                    }
                    longConsumer.accept(this.f12874e);
                    return tryAdvance;
                }
                return ((j$.util.c1) i1Var).tryAdvance(longConsumer);
            default:
                if (this.f12896c && a() && ((j$.util.c1) this.f12894a).tryAdvance((LongConsumer) this)) {
                    LongPredicate longPredicate2 = null;
                    longPredicate2.test(this.f12874e);
                    throw null;
                }
                this.f12896c = false;
                return false;
        }
    }

    @Override // j$.util.stream.y8, j$.util.i1
    public j$.util.c1 trySplit() {
        switch (this.f12875f) {
            case 1:
                if (this.f12895b.get()) {
                    return null;
                }
                return (j$.util.c1) super.trySplit();
            default:
                return super.trySplit();
        }
    }

    @Override // j$.util.f1
    public /* bridge */ /* synthetic */ boolean tryAdvance(Object obj) {
        switch (this.f12875f) {
            case 1:
                tryAdvance((LongConsumer) obj);
                return false;
            default:
                return tryAdvance((LongConsumer) obj);
        }
    }
}
