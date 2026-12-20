package y3;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.app.s;
import com.genexus.android.websockets.WebSocketClient;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class p1 implements u3.u {

    /* renamed from: a, reason: collision with root package name */
    private final Context f36298a;

    /* renamed from: b, reason: collision with root package name */
    private final e3.z f36299b;

    /* renamed from: c, reason: collision with root package name */
    private final androidx.core.app.u0 f36300c;

    /* renamed from: d, reason: collision with root package name */
    private final x3.l f36301d = new x3.l();

    /* renamed from: e, reason: collision with root package name */
    private h6.d f36302e = null;

    public enum a {
        Auto,
        Manual
    }

    public p1(Context context, e3.z zVar) {
        this.f36298a = context;
        this.f36299b = zVar;
        this.f36300c = androidx.core.app.u0.f(context);
        if (Build.VERSION.SDK_INT >= 26) {
            n("default", "Default", "Default Channel", 3);
            n("defaultLow", "Low", "Low Importance Channel", 2);
        }
    }

    @Override // u3.u
    public boolean a() {
        return this.f36299b.W();
    }

    @Override // u3.u
    public void b(int i10, Notification notification) {
        this.f36300c.i(i10, notification);
    }

    @Override // u3.u
    public void c(h6.d dVar) {
        m(dVar);
        this.f36302e = dVar;
    }

    @Override // u3.u
    public boolean d() {
        return this.f36300c.a();
    }

    @Override // u3.u
    public void e(int i10) {
        this.f36300c.b(i10);
    }

    @Override // u3.u
    public void f(int i10, String str, String str2, Intent intent) {
        if (TextUtils.isEmpty(str)) {
            str = this.f36298a.getString(i2.w.f29203v0);
        }
        s.e eVar = new s.e(this.f36298a, "default");
        eVar.C(i2.s.K);
        int f10 = u3.g0.f34471p.f("gx_notification_icon", "drawable");
        if (x3.o.b(Integer.valueOf(f10))) {
            eVar.C(f10);
        }
        int identifier = this.f36298a.getResources().getIdentifier("gx_colorPrimary", "color", this.f36298a.getPackageName());
        if (identifier != 0) {
            eVar.i(androidx.core.content.a.getColor(this.f36298a, identifier));
        }
        eVar.J(System.currentTimeMillis()).m(str).l(str2).E(new s.c().h(str2)).n(-1).g(true);
        if (intent != null) {
            eVar.k(PendingIntent.getActivity(this.f36298a, 0, intent, 201326592));
        }
        Notification b10 = eVar.b();
        if (i10 == -1) {
            u3.c a10 = u3.g0.f34470o.a();
            int e10 = a10.e("notificationID", 0) + 1;
            a10.setInt("notificationID", e10 % 32);
            i10 = e10;
        }
        b(i10, b10);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c2  */
    @Override // u3.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void g(Context context, String str, String str2, String str3) {
        e3.h0 m10;
        f3.b h02;
        e3.a aVar;
        List E;
        if (!u4.b.b()) {
            u3.g0.f34465j.c("Failed to execute Notification Action: Metadata is not loaded");
            return;
        }
        r3.b e10 = r3.d.e();
        if (str3 == null || str3.isEmpty()) {
            m10 = this.f36299b.m();
            h02 = m10.h0();
        } else {
            m10 = this.f36299b.h().x(str3);
            h02 = m10.h0();
            if (h02 == f3.b.Inherit) {
                h02 = this.f36299b.m().h0();
            }
        }
        JSONObject jSONObject = null;
        if (m10 instanceof e3.c0) {
            e3.c0 c0Var = (e3.c0) m10;
            aVar = c0Var.f(str);
            if (c0Var.z() != null) {
                e10 = r3.d.f(c0Var.z().i());
            }
            E = c0Var.E();
        } else {
            if (!(m10 instanceof e3.g)) {
                aVar = null;
                if (aVar != null) {
                    u3.g0.f34465j.c("Failed to execute Notification Action: Action is null");
                    return;
                }
                if (u3.g0.f34473r.i(str2)) {
                    try {
                        try {
                            jSONObject = new JSONArray(str2).getJSONObject(0);
                        } catch (JSONException unused) {
                            u3.g0.f34465j.b("failed to read notificationParameters as JSONArray");
                        }
                        if (jSONObject == null) {
                            jSONObject = new JSONObject(str2);
                        }
                        Iterator<String> keys = jSONObject.keys();
                        while (keys.hasNext()) {
                            String next = keys.next();
                            e10.b(next, jSONObject.getString(next));
                        }
                    } catch (JSONException unused2) {
                    }
                }
                new x2.d(x2.e.a(new x2.h1(context, h02), aVar, new x2.g(e10), aVar.W0())).C();
                return;
            }
            e3.g gVar = (e3.g) m10;
            if (str3 == null || str3.isEmpty()) {
                e3.f fVar = (e3.f) gVar.B().get(str);
                aVar = fVar != null ? fVar.O0() : null;
            } else {
                e3.a aVar2 = null;
                for (e3.f fVar2 : gVar.A()) {
                    if (fVar2.O0().getName().equalsIgnoreCase(str)) {
                        aVar2 = fVar2.O0();
                    }
                }
                aVar = aVar2;
            }
            E = gVar.E();
        }
        e10.m(E);
        if (aVar != null) {
        }
    }

    @Override // u3.u
    public h6.d h() {
        if (this.f36302e == null && this.f36301d.size() != 0) {
            this.f36302e = (h6.d) this.f36301d.firstEntry().getValue();
        }
        return this.f36302e;
    }

    @Override // u3.u
    public boolean i(NotificationChannel notificationChannel) {
        String id2;
        androidx.core.app.u0 u0Var = this.f36300c;
        id2 = notificationChannel.getId();
        if (u0Var.h(id2) != null) {
            return false;
        }
        this.f36300c.e(notificationChannel);
        return true;
    }

    @Override // u3.u
    public void j(String str, String str2, String str3, String str4, String str5) {
        boolean z10 = str5 != null && str5.equalsIgnoreCase(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
        if (x3.v.d(str3) && z10) {
            g(this.f36298a, str3, str4, null);
        } else {
            f(-1, str, str2, com.genexus.android.core.activities.d0.b(this.f36298a, str3, str4, null, false));
        }
    }

    @Override // u3.u
    public void k(int i10, String str, String str2, int i11, boolean z10) {
        s.e C = new s.e(this.f36298a, "defaultLow").x(true).g(true).k(PendingIntent.getActivity(this.f36298a, 0, com.genexus.android.core.activities.d0.m(this.f36298a), 201326592)).l(str2).C(i11);
        if (z10) {
            C.A(0, 0, true);
        }
        b(i10, C.b());
    }

    @Override // u3.u
    public String l() {
        return Build.VERSION.SDK_INT >= 33 ? "android.permission.POST_NOTIFICATIONS" : "";
    }

    public void m(h6.d dVar) {
        this.f36301d.put(dVar.getId(), dVar);
    }

    public boolean n(String str, String str2, String str3, int i10) {
        NotificationChannel a10 = o1.a(str, str2, i10);
        if (x3.v.d(str3)) {
            a10.setDescription(str3);
        }
        return i(a10);
    }
}
