package Mb;

import Pb.b;
import Sb.f;
import Sb.i;
import Ub.c;
import Yb.d;
import Yb.e;
import com.onesignal.user.internal.subscriptions.SubscriptionStatus;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p136i9.g;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RebuildUserService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"LMb/a;", "LLb/a;", "LPb/b;", "_identityModelStore", "LWb/b;", "_propertiesModelStore", "LYb/e;", "_subscriptionsModelStore", "Lt9/b;", "_configModelStore", "<init>", "(LPb/b;LWb/b;LYb/e;Lt9/b;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a implements Lb.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final b f4698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Wb.b f4699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final e f4700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final p311t9.b f4701d;

    public a(@NotNull b _identityModelStore, @NotNull Wb.b _propertiesModelStore, @NotNull e _subscriptionsModelStore, @NotNull p311t9.b _configModelStore) {
        Intrinsics.checkNotNullParameter(_identityModelStore, "_identityModelStore");
        Intrinsics.checkNotNullParameter(_propertiesModelStore, "_propertiesModelStore");
        Intrinsics.checkNotNullParameter(_subscriptionsModelStore, "_subscriptionsModelStore");
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        this.f4698a = _identityModelStore;
        this.f4699b = _propertiesModelStore;
        this.f4700c = _subscriptionsModelStore;
        this.f4701d = _configModelStore;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Lb.a
    @Nullable
    public final ArrayList a(@NotNull String appId, @NotNull String onesignalId) {
        Object next;
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(onesignalId, "onesignalId");
        Pb.a aVar = new Pb.a();
        aVar.R(this.f4698a.f(), null);
        new Wb.a().R(this.f4699b.f(), null);
        ArrayList arrayList = new ArrayList();
        e eVar = this.f4700c;
        for (TModel tmodel : eVar.u()) {
            d dVar = new d();
            dVar.R(tmodel, null);
            arrayList.add(dVar);
        }
        if (!Intrinsics.a(aVar.getOnesignalId(), onesignalId)) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new f(appId, onesignalId, aVar.getExternalId(), null, null, 24, null));
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.a(((d) next).getId(), this.f4701d.f().getPushSubscriptionId()));
        d dVar2 = (d) next;
        if (dVar2 != null) {
            String externalId = aVar.getExternalId();
            d dVar3 = (d) eVar.n(dVar2.getId());
            if (dVar3 != null) {
                g.X(dVar3, "remoteDisabledReason", 0, "HYDRATE", 8);
            }
            g.X(dVar2, "remoteDisabledReason", 0, null, 12);
            c.f8394e.getClass();
            Pair pairA = c.a.a(dVar2);
            arrayList2.add(new Sb.a(appId, onesignalId, externalId, dVar2.getId(), dVar2.getType(), ((Boolean) pairA.f31174a).booleanValue(), dVar2.getAddress(), (SubscriptionStatus) pairA.f31175b));
        }
        arrayList2.add(new i(appId, onesignalId, aVar.getExternalId()));
        return arrayList2;
    }
}
