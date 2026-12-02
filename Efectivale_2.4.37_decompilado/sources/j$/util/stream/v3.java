package j$.util.stream;

import java.util.function.LongBinaryOperator;

/* loaded from: classes2.dex */
public final class v3 extends u3 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ LongBinaryOperator f12859h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f12860i;

    @Override // j$.util.stream.u3
    public final p4 D0() {
        return new n4(this.f12860i, this.f12859h);
    }

    public v3(a7 a7Var, LongBinaryOperator longBinaryOperator, long j6) {
        this.f12859h = longBinaryOperator;
        this.f12860i = j6;
    }
}
