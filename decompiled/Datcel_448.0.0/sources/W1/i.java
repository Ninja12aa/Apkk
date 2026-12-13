package W1;

/* loaded from: classes.dex */
public final class i extends b {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f7250e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(String str, int i9, String str2) {
        super(str, 2, str2);
        this.f7250e = i9;
    }

    @Override // W1.c
    public final boolean b() {
        switch (this.f7250e) {
            case 0:
                if (!super.b() || !p8.a.n("MULTI_PROCESS")) {
                    return false;
                }
                int i9 = V1.a.f7024a;
                if (j.f7251a.b()) {
                    return l.f7254a.getStatics().isMultiProcessEnabled();
                }
                throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
            default:
                if (p8.a.n("MULTI_PROFILE")) {
                    return super.b();
                }
                return false;
        }
    }
}
