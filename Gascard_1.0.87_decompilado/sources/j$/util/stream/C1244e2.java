package j$.util.stream;

import j$.util.C1208f;
import java.util.function.IntBinaryOperator;

/* renamed from: j$.util.stream.e2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1244e2 implements InterfaceC1264i2, B2 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f11152a;

    /* renamed from: b, reason: collision with root package name */
    public int f11153b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ IntBinaryOperator f11154c;

    public C1244e2(IntBinaryOperator intBinaryOperator) {
        this.f11154c = intBinaryOperator;
    }

    @Override // j$.util.stream.InterfaceC1264i2
    public final void l(InterfaceC1264i2 interfaceC1264i2) {
        C1244e2 c1244e2 = (C1244e2) interfaceC1264i2;
        if (c1244e2.f11152a) {
            return;
        }
        accept(c1244e2.f11153b);
    }

    @Override // j$.util.stream.D2
    public final void f(long j) {
        this.f11152a = true;
        this.f11153b = 0;
    }

    @Override // j$.util.stream.D2, java.util.function.IntConsumer
    public final void accept(int i6) {
        if (this.f11152a) {
            this.f11152a = false;
            this.f11153b = i6;
        } else {
            this.f11153b = this.f11154c.applyAsInt(this.f11153b, i6);
        }
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        return this.f11152a ? C1208f.f10884c : new C1208f(this.f11153b);
    }
}
