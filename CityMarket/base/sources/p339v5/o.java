package p339v5;

import W5.C1246k;
import com.google.android.gms.common.api.Status;
import java.util.Objects;
import p259q5.C3220u;
import p259q5.InterfaceC3193g;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class o extends InterfaceC3193g.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1246k f36643e;

    public o(u uVar, C1246k c1246k) {
        this.f36643e = c1246k;
        Objects.requireNonNull(uVar);
    }

    @Override // p259q5.InterfaceC3193g
    public final void R0(Status status) {
        C3220u.b(status, Boolean.TRUE, this.f36643e);
    }
}
