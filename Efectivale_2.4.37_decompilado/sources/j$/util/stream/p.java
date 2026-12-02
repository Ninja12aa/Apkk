package j$.util.stream;

import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final class p extends b5 {

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f12755s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f12756t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(a aVar, int i6, Object obj, int i7) {
        super(aVar, i6);
        this.f12755s = i7;
        this.f12756t = obj;
    }

    @Override // j$.util.stream.a
    public final k5 P0(int i6, k5 k5Var) {
        switch (this.f12755s) {
            case 0:
                return new o(this, k5Var, 0);
            case 1:
                return new s0(this, k5Var, 0);
            case 2:
                return new a1(this, k5Var, 0);
            case 3:
                return new l(this, k5Var, 1);
            case 4:
                return new l(this, k5Var, 2);
            case 5:
                return new l(this, k5Var, 3);
            default:
                return new k(this, k5Var);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(c5 c5Var, Consumer consumer) {
        super(c5Var, 0);
        this.f12755s = 3;
        this.f12756t = consumer;
    }
}
