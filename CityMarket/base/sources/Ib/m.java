package Ib;

import android.content.Context;
import com.onesignal.common.AndroidUtils;
import com.onesignal.user.internal.subscriptions.SubscriptionStatus;
import com.onesignal.user.internal.subscriptions.SubscriptionType;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserSwitcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0083\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017\u0012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"LIb/m;", "", "LJ9/a;", "preferencesService", "LE9/c;", "operationRepo", "Lk9/c;", "services", "Lc9/d;", "idManager", "LPb/b;", "identityModelStore", "LWb/b;", "propertiesModelStore", "LYb/e;", "subscriptionModelStore", "Lt9/a;", "configModel", "Lc9/j;", "oneSignalUtils", "", "carrierName", "deviceOS", "Lcom/onesignal/common/AndroidUtils;", "androidUtils", "Lkotlin/Function0;", "Landroid/content/Context;", "appContextProvider", "<init>", "(LJ9/a;LE9/c;Lk9/c;Lc9/d;LPb/b;LWb/b;LYb/e;Lt9/a;Lc9/j;Ljava/lang/String;Ljava/lang/String;Lcom/onesignal/common/AndroidUtils;Lkotlin/jvm/functions/Function0;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final J9.a f3185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final E9.c f3186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p168k9.c f3187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final p041c9.d f3188d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Pb.b f3189e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final Wb.b f3190f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final Yb.e f3191g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final p311t9.a f3192h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final p041c9.j f3193i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final String f3194j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final String f3195k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final AndroidUtils f3196l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final Function0<Context> f3197m;

    /* JADX WARN: Multi-variable type inference failed */
    public m(@NotNull J9.a preferencesService, @NotNull E9.c operationRepo, @NotNull p168k9.c services, @NotNull p041c9.d idManager, @NotNull Pb.b identityModelStore, @NotNull Wb.b propertiesModelStore, @NotNull Yb.e subscriptionModelStore, @NotNull p311t9.a configModel, @NotNull p041c9.j oneSignalUtils, @Nullable String str, @Nullable String str2, @NotNull AndroidUtils androidUtils, @NotNull Function0<? extends Context> appContextProvider) {
        Intrinsics.checkNotNullParameter(preferencesService, "preferencesService");
        Intrinsics.checkNotNullParameter(operationRepo, "operationRepo");
        Intrinsics.checkNotNullParameter(services, "services");
        Intrinsics.checkNotNullParameter(idManager, "idManager");
        Intrinsics.checkNotNullParameter(identityModelStore, "identityModelStore");
        Intrinsics.checkNotNullParameter(propertiesModelStore, "propertiesModelStore");
        Intrinsics.checkNotNullParameter(subscriptionModelStore, "subscriptionModelStore");
        Intrinsics.checkNotNullParameter(configModel, "configModel");
        Intrinsics.checkNotNullParameter(oneSignalUtils, "oneSignalUtils");
        Intrinsics.checkNotNullParameter(androidUtils, "androidUtils");
        Intrinsics.checkNotNullParameter(appContextProvider, "appContextProvider");
        this.f3185a = preferencesService;
        this.f3186b = operationRepo;
        this.f3187c = services;
        this.f3188d = idManager;
        this.f3189e = identityModelStore;
        this.f3190f = propertiesModelStore;
        this.f3191g = subscriptionModelStore;
        this.f3192h = configModel;
        this.f3193i = oneSignalUtils;
        this.f3194j = str;
        this.f3195k = str2;
        this.f3196l = androidUtils;
        this.f3197m = appContextProvider;
    }

    public /* synthetic */ m(J9.a aVar, E9.c cVar, p168k9.c cVar2, p041c9.d dVar, Pb.b bVar, Wb.b bVar2, Yb.e eVar, p311t9.a aVar2, p041c9.j jVar, String str, String str2, AndroidUtils androidUtils, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, cVar, cVar2, (i10 & 8) != 0 ? p041c9.d.f16542a : dVar, bVar, bVar2, eVar, aVar2, (i10 & 256) != 0 ? p041c9.j.f16545a : jVar, (i10 & 512) != 0 ? null : str, (i10 & 1024) != 0 ? null : str2, (i10 & 2048) != 0 ? AndroidUtils.f25600a : androidUtils, function0);
    }

    public static void a(m mVar, boolean z10, f fVar, int i10) {
        Object next;
        String strA;
        String address;
        SubscriptionStatus status;
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            fVar = null;
        }
        mVar.getClass();
        S9.a.b("createAndSwitchToNewUser()");
        mVar.f3188d.getClass();
        String value = p041c9.d.a();
        Pb.a aVar = new Pb.a();
        Intrinsics.checkNotNullParameter(value, "value");
        p136i9.g.f0(aVar, "onesignal_id", value, null, 12);
        Wb.a aVar2 = new Wb.a();
        Intrinsics.checkNotNullParameter(value, "value");
        p136i9.g.f0(aVar2, "onesignalId", value, null, 12);
        if (fVar != null) {
            fVar.invoke(aVar, aVar2);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = mVar.f3191g.u().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.a(((Yb.d) next).getId(), mVar.f3192h.getPushSubscriptionId()));
        Yb.d dVar = (Yb.d) next;
        Yb.d dVar2 = new Yb.d();
        if (dVar == null || (strA = dVar.getId()) == null) {
            mVar.f3188d.getClass();
            strA = p041c9.d.a();
        }
        dVar2.W(strA);
        dVar2.o0(SubscriptionType.PUSH);
        dVar2.l0(dVar != null ? dVar.getOptedIn() : true);
        if (dVar == null || (address = dVar.getAddress()) == null) {
            address = "";
        }
        dVar2.h0(address);
        if (dVar == null || (status = dVar.getStatus()) == null) {
            status = SubscriptionStatus.NO_PERMISSION;
        }
        dVar2.n0(status);
        p136i9.g.X(dVar2, "remoteDisabledReason", dVar != null ? dVar.getRemoteDisabledReason() : 0, null, 12);
        dVar2.remoteDisableClearedByUser = dVar != null ? dVar.getRemoteDisableClearedByUser() : false;
        mVar.f3193i.getClass();
        dVar2.m0(p041c9.j.a());
        String str = mVar.f3195k;
        if (str == null) {
            str = "";
        }
        dVar2.k0(str);
        String str2 = mVar.f3194j;
        if (str2 == null) {
            str2 = "";
        }
        dVar2.j0(str2);
        AndroidUtils androidUtils = mVar.f3196l;
        Context contextInvoke = mVar.f3197m.invoke();
        androidUtils.getClass();
        String strA2 = AndroidUtils.a(contextInvoke);
        dVar2.i0(strA2 != null ? strA2 : "");
        mVar.f3192h.h0(dVar2.getId());
        arrayList.add(dVar2);
        mVar.f3191g.l("NO_PROPOGATE");
        mVar.f3189e.l(aVar, "NORMAL");
        mVar.f3190f.l(aVar2, "NORMAL");
        if (z10) {
            mVar.f3191g.I("NO_PROPOGATE", arrayList);
        } else {
            mVar.f3191g.I("NORMAL", arrayList);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:32:0x011e  */
    public final void b(boolean z10) {
        boolean z11;
        boolean z12;
        SubscriptionStatus subscriptionStatusA;
        Pb.b bVar = this.f3189e;
        if (!z10) {
            Intrinsics.checkNotNullParameter(bVar, "<this>");
            Pb.a aVarF = bVar.f();
            Intrinsics.checkNotNullParameter("onesignal_id", Constants.NAME);
            if (aVarF.data.containsKey("onesignal_id")) {
                S9.a.b("initWithContext: using cached user " + bVar.f().getOnesignalId());
                return;
            }
        }
        J9.a aVar = this.f3185a;
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        String legacyPlayerId = aVar.b("OneSignal", "GT_PLAYER_ID", null);
        E9.c cVar = this.f3186b;
        p311t9.a configModel = this.f3192h;
        if (legacyPlayerId == null) {
            S9.a.b("initWithContext: creating new device-scoped user");
            a(this, false, null, 3);
            cVar.b(new Sb.f(configModel.getAppId(), bVar.f().getOnesignalId(), bVar.f().getExternalId(), null, null, 24, null), false);
            return;
        }
        S9.a.b("initWithContext: creating user linked to subscription ".concat(legacyPlayerId));
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        String strB = aVar.b("OneSignal", "ONESIGNAL_USERSTATE_SYNCVALYES_CURRENT_STATE", null);
        if (strB != null) {
            JSONObject legacyUserSyncJSON = new JSONObject(strB);
            Context appContext = ((p215n9.e) this.f3187c.g(p215n9.e.class)).f();
            Intrinsics.checkNotNullParameter(legacyPlayerId, "legacyPlayerId");
            Intrinsics.checkNotNullParameter(legacyUserSyncJSON, "legacyUserSyncJSON");
            Intrinsics.checkNotNullParameter(configModel, "configModel");
            Yb.e subscriptionModelStore = this.f3191g;
            Intrinsics.checkNotNullParameter(subscriptionModelStore, "subscriptionModelStore");
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            Integer numF = p041c9.h.f("notification_types", legacyUserSyncJSON);
            Yb.d dVar = new Yb.d();
            dVar.W(legacyPlayerId);
            dVar.o0(SubscriptionType.PUSH);
            int value = SubscriptionStatus.NO_PERMISSION.getValue();
            if (numF != null && numF.intValue() == value) {
                z12 = false;
            } else {
                int value2 = SubscriptionStatus.UNSUBSCRIBE.getValue();
                if (numF != null && numF.intValue() == value2) {
                    z12 = false;
                } else {
                    z12 = true;
                }
            }
            dVar.l0(z12);
            String strI = p041c9.h.i(io.flutter.plugins.firebase.crashlytics.Constants.IDENTIFIER, legacyUserSyncJSON);
            if (strI == null) {
                strI = "";
            }
            dVar.h0(strI);
            if (numF != null) {
                int iIntValue = numF.intValue();
                SubscriptionStatus.INSTANCE.getClass();
                subscriptionStatusA = SubscriptionStatus.Companion.a(iIntValue);
                if (subscriptionStatusA == null) {
                    subscriptionStatusA = SubscriptionStatus.SUBSCRIBED;
                }
            } else {
                subscriptionStatusA = SubscriptionStatus.SUBSCRIBED;
            }
            dVar.n0(subscriptionStatusA);
            p041c9.j.f16545a.getClass();
            dVar.m0(p041c9.j.a());
            String str = this.f3195k;
            if (str == null) {
                str = "";
            }
            dVar.k0(str);
            String str2 = this.f3194j;
            if (str2 == null) {
                str2 = "";
            }
            dVar.j0(str2);
            AndroidUtils.f25600a.getClass();
            String strA = AndroidUtils.a(appContext);
            dVar.i0(strA != null ? strA : "");
            configModel.h0(legacyPlayerId);
            subscriptionModelStore.F(dVar, "NO_PROPOGATE");
            z11 = true;
        } else {
            z11 = false;
        }
        a(this, z11, null, 2);
        cVar.b(new Sb.e(configModel.getAppId(), bVar.f().getOnesignalId(), bVar.f().getExternalId(), legacyPlayerId), false);
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        aVar.f("OneSignal", "GT_PLAYER_ID", null);
    }
}
