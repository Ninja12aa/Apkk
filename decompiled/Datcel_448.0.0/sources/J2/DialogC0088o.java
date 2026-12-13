package J2;

import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: J2.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class DialogC0088o extends Y {

    /* renamed from: B, reason: collision with root package name */
    public static final /* synthetic */ int f3570B = 0;

    /* renamed from: A, reason: collision with root package name */
    public boolean f3571A;

    public static void g(DialogC0088o dialogC0088o) {
        super.cancel();
    }

    @Override // J2.Y
    public final Bundle c(String str) {
        Bundle H8 = N.H(Uri.parse(str).getQuery());
        String string = H8.getString("bridge_args");
        H8.remove("bridge_args");
        if (!N.C(string)) {
            try {
                H8.putBundle("com.facebook.platform.protocol.BRIDGE_ARGS", AbstractC0079f.a(new JSONObject(string)));
            } catch (JSONException unused) {
                q2.s sVar = q2.s.f15565a;
            }
        }
        String string2 = H8.getString("method_results");
        H8.remove("method_results");
        if (!N.C(string2)) {
            try {
                H8.putBundle("com.facebook.platform.protocol.RESULT_ARGS", AbstractC0079f.a(new JSONObject(string2)));
            } catch (JSONException unused2) {
                q2.s sVar2 = q2.s.f15565a;
            }
        }
        H8.remove("version");
        E e9 = E.f3479a;
        int i9 = 0;
        if (!O2.a.b(E.class)) {
            try {
                i9 = E.f3482d[0].intValue();
            } catch (Throwable th) {
                O2.a.a(th, E.class);
            }
        }
        H8.putInt("com.facebook.platform.protocol.PROTOCOL_VERSION", i9);
        return H8;
    }

    @Override // J2.Y, android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
        X x8 = this.f3531d;
        if (!this.f3538x || this.f3536v || x8 == null || !x8.isShown()) {
            super.cancel();
        } else {
            if (this.f3571A) {
                return;
            }
            this.f3571A = true;
            x8.loadUrl("javascript:(function() {  var event = document.createEvent('Event');  event.initEvent('fbPlatformDialogMustClose',true,true);  document.dispatchEvent(event);})();");
            new Handler(Looper.getMainLooper()).postDelayed(new A6.m(this, 13), 1500L);
        }
    }
}
