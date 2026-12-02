package j$.util.stream;

import j$.util.C1206d;
import java.util.function.BinaryOperator;

/* loaded from: classes2.dex */
public final class Y1 implements InterfaceC1264i2 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f11078a;

    /* renamed from: b, reason: collision with root package name */
    public Object f11079b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BinaryOperator f11080c;

    public Y1(BinaryOperator binaryOperator) {
        this.f11080c = binaryOperator;
    }

    @Override // j$.util.stream.InterfaceC1264i2
    public final void l(InterfaceC1264i2 interfaceC1264i2) {
        Y1 y12 = (Y1) interfaceC1264i2;
        if (y12.f11078a) {
            return;
        }
        accept(y12.f11079b);
    }

    @Override // j$.util.stream.D2
    public final void f(long j) {
        this.f11078a = true;
        this.f11079b = null;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        if (this.f11078a) {
            this.f11078a = false;
            this.f11079b = obj;
        } else {
            this.f11079b = this.f11080c.apply(this.f11079b, obj);
        }
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        return this.f11078a ? C1206d.f10879b : new C1206d(this.f11079b);
    }
}
