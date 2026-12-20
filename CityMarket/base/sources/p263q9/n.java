package p263q9;

import A9.b;
import B9.i;
import com.onesignal.debug.LogLevel;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p041c9.d;
import p041c9.h;
import p120h9.a;
import p174kotlin.Metadata;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.I;
import p174kotlin.jvm.internal.Intrinsics;
import p247p9.c;
import p247p9.e;
import p247p9.f;

/* JADX INFO: compiled from: ParamsBackendService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lq9/n;", "Lp9/c;", "LA9/b;", "_http", "<init>", "(LA9/b;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class n implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final b f35299a;

    public n(@NotNull b _http) {
        Intrinsics.checkNotNullParameter(_http, "_http");
        this.f35299a = _http;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p247p9.c
    @Nullable
    public final Object a(@NotNull String str, @Nullable String str2, @NotNull p077ed.c cVar) throws JSONException, a {
        e eVar;
        n nVar;
        if (cVar instanceof e) {
            eVar = (e) cVar;
            int i10 = eVar.f35283d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f35283d = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(this, cVar);
            }
        } else {
            eVar = new e(this, cVar);
        }
        Object objE = eVar.f35281b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = eVar.f35283d;
        if (i11 == 0) {
            q.b(objE);
            S9.a.f(LogLevel.DEBUG, "ParamsBackendService.fetchParams(appId: " + str + ", subscriptionId: " + str2 + ')');
            StringBuilder sb2 = new StringBuilder("apps/");
            sb2.append(str);
            sb2.append("/android_params.js");
            String string = sb2.toString();
            if (str2 != null) {
                d.f16542a.getClass();
                if (!d.b(str2)) {
                    string = Dc.a.l(string, "?player_id=", str2);
                }
            }
            i iVar = new i("CACHE_KEY_REMOTE_PARAMS", null, null, null, null, 30, null);
            eVar.f35280a = this;
            eVar.f35283d = 1;
            objE = this.f35299a.e(string, iVar, eVar);
            if (objE == coroutineSingletons) {
                return coroutineSingletons;
            }
            nVar = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            nVar = eVar.f35280a;
            q.b(objE);
        }
        A9.a aVar = (A9.a) objE;
        boolean zA = aVar.a();
        Integer num = aVar.f180c;
        String str3 = aVar.f179b;
        int i12 = aVar.f178a;
        if (!zA) {
            throw new a(i12, str3, num);
        }
        try {
            JSONObject jSONObject = new JSONObject(str3 == null ? "" : str3);
            I i13 = new I();
            h.a(jSONObject, "outcomes", new f(i13, nVar));
            I i14 = new I();
            h.a(jSONObject, "fcm", new g(i14));
            I i15 = new I();
            h.a(jSONObject, "logging_config", new h(i15));
            String strI = h.i("android_sender_id", jSONObject);
            Boolean boolD = h.d("enterp", jSONObject);
            Boolean boolD2 = h.d("jwt_required", jSONObject);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("chnl_lst");
            Boolean boolD3 = h.d("fba", jSONObject);
            Boolean boolD4 = h.d("restore_ttl_filter", jSONObject);
            Boolean boolD5 = h.d("clear_group_on_summary_click", jSONObject);
            Boolean boolD6 = h.d("receive_receipts_enable", jSONObject);
            Boolean boolD7 = h.d("disable_gms_missing_prompt", jSONObject);
            Boolean boolD8 = h.d("unsubscribe_on_notifications_disabled", jSONObject);
            Boolean boolD9 = h.d("location_shared", jSONObject);
            Boolean boolD10 = h.d("requires_user_privacy_consent", jSONObject);
            Long lH = h.h("oprepo_execution_interval", jSONObject);
            p247p9.d dVar = (p247p9.d) i13.f31220a;
            p247p9.d dVar2 = dVar == null ? new p247p9.d(null, null, null, null, null, null, null, 127, null) : dVar;
            p247p9.a aVar2 = (p247p9.a) i14.f31220a;
            p247p9.a aVar3 = aVar2 == null ? new p247p9.a(null, null, null, 7, null) : aVar2;
            f fVar = (f) i15.f31220a;
            if (fVar == null) {
                fVar = new f(null, false, 3, null);
            }
            return new e(strI, boolD, boolD2, jSONArrayOptJSONArray, boolD3, boolD4, boolD5, boolD6, boolD7, boolD8, boolD9, boolD10, lH, dVar2, aVar3, fVar);
        } catch (JSONException e10) {
            S9.a.i("ParamsBackendService.fetchParams: malformed (non-JSON) response payload, will retry. status=" + i12, e10);
            throw new a(i12, str3, num);
        }
    }
}
