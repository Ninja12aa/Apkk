package j$.util.stream;

import j$.util.C1209g;
import java.util.function.LongBinaryOperator;

/* renamed from: j$.util.stream.h2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1259h2 implements InterfaceC1264i2, C2 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f11192a;

    /* renamed from: b, reason: collision with root package name */
    public long f11193b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LongBinaryOperator f11194c;

    public C1259h2(LongBinaryOperator longBinaryOperator) {
        this.f11194c = longBinaryOperator;
    }

    @Override // j$.util.stream.InterfaceC1264i2
    public final void l(InterfaceC1264i2 interfaceC1264i2) {
        C1259h2 c1259h2 = (C1259h2) interfaceC1264i2;
        if (c1259h2.f11192a) {
            return;
        }
        accept(c1259h2.f11193b);
    }

    @Override // j$.util.stream.D2
    public final void f(long j) {
        this.f11192a = true;
        this.f11193b = 0L;
    }

    @Override // j$.util.stream.D2, java.util.function.LongConsumer
    public final void accept(long j) {
        if (this.f11192a) {
            this.f11192a = false;
            this.f11193b = j;
        } else {
            this.f11193b = this.f11194c.applyAsLong(this.f11193b, j);
        }
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        return this.f11192a ? C1209g.f10887c : new C1209g(this.f11193b);
    }
}
