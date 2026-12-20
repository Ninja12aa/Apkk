package p068e4;

import com.emarsys.mobileengage.iam.jsbridge.IamJsBridge;
import com.emarsys.mobileengage.iam.jsbridge.JSCommandFactory;
import org.json.JSONObject;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IamJsBridge f26669b;

    public /* synthetic */ b(IamJsBridge iamJsBridge, int i10) {
        this.f26668a = i10;
        this.f26669b = iamJsBridge;
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String property = (String) obj;
        JSONObject json = (JSONObject) obj2;
        switch (this.f26668a) {
            case 0:
                Intrinsics.checkNotNullParameter(property, "property");
                Intrinsics.checkNotNullParameter(json, "json");
                boolean zOptBoolean = json.optBoolean("keepInAppOpen", false);
                IamJsBridge iamJsBridge = this.f26669b;
                if (!zOptBoolean) {
                    iamJsBridge.f17019b.a(JSCommandFactory.CommandType.ON_CLOSE).invoke(null, new JSONObject());
                }
                iamJsBridge.f17019b.a(JSCommandFactory.CommandType.ON_OPEN_EXTERNAL_URL).invoke(property, json);
                break;
            default:
                Intrinsics.checkNotNullParameter(property, "property");
                Intrinsics.checkNotNullParameter(json, "json");
                this.f26669b.f17019b.a(JSCommandFactory.CommandType.ON_APP_EVENT).invoke(property, json);
                break;
        }
        return null;
    }
}
