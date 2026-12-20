package Oa;

import B.l;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.onesignal.core.internal.device.IDeviceService;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotificationBackendService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LOa/c;", "LNa/a;", "LA9/b;", "_httpClient", "<init>", "(LA9/b;)V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class c implements Na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final A9.b f5542a;

    public c(@NotNull A9.b _httpClient) {
        Intrinsics.checkNotNullParameter(_httpClient, "_httpClient");
        this.f5542a = _httpClient;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // Na.a
    @Nullable
    public final Object a(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull IDeviceService.DeviceType deviceType, @NotNull p077ed.c cVar) throws JSONException, p120h9.a {
        b bVar;
        if (cVar instanceof b) {
            bVar = (b) cVar;
            int i10 = bVar.f5541c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f5541c = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, cVar);
            }
        } else {
            bVar = new b(this, cVar);
        }
        Object objC = bVar.f5539a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar.f5541c;
        if (i11 == 0) {
            q.b(objC);
            JSONObject jSONObjectPut = new JSONObject().put(HiAnalyticsConstant.BI_KEY_APP_ID, str).put("player_id", str3).put("device_type", deviceType.getValue());
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            String strK = android.support.v4.media.session.c.k("notifications/", str2, "/report_received");
            bVar.f5541c = 1;
            objC = this.f5542a.c(strK, jSONObjectPut, null, bVar);
            if (objC == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(objC);
        }
        A9.a aVar = (A9.a) objC;
        if (aVar.a()) {
            return Unit.f31176a;
        }
        throw new p120h9.a(aVar.f178a, aVar.f179b, aVar.f180c);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // Na.a
    @Nullable
    public final Object b(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull IDeviceService.DeviceType deviceType, @NotNull p077ed.c cVar) throws JSONException, p120h9.a {
        a aVar;
        if (cVar instanceof a) {
            aVar = (a) cVar;
            int i10 = aVar.f5538c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f5538c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, cVar);
            }
        } else {
            aVar = new a(this, cVar);
        }
        Object objC = aVar.f5536a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f5538c;
        if (i11 == 0) {
            q.b(objC);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(HiAnalyticsConstant.BI_KEY_APP_ID, str);
            jSONObject.put("player_id", str3);
            jSONObject.put("opened", true);
            jSONObject.put("device_type", deviceType.getValue());
            String strK = l.k("notifications/", str2);
            aVar.f5538c = 1;
            objC = this.f5542a.c(strK, jSONObject, null, aVar);
            if (objC == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(objC);
        }
        A9.a aVar2 = (A9.a) objC;
        if (aVar2.a()) {
            return Unit.f31176a;
        }
        throw new p120h9.a(aVar2.f178a, aVar2.f179b, aVar2.f180c);
    }
}
