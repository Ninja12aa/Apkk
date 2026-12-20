package o5;

import java.util.Date;
import org.json.JSONObject;
import u3.g0;

/* loaded from: classes.dex */
public class d {
    private boolean A;
    private Date B;
    private boolean C;
    private boolean D;
    private boolean E;
    private Date F;
    private int G;
    private int H;
    private Date I;
    private boolean J;
    private boolean K;
    private Date L;
    private String M;
    private Date N;
    private String O;
    private boolean P;

    /* renamed from: a, reason: collision with root package name */
    private String f32129a;

    /* renamed from: b, reason: collision with root package name */
    private String f32130b;

    /* renamed from: c, reason: collision with root package name */
    private String f32131c;

    /* renamed from: d, reason: collision with root package name */
    private String f32132d;

    /* renamed from: e, reason: collision with root package name */
    private String f32133e;

    /* renamed from: f, reason: collision with root package name */
    private String f32134f;

    /* renamed from: g, reason: collision with root package name */
    private String f32135g;

    /* renamed from: h, reason: collision with root package name */
    private String f32136h;

    /* renamed from: i, reason: collision with root package name */
    private String f32137i;

    /* renamed from: j, reason: collision with root package name */
    private String f32138j;

    /* renamed from: k, reason: collision with root package name */
    private Date f32139k;

    /* renamed from: l, reason: collision with root package name */
    private String f32140l;

    /* renamed from: m, reason: collision with root package name */
    private String f32141m;

    /* renamed from: n, reason: collision with root package name */
    private String f32142n;

    /* renamed from: o, reason: collision with root package name */
    private String f32143o;

    /* renamed from: p, reason: collision with root package name */
    private String f32144p;

    /* renamed from: q, reason: collision with root package name */
    private String f32145q;

    /* renamed from: r, reason: collision with root package name */
    private String f32146r;

    /* renamed from: s, reason: collision with root package name */
    private String f32147s;

    /* renamed from: t, reason: collision with root package name */
    private String f32148t;

    /* renamed from: u, reason: collision with root package name */
    private b f32149u;

    /* renamed from: v, reason: collision with root package name */
    private String f32150v;

    /* renamed from: w, reason: collision with root package name */
    private String f32151w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f32152x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f32153y;

    /* renamed from: z, reason: collision with root package name */
    private Date f32154z;

    public d(JSONObject jSONObject) {
        this.f32129a = jSONObject.optString("GUID");
        this.f32130b = jSONObject.optString("NameSpace");
        this.f32131c = jSONObject.optString("AuthenticationTypeName");
        this.f32132d = jSONObject.optString("Name");
        this.f32133e = jSONObject.optString("Login");
        this.f32134f = jSONObject.optString("EMail");
        this.f32135g = jSONObject.optString("ExternalId");
        this.f32136h = jSONObject.optString("Password");
        this.f32137i = jSONObject.optString("FirstName");
        this.f32138j = jSONObject.optString("LastName");
        this.f32139k = g0.f34473r.getDate(jSONObject.optString("Birthday"));
        this.f32140l = jSONObject.optString("Gender");
        this.f32141m = jSONObject.optString("URLImage");
        this.f32142n = jSONObject.optString("URLProfile");
        this.f32143o = jSONObject.optString("Phone");
        this.f32144p = jSONObject.optString("Address");
        this.f32145q = jSONObject.optString("Address2");
        this.f32146r = jSONObject.optString("City");
        this.f32147s = jSONObject.optString("State");
        this.f32148t = jSONObject.optString("PostCode");
        this.f32149u = b.a(jSONObject.optJSONObject("Country"));
        this.f32150v = jSONObject.optString("Language");
        this.f32151w = jSONObject.optString("TimeZone");
        this.f32152x = jSONObject.optBoolean("DontReceiveInformation");
        this.f32153y = jSONObject.optBoolean("IsBlocked");
        this.f32154z = g0.f34473r.b(jSONObject.optString("LastBlockedDate"));
        this.A = jSONObject.optBoolean("IsActive");
        this.B = g0.f34473r.b(jSONObject.optString("ActivationDate"));
        this.C = jSONObject.optBoolean("CannotChangePassword");
        this.D = jSONObject.optBoolean("MustChangePassword");
        this.E = jSONObject.optBoolean("PasswordNeverExpires");
        this.F = g0.f34473r.b(jSONObject.optString("DateLastChangePassword"));
        this.G = jSONObject.optInt("SecurityPolicyId");
        this.H = jSONObject.optInt("DefaultRoleId");
        this.I = g0.f34473r.b(jSONObject.optString("DateLastAuthentication"));
        this.J = jSONObject.optBoolean("IsAutoRegisteredUser");
        this.K = jSONObject.optBoolean("IsDeleted");
        this.L = g0.f34473r.b(jSONObject.optString("DateCreated"));
        this.M = jSONObject.optString("UserCreated");
        this.N = g0.f34473r.b(jSONObject.optString("DateUpdated"));
        this.O = jSONObject.optString("UserUpdated");
        this.P = jSONObject.optBoolean("IsEnabledInRepository");
    }

    public static d a() {
        return g0.f34456a.get().A().o();
    }

    public static String b() {
        return a() != null ? a().h() : "";
    }

    public static String c() {
        return a() != null ? a().i() : "";
    }

    public static String d() {
        return a() != null ? a().j() : "";
    }

    public static Boolean e() {
        return Boolean.valueOf(a() != null ? a().k().booleanValue() : true);
    }

    public static String f() {
        return a() != null ? a().l() : "";
    }

    public static String g() {
        return a() != null ? a().m() : "";
    }

    public String h() {
        return this.f32134f;
    }

    public String i() {
        return this.f32135g;
    }

    public String j() {
        return this.f32129a;
    }

    public Boolean k() {
        return Boolean.valueOf(this.J);
    }

    public String l() {
        return this.f32133e;
    }

    public String m() {
        return this.f32132d;
    }
}
