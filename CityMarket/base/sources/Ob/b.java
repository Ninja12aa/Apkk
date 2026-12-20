package Ob;

import B9.i;
import com.onesignal.core.internal.operations.ExecutionResult;
import io.flutter.plugins.firebase.analytics.Constants;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.q;
import okhttp3.internal.ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CustomEventBackendService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LOb/b;", "LNb/a;", "LA9/b;", "httpClient", "<init>", "(LA9/b;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class b implements Nb.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final A9.b f5546a;

    public b(@NotNull A9.b httpClient) {
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        this.f5546a = httpClient;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    @Override // Nb.a
    @Nullable
    public final Object a(@NotNull String str, @NotNull String str2, @Nullable String str3, long j10, @NotNull String str4, @Nullable String str5, @NotNull d dVar, @Nullable String str6, @NotNull p077ed.c cVar) throws JSONException, p120h9.a {
        a aVar;
        if (cVar instanceof a) {
            aVar = (a) cVar;
            int i10 = aVar.f5545c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f5545c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, cVar);
            }
        } else {
            aVar = new a(this, cVar);
        }
        Object objD = aVar.f5543a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f5545c;
        if (i11 == 0) {
            q.b(objD);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Constants.NAME, str4);
            jSONObject.put("onesignal_id", str2);
            if (str3 != null) {
                jSONObject.put("external_id", str3);
            }
            p041c9.b.f16539a.getClass();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            Unit unit = Unit.f31176a;
            jSONObject.put(io.flutter.plugins.firebase.crashlytics.Constants.TIMESTAMP, simpleDateFormat.format(new Long(j10)));
            JSONObject jSONObject2 = str5 != null ? new JSONObject(str5) : new JSONObject();
            jSONObject2.put("os_sdk", dVar.a());
            jSONObject.put("payload", jSONObject2);
            JSONObject jSONObjectPut = new JSONObject().put("events", new JSONArray().put(jSONObject));
            Intrinsics.c(jSONObjectPut);
            i iVar = new i(null, null, null, null, str6, 15, null);
            aVar.f5545c = 1;
            objD = this.f5546a.d("apps/" + str + "/custom_events", jSONObjectPut, iVar, aVar);
            if (objD == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(objD);
        }
        A9.a aVar2 = (A9.a) objD;
        if (aVar2.a()) {
            return new E9.a(ExecutionResult.SUCCESS, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
        }
        throw new p120h9.a(aVar2.f178a, aVar2.f179b, aVar2.f180c);
    }
}
