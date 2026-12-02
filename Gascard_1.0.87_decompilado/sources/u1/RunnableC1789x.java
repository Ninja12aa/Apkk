package u1;

import M1.AbstractC0138j;
import M1.C0131c;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;
import t1.C1693A;
import t1.E;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u1.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1789x implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f13473H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ String f13474L;

    public /* synthetic */ RunnableC1789x(String str, int i6) {
        this.f13473H = i6;
        this.f13474L = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        Locale locale = null;
        switch (this.f13473H) {
            case 0:
                String str2 = this.f13474L;
                if (!R1.a.b(C1790y.class)) {
                    try {
                        if (!C1790y.f13477c.get()) {
                            C1790y.f13475a.b();
                        }
                        SharedPreferences sharedPreferences = C1790y.f13476b;
                        if (sharedPreferences != null) {
                            sharedPreferences.edit().putString("com.facebook.appevents.UserDataStore.internalUserData", str2).apply();
                            return;
                        } else {
                            G5.i.i("sharedPreferences");
                            throw null;
                        }
                    } catch (Throwable th) {
                        R1.a.a(th, C1790y.class);
                        return;
                    }
                }
                return;
            default:
                String str3 = this.f13474L;
                String str4 = "0";
                if (!R1.a.b(x1.d.class)) {
                    try {
                        Bundle bundle = new Bundle();
                        C0131c a6 = AbstractC0138j.a(t1.s.a());
                        JSONArray jSONArray = new JSONArray();
                        String str5 = Build.MODEL;
                        if (str5 == null) {
                            str5 = "";
                        }
                        jSONArray.put(str5);
                        if (a6 != null) {
                            str = a6.a();
                        } else {
                            str = null;
                        }
                        if (str != null) {
                            jSONArray.put(a6.a());
                        } else {
                            jSONArray.put("");
                        }
                        jSONArray.put("0");
                        if (G1.e.b()) {
                            str4 = "1";
                        }
                        jSONArray.put(str4);
                        try {
                            locale = t1.s.a().getResources().getConfiguration().locale;
                        } catch (Exception unused) {
                        }
                        if (locale == null) {
                            locale = Locale.getDefault();
                            G5.i.e("getDefault()", locale);
                        }
                        jSONArray.put(locale.getLanguage() + '_' + locale.getCountry());
                        String jSONArray2 = jSONArray.toString();
                        G5.i.e("extInfoArray.toString()", jSONArray2);
                        bundle.putString("device_session_id", x1.d.a());
                        bundle.putString("extinfo", jSONArray2);
                        String str6 = C1693A.j;
                        boolean z3 = true;
                        JSONObject jSONObject = new C1693A(null, String.format(Locale.US, "%s/app_indexing_session", Arrays.copyOf(new Object[]{str3}, 1)), bundle, E.POST, null).c().f12894b;
                        AtomicBoolean atomicBoolean = x1.d.f14016g;
                        if (jSONObject == null || !jSONObject.optBoolean("is_app_indexing_enabled", false)) {
                            z3 = false;
                        }
                        atomicBoolean.set(z3);
                        if (!atomicBoolean.get()) {
                            x1.d.f14014e = null;
                        } else {
                            x1.j jVar = x1.d.f14013d;
                            if (jVar != null) {
                                jVar.c();
                            }
                        }
                        x1.d.f14017h = false;
                        return;
                    } catch (Throwable th2) {
                        R1.a.a(th2, x1.d.class);
                        return;
                    }
                }
                return;
        }
    }
}
