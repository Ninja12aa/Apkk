package j$.util.stream;

/* renamed from: j$.util.stream.g0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1252g0 extends AbstractC1336x0 {

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f11181s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1252g0(AbstractC1231c abstractC1231c, int i6, int i7) {
        super(abstractC1231c, i6);
        this.f11181s = i7;
    }

    @Override // j$.util.stream.AbstractC1231c
    public final D2 X(int i6, D2 d22) {
        switch (this.f11181s) {
            case 0:
                return new C1247f0(0, d22);
            default:
                return d22;
        }
    }
}
