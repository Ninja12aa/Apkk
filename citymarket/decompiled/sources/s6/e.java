package s6;

import com.medallia.digital.mobilesdk.o2;
import h2.p0;
import h2.r0;
import h2.u0;
import h2.w0;
import java.util.Date;
import java.util.Vector;
import v6.f;

/* loaded from: classes.dex */
public abstract class e extends b implements p0 {
    private static final String[][] S = {new String[]{"txt", "text/plain"}, new String[]{"rtx", "text/richtext"}, new String[]{"htm", "text/html"}, new String[]{"html", "text/html"}, new String[]{"xml", "text/xml"}, new String[]{"aif", "audio/x-aiff"}, new String[]{"au", "audio/basic"}, new String[]{"wav", "audio/wav"}, new String[]{"bmp", "image/bmp"}, new String[]{"gif", "image/gif"}, new String[]{"jpe", "image/jpeg"}, new String[]{"jpeg", "image/jpeg"}, new String[]{"jpg", "image/jpeg"}, new String[]{"jfif", "image/pjpeg"}, new String[]{"tif", "image/tiff"}, new String[]{"tiff", "image/tiff"}, new String[]{"png", "image/x-png"}, new String[]{"mpg", "video/mpeg"}, new String[]{"mpeg", "video/mpeg"}, new String[]{"mov", "video/quicktime"}, new String[]{"qt", "video/quicktime"}, new String[]{"avi", "video/x-msvideo"}, new String[]{"exe", "application/octet-stream"}, new String[]{"dll", "application/x-msdownload"}, new String[]{"ps", "application/postscript"}, new String[]{"pdf", "application/pdf"}, new String[]{"tgz", "application/x-compressed"}, new String[]{"zip", "application/x-zip-compressed"}, new String[]{"gz", "application/x-gzip"}};
    protected u0 C;

    /* renamed from: r, reason: collision with root package name */
    protected boolean f33932r = false;

    /* renamed from: s, reason: collision with root package name */
    protected boolean f33933s = false;

    /* renamed from: t, reason: collision with root package name */
    protected boolean f33934t = false;

    /* renamed from: u, reason: collision with root package name */
    protected boolean f33935u = false;

    /* renamed from: v, reason: collision with root package name */
    public boolean f33936v = false;

    /* renamed from: w, reason: collision with root package name */
    public byte f33937w = 0;

    /* renamed from: x, reason: collision with root package name */
    public String f33938x = "";

    /* renamed from: y, reason: collision with root package name */
    public String f33939y = "";

    /* renamed from: z, reason: collision with root package name */
    public int f33940z = 0;
    public int A = 0;
    public com.genexus.xml.k B = new com.genexus.xml.k();
    private boolean D = true;
    private boolean E = false;
    protected boolean F = false;
    private boolean G = true;
    private boolean H = false;
    private Vector I = new Vector();
    private Vector J = new Vector();
    private boolean K = false;
    private boolean L = false;
    private int M = -1;
    public boolean N = false;
    private String O = "";
    private String P = "";
    private boolean Q = false;
    int R = 9999;

    @Override // h2.p0
    public String c(String str, String str2, String str3) {
        String b10 = r0.b(str, str3, str2, this);
        return b10 == null ? str : b10;
    }

    @Override // h2.p0
    public void d(String str) {
        this.O = str;
    }

    @Override // h2.p0
    public String e(String str) {
        String language = getLanguage();
        return h2.b.q().y("language|" + language, str, "");
    }

    @Override // h2.p0
    public String g() {
        if (this.P.trim().length() == 0) {
            this.P = w0.u().v();
        }
        return this.P;
    }

    @Override // h2.p0
    public String getLanguage() {
        String e10 = b2.a.f5233a.e();
        return e10 != null ? e10 : h2.b.q().a("LANG_NAME", "English");
    }

    @Override // h2.p0
    public String h(String str) {
        return str.equals("") ? "" : str.indexOf(".") != -1 ? p(str) : p(c(str, "", g()));
    }

    public String i(String str, String str2) {
        try {
            return v6.f.e(str, str2);
        } catch (f.a unused) {
            s("GX_SESSION_ID", "", "", new Date(Long.MIN_VALUE), "", m());
            o6.a.a("440 Invalid encryption key");
            q(440, "Session timeout");
            return "";
        }
    }

    public String j(String str, String str2) {
        try {
            return v6.f.h(str, str2);
        } catch (f.a unused) {
            s("GX_SESSION_ID", "", "", new Date(Long.MIN_VALUE), "", m());
            o6.a.a("440 Invalid encryption key");
            q(440, "Session timeout");
            return "";
        }
    }

    public abstract String k();

    public abstract g l();

    public abstract int m();

    public abstract String n(String str);

    public boolean o() {
        return true;
    }

    public String p(String str) {
        StringBuilder sb2;
        String str2;
        String trim = str.trim();
        if (str.startsWith("http:") || str.startsWith("//") || (str.length() > 2 && str.charAt(1) == ':')) {
            return trim;
        }
        if (!str.startsWith(o2.f23978c)) {
            if (this.O.startsWith("http") || (this.O.length() > 2 && this.O.charAt(1) == ':')) {
                sb2 = new StringBuilder();
            } else {
                sb2 = new StringBuilder();
                sb2.append(k());
            }
            str2 = this.O;
        } else {
            if (str.startsWith(k())) {
                return trim;
            }
            sb2 = new StringBuilder();
            str2 = k();
        }
        sb2.append(str2);
        sb2.append(trim);
        return sb2.toString();
    }

    public void q(int i10, String str) {
    }

    public void r(u0 u0Var) {
        this.C = u0Var;
    }

    public abstract byte s(String str, String str2, String str3, Date date, String str4, double d10);

    public int t(String str) {
        if (!str.isEmpty()) {
            if (h2.b.q().y("language|" + str, "code", null) != null) {
                this.f33922l = true;
                return 0;
            }
        }
        return 1;
    }
}
