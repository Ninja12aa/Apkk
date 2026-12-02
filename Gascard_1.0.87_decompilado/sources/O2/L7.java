package O2;

import android.content.Intent;
import android.content.SharedPreferences;
import com.facebook.AuthenticationTokenManager$CurrentAuthenticationTokenChangedBroadcastReceiver;
import m4.C1402a;
import org.json.JSONException;
import t1.C1701g;
import t1.C1704j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class L7 {
    public static void a(C1701g c1701g) {
        boolean equals;
        C1402a c1402a = C1704j.f12974d;
        C1704j c1704j = C1704j.f12975e;
        if (c1704j == null) {
            synchronized (c1402a) {
                c1704j = C1704j.f12975e;
                if (c1704j == null) {
                    G0.c a6 = G0.c.a(t1.s.a());
                    G5.i.e("getInstance(applicationContext)", a6);
                    C1704j c1704j2 = new C1704j(a6, new io.flutter.plugin.editing.a(14));
                    C1704j.f12975e = c1704j2;
                    c1704j = c1704j2;
                }
            }
        }
        io.flutter.plugin.editing.a aVar = (io.flutter.plugin.editing.a) c1704j.f12979b;
        C1701g c1701g2 = (C1701g) c1704j.f12980c;
        c1704j.f12980c = c1701g;
        if (c1701g != null) {
            try {
                ((SharedPreferences) aVar.f7823L).edit().putString("com.facebook.AuthenticationManager.CachedAuthenticationToken", c1701g.a().toString()).apply();
            } catch (JSONException unused) {
            }
        } else {
            ((SharedPreferences) aVar.f7823L).edit().remove("com.facebook.AuthenticationManager.CachedAuthenticationToken").apply();
            M1.T.c(t1.s.a());
        }
        if (c1701g2 == null) {
            if (c1701g == null) {
                equals = true;
            } else {
                equals = false;
            }
        } else {
            equals = c1701g2.equals(c1701g);
        }
        if (!equals) {
            Intent intent = new Intent(t1.s.a(), (Class<?>) AuthenticationTokenManager$CurrentAuthenticationTokenChangedBroadcastReceiver.class);
            intent.setAction("com.facebook.sdk.ACTION_CURRENT_AUTHENTICATION_TOKEN_CHANGED");
            intent.putExtra("com.facebook.sdk.EXTRA_OLD_AUTHENTICATION_TOKEN", c1701g2);
            intent.putExtra("com.facebook.sdk.EXTRA_NEW_AUTHENTICATION_TOKEN", c1701g);
            c1704j.f12978a.c(intent);
        }
    }
}
