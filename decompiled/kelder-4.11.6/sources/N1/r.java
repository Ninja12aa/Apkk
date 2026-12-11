package N1;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.facebook.appevents.internal.AutomaticAnalyticsLogger;
import com.facebook.appevents.ondeviceprocessing.OnDeviceProcessingManager;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final /* synthetic */ class r implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f2701S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Context f2702T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ String f2703U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ String f2704V;

    public /* synthetic */ r(Context context, String str, String str2) {
        this.f2701S = 0;
        this.f2703U = str;
        this.f2702T = context;
        this.f2704V = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JSONObject jSONObject;
        switch (this.f2701S) {
            case 0:
                String str = this.f2703U;
                Context context = this.f2702T;
                String str2 = this.f2704V;
                C0177s c0177s = C0177s.f2705a;
                JSONObject a3 = C0177s.a();
                if (a3.length() != 0) {
                    C0177s.e(a3, str);
                    context.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).edit().putString(str2, a3.toString()).apply();
                    C0177s.f2709e = Long.valueOf(System.currentTimeMillis());
                }
                C0177s.f();
                C0177s.f2706b.set(false);
                return;
            case 1:
                Context context2 = this.f2702T;
                String str3 = this.f2703U;
                String str4 = this.f2704V;
                SharedPreferences sharedPreferences = context2.getSharedPreferences("com.facebook.internal.preferences.APP_SETTINGS", 0);
                C0178t c0178t = null;
                String string = sharedPreferences.getString(str3, null);
                boolean y6 = K.y(string);
                w wVar = w.f2740a;
                if (!y6) {
                    if (string == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    try {
                        jSONObject = new JSONObject(string);
                    } catch (JSONException unused) {
                        H1.w wVar2 = H1.w.f1987a;
                        jSONObject = null;
                    }
                    if (jSONObject != null) {
                        c0178t = w.e(jSONObject, str4);
                    }
                }
                JSONObject a6 = w.a();
                w.e(a6, str4);
                sharedPreferences.edit().putString(str3, a6.toString()).apply();
                if (c0178t != null) {
                    String str5 = c0178t.f2719i;
                    if (!w.f2745f && str5.length() > 0) {
                        w.f2745f = true;
                        Log.w("w", str5);
                    }
                }
                C0177s c0177s2 = C0177s.f2705a;
                JSONObject a7 = C0177s.a();
                H1.w.a().getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).edit().putString(String.format("com.facebook.internal.APP_GATEKEEPERS.%s", Arrays.copyOf(new Object[]{str4}, 1)), a7.toString()).apply();
                C0177s.e(a7, str4);
                AutomaticAnalyticsLogger.logActivateAppEvent();
                w.f2743d.set(w.f2742c.containsKey(str4) ? EnumC0179u.f2737U : EnumC0179u.f2738V);
                wVar.j();
                return;
            default:
                OnDeviceProcessingManager.sendInstallEventAsync$lambda$0(this.f2702T, this.f2703U, this.f2704V);
                return;
        }
    }

    public /* synthetic */ r(Context context, String str, String str2, int i5) {
        this.f2701S = i5;
        this.f2702T = context;
        this.f2703U = str;
        this.f2704V = str2;
    }
}
