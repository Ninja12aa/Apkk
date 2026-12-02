package j$.util.stream;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.ObjDoubleConsumer;
import java.util.function.ObjIntConsumer;
import java.util.function.ObjLongConsumer;
import java.util.function.Supplier;

/* loaded from: classes2.dex */
public final class S1 extends N1 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f11040h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f11041i;
    public final /* synthetic */ Object j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f11042k;

    public /* synthetic */ S1(EnumC1329v3 enumC1329v3, Object obj, Object obj2, Supplier supplier, int i6) {
        this.f11040h = i6;
        this.j = obj;
        this.f11042k = obj2;
        this.f11041i = supplier;
    }

    @Override // j$.util.stream.N1
    public final InterfaceC1264i2 L() {
        switch (this.f11040h) {
            case 0:
                return new P1((Supplier) this.f11041i, (ObjLongConsumer) this.f11042k, (C1330w) this.j);
            case 1:
                return new V1((Supplier) this.f11041i, (ObjDoubleConsumer) this.f11042k, (C1330w) this.j);
            case 2:
                return new X1(this.f11041i, (BiFunction) this.f11042k, (BinaryOperator) this.j);
            case 3:
                return new C1229b2((Supplier) this.f11041i, (BiConsumer) this.f11042k, (BiConsumer) this.j);
            default:
                return new C1249f2((Supplier) this.f11041i, (ObjIntConsumer) this.f11042k, (C1330w) this.j);
        }
    }

    public S1(EnumC1329v3 enumC1329v3, C1330w c1330w, ObjDoubleConsumer objDoubleConsumer, Supplier supplier) {
        this.f11040h = 1;
        this.j = c1330w;
        this.f11042k = objDoubleConsumer;
        this.f11041i = supplier;
    }

    public S1(EnumC1329v3 enumC1329v3, BinaryOperator binaryOperator, BiFunction biFunction, Object obj) {
        this.f11040h = 2;
        this.j = binaryOperator;
        this.f11042k = biFunction;
        this.f11041i = obj;
    }
}
