package Yb;

import com.medallia.digital.mobilesdk.S0;
import com.onesignal.user.internal.subscriptions.SubscriptionType;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import p041c9.l;
import p136i9.g;
import p136i9.j;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: SubscriptionModelStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LYb/e;", "Li9/j;", "LYb/d;", "LJ9/a;", "prefs", "<init>", "(LJ9/a;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class e extends j<d> {

    /* JADX INFO: compiled from: SubscriptionModelStore.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LYb/d;", "invoke", "()LYb/d;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class a extends Lambda implements Function0<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f10131a = new a();

        public a() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final d invoke() {
            return new d();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(@NotNull J9.a prefs) {
        super(a.f10131a, "subscriptions", prefs);
        Intrinsics.checkNotNullParameter(prefs, "prefs");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p136i9.i
    public final void I(@NotNull String tag, @NotNull ArrayList models) {
        Intrinsics.checkNotNullParameter(models, "models");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (!Intrinsics.a(tag, "HYDRATE")) {
            super.I(tag, models);
            return;
        }
        synchronized (models) {
            try {
                Iterator it = models.iterator();
                while (it.hasNext()) {
                    d dVar = (d) it.next();
                    if (dVar.getType() == SubscriptionType.PUSH) {
                        d dVar2 = (d) n(dVar.getId());
                        if (dVar2 == null) {
                            break;
                        }
                        dVar.m0(dVar2.getSdk());
                        dVar.k0(dVar2.getDeviceOS());
                        dVar.j0(dVar2.getCarrier());
                        dVar.i0(dVar2.getAppVersion());
                        dVar.n0(dVar2.getStatus());
                        g.X(dVar, "remoteDisabledReason", dVar2.getRemoteDisabledReason(), null, 12);
                        break;
                    }
                }
                super.I(tag, models);
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p136i9.i
    public final JSONObject J(g gVar, JSONObject json) throws JSONException {
        d model = (d) gVar;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(json, "json");
        String strOptString = json.optString(S0.f24292a, "");
        Intrinsics.c(strOptString);
        if (strOptString.length() != 0 && !strOptString.equals(SubscriptionType.PUSH.toString())) {
            String value = json.optString("address", "");
            Intrinsics.c(value);
            if (value.length() > 0) {
                l.f16550a.getClass();
                Intrinsics.checkNotNullParameter(value, "value");
                if (!l.f16551b.c(value)) {
                    json.put("address", l.a(value));
                }
            }
        }
        return json;
    }
}
