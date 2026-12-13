package q2;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Parcelable;
import org.json.JSONException;
import org.json.JSONObject;
import p7.C1073K;
import s0.C1227b;

/* renamed from: q2.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1164i {

    /* renamed from: e, reason: collision with root package name */
    public static C1164i f15543e;

    /* renamed from: g, reason: collision with root package name */
    public static volatile C1164i f15545g;

    /* renamed from: a, reason: collision with root package name */
    public final C1227b f15546a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f15547b;

    /* renamed from: c, reason: collision with root package name */
    public Parcelable f15548c;

    /* renamed from: d, reason: collision with root package name */
    public static final C1073K f15542d = new C1073K();

    /* renamed from: f, reason: collision with root package name */
    public static final C1073K f15544f = new C1073K();

    public /* synthetic */ C1164i(C1227b c1227b, Object obj) {
        this.f15546a = c1227b;
        this.f15547b = obj;
    }

    public void a(F f9, boolean z8) {
        F f10 = (F) this.f15548c;
        this.f15548c = f9;
        if (z8) {
            SharedPreferences sharedPreferences = ((J5.D) this.f15547b).f3838a;
            if (f9 != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("id", f9.f15455a);
                    jSONObject.put("first_name", f9.f15456b);
                    jSONObject.put("middle_name", f9.f15457c);
                    jSONObject.put("last_name", f9.f15458d);
                    jSONObject.put("name", f9.f15459e);
                    Uri uri = f9.f15460f;
                    if (uri != null) {
                        jSONObject.put("link_uri", uri.toString());
                    }
                    Uri uri2 = f9.f15461t;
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
        if (f10 == null ? f9 == null : f10.equals(f9)) {
            return;
        }
        Intent intent = new Intent("com.facebook.sdk.ACTION_CURRENT_PROFILE_CHANGED");
        intent.putExtra("com.facebook.sdk.EXTRA_OLD_PROFILE", f10);
        intent.putExtra("com.facebook.sdk.EXTRA_NEW_PROFILE", f9);
        this.f15546a.c(intent);
    }
}
