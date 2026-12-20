package j3;

import java.io.Serializable;
import java.util.HashMap;
import x3.l;

/* loaded from: classes.dex */
public class a implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private final String f29502a;

    /* renamed from: d, reason: collision with root package name */
    private final String f29505d;

    /* renamed from: e, reason: collision with root package name */
    private final String f29506e;

    /* renamed from: f, reason: collision with root package name */
    private String f29507f = null;

    /* renamed from: g, reason: collision with root package name */
    private String f29508g = null;

    /* renamed from: h, reason: collision with root package name */
    private String f29509h = null;

    /* renamed from: i, reason: collision with root package name */
    private String f29510i = null;

    /* renamed from: b, reason: collision with root package name */
    private final l f29503b = new l();

    /* renamed from: c, reason: collision with root package name */
    private final HashMap f29504c = new HashMap();

    public a(String str, String str2, String str3) {
        this.f29502a = str;
        this.f29505d = str2;
        this.f29506e = str3;
    }

    public void a(String str, String str2) {
        this.f29504c.put(str, str2);
    }

    public String b() {
        return this.f29506e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String c() {
        if (this.f29508g == null) {
            this.f29508g = (String) this.f29503b.get("LangDateFormat");
        }
        return this.f29508g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String d() {
        if (this.f29510i == null) {
            this.f29510i = (String) this.f29503b.get("LangDecimalPoint");
        }
        return this.f29510i;
    }

    public String e(String str) {
        if (str.startsWith("!")) {
            return str.substring(1);
        }
        if (str.length() < 2) {
            return str;
        }
        if ((!str.startsWith("'") || !str.endsWith("'")) && (!str.startsWith("\"") || !str.endsWith("\""))) {
            return str;
        }
        String j10 = j(str.substring(1, str.length() - 1));
        char charAt = str.charAt(0);
        return charAt + j10 + charAt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String f() {
        if (this.f29507f == null) {
            this.f29507f = (String) this.f29503b.get("ISOLangCode");
        }
        return this.f29507f;
    }

    public String g() {
        return this.f29505d;
    }

    public String getName() {
        return this.f29502a;
    }

    public l h() {
        return this.f29503b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String i() {
        if (this.f29509h == null) {
            this.f29509h = (String) this.f29503b.get("LangTimeFormat");
        }
        return this.f29509h;
    }

    public String j(String str) {
        String trim = str.trim();
        String str2 = (String) this.f29504c.get(trim);
        return str2 != null ? str.length() != trim.length() ? str.replace(trim, str2) : str2 : str;
    }

    public String toString() {
        return this.f29505d + "_" + this.f29506e;
    }
}
