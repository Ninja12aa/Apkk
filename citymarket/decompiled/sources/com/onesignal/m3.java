package com.onesignal;

import org.json.JSONObject;

/* loaded from: classes3.dex */
class m3 {

    /* renamed from: a, reason: collision with root package name */
    String f25362a;

    /* renamed from: b, reason: collision with root package name */
    public a f25363b;

    /* renamed from: c, reason: collision with root package name */
    public String f25364c;

    /* renamed from: d, reason: collision with root package name */
    public b f25365d;

    /* renamed from: e, reason: collision with root package name */
    public Object f25366e;

    public enum a {
        TIME_SINCE_LAST_IN_APP("min_time_since"),
        SESSION_TIME("session_time"),
        CUSTOM("custom"),
        UNKNOWN("unknown");


        /* renamed from: a, reason: collision with root package name */
        private String f25372a;

        a(String str) {
            this.f25372a = str;
        }

        public static a a(String str) {
            for (a aVar : values()) {
                if (aVar.f25372a.equalsIgnoreCase(str)) {
                    return aVar;
                }
            }
            return UNKNOWN;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f25372a;
        }
    }

    public enum b {
        GREATER_THAN("greater"),
        LESS_THAN("less"),
        EQUAL_TO("equal"),
        NOT_EQUAL_TO("not_equal"),
        LESS_THAN_OR_EQUAL_TO("less_or_equal"),
        GREATER_THAN_OR_EQUAL_TO("greater_or_equal"),
        EXISTS("exists"),
        NOT_EXISTS("not_exists"),
        CONTAINS("in");


        /* renamed from: a, reason: collision with root package name */
        private String f25383a;

        b(String str) {
            this.f25383a = str;
        }

        public static b b(String str) {
            for (b bVar : values()) {
                if (bVar.f25383a.equalsIgnoreCase(str)) {
                    return bVar;
                }
            }
            return EQUAL_TO;
        }

        public boolean a() {
            return this == EQUAL_TO || this == NOT_EQUAL_TO;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f25383a;
        }
    }

    m3(JSONObject jSONObject) {
        this.f25362a = jSONObject.getString("id");
        this.f25363b = a.a(jSONObject.getString("kind"));
        this.f25364c = jSONObject.optString("property", null);
        this.f25365d = b.b(jSONObject.getString("operator"));
        this.f25366e = jSONObject.opt("value");
    }

    public String toString() {
        return "OSTrigger{triggerId='" + this.f25362a + "', kind=" + this.f25363b + ", property='" + this.f25364c + "', operatorType=" + this.f25365d + ", value=" + this.f25366e + '}';
    }
}
