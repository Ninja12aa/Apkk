package j$.util.stream;

/* loaded from: classes2.dex */
public final class D extends G {

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f10923s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ D(AbstractC1231c abstractC1231c, int i6, int i7) {
        super(abstractC1231c, i6);
        this.f10923s = i7;
    }

    @Override // j$.util.stream.AbstractC1231c
    public final D2 X(int i6, D2 d22) {
        switch (this.f10923s) {
            case 0:
                return d22;
            case 1:
                return new C1247f0(1, d22);
            default:
                return new AbstractC1343y2(d22);
        }
    }
}
