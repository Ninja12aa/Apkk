package E2;

/* loaded from: classes.dex */
public final class l implements InterfaceC0121b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0123d f1361a;

    public l(C0123d c0123d) {
        this.f1361a = c0123d;
    }

    @Override // E2.InterfaceC0121b
    public final void onBackgroundStateChanged(boolean z2) {
        Boolean valueOf = Boolean.valueOf(z2);
        C0123d c0123d = this.f1361a;
        c0123d.f1346n.sendMessage(c0123d.f1346n.obtainMessage(1, valueOf));
    }
}
