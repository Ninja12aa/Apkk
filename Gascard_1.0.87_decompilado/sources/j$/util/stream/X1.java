package j$.util.stream;

import java.util.function.BiFunction;
import java.util.function.BinaryOperator;

/* loaded from: classes2.dex */
public final class X1 extends AbstractC1269j2 implements InterfaceC1264i2 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11066b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BiFunction f11067c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BinaryOperator f11068d;

    @Override // j$.util.stream.InterfaceC1264i2
    public final void l(InterfaceC1264i2 interfaceC1264i2) {
        this.f11203a = this.f11068d.apply(this.f11203a, ((X1) interfaceC1264i2).f11203a);
    }

    @Override // j$.util.stream.D2
    public final void f(long j) {
        this.f11203a = this.f11066b;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f11203a = this.f11067c.apply(this.f11203a, obj);
    }

    public X1(Object obj, BiFunction biFunction, BinaryOperator binaryOperator) {
        this.f11066b = obj;
        this.f11067c = biFunction;
        this.f11068d = binaryOperator;
    }
}
