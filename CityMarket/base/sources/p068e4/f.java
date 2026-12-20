package p068e4;

import com.emarsys.mobileengage.iam.jsbridge.JSCommandFactory;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.json.JSONObject;
import p020b4.e;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p252pe.a;
import p252pe.p;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26675a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ JSONObject f26676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ JSCommandFactory f26677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f26678d;

    public /* synthetic */ f(JSCommandFactory jSCommandFactory, String str, JSONObject jSONObject) {
        this.f26677c = jSCommandFactory;
        this.f26678d = str;
        this.f26676b = jSONObject;
    }

    public /* synthetic */ f(JSONObject jSONObject, JSCommandFactory jSCommandFactory, String str) {
        this.f26676b = jSONObject;
        this.f26677c = jSCommandFactory;
        this.f26678d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinkedHashMap linkedHashMap;
        Iterator<String> itKeys;
        switch (this.f26675a) {
            case 0:
                Function2<? super String, ? super JSONObject, Unit> function2 = this.f26677c.f17013f;
                if (function2 != null) {
                    function2.invoke(this.f26678d, this.f26676b);
                }
                break;
            default:
                JSONObject jSONObjectOptJSONObject = this.f26676b.optJSONObject("payload");
                if (jSONObjectOptJSONObject == null || (itKeys = jSONObjectOptJSONObject.keys()) == null) {
                    linkedHashMap = null;
                } else {
                    a<String> aVarA = p.a(itKeys);
                    linkedHashMap = new LinkedHashMap();
                    for (String str : aVarA) {
                        linkedHashMap.put(str, jSONObjectOptJSONObject.getString(str));
                    }
                }
                e eVar = this.f26677c.f17010c;
                String str2 = this.f26678d;
                Intrinsics.c(str2);
                eVar.b(str2, linkedHashMap, null);
                break;
        }
    }
}
