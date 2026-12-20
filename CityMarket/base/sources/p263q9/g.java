package p263q9;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import org.json.JSONObject;
import p041c9.h;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.I;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p247p9.a;

/* JADX INFO: compiled from: ParamsBackendService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lorg/json/JSONObject;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
public final class g extends Lambda implements Function1<JSONObject, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I<a> f35286a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(I<a> i10) {
        super(1);
        this.f35286a = i10;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [T, p9.a] */
    @Override // p174kotlin.jvm.functions.Function1
    public final Unit invoke(JSONObject jSONObject) {
        JSONObject it = jSONObject;
        Intrinsics.checkNotNullParameter(it, "it");
        String strI = h.i("api_key", it);
        this.f35286a.f31220a = new a(h.i("project_id", it), h.i(HiAnalyticsConstant.BI_KEY_APP_ID, it), strI);
        return Unit.f31176a;
    }
}
