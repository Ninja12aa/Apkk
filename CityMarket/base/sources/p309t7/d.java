package p309t7;

import android.os.Bundle;
import androidx.annotation.NonNull;
import io.flutter.plugins.firebase.analytics.Constants;
import org.json.JSONException;
import org.json.JSONObject;
import p293s7.f;
import p325u7.a;
import p325u7.b;

/* JADX INFO: compiled from: BreadcrumbAnalyticsEventReceiver.java */
/* JADX INFO: loaded from: classes.dex */
public class d implements b, b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f36189a;

    @NonNull
    public static String c(@NonNull Bundle bundle, @NonNull String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (String str2 : bundle.keySet()) {
            jSONObject2.put(str2, bundle.get(str2));
        }
        jSONObject.put(Constants.NAME, str);
        jSONObject.put(Constants.PARAMETERS, jSONObject2);
        return jSONObject.toString();
    }

    @Override // p325u7.b
    public final void a(a aVar) {
        this.f36189a = aVar;
        f.f35828b.b("Registered Firebase Analytics event receiver for breadcrumbs", null);
    }

    @Override // p309t7.b
    public final void b(@NonNull Bundle bundle, @NonNull String str) {
        a aVar = this.f36189a;
        if (aVar != null) {
            try {
                aVar.a("$A$:" + c(bundle, str));
            } catch (JSONException unused) {
                f.f35828b.g("Unable to serialize Firebase Analytics event to breadcrumb.", null);
            }
        }
    }
}
