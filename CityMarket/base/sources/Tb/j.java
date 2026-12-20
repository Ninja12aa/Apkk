package Tb;

import com.medallia.digital.mobilesdk.S0;
import com.onesignal.user.internal.backend.SubscriptionObjectType;
import com.onesignal.user.internal.subscriptions.SubscriptionStatus;
import kotlin.NoWhenBranchMatchedException;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: LoginUserOperationExecutor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lcom/onesignal/user/internal/backend/SubscriptionObjectType;", S0.f24292a, "", "token", "LJb/h;", "grouped", "invoke", "(Lcom/onesignal/user/internal/backend/SubscriptionObjectType;Ljava/lang/String;LJb/h;)LJb/h;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
public final class j extends Lambda implements p203md.n<SubscriptionObjectType, String, Jb.h, Jb.h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f8111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Sb.f f8112b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(h hVar, Sb.f fVar) {
        super(3);
        this.f8111a = hVar;
        this.f8112b = fVar;
    }

    @Override // p203md.n
    public final Jb.h a(SubscriptionObjectType subscriptionObjectType, String str, Jb.h hVar) {
        Integer numValueOf;
        SubscriptionObjectType type = subscriptionObjectType;
        String token = str;
        Jb.h subscription = hVar;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(token, "token");
        int i10 = h.f8083m;
        h hVar2 = this.f8111a;
        hVar2.getClass();
        Boolean boolF = h.f(type, this.f8112b);
        Integer num = null;
        if (subscription == null) {
            if (!Intrinsics.a(boolF, Boolean.TRUE)) {
                if (Intrinsics.a(boolF, Boolean.FALSE)) {
                    numValueOf = Integer.valueOf(SubscriptionStatus.UNSUBSCRIBE.getValue());
                } else if (boolF != null) {
                    throw new NoWhenBranchMatchedException();
                }
                return hVar2.h(type, token, boolF, num, null);
            }
            numValueOf = Integer.valueOf(SubscriptionStatus.SUBSCRIBED.getValue());
            num = numValueOf;
            return hVar2.h(type, token, boolF, num, null);
        }
        if (boolF == null) {
            return null;
        }
        S9.a.b("LoginUserOperationExecutor: profile status " + boolF + " overrides a grouped " + type + " subscription");
        e eVar = e.f8069a;
        boolean zBooleanValue = boolF.booleanValue();
        eVar.getClass();
        Intrinsics.checkNotNullParameter(subscription, "subscription");
        return new Jb.h(subscription.f3873a, subscription.f3874b, subscription.f3875c, boolF, Integer.valueOf((zBooleanValue ? SubscriptionStatus.SUBSCRIBED : SubscriptionStatus.UNSUBSCRIBE).getValue()), subscription.f3878f, subscription.f3879g, subscription.f3880h, subscription.f3881i, subscription.f3882j, subscription.f3883k, subscription.f3884l);
    }
}
