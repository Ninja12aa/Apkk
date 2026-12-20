package v6;

import java.util.Iterator;
import java.util.Vector;

/* loaded from: classes.dex */
public class n implements s6.i {

    /* renamed from: a, reason: collision with root package name */
    private Vector f34749a = new Vector();

    private void a(String str, String str2) {
        o oVar = new o();
        oVar.c(str);
        oVar.d(str2);
        this.f34749a.addElement(oVar);
    }

    private int e(String str) {
        for (int i10 = 0; d() > i10; i10++) {
            if (h(i10).a().equalsIgnoreCase(str)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // s6.i
    public Object GetJSONObject() {
        m9.e eVar = new m9.e();
        for (int i10 = 0; d() > i10; i10++) {
            o h10 = h(i10);
            try {
                eVar.k(h10.a(), h10.b());
            } catch (m9.d unused) {
            }
        }
        return eVar;
    }

    public void b() {
        this.f34749a.removeAllElements();
    }

    public boolean c(String str) {
        return e(str) != -1;
    }

    public int d() {
        return this.f34749a.size();
    }

    public boolean f(String str, h2.p pVar) {
        String message;
        b();
        if (str.equals("")) {
            message = "empty string";
        } else {
            try {
                m9.e eVar = new m9.e(str);
                Iterator g10 = eVar.g();
                while (g10.hasNext()) {
                    String str2 = (String) g10.next();
                    i(str2, eVar.b(str2).toString());
                }
                return true;
            } catch (m9.d e10) {
                message = e10.getMessage();
            }
        }
        h2.g.g("fromjson error", message, pVar);
        return false;
    }

    @Override // s6.i
    public boolean fromJSonString(String str) {
        return f(str, null);
    }

    public String g(String str) {
        int e10 = e(str);
        return e10 >= 0 ? ((o) this.f34749a.elementAt(e10)).b() : "";
    }

    public o h(int i10) {
        return (o) this.f34749a.elementAt(i10);
    }

    public void i(String str, String str2) {
        int e10 = e(str);
        if (e10 >= 0) {
            ((o) this.f34749a.elementAt(e10)).d(str2);
        } else {
            a(str, str2);
        }
    }

    public void j(String str, String str2) {
        i(str, str2);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        Iterator it = this.f34749a.iterator();
        while (it.hasNext()) {
            sb2.append(((o) it.next()).b());
        }
        return sb2.toString();
    }
}
