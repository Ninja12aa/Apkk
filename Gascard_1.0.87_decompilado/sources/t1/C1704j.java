package t1;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Parcelable;
import io.sentry.protocol.User;
import m4.C1402a;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: t1.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1704j {

    /* renamed from: e, reason: collision with root package name */
    public static C1704j f12975e;

    /* renamed from: g, reason: collision with root package name */
    public static volatile C1704j f12977g;

    /* renamed from: a, reason: collision with root package name */
    public final G0.c f12978a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f12979b;

    /* renamed from: c, reason: collision with root package name */
    public Parcelable f12980c;

    /* renamed from: d, reason: collision with root package name */
    public static final C1402a f12974d = new Object();

    /* renamed from: f, reason: collision with root package name */
    public static final F3.f f12976f = new F3.f(17);

    public /* synthetic */ C1704j(G0.c cVar, Object obj) {
        this.f12978a = cVar;
        this.f12979b = obj;
    }

    public void a(G g6, boolean z3) {
        boolean equals;
        SharedPreferences sharedPreferences = ((O3.A) this.f12979b).f3153a;
        G g7 = (G) this.f12980c;
        this.f12980c = g6;
        if (z3) {
            if (g6 != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(User.JsonKeys.ID, g6.f12897H);
                    jSONObject.put("first_name", g6.f12898L);
                    jSONObject.put("middle_name", g6.f12899M);
                    jSONObject.put("last_name", g6.f12900Q);
                    jSONObject.put("name", g6.f12901X);
                    Uri uri = g6.f12902Y;
                    if (uri != null) {
                        jSONObject.put("link_uri", uri.toString());
                    }
                    Uri uri2 = g6.f12903Z;
                    if (uri2 != null) {
                        jSONObject.put("picture_uri", uri2.toString());
                    }
                } catch (JSONException unused) {
                    jSONObject = null;
                }
                if (jSONObject != null) {
                    sharedPreferences.edit().putString("com.facebook.ProfileManager.CachedProfile", jSONObject.toString()).apply();
                }
            } else {
                sharedPreferences.edit().remove("com.facebook.ProfileManager.CachedProfile").apply();
            }
        }
        if (g7 == null) {
            if (g6 == null) {
                equals = true;
            } else {
                equals = false;
            }
        } else {
            equals = g7.equals(g6);
        }
        if (!equals) {
            Intent intent = new Intent("com.facebook.sdk.ACTION_CURRENT_PROFILE_CHANGED");
            intent.putExtra("com.facebook.sdk.EXTRA_OLD_PROFILE", g7);
            intent.putExtra("com.facebook.sdk.EXTRA_NEW_PROFILE", g6);
            this.f12978a.c(intent);
        }
    }
}
