package Ub;

import E9.e;
import Sb.d;
import Sb.k;
import Sb.l;
import org.jetbrains.annotations.NotNull;
import p136i9.g;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.n;

/* JADX INFO: compiled from: PropertiesModelStoreListener.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"LUb/b;", "LG9/b;", "LWb/a;", "LWb/b;", "store", "LE9/c;", "opRepo", "Lt9/b;", "_configModelStore", "LPb/b;", "_identityModelStore", "<init>", "(LWb/b;LE9/c;Lt9/b;LPb/b;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class b extends G9.b<Wb.a> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p311t9.b f8392c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Pb.b f8393d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull Wb.b store, @NotNull E9.c opRepo, @NotNull p311t9.b _configModelStore, @NotNull Pb.b _identityModelStore) {
        super(store, opRepo);
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(opRepo, "opRepo");
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        Intrinsics.checkNotNullParameter(_identityModelStore, "_identityModelStore");
        this.f8392c = _configModelStore;
        this.f8393d = _identityModelStore;
    }

    @Override // G9.b
    public final void b(g gVar) {
        Wb.a model = (Wb.a) gVar;
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // G9.b
    public final e c(g gVar, String path, String property, Object obj) {
        Wb.a model = (Wb.a) gVar;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(property, "property");
        if (n.q(path, "locationTimestamp", false) || n.q(path, "locationBackground", false) || n.q(path, "locationType", false) || n.q(path, "locationAccuracy", false)) {
            return null;
        }
        String externalId = this.f8393d.f().getExternalId();
        boolean zQ = n.q(path, "tags", false);
        p311t9.b bVar = this.f8392c;
        if (zQ) {
            return (obj == null || !(obj instanceof String)) ? new d(bVar.f().getAppId(), model.getOnesignalId(), externalId, property) : new l(bVar.f().getAppId(), model.getOnesignalId(), externalId, property, (String) obj);
        }
        return new k(bVar.f().getAppId(), model.getOnesignalId(), externalId, property, obj);
    }
}
