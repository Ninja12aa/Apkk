package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.Predicate;

/* loaded from: classes2.dex */
public final class w4 extends x4 implements Consumer {

    /* renamed from: f, reason: collision with root package name */
    public final Predicate f11322f;

    /* renamed from: g, reason: collision with root package name */
    public Object f11323g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f11324h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w4(Spliterator spliterator, Predicate predicate, int i6) {
        super(spliterator, false);
        this.f11324h = i6;
        this.f11322f = predicate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w4(Spliterator spliterator, w4 w4Var, int i6) {
        super(spliterator, w4Var);
        this.f11324h = i6;
        this.f11322f = w4Var.f11322f;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f11333e = (this.f11333e + 1) & 63;
        this.f11323g = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0059, code lost:
    
        if (r0 == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005b, code lost:
    
        r6.f11331c.set(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0060, code lost:
    
        r7.accept(r6.f11323g);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:?, code lost:
    
        return r2;
     */
    @Override // j$.util.Spliterator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean tryAdvance(Consumer consumer) {
        boolean tryAdvance;
        boolean z3;
        switch (this.f11324h) {
            case 0:
                boolean z4 = this.f11332d;
                Spliterator spliterator = this.f11329a;
                if (z4) {
                    boolean z6 = false;
                    this.f11332d = false;
                    while (true) {
                        tryAdvance = spliterator.tryAdvance(this);
                        if (tryAdvance && a() && this.f11322f.test(this.f11323g)) {
                            z6 = true;
                        }
                    }
                    return tryAdvance;
                }
                return spliterator.tryAdvance(consumer);
            default:
                if (this.f11332d && a() && this.f11329a.tryAdvance(this)) {
                    z3 = this.f11322f.test(this.f11323g);
                    if (z3) {
                        consumer.accept(this.f11323g);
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
    public Spliterator trySplit() {
        switch (this.f11324h) {
            case 1:
                if (this.f11331c.get()) {
                    return null;
                }
                return super.trySplit();
            default:
                return super.trySplit();
        }
    }

    @Override // j$.util.stream.x4
    public final Spliterator b(Spliterator spliterator) {
        switch (this.f11324h) {
            case 0:
                return new w4(spliterator, this, 0);
            default:
                return new w4(spliterator, this, 1);
        }
    }
}
