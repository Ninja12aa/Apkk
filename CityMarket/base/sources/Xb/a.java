package Xb;

import E9.c;
import M9.b;
import Sb.i;
import org.jetbrains.annotations.NotNull;
import p041c9.d;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p215n9.e;

/* JADX INFO: compiled from: UserRefreshService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"LXb/a;", "LM9/b;", "LFb/a;", "Ln9/e;", "_applicationService", "LFb/b;", "_sessionService", "LE9/c;", "_operationRepo", "Lt9/b;", "_configModelStore", "LPb/b;", "_identityModelStore", "<init>", "(Ln9/e;LFb/b;LE9/c;Lt9/b;LPb/b;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a implements b, Fb.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e f9821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Fb.b f9822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final c f9823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final p311t9.b f9824d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Pb.b f9825e;

    public a(@NotNull e _applicationService, @NotNull Fb.b _sessionService, @NotNull c _operationRepo, @NotNull p311t9.b _configModelStore, @NotNull Pb.b _identityModelStore) {
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        Intrinsics.checkNotNullParameter(_sessionService, "_sessionService");
        Intrinsics.checkNotNullParameter(_operationRepo, "_operationRepo");
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        Intrinsics.checkNotNullParameter(_identityModelStore, "_identityModelStore");
        this.f9821a = _applicationService;
        this.f9822b = _sessionService;
        this.f9823c = _operationRepo;
        this.f9824d = _configModelStore;
        this.f9825e = _identityModelStore;
    }

    @Override // Fb.a
    public final void l() {
        d dVar = d.f16542a;
        Pb.b bVar = this.f9825e;
        String onesignalId = bVar.f().getOnesignalId();
        dVar.getClass();
        if (d.b(onesignalId) || !this.f9821a.a()) {
            return;
        }
        this.f9823c.b(new i(this.f9824d.f().getAppId(), bVar.f().getOnesignalId(), bVar.f().getExternalId()), false);
    }

    @Override // Fb.a
    public final void n(long j10) {
    }

    @Override // M9.b
    public final void start() {
        this.f9822b.q(this);
    }

    @Override // Fb.a
    public final void v() {
    }
}
