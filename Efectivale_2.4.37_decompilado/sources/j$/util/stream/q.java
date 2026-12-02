package j$.util.stream;

/* loaded from: classes2.dex */
public final class q extends x {

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f12762s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(a aVar, int i6, int i7) {
        super(aVar, i6);
        this.f12762s = i7;
    }

    @Override // j$.util.stream.a
    public final k5 P0(int i6, k5 k5Var) {
        switch (this.f12762s) {
            case 0:
                return new o(this, k5Var, 1);
            case 1:
                return k5Var;
            case 2:
                return new o(this, k5Var, 4);
            case 3:
                return new u0(1, k5Var);
            case 4:
                return new s0(this, k5Var, 4);
            case 5:
                return new f5(k5Var);
            default:
                return new a1(this, k5Var, 3);
        }
    }
}
