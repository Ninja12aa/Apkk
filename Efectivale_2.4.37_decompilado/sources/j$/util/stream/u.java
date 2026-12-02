package j$.util.stream;

import java.util.function.DoubleConsumer;

/* loaded from: classes2.dex */
public final class u extends x {

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f12831s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f12832t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u(a aVar, int i6, Object obj, int i7) {
        super(aVar, i6);
        this.f12831s = i7;
        this.f12832t = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(y yVar, DoubleConsumer doubleConsumer) {
        super(yVar, 0);
        this.f12831s = 1;
        this.f12832t = doubleConsumer;
    }

    @Override // j$.util.stream.a
    public final k5 P0(int i6, k5 k5Var) {
        switch (this.f12831s) {
            case 0:
                return new t(this, k5Var);
            case 1:
                return new o(this, k5Var, 5);
            case 2:
                return new l(this, k5Var, 6);
            default:
                return new x4(this, k5Var);
        }
    }
}
