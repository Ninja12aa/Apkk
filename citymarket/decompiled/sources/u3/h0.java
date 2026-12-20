package u3;

import com.medallia.digital.mobilesdk.o2;
import e3.r0;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.commons.io.IOUtils;

/* loaded from: classes.dex */
public class h0 {

    /* renamed from: a, reason: collision with root package name */
    private final String f34480a;

    /* renamed from: b, reason: collision with root package name */
    private final String f34481b;

    /* renamed from: c, reason: collision with root package name */
    private String f34482c;

    public h0(String str) {
        if (str != null && str.endsWith(o2.f23978c)) {
            str = str.substring(0, str.length() - 1);
        }
        this.f34480a = str;
        if (x3.v.d(str)) {
            this.f34481b = str + o2.f23978c + "rest";
        } else {
            this.f34481b = null;
        }
        this.f34482c = null;
    }

    public String a(String str) {
        return this.f34481b + '/' + str.replace('.', '/') + "?fmt=json";
    }

    public String b() {
        return this.f34480a + o2.f23978c + "gxmetadata/appid.json";
    }

    public String c(String str) {
        return this.f34480a + o2.f23978c + "gxmetadata" + o2.f23978c + x3.v.i(str) + ".android.gxsd";
    }

    public String d(String str) {
        return this.f34480a + o2.f23978c + "gxmetadata" + o2.f23978c + x3.v.i(str) + ".android.json";
    }

    public String e() {
        return this.f34480a;
    }

    public String f() {
        return this.f34481b;
    }

    public String g(String str) {
        return this.f34481b + '/' + str.replace('.', '/') + "/_default";
    }

    public String h(String str) {
        return this.f34480a + o2.f23978c + "gxmetadata" + o2.f23978c + g0.f34461f.x(str);
    }

    public String i(String str) {
        String e10;
        int lastIndexOf;
        if (str.startsWith("http://") || str.startsWith("https://")) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder(e());
        sb2.append('/');
        String replace = str.replace(IOUtils.DIR_SEPARATOR_WINDOWS, '/');
        try {
            if (replace.contains("/static/") && (lastIndexOf = (e10 = e()).lastIndexOf(47)) > 1) {
                String substring = e10.substring(lastIndexOf);
                if (replace.contains(substring)) {
                    replace = replace.replace(substring, "");
                }
            }
            new URI(sb2.toString() + replace);
        } catch (URISyntaxException unused) {
            int lastIndexOf2 = replace.lastIndexOf(47) + 1;
            if (lastIndexOf2 > 1) {
                replace = replace.substring(0, lastIndexOf2) + g0.f34461f.x(replace.substring(lastIndexOf2));
            } else {
                replace = g0.f34461f.x(replace);
            }
        }
        sb2.append(replace);
        return sb2.toString();
    }

    public String j(String str, r0 r0Var, boolean z10) {
        return k(str, r0Var, z10, true);
    }

    public String k(String str, r0 r0Var, boolean z10, boolean z11) {
        String i10;
        StringBuilder sb2 = new StringBuilder(this.f34480a);
        if (r0Var.c()) {
            sb2.append(o2.f23978c);
            sb2.append(str);
            if (z10) {
                i10 = ".aspx";
                sb2.append(i10);
            }
        } else if (r0Var.b()) {
            if (z11) {
                String d10 = ((r0.b) r0Var).d();
                if (x3.v.d(d10)) {
                    str = d10 + "." + str;
                }
            }
            sb2.append(o2.f23978c);
            int indexOf = str.indexOf("?");
            if (indexOf != -1) {
                sb2.append(x3.v.i(str.substring(0, indexOf)));
                i10 = str.substring(indexOf);
            } else {
                i10 = x3.v.i(str);
            }
            sb2.append(i10);
        }
        return sb2.toString();
    }

    public String l() {
        return this.f34480a + "/oauth/access_token";
    }

    public String m() {
        return this.f34480a + "/oauth/logout";
    }

    public String n() {
        return this.f34480a + o2.f23978c + "gxmetadata/gxversion.json";
    }

    public String o(String str) {
        return this.f34480a + "/gxmulticall?" + str;
    }

    public String p(String str, Map map) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f34481b);
        sb2.append(o2.f23978c);
        sb2.append(str);
        if (map != null && map.size() != 0) {
            sb2.append("?");
            boolean z10 = false;
            for (Map.Entry entry : map.entrySet()) {
                if (z10) {
                    sb2.append("&");
                }
                String str2 = (String) entry.getKey();
                if (str2.startsWith("&")) {
                    str2 = str2.substring(1);
                }
                sb2.append(str2);
                sb2.append("=");
                sb2.append(g0.f34461f.x(entry.getValue().toString()));
                z10 = true;
            }
        }
        return sb2.toString();
    }

    public String q(String str, List list) {
        return r(str, list, null);
    }

    public String r(String str, List list, String str2) {
        StringBuilder sb2 = new StringBuilder(this.f34481b);
        sb2.append('/');
        sb2.append(str.replace('.', '/'));
        sb2.append('/');
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(g0.f34461f.x((String) it.next()));
        }
        sb2.append(g0.f34473r.B(arrayList, ","));
        sb2.append('?');
        sb2.append("fmt=json");
        if (str2 != null) {
            sb2.append('&');
            sb2.append(str2);
        }
        return sb2.toString();
    }

    public String s() {
        return this.f34480a;
    }

    public String t() {
        try {
            return new URI(this.f34480a).getHost();
        } catch (URISyntaxException e10) {
            g0.f34465j.c("Error getting getRootUrlHostName " + e10.getMessage());
            return "";
        }
    }

    public String u(String str) {
        return this.f34481b + '/' + str.replace('.', '/') + o2.f23978c + "gxobject";
    }

    public String v() {
        return this.f34480a + "/oauth/userinfo";
    }

    public String w() {
        return this.f34482c;
    }

    public void x(String str) {
        if (x3.v.d(str)) {
            if (!str.endsWith(o2.f23978c)) {
                str = str + o2.f23978c;
            }
            if (!str.endsWith(o2.f23978c + "rest/")) {
                str = str + "rest/";
            }
            this.f34482c = str;
        }
    }
}
