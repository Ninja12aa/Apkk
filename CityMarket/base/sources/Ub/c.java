package Ub;

import Sb.r;
import Yb.d;
import Yb.e;
import com.onesignal.user.internal.subscriptions.SubscriptionStatus;
import org.jetbrains.annotations.NotNull;
import p136i9.g;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SubscriptionModelStoreListener.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\rB'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"LUb/c;", "LG9/a;", "LYb/d;", "LYb/e;", "store", "LE9/c;", "opRepo", "LPb/b;", "_identityModelStore", "Lt9/b;", "_configModelStore", "<init>", "(LYb/e;LE9/c;LPb/b;Lt9/b;)V", "a", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class c extends G9.a<d> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final a f8394e = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Pb.b f8395c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final p311t9.b f8396d;

    /* JADX INFO: compiled from: SubscriptionModelStoreListener.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LUb/c$a;", "", "<init>", "()V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0045  */
        /* JADX WARN: Code duplicated, block: B:18:0x004b  */
        /* JADX WARN: Code duplicated, block: B:20:0x004f  */
        @NotNull
        public static Pair a(@NotNull d model) {
            SubscriptionStatus status;
            Intrinsics.checkNotNullParameter(model, "model");
            if (model.isDisabledInternally()) {
                return new Pair(Boolean.FALSE, SubscriptionStatus.UNSUBSCRIBE);
            }
            SubscriptionStatus.Companion companion = SubscriptionStatus.INSTANCE;
            Integer numValueOf = Integer.valueOf(model.getRemoteDisabledReason());
            companion.getClass();
            SubscriptionStatus subscriptionStatusB = SubscriptionStatus.Companion.b(numValueOf);
            boolean z10 = false;
            if (subscriptionStatusB == null) {
                if (model.getOptedIn()) {
                    SubscriptionStatus status2 = model.getStatus();
                    SubscriptionStatus subscriptionStatus = SubscriptionStatus.SUBSCRIBED;
                    if (status2 != subscriptionStatus || model.getAddress().length() <= 0) {
                        if (model.getOptedIn()) {
                            status = model.getStatus();
                        } else {
                            status = SubscriptionStatus.UNSUBSCRIBE;
                        }
                        subscriptionStatusB = status;
                    } else {
                        z10 = true;
                        subscriptionStatusB = subscriptionStatus;
                    }
                } else {
                    if (model.getOptedIn()) {
                        status = SubscriptionStatus.UNSUBSCRIBE;
                    } else {
                        status = model.getStatus();
                    }
                    subscriptionStatusB = status;
                }
            }
            return new Pair(Boolean.valueOf(z10), subscriptionStatusB);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull e store, @NotNull E9.c opRepo, @NotNull Pb.b _identityModelStore, @NotNull p311t9.b _configModelStore) {
        super(store, opRepo);
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(opRepo, "opRepo");
        Intrinsics.checkNotNullParameter(_identityModelStore, "_identityModelStore");
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        this.f8395c = _identityModelStore;
        this.f8396d = _configModelStore;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // G9.a
    public final Sb.a b(g gVar) {
        d model = (d) gVar;
        Intrinsics.checkNotNullParameter(model, "model");
        f8394e.getClass();
        Pair pairA = a.a(model);
        String appId = this.f8396d.f().getAppId();
        Pb.b bVar = this.f8395c;
        return new Sb.a(appId, bVar.f().getOnesignalId(), bVar.f().getExternalId(), model.getId(), model.getType(), ((Boolean) pairA.f31174a).booleanValue(), model.getAddress(), (SubscriptionStatus) pairA.f31175b);
    }

    @Override // G9.a
    public final Sb.c c(g gVar) {
        d model = (d) gVar;
        Intrinsics.checkNotNullParameter(model, "model");
        String appId = this.f8396d.f().getAppId();
        Pb.b bVar = this.f8395c;
        return new Sb.c(appId, bVar.f().getOnesignalId(), bVar.f().getExternalId(), model.getId());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // G9.a
    public final E9.e e(g gVar, String path, String property, Object obj) {
        d model = (d) gVar;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(property, "property");
        f8394e.getClass();
        Pair pairA = a.a(model);
        String appId = this.f8396d.f().getAppId();
        Pb.b bVar = this.f8395c;
        return new r(appId, bVar.f().getOnesignalId(), bVar.f().getExternalId(), model.getId(), model.getType(), ((Boolean) pairA.f31174a).booleanValue(), model.getAddress(), (SubscriptionStatus) pairA.f31175b);
    }
}
