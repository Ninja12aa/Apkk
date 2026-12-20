package e7;

import aa.k;
import com.onesignal.e2;
import com.onesignal.j3;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private f7.c f27343a;

    /* renamed from: b, reason: collision with root package name */
    private JSONArray f27344b;

    /* renamed from: c, reason: collision with root package name */
    private String f27345c;

    /* renamed from: d, reason: collision with root package name */
    private c f27346d;

    /* renamed from: e, reason: collision with root package name */
    private e2 f27347e;

    /* renamed from: f, reason: collision with root package name */
    private j3 f27348f;

    public a(c cVar, e2 e2Var, j3 j3Var) {
        k.f(cVar, "dataRepository");
        k.f(e2Var, "logger");
        k.f(j3Var, "timeProvider");
        this.f27346d = cVar;
        this.f27347e = e2Var;
        this.f27348f = j3Var;
    }

    private final boolean q() {
        return this.f27346d.m();
    }

    private final boolean r() {
        return this.f27346d.n();
    }

    private final boolean s() {
        return this.f27346d.o();
    }

    public abstract void a(JSONObject jSONObject, f7.a aVar);

    public abstract void b();

    public abstract int c();

    public abstract f7.b d();

    public final f7.a e() {
        f7.c cVar;
        f7.b d10 = d();
        f7.c cVar2 = f7.c.DISABLED;
        f7.a aVar = new f7.a(d10, cVar2, null);
        if (this.f27343a == null) {
            p();
        }
        f7.c cVar3 = this.f27343a;
        if (cVar3 != null) {
            cVar2 = cVar3;
        }
        if (cVar2.b()) {
            if (q()) {
                aVar.e(new JSONArray().put(this.f27345c));
                cVar = f7.c.DIRECT;
                aVar.f(cVar);
            }
        } else if (cVar2.d()) {
            if (r()) {
                aVar.e(this.f27344b);
                cVar = f7.c.INDIRECT;
                aVar.f(cVar);
            }
        } else if (s()) {
            cVar = f7.c.UNATTRIBUTED;
            aVar.f(cVar);
        }
        return aVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || (!k.a(getClass(), obj.getClass()))) {
            return false;
        }
        a aVar = (a) obj;
        return this.f27343a == aVar.f27343a && k.a(aVar.h(), h());
    }

    protected final c f() {
        return this.f27346d;
    }

    public final String g() {
        return this.f27345c;
    }

    public abstract String h();

    public int hashCode() {
        f7.c cVar = this.f27343a;
        return ((cVar != null ? cVar.hashCode() : 0) * 31) + h().hashCode();
    }

    public abstract int i();

    public final JSONArray j() {
        return this.f27344b;
    }

    public final f7.c k() {
        return this.f27343a;
    }

    public abstract JSONArray l();

    public abstract JSONArray m(String str);

    public final JSONArray n() {
        JSONArray jSONArray = new JSONArray();
        try {
            JSONArray l10 = l();
            this.f27347e.b("OneSignal ChannelTracker getLastReceivedIds lastChannelObjectReceived: " + l10);
            long i10 = ((long) (i() * 60)) * 1000;
            long currentTimeMillis = this.f27348f.getCurrentTimeMillis();
            int length = l10.length();
            for (int i11 = 0; i11 < length; i11++) {
                JSONObject jSONObject = l10.getJSONObject(i11);
                if (currentTimeMillis - jSONObject.getLong("time") <= i10) {
                    jSONArray.put(jSONObject.getString(h()));
                }
            }
        } catch (JSONException e10) {
            this.f27347e.a("Generating tracker getLastReceivedIds JSONObject ", e10);
        }
        return jSONArray;
    }

    public final e2 o() {
        return this.f27347e;
    }

    public abstract void p();

    public final void t() {
        this.f27345c = null;
        JSONArray n10 = n();
        this.f27344b = n10;
        this.f27343a = (n10 == null || n10.length() <= 0) ? f7.c.UNATTRIBUTED : f7.c.INDIRECT;
        b();
        this.f27347e.b("OneSignal OSChannelTracker resetAndInitInfluence: " + h() + " finish with influenceType: " + this.f27343a);
    }

    public String toString() {
        return "OSChannelTracker{tag=" + h() + ", influenceType=" + this.f27343a + ", indirectIds=" + this.f27344b + ", directId=" + this.f27345c + '}';
    }

    public abstract void u(JSONArray jSONArray);

    public final void v(String str) {
        this.f27347e.b("OneSignal OSChannelTracker for: " + h() + " saveLastId: " + str);
        if (str == null || str.length() == 0) {
            return;
        }
        JSONArray m10 = m(str);
        this.f27347e.b("OneSignal OSChannelTracker for: " + h() + " saveLastId with lastChannelObjectsReceived: " + m10);
        try {
            m10.put(new JSONObject().put(h(), str).put("time", this.f27348f.getCurrentTimeMillis()));
            if (m10.length() > c()) {
                JSONArray jSONArray = new JSONArray();
                int length = m10.length();
                for (int length2 = m10.length() - c(); length2 < length; length2++) {
                    try {
                        jSONArray.put(m10.get(length2));
                    } catch (JSONException e10) {
                        this.f27347e.a("Generating tracker lastChannelObjectsReceived get JSONObject ", e10);
                    }
                }
                m10 = jSONArray;
            }
            this.f27347e.b("OneSignal OSChannelTracker for: " + h() + " with channelObjectToSave: " + m10);
            u(m10);
        } catch (JSONException e11) {
            this.f27347e.a("Generating tracker newInfluenceId JSONObject ", e11);
        }
    }

    public final void w(String str) {
        this.f27345c = str;
    }

    public final void x(JSONArray jSONArray) {
        this.f27344b = jSONArray;
    }

    public final void y(f7.c cVar) {
        this.f27343a = cVar;
    }
}
