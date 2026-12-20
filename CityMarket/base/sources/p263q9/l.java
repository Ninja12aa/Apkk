package p263q9;

import org.json.JSONException;
import org.json.JSONObject;
import p041c9.h;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.I;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: ParamsBackendService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "indirectJSON", "Lorg/json/JSONObject;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
public final class l extends Lambda implements Function1<JSONObject, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I<Boolean> f35293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I<Integer> f35294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ I<Integer> f35295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ I<Integer> f35296d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ I<Integer> f35297e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(I<Boolean> i10, I<Integer> i11, I<Integer> i12, I<Integer> i13, I<Integer> i14) {
        super(1);
        this.f35293a = i10;
        this.f35294b = i11;
        this.f35295c = i12;
        this.f35296d = i13;
        this.f35297e = i14;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Boolean] */
    @Override // p174kotlin.jvm.functions.Function1
    public final Unit invoke(JSONObject jSONObject) throws JSONException {
        JSONObject indirectJSON = jSONObject;
        Intrinsics.checkNotNullParameter(indirectJSON, "indirectJSON");
        this.f35293a.f31220a = h.d("enabled", indirectJSON);
        h.a(indirectJSON, "notification_attribution", new j(this.f35294b, this.f35295c));
        h.a(indirectJSON, "in_app_message_attribution", new k(this.f35296d, this.f35297e));
        return Unit.f31176a;
    }
}
