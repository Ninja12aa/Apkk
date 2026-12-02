package j$.util.stream;

import java.util.function.Consumer;
import java.util.function.Predicate;

/* loaded from: classes2.dex */
public final class x8 extends y8 implements Consumer {

    /* renamed from: e, reason: collision with root package name */
    public final Predicate f12885e;

    /* renamed from: f, reason: collision with root package name */
    public Object f12886f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f12887g;

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return j$.com.android.tools.r8.a.e(this, consumer);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x8(j$.util.i1 i1Var, Predicate predicate, int i6) {
        super(i1Var);
        this.f12887g = i6;
        this.f12885e = predicate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x8(j$.util.i1 i1Var, x8 x8Var, int i6) {
        super(i1Var, x8Var);
        this.f12887g = i6;
        this.f12885e = x8Var.f12885e;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void n(Object obj) {
        this.f12897d = (this.f12897d + 1) & 63;
        this.f12886f = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0059, code lost:
    
        if (r0 == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005b, code lost:
    
        r6.f12895b.set(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0060, code lost:
    
        r7.accept(r6.f12886f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:?, code lost:
    
        return r2;
     */
    @Override // j$.util.i1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean tryAdvance(Consumer consumer) {
        boolean tryAdvance;
        boolean z6;
        switch (this.f12887g) {
            case 0:
                boolean z7 = this.f12896c;
                j$.util.i1 i1Var = this.f12894a;
                if (z7) {
                    boolean z8 = false;
                    this.f12896c = false;
                    while (true) {
                        tryAdvance = i1Var.tryAdvance(this);
                        if (tryAdvance && a() && this.f12885e.test(this.f12886f)) {
                            z8 = true;
                        }
                    }
                    return tryAdvance;
                }
                return i1Var.tryAdvance(consumer);
            default:
                if (this.f12896c && a() && this.f12894a.tryAdvance(this)) {
                    z6 = this.f12885e.test(this.f12886f);
                    if (z6) {
                        consumer.n(this.f12886f);
                        return true;
                    }
                } else {
                    z6 = true;
                }
                this.f12896c = false;
                if (!z6) {
                    this.f12895b.set(true);
                }
                return false;
        }
    }

    @Override // j$.util.stream.y8, j$.util.i1
    public j$.util.i1 trySplit() {
        switch (this.f12887g) {
            case 1:
                if (this.f12895b.get()) {
                    return null;
                }
                return super.trySplit();
            default:
                return super.trySplit();
        }
    }

    @Override // j$.util.stream.y8
    public final j$.util.i1 b(j$.util.i1 i1Var) {
        switch (this.f12887g) {
            case 0:
                return new x8(i1Var, this, 0);
            default:
                return new x8(i1Var, this, 1);
        }
    }
}
