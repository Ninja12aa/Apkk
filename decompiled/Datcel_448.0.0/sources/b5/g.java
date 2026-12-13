package b5;

import C0.C0010c;
import com.google.android.gms.tasks.Task;
import g5.C0764g;
import g5.C0771n;
import g5.I;
import j5.AbstractC0876n;
import j5.AbstractC0877o;
import j5.C0870h;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import k5.AbstractC0915b;
import o5.s;
import r2.AbstractC1195i;

/* loaded from: classes.dex */
public final class g extends C0010c {
    public final Task A(Object obj, s sVar) {
        C0764g c0764g = (C0764g) this.f820c;
        AbstractC0877o.f(c0764g);
        new I(c0764g).g(obj);
        Object a2 = AbstractC0915b.a(obj);
        AbstractC0877o.e(a2);
        s a4 = AbstractC1195i.a(a2, sVar);
        C0870h h9 = AbstractC0876n.h();
        ((C0771n) this.f819b).q(new e(this, a4, h9, 0));
        return (Task) h9.f13395a;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof g) && toString().equals(obj.toString());
    }

    public final int hashCode() {
        return toString().hashCode();
    }

    public final String toString() {
        C0764g A8 = ((C0764g) this.f820c).A();
        C0771n c0771n = (C0771n) this.f819b;
        g gVar = A8 != null ? new g(c0771n, A8) : null;
        if (gVar == null) {
            return c0771n.f12227a.toString();
        }
        try {
            return gVar.toString() + "/" + URLEncoder.encode(y(), "UTF-8").replace("+", "%20");
        } catch (UnsupportedEncodingException e9) {
            throw new d("Failed to URLEncode key: " + y(), e9);
        }
    }

    public final String y() {
        C0764g c0764g = (C0764g) this.f820c;
        if (c0764g.isEmpty()) {
            return null;
        }
        return c0764g.y().f14664a;
    }

    public final m z() {
        C0764g c0764g = (C0764g) this.f820c;
        AbstractC0877o.f(c0764g);
        m mVar = new m(0, false);
        mVar.f9451b = (C0771n) this.f819b;
        mVar.f9452c = c0764g;
        return mVar;
    }
}
