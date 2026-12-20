package V9;

import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.List;
import java.util.Map;
import org.json.JSONException;

/* JADX INFO: compiled from: OneSignalUser.java */
/* JADX INFO: loaded from: classes3.dex */
public class l extends V9.a implements MethodChannel.MethodCallHandler, p012ac.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static l f8601e;

    /* JADX INFO: compiled from: OneSignalUser.java */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodCall f8602a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MethodChannel.Result f8603b;

        public a(MethodCall methodCall, MethodChannel.Result result) {
            this.f8602a = methodCall;
            this.f8603b = result;
        }

        @Override // java.lang.Runnable
        public final void run() {
            l lVar = l.f8601e;
            l lVar2 = l.this;
            lVar2.getClass();
            MethodCall methodCall = this.f8602a;
            boolean zContentEquals = methodCall.method.contentEquals("OneSignal#setLanguage");
            MethodChannel.Result result = this.f8603b;
            if (zContentEquals) {
                p025b9.f.e().c((String) methodCall.argument("language"));
                lVar2.p(null, result);
                return;
            }
            if (methodCall.method.contentEquals("OneSignal#getOnesignalId")) {
                String strB = p025b9.f.e().b();
                lVar2.p(strB.isEmpty() ? null : strB, result);
                return;
            }
            if (methodCall.method.contentEquals("OneSignal#getExternalId")) {
                String strI = p025b9.f.e().i();
                lVar2.p(strI.isEmpty() ? null : strI, result);
                return;
            }
            if (methodCall.method.contentEquals("OneSignal#addAliases")) {
                try {
                    p025b9.f.e().f((Map) methodCall.arguments);
                    lVar2.p(null, result);
                    return;
                } catch (ClassCastException e10) {
                    lVar2.n(result, "addAliases failed with error: " + e10.getMessage() + "\n" + e10.getStackTrace());
                    return;
                }
            }
            if (methodCall.method.contentEquals("OneSignal#removeAliases")) {
                try {
                    p025b9.f.e().e((List) methodCall.arguments);
                    lVar2.p(null, result);
                    return;
                } catch (ClassCastException e11) {
                    lVar2.n(result, "removeAliases failed with error: " + e11.getMessage() + "\n" + e11.getStackTrace());
                    return;
                }
            }
            if (methodCall.method.contentEquals("OneSignal#addEmail")) {
                p025b9.f.e().n((String) methodCall.arguments);
                lVar2.p(null, result);
                return;
            }
            if (methodCall.method.contentEquals("OneSignal#removeEmail")) {
                p025b9.f.e().o((String) methodCall.arguments);
                lVar2.p(null, result);
                return;
            }
            if (methodCall.method.contentEquals("OneSignal#addSms")) {
                p025b9.f.e().h((String) methodCall.arguments);
                lVar2.p(null, result);
                return;
            }
            if (methodCall.method.contentEquals("OneSignal#removeSms")) {
                p025b9.f.e().r((String) methodCall.arguments);
                lVar2.p(null, result);
                return;
            }
            if (methodCall.method.contentEquals("OneSignal#addTags")) {
                try {
                    p025b9.f.e().d((Map) methodCall.arguments);
                    lVar2.p(null, result);
                    return;
                } catch (ClassCastException e12) {
                    lVar2.n(result, "addTags failed with error: " + e12.getMessage() + "\n" + e12.getStackTrace());
                    return;
                }
            }
            if (methodCall.method.contentEquals("OneSignal#removeTags")) {
                try {
                    p025b9.f.e().p((List) methodCall.arguments);
                    lVar2.p(null, result);
                    return;
                } catch (ClassCastException e13) {
                    lVar2.n(result, "deleteTags failed with error: " + e13.getMessage() + "\n" + e13.getStackTrace());
                    return;
                }
            }
            if (methodCall.method.contentEquals("OneSignal#getTags")) {
                lVar2.p(p025b9.f.e().k(), result);
                return;
            }
            if (methodCall.method.contentEquals("OneSignal#lifecycleInit")) {
                p025b9.f.e().g(lVar2);
                p025b9.f.e().m(lVar2);
                lVar2.p(null, result);
            } else if (!methodCall.method.contentEquals("OneSignal#trackEvent")) {
                lVar2.o(result);
            } else {
                p025b9.f.e().q((String) methodCall.argument(Constants.NAME), (Map) methodCall.argument("properties"));
                lVar2.p(null, result);
            }
        }
    }

    private l() {
    }

    public static l s() {
        if (f8601e == null) {
            f8601e = new l();
        }
        return f8601e;
    }

    @Override // p012ac.a
    public final void e(p012ac.b bVar) {
        try {
            l("OneSignal#onUserStateChange", j.g(bVar));
        } catch (JSONException e10) {
            e10.getStackTrace();
            S9.a.c("Encountered an error attempting to convert UserChangedState object to hash map:" + e10.toString(), null);
        }
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        q(result, new a(methodCall, result));
    }
}
