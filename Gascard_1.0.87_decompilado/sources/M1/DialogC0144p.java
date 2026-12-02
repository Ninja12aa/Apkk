package M1;

import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: M1.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class DialogC0144p extends d0 {
    public static final /* synthetic */ int h0 = 0;

    /* renamed from: g0, reason: collision with root package name */
    public boolean f2089g0;

    public static void g(DialogC0144p dialogC0144p) {
        super.cancel();
    }

    @Override // M1.d0
    public final Bundle c(String str) {
        Bundle E6 = T.E(Uri.parse(str).getQuery());
        String string = E6.getString("bridge_args");
        E6.remove("bridge_args");
        if (!T.y(string)) {
            try {
                E6.putBundle("com.facebook.platform.protocol.BRIDGE_ARGS", AbstractC0134f.a(new JSONObject(string)));
            } catch (JSONException unused) {
                t1.s sVar = t1.s.f12996a;
            }
        }
        String string2 = E6.getString("method_results");
        E6.remove("method_results");
        if (!T.y(string2)) {
            try {
                E6.putBundle("com.facebook.platform.protocol.RESULT_ARGS", AbstractC0134f.a(new JSONObject(string2)));
            } catch (JSONException unused2) {
                t1.s sVar2 = t1.s.f12996a;
            }
        }
        E6.remove("version");
        J j = J.f2006a;
        int i6 = 0;
        if (!R1.a.b(J.class)) {
            try {
                i6 = J.f2009d[0].intValue();
            } catch (Throwable th) {
                R1.a.a(th, J.class);
            }
        }
        E6.putInt("com.facebook.platform.protocol.PROTOCOL_VERSION", i6);
        return E6;
    }

    @Override // M1.d0, android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
        c0 c0Var = this.f2063Q;
        if (this.f2070d0 && !this.f2068b0 && c0Var != null && c0Var.isShown()) {
            if (this.f2089g0) {
                return;
            }
            this.f2089g0 = true;
            c0Var.loadUrl("javascript:(function() {  var event = document.createEvent('Event');  event.initEvent('fbPlatformDialogMustClose',true,true);  document.dispatchEvent(event);})();");
            new Handler(Looper.getMainLooper()).postDelayed(new A.d(14, this), 1500L);
            return;
        }
        super.cancel();
    }
}
