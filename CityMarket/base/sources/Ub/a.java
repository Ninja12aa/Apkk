package Ub;

import E9.e;
import Sb.j;
import org.jetbrains.annotations.NotNull;
import p136i9.g;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IdentityModelStoreListener.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"LUb/a;", "LG9/b;", "LPb/a;", "LPb/b;", "store", "LE9/c;", "opRepo", "Lt9/b;", "_configModelStore", "<init>", "(LPb/b;LE9/c;Lt9/b;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a extends G9.b<Pb.a> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p311t9.b f8391c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull Pb.b store, @NotNull E9.c opRepo, @NotNull p311t9.b _configModelStore) {
        super(store, opRepo);
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(opRepo, "opRepo");
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        this.f8391c = _configModelStore;
    }

    @Override // G9.b
    public final void b(g gVar) {
        Pb.a model = (Pb.a) gVar;
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // G9.b
    public final e c(g gVar, String path, String property, Object obj) {
        Pb.a model = (Pb.a) gVar;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(property, "property");
        p311t9.b bVar = this.f8391c;
        return (obj == null || !(obj instanceof String)) ? new Sb.b(bVar.f().getAppId(), model.getOnesignalId(), model.getExternalId(), property) : new j(bVar.f().getAppId(), model.getOnesignalId(), model.getExternalId(), property, (String) obj);
    }
}
