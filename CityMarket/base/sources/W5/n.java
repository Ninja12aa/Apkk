package W5;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class n implements InterfaceC1242g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1243h f8923a;

    public n(q qVar, InterfaceC1243h interfaceC1243h) {
        this.f8923a = interfaceC1243h;
        Objects.requireNonNull(qVar);
    }

    @Override // W5.InterfaceC1242g
    public final void onSuccess(Object obj) {
        ((H) this.f8923a).f8909a.f8920a.q();
    }
}
