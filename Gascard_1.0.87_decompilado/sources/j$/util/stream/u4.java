package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.IntConsumer;
import java.util.function.IntPredicate;

/* loaded from: classes2.dex */
public final class u4 extends x4 implements IntConsumer, j$.util.y {

    /* renamed from: f, reason: collision with root package name */
    public final IntPredicate f11303f;

    /* renamed from: g, reason: collision with root package name */
    public int f11304g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f11305h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u4(j$.util.y yVar, boolean z3, IntPredicate intPredicate, int i6) {
        super(yVar, z3);
        this.f11305h = i6;
        this.f11303f = intPredicate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u4(j$.util.y yVar, u4 u4Var, int i6) {
        super(yVar, u4Var);
        this.f11305h = i6;
        this.f11303f = u4Var.f11303f;
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i6) {
        this.f11333e = (this.f11333e + 1) & 63;
        this.f11304g = i6;
    }

    @Override // j$.util.stream.x4
    public final Spliterator b(Spliterator spliterator) {
        switch (this.f11305h) {
            case 0:
                return new u4((j$.util.y) spliterator, this, 0);
            default:
                return new u4((j$.util.y) spliterator, this, 1);
        }
    }

    @Override // j$.util.stream.x4, j$.util.Spliterator
    public /* bridge */ /* synthetic */ j$.util.E trySplit() {
        switch (this.f11305h) {
            case 1:
                return trySplit();
            default:
                return super.trySplit();
        }
    }

    @Override // j$.util.stream.x4, j$.util.Spliterator
    public /* bridge */ /* synthetic */ Spliterator trySplit() {
        switch (this.f11305h) {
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
    
        r6.f11331c.set(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0065, code lost:
    
        r7.accept(r6.f11304g);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:?, code lost:
    
        return r2;
     */
    @Override // j$.util.E
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean tryAdvance(IntConsumer intConsumer) {
        boolean tryAdvance;
        boolean z3;
        switch (this.f11305h) {
            case 0:
                boolean z4 = this.f11332d;
                Spliterator spliterator = this.f11329a;
                if (z4) {
                    boolean z6 = false;
                    this.f11332d = false;
                    while (true) {
                        tryAdvance = ((j$.util.y) spliterator).tryAdvance((IntConsumer) this);
                        if (tryAdvance && a() && this.f11303f.test(this.f11304g)) {
                            z6 = true;
                        }
                    }
                    return tryAdvance;
                }
                return ((j$.util.y) spliterator).tryAdvance(intConsumer);
            default:
                if (this.f11332d && a() && ((j$.util.y) this.f11329a).tryAdvance((IntConsumer) this)) {
                    z3 = this.f11303f.test(this.f11304g);
                    if (z3) {
                        intConsumer.accept(this.f11304g);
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
    public j$.util.y trySplit() {
        switch (this.f11305h) {
            case 1:
                if (this.f11331c.get()) {
                    return null;
                }
                return (j$.util.y) super.trySplit();
            default:
                return super.trySplit();
        }
    }
}
