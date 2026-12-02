package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.LongConsumer;
import java.util.function.LongPredicate;

/* loaded from: classes2.dex */
public final class v4 extends x4 implements LongConsumer, j$.util.B {

    /* renamed from: f, reason: collision with root package name */
    public final LongPredicate f11307f;

    /* renamed from: g, reason: collision with root package name */
    public long f11308g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f11309h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v4(j$.util.B b6, LongPredicate longPredicate, int i6) {
        super((Spliterator) b6, false);
        this.f11309h = i6;
        this.f11307f = longPredicate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v4(j$.util.B b6, v4 v4Var, int i6) {
        super(b6, v4Var);
        this.f11309h = i6;
        this.f11307f = v4Var.f11307f;
    }

    @Override // java.util.function.LongConsumer
    public final void accept(long j) {
        this.f11333e = (this.f11333e + 1) & 63;
        this.f11308g = j;
    }

    @Override // j$.util.stream.x4
    public final Spliterator b(Spliterator spliterator) {
        switch (this.f11309h) {
            case 0:
                return new v4((j$.util.B) spliterator, this, 0);
            default:
                return new v4((j$.util.B) spliterator, this, 1);
        }
    }

    @Override // j$.util.stream.x4, j$.util.Spliterator
    public /* bridge */ /* synthetic */ j$.util.E trySplit() {
        switch (this.f11309h) {
            case 1:
                return trySplit();
            default:
                return super.trySplit();
        }
    }

    @Override // j$.util.stream.x4, j$.util.Spliterator
    public /* bridge */ /* synthetic */ Spliterator trySplit() {
        switch (this.f11309h) {
            case 1:
                return trySplit();
            default:
                return super.trySplit();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x005e, code lost:
    
        if (r0 == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0060, code lost:
    
        r7.f11331c.set(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0065, code lost:
    
        r8.accept(r7.f11308g);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:?, code lost:
    
        return r2;
     */
    @Override // j$.util.E
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean tryAdvance(LongConsumer longConsumer) {
        boolean tryAdvance;
        boolean z3;
        switch (this.f11309h) {
            case 0:
                boolean z4 = this.f11332d;
                Spliterator spliterator = this.f11329a;
                if (z4) {
                    boolean z6 = false;
                    this.f11332d = false;
                    while (true) {
                        tryAdvance = ((j$.util.B) spliterator).tryAdvance((LongConsumer) this);
                        if (tryAdvance && a() && this.f11307f.test(this.f11308g)) {
                            z6 = true;
                        }
                    }
                    return tryAdvance;
                }
                return ((j$.util.B) spliterator).tryAdvance(longConsumer);
            default:
                if (this.f11332d && a() && ((j$.util.B) this.f11329a).tryAdvance((LongConsumer) this)) {
                    z3 = this.f11307f.test(this.f11308g);
                    if (z3) {
                        longConsumer.accept(this.f11308g);
                        return true;
                    }
                } else {
                    z3 = true;
                }
                this.f11332d = false;
                if (!z3) {
                    this.f11331c.set(true);
                }
                return false;
        }
    }

    @Override // j$.util.stream.x4, j$.util.Spliterator
    public j$.util.B trySplit() {
        switch (this.f11309h) {
            case 1:
                if (this.f11331c.get()) {
                    return null;
                }
                return (j$.util.B) super.trySplit();
            default:
                return super.trySplit();
        }
    }
}
