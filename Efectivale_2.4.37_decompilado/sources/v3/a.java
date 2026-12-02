package v3;

import android.text.TextUtils;
import com.google.firebase.crashlytics.internal.common.l;
import com.google.firebase.crashlytics.internal.settings.network.SettingsSpiCall;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import n3.e;
import org.json.JSONObject;
import r3.b;
import r3.c;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a implements SettingsSpiCall {

    /* renamed from: a, reason: collision with root package name */
    private final String f15319a;

    /* renamed from: b, reason: collision with root package name */
    private final b f15320b;

    /* renamed from: c, reason: collision with root package name */
    private final e f15321c;

    public a(String str, b bVar) {
        this(str, bVar, e.f());
    }

    private r3.a b(r3.a aVar, u3.e eVar) {
        c(aVar, "X-CRASHLYTICS-GOOGLE-APP-ID", eVar.f15279a);
        c(aVar, "X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        c(aVar, "X-CRASHLYTICS-API-CLIENT-VERSION", l.i());
        c(aVar, "Accept", "application/json");
        c(aVar, "X-CRASHLYTICS-DEVICE-MODEL", eVar.f15280b);
        c(aVar, "X-CRASHLYTICS-OS-BUILD-VERSION", eVar.f15281c);
        c(aVar, "X-CRASHLYTICS-OS-DISPLAY-VERSION", eVar.f15282d);
        c(aVar, "X-CRASHLYTICS-INSTALLATION-ID", eVar.f15283e.a());
        return aVar;
    }

    private void c(r3.a aVar, String str, String str2) {
        if (str2 != null) {
            aVar.d(str, str2);
        }
    }

    private JSONObject e(String str) {
        try {
            return new JSONObject(str);
        } catch (Exception e6) {
            this.f15321c.l("Failed to parse settings JSON from " + this.f15319a, e6);
            this.f15321c.k("Settings response " + str);
            return null;
        }
    }

    private Map f(u3.e eVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("build_version", eVar.f15286h);
        hashMap.put("display_version", eVar.f15285g);
        hashMap.put("source", Integer.toString(eVar.f15287i));
        String str = eVar.f15284f;
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("instance", str);
        }
        return hashMap;
    }

    @Override // com.google.firebase.crashlytics.internal.settings.network.SettingsSpiCall
    public JSONObject a(u3.e eVar, boolean z6) {
        if (z6) {
            try {
                Map f6 = f(eVar);
                r3.a b7 = b(d(f6), eVar);
                this.f15321c.b("Requesting settings from " + this.f15319a);
                this.f15321c.i("Settings query params were: " + f6);
                return g(b7.c());
            } catch (IOException e6) {
                this.f15321c.e("Settings request failed.", e6);
                return null;
            }
        }
        throw new RuntimeException("An invalid data collection token was used.");
    }

    protected r3.a d(Map map) {
        return this.f15320b.a(this.f15319a, map).d("User-Agent", "Crashlytics Android SDK/" + l.i()).d("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
    }

    JSONObject g(c cVar) {
        int b7 = cVar.b();
        this.f15321c.i("Settings response code was: " + b7);
        if (h(b7)) {
            return e(cVar.a());
        }
        this.f15321c.d("Settings request failed; (status: " + b7 + ") from " + this.f15319a);
        return null;
    }

    boolean h(int i6) {
        if (i6 != 200 && i6 != 201 && i6 != 202 && i6 != 203) {
            return false;
        }
        return true;
    }

    a(String str, b bVar, e eVar) {
        if (str != null) {
            this.f15321c = eVar;
            this.f15320b = bVar;
            this.f15319a = str;
            return;
        }
        throw new IllegalArgumentException("url must not be null.");
    }
}
