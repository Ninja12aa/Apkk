package com.onesignal;

import androidx.core.app.s;
import com.google.firebase.messaging.Constants;
import com.onesignal.w3;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class f2 {

    /* renamed from: a, reason: collision with root package name */
    private List f25069a;

    /* renamed from: b, reason: collision with root package name */
    private int f25070b;

    /* renamed from: c, reason: collision with root package name */
    private String f25071c;

    /* renamed from: d, reason: collision with root package name */
    private String f25072d;

    /* renamed from: e, reason: collision with root package name */
    private String f25073e;

    /* renamed from: f, reason: collision with root package name */
    private String f25074f;

    /* renamed from: g, reason: collision with root package name */
    private String f25075g;

    /* renamed from: h, reason: collision with root package name */
    private JSONObject f25076h;

    /* renamed from: i, reason: collision with root package name */
    private String f25077i;

    /* renamed from: j, reason: collision with root package name */
    private String f25078j;

    /* renamed from: k, reason: collision with root package name */
    private String f25079k;

    /* renamed from: l, reason: collision with root package name */
    private String f25080l;

    /* renamed from: m, reason: collision with root package name */
    private String f25081m;

    /* renamed from: n, reason: collision with root package name */
    private String f25082n;

    /* renamed from: o, reason: collision with root package name */
    private String f25083o;

    /* renamed from: p, reason: collision with root package name */
    private int f25084p;

    /* renamed from: q, reason: collision with root package name */
    private String f25085q;

    /* renamed from: r, reason: collision with root package name */
    private String f25086r;

    /* renamed from: s, reason: collision with root package name */
    private List f25087s;

    /* renamed from: t, reason: collision with root package name */
    private String f25088t;

    /* renamed from: u, reason: collision with root package name */
    private b f25089u;

    /* renamed from: v, reason: collision with root package name */
    private String f25090v;

    /* renamed from: w, reason: collision with root package name */
    private int f25091w;

    /* renamed from: x, reason: collision with root package name */
    private String f25092x;

    /* renamed from: y, reason: collision with root package name */
    private long f25093y;

    /* renamed from: z, reason: collision with root package name */
    private int f25094z;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private String f25095a;

        /* renamed from: b, reason: collision with root package name */
        private String f25096b;

        /* renamed from: c, reason: collision with root package name */
        private String f25097c;
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private String f25098a;

        /* renamed from: b, reason: collision with root package name */
        private String f25099b;

        /* renamed from: c, reason: collision with root package name */
        private String f25100c;
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        private List f25101a;

        /* renamed from: b, reason: collision with root package name */
        private int f25102b;

        /* renamed from: c, reason: collision with root package name */
        private String f25103c;

        /* renamed from: d, reason: collision with root package name */
        private String f25104d;

        /* renamed from: e, reason: collision with root package name */
        private String f25105e;

        /* renamed from: f, reason: collision with root package name */
        private String f25106f;

        /* renamed from: g, reason: collision with root package name */
        private String f25107g;

        /* renamed from: h, reason: collision with root package name */
        private JSONObject f25108h;

        /* renamed from: i, reason: collision with root package name */
        private String f25109i;

        /* renamed from: j, reason: collision with root package name */
        private String f25110j;

        /* renamed from: k, reason: collision with root package name */
        private String f25111k;

        /* renamed from: l, reason: collision with root package name */
        private String f25112l;

        /* renamed from: m, reason: collision with root package name */
        private String f25113m;

        /* renamed from: n, reason: collision with root package name */
        private String f25114n;

        /* renamed from: o, reason: collision with root package name */
        private String f25115o;

        /* renamed from: p, reason: collision with root package name */
        private int f25116p = 1;

        /* renamed from: q, reason: collision with root package name */
        private String f25117q;

        /* renamed from: r, reason: collision with root package name */
        private String f25118r;

        /* renamed from: s, reason: collision with root package name */
        private List f25119s;

        /* renamed from: t, reason: collision with root package name */
        private String f25120t;

        /* renamed from: u, reason: collision with root package name */
        private b f25121u;

        /* renamed from: v, reason: collision with root package name */
        private String f25122v;

        /* renamed from: w, reason: collision with root package name */
        private int f25123w;

        /* renamed from: x, reason: collision with root package name */
        private String f25124x;

        /* renamed from: y, reason: collision with root package name */
        private long f25125y;

        /* renamed from: z, reason: collision with root package name */
        private int f25126z;

        public c A(String str) {
            this.f25104d = str;
            return this;
        }

        public c B(String str) {
            this.f25106f = str;
            return this;
        }

        public f2 a() {
            f2 f2Var = new f2();
            f2Var.H(null);
            f2Var.C(this.f25101a);
            f2Var.t(this.f25102b);
            f2Var.I(this.f25103c);
            f2Var.Q(this.f25104d);
            f2Var.P(this.f25105e);
            f2Var.R(this.f25106f);
            f2Var.x(this.f25107g);
            f2Var.s(this.f25108h);
            f2Var.M(this.f25109i);
            f2Var.D(this.f25110j);
            f2Var.w(this.f25111k);
            f2Var.N(this.f25112l);
            f2Var.E(this.f25113m);
            f2Var.O(this.f25114n);
            f2Var.F(this.f25115o);
            f2Var.G(this.f25116p);
            f2Var.A(this.f25117q);
            f2Var.B(this.f25118r);
            f2Var.r(this.f25119s);
            f2Var.z(this.f25120t);
            f2Var.u(this.f25121u);
            f2Var.y(this.f25122v);
            f2Var.J(this.f25123w);
            f2Var.K(this.f25124x);
            f2Var.L(this.f25125y);
            f2Var.S(this.f25126z);
            return f2Var;
        }

        public c b(List list) {
            this.f25119s = list;
            return this;
        }

        public c c(JSONObject jSONObject) {
            this.f25108h = jSONObject;
            return this;
        }

        public c d(int i10) {
            this.f25102b = i10;
            return this;
        }

        public c e(b bVar) {
            this.f25121u = bVar;
            return this;
        }

        public c f(String str) {
            this.f25111k = str;
            return this;
        }

        public c g(String str) {
            this.f25107g = str;
            return this;
        }

        public c h(String str) {
            this.f25122v = str;
            return this;
        }

        public c i(String str) {
            this.f25120t = str;
            return this;
        }

        public c j(String str) {
            this.f25117q = str;
            return this;
        }

        public c k(String str) {
            this.f25118r = str;
            return this;
        }

        public c l(List list) {
            this.f25101a = list;
            return this;
        }

        public c m(String str) {
            this.f25110j = str;
            return this;
        }

        public c n(String str) {
            this.f25113m = str;
            return this;
        }

        public c o(String str) {
            this.f25115o = str;
            return this;
        }

        public c p(int i10) {
            this.f25116p = i10;
            return this;
        }

        public c q(s.f fVar) {
            return this;
        }

        public c r(String str) {
            this.f25103c = str;
            return this;
        }

        public c s(int i10) {
            this.f25123w = i10;
            return this;
        }

        public c t(String str) {
            this.f25124x = str;
            return this;
        }

        public c u(long j10) {
            this.f25125y = j10;
            return this;
        }

        public c v(String str) {
            this.f25109i = str;
            return this;
        }

        public c w(String str) {
            this.f25112l = str;
            return this;
        }

        public c x(String str) {
            this.f25114n = str;
            return this;
        }

        public c y(int i10) {
            this.f25126z = i10;
            return this;
        }

        public c z(String str) {
            this.f25105e = str;
            return this;
        }
    }

    protected f2() {
        this.f25084p = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L(long j10) {
        this.f25093y = j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S(int i10) {
        this.f25094z = i10;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:0|1|2|3|(1:5)(2:26|(1:28)(10:29|7|(1:9)|10|(1:12)|13|14|15|16|18))|6|7|(0)|10|(0)|13|14|15|16|18|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00eb, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00ec, code lost:
    
        com.onesignal.w3.b(com.onesignal.w3.w.ERROR, "Error assigning OSNotificationReceivedEvent.actionButtons values!", r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void p(JSONObject jSONObject) {
        String str;
        String optString;
        String optString2;
        try {
            JSONObject b10 = j0.b(jSONObject);
            long currentTimeMillis = w3.z0().getCurrentTimeMillis();
            String str2 = Constants.MessagePayloadKeys.TTL;
            try {
                if (jSONObject.has(Constants.MessagePayloadKeys.TTL)) {
                    str = Constants.MessagePayloadKeys.SENT_TIME;
                } else {
                    str2 = "hms.ttl";
                    if (!jSONObject.has("hms.ttl")) {
                        this.f25093y = currentTimeMillis / 1000;
                        this.f25094z = 259200;
                        this.f25071c = b10.optString("i");
                        this.f25073e = b10.optString("ti");
                        this.f25072d = b10.optString("tn");
                        this.f25092x = jSONObject.toString();
                        this.f25076h = b10.optJSONObject("a");
                        this.f25081m = b10.optString("u", null);
                        this.f25075g = jSONObject.optString("alert", null);
                        this.f25074f = jSONObject.optString("title", null);
                        this.f25077i = jSONObject.optString("sicon", null);
                        this.f25079k = jSONObject.optString("bicon", null);
                        this.f25078j = jSONObject.optString("licon", null);
                        this.f25082n = jSONObject.optString("sound", null);
                        this.f25085q = jSONObject.optString("grp", null);
                        this.f25086r = jSONObject.optString("grp_msg", null);
                        this.f25080l = jSONObject.optString("bgac", null);
                        this.f25083o = jSONObject.optString("ledc", null);
                        optString = jSONObject.optString("vis", null);
                        if (optString != null) {
                            this.f25084p = Integer.parseInt(optString);
                        }
                        this.f25088t = jSONObject.optString(Constants.MessagePayloadKeys.FROM, null);
                        this.f25091w = jSONObject.optInt("pri", 0);
                        optString2 = jSONObject.optString(Constants.MessagePayloadKeys.COLLAPSE_KEY, null);
                        if (!"do_not_collapse".equals(optString2)) {
                            this.f25090v = optString2;
                        }
                        q();
                        v(jSONObject);
                        return;
                    }
                    str = "hms.sent_time";
                }
                v(jSONObject);
                return;
            } catch (Throwable th) {
                w3.b(w3.w.ERROR, "Error assigning OSNotificationReceivedEvent.backgroundImageLayout values!", th);
                return;
            }
            this.f25093y = jSONObject.optLong(str, currentTimeMillis) / 1000;
            this.f25094z = jSONObject.optInt(str2, 259200);
            this.f25071c = b10.optString("i");
            this.f25073e = b10.optString("ti");
            this.f25072d = b10.optString("tn");
            this.f25092x = jSONObject.toString();
            this.f25076h = b10.optJSONObject("a");
            this.f25081m = b10.optString("u", null);
            this.f25075g = jSONObject.optString("alert", null);
            this.f25074f = jSONObject.optString("title", null);
            this.f25077i = jSONObject.optString("sicon", null);
            this.f25079k = jSONObject.optString("bicon", null);
            this.f25078j = jSONObject.optString("licon", null);
            this.f25082n = jSONObject.optString("sound", null);
            this.f25085q = jSONObject.optString("grp", null);
            this.f25086r = jSONObject.optString("grp_msg", null);
            this.f25080l = jSONObject.optString("bgac", null);
            this.f25083o = jSONObject.optString("ledc", null);
            optString = jSONObject.optString("vis", null);
            if (optString != null) {
            }
            this.f25088t = jSONObject.optString(Constants.MessagePayloadKeys.FROM, null);
            this.f25091w = jSONObject.optInt("pri", 0);
            optString2 = jSONObject.optString(Constants.MessagePayloadKeys.COLLAPSE_KEY, null);
            if (!"do_not_collapse".equals(optString2)) {
            }
            q();
        } catch (Throwable th2) {
            w3.b(w3.w.ERROR, "Error assigning OSNotificationReceivedEvent payload values!", th2);
        }
    }

    private void q() {
        JSONObject jSONObject = this.f25076h;
        if (jSONObject == null || !jSONObject.has("actionButtons")) {
            return;
        }
        JSONArray jSONArray = this.f25076h.getJSONArray("actionButtons");
        this.f25087s = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
            a aVar = new a();
            aVar.f25095a = jSONObject2.optString("id", null);
            aVar.f25096b = jSONObject2.optString("text", null);
            aVar.f25097c = jSONObject2.optString("icon", null);
            this.f25087s.add(aVar);
        }
        this.f25076h.remove("actionId");
        this.f25076h.remove("actionButtons");
    }

    private void v(JSONObject jSONObject) {
        String optString = jSONObject.optString("bg_img", null);
        if (optString != null) {
            JSONObject jSONObject2 = new JSONObject(optString);
            b bVar = new b();
            this.f25089u = bVar;
            bVar.f25098a = jSONObject2.optString("img");
            this.f25089u.f25099b = jSONObject2.optString("tc");
            this.f25089u.f25100c = jSONObject2.optString("bc");
        }
    }

    void A(String str) {
        this.f25085q = str;
    }

    void B(String str) {
        this.f25086r = str;
    }

    void C(List list) {
        this.f25069a = list;
    }

    void D(String str) {
        this.f25078j = str;
    }

    void E(String str) {
        this.f25081m = str;
    }

    void F(String str) {
        this.f25083o = str;
    }

    void G(int i10) {
        this.f25084p = i10;
    }

    protected void H(s.f fVar) {
    }

    void I(String str) {
        this.f25071c = str;
    }

    void J(int i10) {
        this.f25091w = i10;
    }

    void K(String str) {
        this.f25092x = str;
    }

    void M(String str) {
        this.f25077i = str;
    }

    void N(String str) {
        this.f25080l = str;
    }

    void O(String str) {
        this.f25082n = str;
    }

    void P(String str) {
        this.f25073e = str;
    }

    void Q(String str) {
        this.f25072d = str;
    }

    void R(String str) {
        this.f25074f = str;
    }

    f2 c() {
        return new c().q(null).l(this.f25069a).d(this.f25070b).r(this.f25071c).A(this.f25072d).z(this.f25073e).B(this.f25074f).g(this.f25075g).c(this.f25076h).v(this.f25077i).m(this.f25078j).f(this.f25079k).w(this.f25080l).n(this.f25081m).x(this.f25082n).o(this.f25083o).p(this.f25084p).j(this.f25085q).k(this.f25086r).b(this.f25087s).i(this.f25088t).e(this.f25089u).h(this.f25090v).s(this.f25091w).t(this.f25092x).u(this.f25093y).y(this.f25094z).a();
    }

    public JSONObject d() {
        return this.f25076h;
    }

    public int e() {
        return this.f25070b;
    }

    public String f() {
        return this.f25075g;
    }

    public String g() {
        return this.f25081m;
    }

    public s.f h() {
        return null;
    }

    public String i() {
        return this.f25071c;
    }

    public long j() {
        return this.f25093y;
    }

    public String k() {
        return this.f25073e;
    }

    public String l() {
        return this.f25072d;
    }

    public String m() {
        return this.f25074f;
    }

    public int n() {
        return this.f25094z;
    }

    boolean o() {
        return this.f25070b != 0;
    }

    void r(List list) {
        this.f25087s = list;
    }

    void s(JSONObject jSONObject) {
        this.f25076h = jSONObject;
    }

    protected void t(int i10) {
        this.f25070b = i10;
    }

    public String toString() {
        return "OSNotification{notificationExtender=" + ((Object) null) + ", groupedNotifications=" + this.f25069a + ", androidNotificationId=" + this.f25070b + ", notificationId='" + this.f25071c + "', templateName='" + this.f25072d + "', templateId='" + this.f25073e + "', title='" + this.f25074f + "', body='" + this.f25075g + "', additionalData=" + this.f25076h + ", smallIcon='" + this.f25077i + "', largeIcon='" + this.f25078j + "', bigPicture='" + this.f25079k + "', smallIconAccentColor='" + this.f25080l + "', launchURL='" + this.f25081m + "', sound='" + this.f25082n + "', ledColor='" + this.f25083o + "', lockScreenVisibility=" + this.f25084p + ", groupKey='" + this.f25085q + "', groupMessage='" + this.f25086r + "', actionButtons=" + this.f25087s + ", fromProjectNumber='" + this.f25088t + "', backgroundImageLayout=" + this.f25089u + ", collapseId='" + this.f25090v + "', priority=" + this.f25091w + ", rawPayload='" + this.f25092x + "'}";
    }

    void u(b bVar) {
        this.f25089u = bVar;
    }

    void w(String str) {
        this.f25079k = str;
    }

    void x(String str) {
        this.f25075g = str;
    }

    void y(String str) {
        this.f25090v = str;
    }

    void z(String str) {
        this.f25088t = str;
    }

    f2(List list, JSONObject jSONObject, int i10) {
        this.f25084p = 1;
        p(jSONObject);
        this.f25069a = list;
        this.f25070b = i10;
    }

    f2(JSONObject jSONObject) {
        this(null, jSONObject, 0);
    }
}
