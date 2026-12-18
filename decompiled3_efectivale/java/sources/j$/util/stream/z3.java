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
    public final /* synthetic */ int f12897h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f12898i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f12899j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f12900k;

    public /* synthetic */ z3(a7 a7Var, Object obj, Object obj2, Object obj3, int i6) {
        this.f12897h = i6;
        this.f12899j = obj;
        this.f12900k = obj2;
        this.f12898i = obj3;
    }

    @Override // j$.util.stream.u3
    public final p4 D0() {
        switch (this.f12897h) {
            case 0:
                return new w3((Supplier) this.f12898i, (ObjLongConsumer) this.f12900k, (n) this.f12899j);
            case 1:
                return new c4((Supplier) this.f12898i, (ObjDoubleConsumer) this.f12900k, (n) this.f12899j);
            case 2:
                return new e4(this.f12898i, (BiFunction) this.f12900k, (BinaryOperator) this.f12899j);
            case 3:
                return new i4((Supplier) this.f12898i, (BiConsumer) this.f12900k, (BiConsumer) this.f12899j);
            default:
                return new m4((Supplier) this.f12898i, (ObjIntConsumer) this.f12900k, (n) this.f12899j);
        }
    }
}
