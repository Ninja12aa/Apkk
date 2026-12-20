package Sb;

import com.medallia.digital.mobilesdk.S0;
import com.onesignal.core.internal.operations.GroupComparisonType;
import com.onesignal.user.internal.subscriptions.SubscriptionStatus;
import com.onesignal.user.internal.subscriptions.SubscriptionType;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UpdateSubscriptionOperation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b%\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003BK\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0002\u0010\u0010R\u001a\u0010\u0016\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R$\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00048F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00048F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR$\u0010\b\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00048F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bR$\u0010\n\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\t8F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R$\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000b8F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010\r\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00048F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b(\u0010\u0019\"\u0004\b)\u0010\u001bR$\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000e8F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0014\u0010/\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\u0019R\u0014\u00101\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u0019R\u0014\u00103\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u0010%R\u0014\u00105\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u0010\u0019¨\u00066"}, d2 = {"LSb/r;", "LE9/e;", "<init>", "()V", "", "appId", "onesignalId", "externalId", "subscriptionId", "Lcom/onesignal/user/internal/subscriptions/SubscriptionType;", S0.f24292a, "", "enabled", "address", "Lcom/onesignal/user/internal/subscriptions/SubscriptionStatus;", "status", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/onesignal/user/internal/subscriptions/SubscriptionType;ZLjava/lang/String;Lcom/onesignal/user/internal/subscriptions/SubscriptionStatus;)V", "Lcom/onesignal/core/internal/operations/GroupComparisonType;", "e", "Lcom/onesignal/core/internal/operations/GroupComparisonType;", "getGroupComparisonType", "()Lcom/onesignal/core/internal/operations/GroupComparisonType;", "groupComparisonType", "value", "getAppId", "()Ljava/lang/String;", "setAppId", "(Ljava/lang/String;)V", "getOnesignalId", "setOnesignalId", "getSubscriptionId", "setSubscriptionId", "getType", "()Lcom/onesignal/user/internal/subscriptions/SubscriptionType;", "setType", "(Lcom/onesignal/user/internal/subscriptions/SubscriptionType;)V", "getEnabled", "()Z", "setEnabled", "(Z)V", "getAddress", "setAddress", "getStatus", "()Lcom/onesignal/user/internal/subscriptions/SubscriptionStatus;", "setStatus", "(Lcom/onesignal/user/internal/subscriptions/SubscriptionStatus;)V", "getCreateComparisonKey", "createComparisonKey", "getModifyComparisonKey", "modifyComparisonKey", "getCanStartExecute", "canStartExecute", "getApplyToRecordId", "applyToRecordId", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class r extends E9.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final GroupComparisonType groupComparisonType;

    public r() {
        super("update-subscription");
        this.groupComparisonType = GroupComparisonType.ALTER;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public r(@NotNull String appId, @NotNull String onesignalId, @Nullable String str, @NotNull String subscriptionId, @NotNull SubscriptionType type, boolean z10, @NotNull String address, @NotNull SubscriptionStatus status) {
        this();
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(onesignalId, "onesignalId");
        Intrinsics.checkNotNullParameter(subscriptionId, "subscriptionId");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(status, "status");
        p136i9.g.f0(this, "appId", appId, null, 12);
        p136i9.g.f0(this, "onesignalId", onesignalId, null, 12);
        h0(str);
        p136i9.g.f0(this, "subscriptionId", subscriptionId, null, 12);
        a0(S0.f24292a, type != null ? type.toString() : null, "NORMAL", false);
        p136i9.g.V(this, "enabled", z10, null, false, 12);
        p136i9.g.f0(this, "address", address, null, 12);
        a0("status", status != null ? status.toString() : null, "NORMAL", false);
    }

    @NotNull
    public final String getAddress() {
        return P("address", null);
    }

    @NotNull
    public final String getAppId() {
        return P("appId", null);
    }

    @Override // E9.e
    @NotNull
    public String getApplyToRecordId() {
        return getSubscriptionId();
    }

    @Override // E9.e
    public boolean getCanStartExecute() {
        p041c9.d dVar = p041c9.d.f16542a;
        String onesignalId = getOnesignalId();
        dVar.getClass();
        return (p041c9.d.b(onesignalId) || p041c9.d.b(getSubscriptionId())) ? false : true;
    }

    @Override // E9.e
    @NotNull
    public String getCreateComparisonKey() {
        return getAppId() + ".User." + getOnesignalId();
    }

    public final boolean getEnabled() {
        return D("enabled", null);
    }

    @Override // E9.e
    @NotNull
    public GroupComparisonType getGroupComparisonType() {
        return this.groupComparisonType;
    }

    @Override // E9.e
    @NotNull
    public String getModifyComparisonKey() {
        return getAppId() + ".User." + getOnesignalId() + ".Subscription." + getSubscriptionId();
    }

    @NotNull
    public final String getOnesignalId() {
        return P("onesignalId", null);
    }

    @NotNull
    public final SubscriptionStatus getStatus() {
        Enum r10 = null;
        Object objJ = J("status", null);
        if (objJ != null) {
            if (objJ instanceof SubscriptionStatus) {
                r10 = (Enum) objJ;
            } else if (objJ instanceof String) {
                for (Enum r11 : SubscriptionStatus.values()) {
                    if (Intrinsics.a(r11.name(), objJ)) {
                        r10 = r11;
                        break;
                    }
                }
            } else {
                r10 = (SubscriptionStatus) objJ;
            }
        }
        SubscriptionStatus subscriptionStatus = (SubscriptionStatus) r10;
        return subscriptionStatus == null ? SubscriptionStatus.SUBSCRIBED : subscriptionStatus;
    }

    @NotNull
    public final String getSubscriptionId() {
        return P("subscriptionId", null);
    }

    @NotNull
    public final SubscriptionType getType() {
        Enum r10 = null;
        Object objJ = J(S0.f24292a, null);
        if (objJ != null) {
            if (objJ instanceof SubscriptionType) {
                r10 = (Enum) objJ;
            } else if (objJ instanceof String) {
                for (Enum r11 : SubscriptionType.values()) {
                    if (Intrinsics.a(r11.name(), objJ)) {
                        r10 = r11;
                        break;
                    }
                }
            } else {
                r10 = (SubscriptionType) objJ;
            }
        }
        if (r10 != null) {
            return (SubscriptionType) r10;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.onesignal.user.internal.subscriptions.SubscriptionType");
    }

    @Override // E9.e
    public final void i0(@NotNull Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        if (map.containsKey(getOnesignalId())) {
            String str = map.get(getOnesignalId());
            Intrinsics.c(str);
            p136i9.g.f0(this, "onesignalId", str, null, 12);
        }
        if (map.containsKey(getSubscriptionId())) {
            String str2 = map.get(getSubscriptionId());
            Intrinsics.c(str2);
            p136i9.g.f0(this, "subscriptionId", str2, null, 12);
        }
    }
}
