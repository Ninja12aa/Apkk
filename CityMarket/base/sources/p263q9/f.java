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
import p247p9.d;

/* JADX INFO: compiled from: ParamsBackendService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lorg/json/JSONObject;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
public final class f extends Lambda implements Function1<JSONObject, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I<d> f35284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f35285b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(I<d> i10, n nVar) {
        super(1);
        this.f35284a = i10;
        this.f35285b = nVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, p9.d] */
    @Override // p174kotlin.jvm.functions.Function1
    public final Unit invoke(JSONObject jSONObject) throws JSONException {
        JSONObject it = jSONObject;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f35285b.getClass();
        I i10 = new I();
        I i11 = new I();
        I i12 = new I();
        I i13 = new I();
        I i14 = new I();
        I i15 = new I();
        I i16 = new I();
        h.a(it, "direct", new i(i14));
        h.a(it, "indirect", new l(i15, i10, i11, i12, i13));
        h.a(it, "unattributed", new m(i16));
        this.f35284a.f31220a = new d((Integer) i10.f31220a, (Integer) i11.f31220a, (Integer) i12.f31220a, (Integer) i13.f31220a, (Boolean) i14.f31220a, (Boolean) i15.f31220a, (Boolean) i16.f31220a);
        return Unit.f31176a;
    }
}
