package Kb;

import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: JSONConverter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LJb/g;", "it", "Lorg/json/JSONObject;", "invoke", "(LJb/g;)Lorg/json/JSONObject;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
public final class e extends Lambda implements Function1<Jb.g, JSONObject> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f4369a = new e();

    public e() {
        super(1);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final JSONObject invoke(Jb.g gVar) {
        Jb.g it = gVar;
        Intrinsics.checkNotNullParameter(it, "it");
        return new JSONObject().put("sku", it.f3870a).put("iso", it.f3871b).put("amount", it.f3872c.toString());
    }
}
