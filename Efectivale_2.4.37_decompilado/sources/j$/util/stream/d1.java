package j$.util.stream;

import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public final class d1 extends g1 {

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f12598s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f12599t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d1(a aVar, int i6, Object obj, int i7) {
        super(aVar, i6);
        this.f12598s = i7;
        this.f12599t = obj;
    }

    @Override // j$.util.stream.a
    public final k5 P0(int i6, k5 k5Var) {
        switch (this.f12598s) {
            case 0:
                return new c1(this, k5Var);
            case 1:
                return new a1(this, k5Var, 5);
            case 2:
                return new x4(this, k5Var);
            default:
                return new l(this, k5Var, 5);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(h1 h1Var, LongConsumer longConsumer) {
        super(h1Var, 0);
        this.f12598s = 1;
        this.f12599t = longConsumer;
    }
}
