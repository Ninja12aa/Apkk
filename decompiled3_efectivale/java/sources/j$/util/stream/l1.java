package j$.util.stream;

import java.util.function.Supplier;

/* loaded from: classes2.dex */
public final /* synthetic */ class l1 implements Supplier {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12699a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r1 f12700b;

    public /* synthetic */ l1(r1 r1Var, int i6) {
        this.f12699a = i6;
        this.f12700b = r1Var;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f12699a) {
            case 0:
                return new q1(this.f12700b);
            case 1:
                return new q1(this.f12700b);
            default:
                return new q1(this.f12700b);
        }
    }
}
