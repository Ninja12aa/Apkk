package p068e4;

import com.emarsys.mobileengage.iam.jsbridge.IamJsBridge;
import com.emarsys.mobileengage.iam.jsbridge.JSCommandFactory;
import org.json.JSONObject;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IamJsBridge f26667b;

    public /* synthetic */ a(IamJsBridge iamJsBridge, int i10) {
        this.f26666a = i10;
        this.f26667b = iamJsBridge;
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String property = (String) obj;
        JSONObject json = (JSONObject) obj2;
        switch (this.f26666a) {
            case 0:
                Intrinsics.checkNotNullParameter(property, "property");
                Intrinsics.checkNotNullParameter(json, "json");
                this.f26667b.f17019b.a(JSCommandFactory.CommandType.ON_COPY_TO_CLIPBOARD).invoke(property, json);
                break;
            default:
                Intrinsics.checkNotNullParameter(property, "property");
                Intrinsics.checkNotNullParameter(json, "json");
                this.f26667b.f17019b.a(JSCommandFactory.CommandType.ON_ME_EVENT).invoke(property, json);
                break;
        }
        return null;
    }
}
