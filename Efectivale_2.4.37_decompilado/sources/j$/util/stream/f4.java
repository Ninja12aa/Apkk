package j$.util.stream;

import j$.util.Optional;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final class f4 implements p4 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f12619a;

    /* renamed from: b, reason: collision with root package name */
    public Object f12620b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BinaryOperator f12621c;

    @Override // j$.util.stream.k5, j$.util.stream.h5, java.util.function.DoubleConsumer
    public final /* synthetic */ void accept(double d6) {
        u3.D();
        throw null;
    }

    @Override // j$.util.stream.k5
    public final /* synthetic */ void accept(int i6) {
        u3.K();
        throw null;
    }

    @Override // j$.util.stream.k5, java.util.function.LongConsumer
    public final /* synthetic */ void accept(long j6) {
        u3.L();
        throw null;
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return j$.com.android.tools.r8.a.e(this, consumer);
    }

    @Override // j$.util.stream.k5
    public final /* synthetic */ boolean e() {
        return false;
    }

    @Override // j$.util.stream.k5
    public final /* synthetic */ void end() {
    }

    public f4(BinaryOperator binaryOperator) {
        this.f12621c = binaryOperator;
    }

    @Override // j$.util.stream.p4
    public final void i(p4 p4Var) {
        f4 f4Var = (f4) p4Var;
        if (f4Var.f12619a) {
            return;
        }
        n(f4Var.f12620b);
    }

    @Override // j$.util.stream.k5
    public final void c(long j6) {
        this.f12619a = true;
        this.f12620b = null;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void n(Object obj) {
        if (this.f12619a) {
            this.f12619a = false;
            this.f12620b = obj;
        } else {
            this.f12620b = this.f12621c.apply(this.f12620b, obj);
        }
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        return this.f12619a ? Optional.f12365b : new Optional(this.f12620b);
    }
}
