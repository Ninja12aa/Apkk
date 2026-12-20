package Db;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.medallia.digital.mobilesdk.S0;
import io.flutter.plugins.firebase.crashlytics.Constants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OutcomeEventsBackendService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LDb/h;", "LDb/b;", "LA9/b;", "_http", "<init>", "(LA9/b;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class h implements InterfaceC0559b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final A9.b f1219a;

    public h(@NotNull A9.b _http) {
        Intrinsics.checkNotNullParameter(_http, "_http");
        this.f1219a = _http;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // Db.InterfaceC0559b
    @Nullable
    public final Object a(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @Nullable Boolean bool, @NotNull e eVar, @NotNull p077ed.c cVar) throws JSONException, p120h9.a {
        g gVar;
        if (cVar instanceof g) {
            gVar = (g) cVar;
            int i10 = gVar.f1218c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f1218c = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(this, cVar);
            }
        } else {
            gVar = new g(this, cVar);
        }
        Object objD = gVar.f1216a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = gVar.f1218c;
        if (i11 == 0) {
            kotlin.q.b(objD);
            JSONObject jSONObjectPut = new JSONObject().put(HiAnalyticsConstant.BI_KEY_APP_ID, str).put("onesignal_id", str2).put("subscription", new JSONObject().put("id", str3).put(S0.f24292a, str4));
            if (bool != null) {
                jSONObjectPut.put("direct", bool.booleanValue());
            }
            JSONArray jSONArray = eVar.f1206b;
            if (jSONArray != null && jSONArray.length() > 0) {
                jSONObjectPut.put("notification_ids", eVar.f1206b);
            }
            jSONObjectPut.put("id", eVar.f1207c);
            float f10 = eVar.f1210f;
            if (f10 > 0.0f) {
                jSONObjectPut.put("weight", new Float(f10));
            }
            long j10 = eVar.f1208d;
            if (j10 > 0) {
                jSONObjectPut.put(Constants.TIMESTAMP, j10);
            }
            long j11 = eVar.f1209e;
            if (j11 > 0) {
                jSONObjectPut.put("session_time", j11);
            }
            gVar.f1218c = 1;
            objD = this.f1219a.d("outcomes/measure", jSONObjectPut, null, gVar);
            if (objD == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.q.b(objD);
        }
        A9.a aVar = (A9.a) objD;
        if (aVar.a()) {
            return Unit.f31176a;
        }
        throw new p120h9.a(aVar.f178a, aVar.f179b, aVar.f180c);
    }
}
