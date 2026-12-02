package j$.util.stream;

import j$.util.InterfaceC1352v;
import j$.util.Spliterator;
import java.util.function.DoubleConsumer;
import java.util.function.DoublePredicate;

/* loaded from: classes2.dex */
public final class t4 extends x4 implements DoubleConsumer, InterfaceC1352v {

    /* renamed from: f, reason: collision with root package name */
    public final DoublePredicate f11276f;

    /* renamed from: g, reason: collision with root package name */
    public double f11277g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f11278h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4(InterfaceC1352v interfaceC1352v, DoublePredicate doublePredicate, int i6) {
        super((Spliterator) interfaceC1352v, false);
        this.f11278h = i6;
        this.f11276f = doublePredicate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4(InterfaceC1352v interfaceC1352v, t4 t4Var, int i6) {
        super(interfaceC1352v, t4Var);
        this.f11278h = i6;
        this.f11276f = t4Var.f11276f;
    }

    @Override // java.util.function.DoubleConsumer
    public final void accept(double d6) {
        this.f11333e = (this.f11333e + 1) & 63;
        this.f11277g = d6;
    }

    @Override // j$.util.stream.x4
    public final Spliterator b(Spliterator spliterator) {
        switch (this.f11278h) {
            case 0:
                return new t4((InterfaceC1352v) spliterator, this, 0);
            default:
                return new t4((InterfaceC1352v) spliterator, this, 1);
        }
    }

    @Override // j$.util.stream.x4, j$.util.Spliterator
    public /* bridge */ /* synthetic */ j$.util.E trySplit() {
        switch (this.f11278h) {
            case 1:
                return trySplit();
            default:
                return super.trySplit();
        }
    }

    @Override // j$.util.stream.x4, j$.util.Spliterator
    public /* bridge */ /* synthetic */ Spliterator trySplit() {
        switch (this.f11278h) {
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
    
        r8.accept(r7.f11277g);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:?, code lost:
    
        return r2;
     */
    @Override // j$.util.E
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean tryAdvance(DoubleConsumer doubleConsumer) {
        boolean tryAdvance;
        boolean z3;
        switch (this.f11278h) {
            case 0:
                boolean z4 = this.f11332d;
                Spliterator spliterator = this.f11329a;
                if (z4) {
                    boolean z6 = false;
                    this.f11332d = false;
                    while (true) {
                        tryAdvance = ((InterfaceC1352v) spliterator).tryAdvance((DoubleConsumer) this);
                        if (tryAdvance && a() && this.f11276f.test(this.f11277g)) {
                            z6 = true;
                        }
                    }
                    return tryAdvance;
                }
                return ((InterfaceC1352v) spliterator).tryAdvance(doubleConsumer);
            default:
                if (this.f11332d && a() && ((InterfaceC1352v) this.f11329a).tryAdvance((DoubleConsumer) this)) {
                    z3 = this.f11276f.test(this.f11277g);
                    if (z3) {
                        doubleConsumer.accept(this.f11277g);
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
    public InterfaceC1352v trySplit() {
        switch (this.f11278h) {
            case 1:
                if (this.f11331c.get()) {
                    return null;
                }
                return (InterfaceC1352v) super.trySplit();
            default:
                return super.trySplit();
        }
    }
}
