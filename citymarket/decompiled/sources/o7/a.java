package o7;

import aa.g;
import aa.k;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: b, reason: collision with root package name */
    public static final b f32155b = new b(null);

    /* renamed from: c, reason: collision with root package name */
    private static final a f32156c = new C0264a().d(1).c();

    /* renamed from: a, reason: collision with root package name */
    private final JSONObject f32157a;

    /* renamed from: o7.a$a, reason: collision with other inner class name */
    public static final class C0264a {

        /* renamed from: b, reason: collision with root package name */
        public static final C0265a f32158b = new C0265a(null);

        /* renamed from: a, reason: collision with root package name */
        private final JSONObject f32159a = new JSONObject();

        /* renamed from: o7.a$a$a, reason: collision with other inner class name */
        public static final class C0265a {
            private C0265a() {
            }

            public /* synthetic */ C0265a(g gVar) {
                this();
            }
        }

        public C0264a() {
            a("autoplay", 0);
            a("mute", 0);
            a("controls", 0);
            a("enablejsapi", 1);
            a("fs", 0);
            b("origin", "https://www.youtube.com");
            a("rel", 0);
            a("showinfo", 0);
            a("iv_load_policy", 3);
            a("modestbranding", 1);
            a("cc_load_policy", 0);
        }

        private final void a(String str, int i10) {
            try {
                this.f32159a.put(str, i10);
            } catch (JSONException unused) {
                throw new RuntimeException("Illegal JSON value " + str + ": " + i10);
            }
        }

        private final void b(String str, String str2) {
            try {
                this.f32159a.put(str, str2);
            } catch (JSONException unused) {
                throw new RuntimeException("Illegal JSON value " + str + ": " + str2);
            }
        }

        public final a c() {
            return new a(this.f32159a, null);
        }

        public final C0264a d(int i10) {
            a("controls", i10);
            return this;
        }

        public final C0264a e(int i10) {
            a("fs", i10);
            return this;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(g gVar) {
            this();
        }

        public final a a() {
            return a.f32156c;
        }
    }

    private a(JSONObject jSONObject) {
        this.f32157a = jSONObject;
    }

    public final String b() {
        String string = this.f32157a.getString("origin");
        k.e(string, "playerOptions.getString(Builder.ORIGIN)");
        return string;
    }

    public String toString() {
        String jSONObject = this.f32157a.toString();
        k.e(jSONObject, "playerOptions.toString()");
        return jSONObject;
    }

    public /* synthetic */ a(JSONObject jSONObject, g gVar) {
        this(jSONObject);
    }
}
