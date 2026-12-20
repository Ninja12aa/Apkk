package p263q9;

import com.onesignal.debug.LogLevel;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.I;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p247p9.f;

/* JADX INFO: compiled from: ParamsBackendService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lorg/json/JSONObject;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
public final class h extends Lambda implements Function1<JSONObject, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I<f> f35287a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(I<f> i10) {
        super(1);
        this.f35287a = i10;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, p9.f] */
    @Override // p174kotlin.jvm.functions.Function1
    public final Unit invoke(JSONObject jSONObject) {
        JSONObject it = jSONObject;
        Intrinsics.checkNotNullParameter(it, "it");
        LogLevel.Companion companion = LogLevel.INSTANCE;
        String strI = p041c9.h.i("log_level", it);
        companion.getClass();
        this.f35287a.f31220a = new f(LogLevel.Companion.a(strI), false, 2, null);
        return Unit.f31176a;
    }
}
