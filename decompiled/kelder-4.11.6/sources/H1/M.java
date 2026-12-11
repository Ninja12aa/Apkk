package H1;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import io.flutter.plugins.firebase.analytics.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class M {

    /* renamed from: d, reason: collision with root package name */
    public static final I3.a f1873d = new I3.a(6);

    /* renamed from: e, reason: collision with root package name */
    public static volatile M f1874e;

    /* renamed from: a, reason: collision with root package name */
    public final R0.b f1875a;

    /* renamed from: b, reason: collision with root package name */
    public final C0145b f1876b;

    /* renamed from: c, reason: collision with root package name */
    public L f1877c;

    public M(R0.b bVar, C0145b c0145b) {
        this.f1875a = bVar;
        this.f1876b = c0145b;
    }

    public final void a(L l6, boolean z2) {
        L l7 = this.f1877c;
        this.f1877c = l6;
        if (z2) {
            SharedPreferences sharedPreferences = this.f1876b.f1906a;
            if (l6 != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(ViewHierarchyConstants.ID_KEY, l6.f1866S);
                    jSONObject.put("first_name", l6.f1867T);
                    jSONObject.put("middle_name", l6.f1868U);
                    jSONObject.put("last_name", l6.f1869V);
                    jSONObject.put(Constants.NAME, l6.f1870W);
                    Uri uri = l6.f1871X;
                    if (uri != null) {
                        jSONObject.put("link_uri", uri.toString());
                    }
                    Uri uri2 = l6.f1872Y;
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
        if (l7 == null ? l6 == null : l7.equals(l6)) {
            return;
        }
        Intent intent = new Intent("com.facebook.sdk.ACTION_CURRENT_PROFILE_CHANGED");
        intent.putExtra("com.facebook.sdk.EXTRA_OLD_PROFILE", l7);
        intent.putExtra("com.facebook.sdk.EXTRA_NEW_PROFILE", l6);
        this.f1875a.c(intent);
    }
}
