package r2;

import J2.AbstractC0082i;
import J2.C0076c;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.tika.utils.StringUtils;
import org.json.JSONArray;
import org.json.JSONObject;
import q2.D;
import q2.z;

/* renamed from: r2.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1205s implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15713a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f15714b;

    public /* synthetic */ RunnableC1205s(String str, int i9) {
        this.f15713a = i9;
        this.f15714b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Locale locale = null;
        switch (this.f15713a) {
            case 0:
                String str = this.f15714b;
                if (O2.a.b(C1206t.class)) {
                    return;
                }
                try {
                    if (!C1206t.f15717c.get()) {
                        C1206t.f15715a.b();
                    }
                    SharedPreferences sharedPreferences = C1206t.f15716b;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putString("com.facebook.appevents.UserDataStore.internalUserData", str).apply();
                        return;
                    } else {
                        kotlin.jvm.internal.k.k("sharedPreferences");
                        throw null;
                    }
                } catch (Throwable th) {
                    O2.a.a(th, C1206t.class);
                    return;
                }
            default:
                String str2 = this.f15714b;
                if (O2.a.b(u2.d.class)) {
                    return;
                }
                try {
                    Bundle bundle = new Bundle();
                    C0076c b9 = AbstractC0082i.b(q2.s.a());
                    JSONArray jSONArray = new JSONArray();
                    String str3 = Build.MODEL;
                    if (str3 == null) {
                        str3 = StringUtils.EMPTY;
                    }
                    jSONArray.put(str3);
                    if ((b9 != null ? b9.a() : null) != null) {
                        jSONArray.put(b9.a());
                    } else {
                        jSONArray.put(StringUtils.EMPTY);
                    }
                    jSONArray.put("0");
                    jSONArray.put(D2.e.q() ? "1" : "0");
                    try {
                        locale = q2.s.a().getResources().getConfiguration().locale;
                    } catch (Exception unused) {
                    }
                    if (locale == null) {
                        locale = Locale.getDefault();
                        kotlin.jvm.internal.k.e(locale, "getDefault()");
                    }
                    jSONArray.put(locale.getLanguage() + '_' + locale.getCountry());
                    String jSONArray2 = jSONArray.toString();
                    kotlin.jvm.internal.k.e(jSONArray2, "extInfoArray.toString()");
                    bundle.putString("device_session_id", u2.d.a());
                    bundle.putString("extinfo", jSONArray2);
                    String str4 = z.f15587j;
                    boolean z8 = true;
                    JSONObject jSONObject = new z(null, String.format(Locale.US, "%s/app_indexing_session", Arrays.copyOf(new Object[]{str2}, 1)), bundle, D.f15448b, null).c().f15444b;
                    AtomicBoolean atomicBoolean = u2.d.f16500g;
                    if (jSONObject == null || !jSONObject.optBoolean("is_app_indexing_enabled", false)) {
                        z8 = false;
                    }
                    atomicBoolean.set(z8);
                    if (atomicBoolean.get()) {
                        u2.k kVar = u2.d.f16497d;
                        if (kVar != null) {
                            kVar.c();
                        }
                    } else {
                        u2.d.f16498e = null;
                    }
                    u2.d.f16501h = false;
                    return;
                } catch (Throwable th2) {
                    O2.a.a(th2, u2.d.class);
                    return;
                }
        }
    }
}
