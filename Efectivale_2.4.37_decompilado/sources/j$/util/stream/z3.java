package j$.util.stream;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.ObjDoubleConsumer;
import java.util.function.ObjIntConsumer;
import java.util.function.ObjLongConsumer;
import java.util.function.Supplier;

/* loaded from: classes2.dex */
public final class z3 extends u3 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f12900h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f12901i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f12902j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f12903k;

    public /* synthetic */ z3(a7 a7Var, Object obj, Object obj2, Object obj3, int i6) {
        this.f12900h = i6;
        this.f12902j = obj;
        this.f12903k = obj2;
        this.f12901i = obj3;
    }

    @Override // j$.util.stream.u3
    public final p4 D0() {
        switch (this.f12900h) {
            case 0:
                return new w3((Supplier) this.f12901i, (ObjLongConsumer) this.f12903k, (n) this.f12902j);
            case 1:
                return new c4((Supplier) this.f12901i, (ObjDoubleConsumer) this.f12903k, (n) this.f12902j);
            case 2:
                return new e4(this.f12901i, (BiFunction) this.f12903k, (BinaryOperator) this.f12902j);
            case 3:
                return new i4((Supplier) this.f12901i, (BiConsumer) this.f12903k, (BiConsumer) this.f12902j);
            default:
                return new m4((Supplier) this.f12901i, (ObjIntConsumer) this.f12903k, (n) this.f12902j);
        }
    }
}
