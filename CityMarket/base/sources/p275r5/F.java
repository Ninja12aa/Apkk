package p275r5;

import p259q5.InterfaceC3189e;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class F implements AbstractC3234c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3189e f35477a;

    public F(InterfaceC3189e interfaceC3189e) {
        this.f35477a = interfaceC3189e;
    }

    @Override // p275r5.AbstractC3234c.a
    public final void onConnected() {
        this.f35477a.M3(null);
    }

    @Override // p275r5.AbstractC3234c.a
    public final void onConnectionSuspended(int i10) {
        this.f35477a.onConnectionSuspended(i10);
    }
}
