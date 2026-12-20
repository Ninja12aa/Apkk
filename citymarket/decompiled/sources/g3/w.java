package g3;

import android.net.Uri;
import com.genexus.android.core.externalobjects.FileBaseAPI;
import com.google.common.net.HttpHeaders;
import e3.v0;
import e3.w0;
import e3.x0;
import g3.q;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
class w implements q {

    /* renamed from: a, reason: collision with root package name */
    private final String f28094a;

    /* renamed from: b, reason: collision with root package name */
    private final List f28095b;

    public w(t3.b bVar) {
        this.f28094a = bVar.getString("@funcName");
        this.f28095b = s.d(bVar);
    }

    @Override // g3.q
    public void C(HashMap hashMap) {
        Iterator it = this.f28095b.iterator();
        while (it.hasNext()) {
            ((q) it.next()).C(hashMap);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x019b, code lost:
    
        if ("https".equalsIgnoreCase(r5) == false) goto L69;
     */
    /* JADX WARN: Removed duplicated region for block: B:79:0x023a  */
    @Override // g3.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public q.b J(c0 c0Var) {
        String name;
        int size;
        int i10 = 1;
        if ("iif".equalsIgnoreCase(this.f28094a)) {
            q.b h10 = c0Var.h((q) this.f28095b.get(0));
            return h10.q() ? h10 : h10.b().booleanValue() ? c0Var.h((q) this.f28095b.get(1)) : c0Var.h((q) this.f28095b.get(2));
        }
        List b10 = u.b(this.f28095b, c0Var);
        if (!b10.isEmpty()) {
            q.b bVar = (q.b) b10.get(b10.size() - 1);
            if (bVar.q()) {
                return bVar;
            }
        }
        if ("mod".equalsIgnoreCase(this.f28094a)) {
            q.b bVar2 = (q.b) b10.get(0);
            return new q.b(bVar2.o(), bVar2.j().remainder(((q.b) b10.get(1)).j()));
        }
        if ("GetLanguage".equalsIgnoreCase(this.f28094a)) {
            j3.a e10 = u3.g0.f34463h.e();
            return new q.b(q.a.STRING, e10 != null ? e10.getName() : "");
        }
        if ("GetMessageText".equalsIgnoreCase(this.f28094a)) {
            String l10 = ((q.b) b10.get(0)).l();
            if (b10.size() == 1) {
                return new q.b(q.a.STRING, u3.g0.f34463h.d(l10));
            }
            if (b10.size() == 2) {
                return new q.b(q.a.STRING, u3.g0.f34463h.a(l10, ((q.b) b10.get(1)).l()));
            }
        } else {
            if ("Format".equalsIgnoreCase(this.f28094a) && b10.size() != 0) {
                String l11 = ((q.b) b10.get(0)).l();
                b10.remove(0);
                return q.b.G(t.a(l11, b10));
            }
            if ("ToFormattedString".equalsIgnoreCase(this.f28094a) && this.f28095b.size() == 1) {
                return q.b.G(t.e((q.b) b10.get(0)));
            }
            if ((FileBaseAPI.METHOD_CREATE.equalsIgnoreCase(this.f28094a) || HttpHeaders.LINK.equalsIgnoreCase(this.f28094a)) && b10.size() > 0) {
                StringBuilder sb2 = new StringBuilder();
                if (HttpHeaders.LINK.equalsIgnoreCase(this.f28094a) && ((q.b) b10.get(0)).o() == q.a.STRING) {
                    name = ((q.b) b10.get(0)).p().toString();
                    if (x3.v.d(name)) {
                        String scheme = Uri.parse(name).getScheme();
                        if (!"http".equalsIgnoreCase(scheme)) {
                        }
                        sb2.append(name);
                        size = b10.size();
                        if (size > 1) {
                            sb2.append("?");
                            while (i10 < size) {
                                String g10 = t.g((q.b) b10.get(i10));
                                if (!HttpHeaders.LINK.equalsIgnoreCase(this.f28094a)) {
                                    g10 = u3.g0.f34461f.x(g10);
                                }
                                sb2.append(g10);
                                i10++;
                                if (i10 < size) {
                                    sb2.append(',');
                                }
                            }
                        }
                        return q.b.G(sb2.toString());
                    }
                }
                sb2.append("sd:");
                if (((q.b) b10.get(0)).o() == q.a.PANEL) {
                    x0 x0Var = (x0) n5.d.a(x0.class, ((q.b) b10.get(0)).p());
                    v0 v0Var = (v0) n5.d.a(v0.class, ((q.b) b10.get(0)).p());
                    w0 w0Var = (w0) n5.d.a(w0.class, ((q.b) b10.get(0)).p());
                    e3.t tVar = (e3.t) n5.d.a(e3.t.class, ((q.b) b10.get(0)).p());
                    if (x0Var != null) {
                        name = x0Var.getName();
                    } else if (v0Var != null) {
                        name = v0Var.getName();
                    } else if (w0Var != null) {
                        name = w0Var.getName();
                    } else if (tVar != null) {
                        name = tVar.getName();
                    }
                    sb2.append(name);
                } else if (((q.b) b10.get(0)).o() == q.a.STRING) {
                    sb2.append(((q.b) b10.get(0)).p());
                }
                size = b10.size();
                if (size > 1) {
                }
                return q.b.G(sb2.toString());
            }
            if ("compare".equalsIgnoreCase(this.f28094a) && b10.size() != 0) {
                return u.g(q.a.BOOLEAN, Boolean.valueOf(h2.d0.compare((Comparable) ((q.b) b10.get(0)).p(), ((q.b) b10.get(1)).l(), (Comparable) ((q.b) b10.get(2)).p())));
            }
        }
        return x.b(this.f28094a, b10);
    }

    @Override // g3.q
    public boolean U0() {
        Iterator it = this.f28095b.iterator();
        while (it.hasNext()) {
            if (((q) it.next()).U0()) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return String.format("%s(%s)", this.f28094a, this.f28095b);
    }
}
