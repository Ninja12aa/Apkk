package p068e4;

import Cc.i;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.emarsys.mobileengage.iam.jsbridge.IamJsBridge;
import com.emarsys.mobileengage.iam.jsbridge.JSCommandFactory;
import java.util.concurrent.CountDownLatch;
import org.json.JSONObject;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.F;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f26671b;

    public /* synthetic */ c(Object obj, int i10) {
        this.f26670a = i10;
        this.f26671b = obj;
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Exception {
        String property = (String) obj;
        JSONObject json = (JSONObject) obj2;
        switch (this.f26670a) {
            case 0:
                Intrinsics.checkNotNullParameter(property, "property");
                Intrinsics.checkNotNullParameter(json, "json");
                ((IamJsBridge) this.f26671b).f17019b.a(JSCommandFactory.CommandType.ON_BUTTON_CLICKED).invoke(property, json);
                return null;
            default:
                Intrinsics.checkNotNullParameter(json, "<unused var>");
                JSCommandFactory jSCommandFactory = (JSCommandFactory) this.f26671b;
                Activity activityA = jSCommandFactory.f17008a.a();
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(property));
                F f10 = new F();
                f10.f31217a = true;
                if (activityA == null) {
                    throw new Exception("UI unavailable!");
                }
                CountDownLatch countDownLatch = new CountDownLatch(1);
                jSCommandFactory.f17009b.b(new i(activityA, intent, f10, countDownLatch, 5));
                countDownLatch.await();
                if (f10.f31217a) {
                    return Unit.f31176a;
                }
                throw new Exception("Url cannot be handled by any application!");
        }
    }
}
