package f5;

import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: f5.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0985h implements io.flutter.plugin.common.d {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ V0.a f7545H;

    public C0985h(V0.a aVar) {
        this.f7545H = aVar;
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        String str;
        V0.a aVar = this.f7545H;
        if (((A2.f) aVar.f4559M) == null) {
            return;
        }
        if (!methodCall.f7810a.equals("Localization.getStringResource")) {
            ((io.flutter.plugin.common.a) result).b();
            return;
        }
        JSONObject jSONObject = (JSONObject) methodCall.f7811b;
        try {
            String string = jSONObject.getString("key");
            if (jSONObject.has("locale")) {
                str = jSONObject.getString("locale");
            } else {
                str = null;
            }
            ((io.flutter.plugin.common.a) result).a(((A2.f) aVar.f4559M).g(string, str));
        } catch (JSONException e5) {
            ((io.flutter.plugin.common.a) result).c("error", e5.getMessage(), null);
        }
    }
}
