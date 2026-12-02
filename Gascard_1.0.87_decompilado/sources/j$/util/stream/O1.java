package j$.util.stream;

import java.util.function.LongBinaryOperator;

/* loaded from: classes2.dex */
public final class O1 extends N1 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ LongBinaryOperator f11011h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f11012i;

    @Override // j$.util.stream.N1
    public final InterfaceC1264i2 L() {
        return new C1254g2(this.f11012i, this.f11011h);
    }

    public O1(EnumC1329v3 enumC1329v3, LongBinaryOperator longBinaryOperator, long j) {
        this.f11011h = longBinaryOperator;
        this.f11012i = j;
    }
}
