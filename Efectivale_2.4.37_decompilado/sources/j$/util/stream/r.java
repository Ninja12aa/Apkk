package j$.util.stream;

/* loaded from: classes2.dex */
public final class r extends y0 {

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f12783s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(a aVar, int i6, int i7) {
        super(aVar, i6);
        this.f12783s = i7;
    }

    @Override // j$.util.stream.a
    public final k5 P0(int i6, k5 k5Var) {
        switch (this.f12783s) {
            case 0:
                return new o(this, k5Var, 2);
            case 1:
                return new s0(this, k5Var, 2);
            case 2:
                return k5Var;
            case 3:
                return new s0(this, k5Var, 5);
            default:
                return new a1(this, k5Var, 2);
        }
    }
}
