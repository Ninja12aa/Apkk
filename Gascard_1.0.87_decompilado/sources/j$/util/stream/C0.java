package j$.util.stream;

import java.util.function.DoublePredicate;
import java.util.function.IntPredicate;
import java.util.function.LongPredicate;
import java.util.function.Predicate;
import java.util.function.Supplier;

/* loaded from: classes2.dex */
public final /* synthetic */ class C0 implements Supplier {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10917a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I0 f10918b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f10919c;

    public /* synthetic */ C0(I0 i02, Object obj, int i6) {
        this.f10917a = i6;
        this.f10918b = i02;
        this.f10919c = obj;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f10917a) {
            case 0:
                return new F0(this.f10918b, (LongPredicate) this.f10919c);
            case 1:
                return new E0(this.f10918b, (IntPredicate) this.f10919c);
            case 2:
                return new G0(this.f10918b, (DoublePredicate) this.f10919c);
            default:
                return new D0(this.f10918b, (Predicate) this.f10919c);
        }
    }
}
