package p339v5;

import W5.C1246k;
import com.google.android.gms.common.api.Status;
import java.util.Objects;
import p259q5.C3220u;
import p323u5.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class l extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1246k f36637e;

    public l(u uVar, C1246k c1246k) {
        this.f36637e = c1246k;
        Objects.requireNonNull(uVar);
    }

    @Override // p339v5.b, p339v5.h
    public final void E(Status status, b bVar) {
        C3220u.b(status, bVar, this.f36637e);
    }
}
