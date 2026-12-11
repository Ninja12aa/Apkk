package N1;

import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: N1.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class DialogC0172m extends V {

    /* renamed from: g0, reason: collision with root package name */
    public static final /* synthetic */ int f2655g0 = 0;

    /* renamed from: f0, reason: collision with root package name */
    public boolean f2656f0;

    public static void g(DialogC0172m dialogC0172m) {
        super.cancel();
    }

    @Override // N1.V
    public final Bundle c(String str) {
        Bundle D5 = K.D(Uri.parse(str).getQuery());
        String string = D5.getString("bridge_args");
        D5.remove("bridge_args");
        if (!K.y(string)) {
            try {
                D5.putBundle("com.facebook.platform.protocol.BRIDGE_ARGS", AbstractC0165f.a(new JSONObject(string)));
            } catch (JSONException unused) {
                H1.w wVar = H1.w.f1987a;
            }
        }
        String string2 = D5.getString("method_results");
        D5.remove("method_results");
        if (!K.y(string2)) {
            try {
                D5.putBundle("com.facebook.platform.protocol.RESULT_ARGS", AbstractC0165f.a(new JSONObject(string2)));
            } catch (JSONException unused2) {
                H1.w wVar2 = H1.w.f1987a;
            }
        }
        D5.remove("version");
        D d4 = D.f2577a;
        int i5 = 0;
        if (!S1.a.b(D.class)) {
            try {
                i5 = D.f2580d[0].intValue();
            } catch (Throwable th) {
                S1.a.a(D.class, th);
            }
        }
        D5.putInt("com.facebook.platform.protocol.PROTOCOL_VERSION", i5);
        return D5;
    }

    @Override // N1.V, android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
        U u3 = this.f2618V;
        if (!this.f2625c0 || this.f2623a0 || u3 == null || !u3.isShown()) {
            super.cancel();
        } else {
            if (this.f2656f0) {
                return;
            }
            this.f2656f0 = true;
            u3.loadUrl("javascript:(function() {  var event = document.createEvent('Event');  event.initEvent('fbPlatformDialogMustClose',true,true);  document.dispatchEvent(event);})();");
            new Handler(Looper.getMainLooper()).postDelayed(new A.b(18, this), 1500L);
        }
    }
}
