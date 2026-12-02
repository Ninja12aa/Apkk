package j$.util.stream;

import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Supplier;

/* loaded from: classes2.dex */
public final class Z1 extends N1 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ BinaryOperator f11094h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ BiConsumer f11095i;
    public final /* synthetic */ Supplier j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C1271k f11096k;

    @Override // j$.util.stream.N1
    public final InterfaceC1264i2 L() {
        return new C1224a2(this.j, this.f11095i, this.f11094h);
    }

    @Override // j$.util.stream.b4
    public final int e() {
        if (this.f11096k.f11206a.characteristics().contains(EnumC1266j.UNORDERED)) {
            return EnumC1324u3.f11293r;
        }
        return 0;
    }

    public Z1(EnumC1329v3 enumC1329v3, BinaryOperator binaryOperator, BiConsumer biConsumer, Supplier supplier, C1271k c1271k) {
        this.f11094h = binaryOperator;
        this.f11095i = biConsumer;
        this.j = supplier;
        this.f11096k = c1271k;
    }
}
