package u2;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class s implements InterfaceC1804c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1807f f13554a;

    public s(C1807f c1807f) {
        this.f13554a = c1807f;
    }

    @Override // u2.InterfaceC1804c
    public final void a(boolean z3) {
        I2.e eVar = this.f13554a.f13532n;
        eVar.sendMessage(eVar.obtainMessage(1, Boolean.valueOf(z3)));
    }
}
