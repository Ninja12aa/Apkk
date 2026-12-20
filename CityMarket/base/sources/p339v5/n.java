package p339v5;

import W5.C1246k;
import com.google.android.gms.common.api.Status;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import p259q5.C3203l;
import p259q5.C3220u;
import p323u5.a;
import p323u5.e;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class n extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f36639e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C1246k f36640f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a f36641g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ u f36642h;

    public n(u uVar, AtomicReference atomicReference, C1246k c1246k, a aVar) {
        this.f36639e = atomicReference;
        this.f36640f = c1246k;
        this.f36641g = aVar;
        Objects.requireNonNull(uVar);
        this.f36642h = uVar;
    }

    @Override // p339v5.b, p339v5.h
    public final void j0(Status status, e eVar) {
        if (eVar != null) {
            this.f36639e.set(eVar);
        }
        C3220u.b(status, null, this.f36640f);
        if (!status.t() || (eVar != null && eVar.f36526b)) {
            this.f36642h.g(C3203l.b(this.f36641g, a.class.getSimpleName()), 27306);
        }
    }
}
