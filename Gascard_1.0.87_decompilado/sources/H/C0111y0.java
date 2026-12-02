package H;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: H.y0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0111y0 {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f1381a;

    public C0111y0() {
        this.f1381a = new ArrayList();
    }

    public static String h(C0111y0 c0111y0) {
        ArrayList arrayList = new ArrayList();
        Iterator it = c0111y0.f1381a.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC0103u0) it.next()).getClass().getSimpleName());
        }
        StringBuilder sb = new StringBuilder();
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            while (true) {
                sb.append((CharSequence) it2.next());
                if (!it2.hasNext()) {
                    break;
                }
                sb.append((CharSequence) " | ");
            }
        }
        return sb.toString();
    }

    public boolean a(Class cls) {
        Iterator it = this.f1381a.iterator();
        while (it.hasNext()) {
            if (cls.isAssignableFrom(((InterfaceC0103u0) it.next()).getClass())) {
                return true;
            }
        }
        return false;
    }

    public InterfaceC0103u0 b(Class cls) {
        Iterator it = this.f1381a.iterator();
        while (it.hasNext()) {
            InterfaceC0103u0 interfaceC0103u0 = (InterfaceC0103u0) it.next();
            if (interfaceC0103u0.getClass() == cls) {
                return interfaceC0103u0;
            }
        }
        return null;
    }

    public ArrayList c(Class cls) {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f1381a.iterator();
        while (it.hasNext()) {
            InterfaceC0103u0 interfaceC0103u0 = (InterfaceC0103u0) it.next();
            if (cls.isAssignableFrom(interfaceC0103u0.getClass())) {
                arrayList.add(interfaceC0103u0);
            }
        }
        return arrayList;
    }

    public io.sentry.M d() {
        ArrayList arrayList = this.f1381a;
        if (arrayList.isEmpty()) {
            return null;
        }
        return (io.sentry.M) arrayList.get(arrayList.size() - 1);
    }

    public boolean e() {
        if (this.f1381a.size() == 1) {
            return true;
        }
        io.sentry.M d6 = d();
        g();
        if (d() instanceof io.sentry.P) {
            io.sentry.P p6 = (io.sentry.P) d();
            g();
            io.sentry.O o6 = (io.sentry.O) d();
            if (p6 != null && d6 != null && o6 != null) {
                o6.f8598a.put(p6.f8603a, d6.getValue());
                return false;
            }
            return false;
        }
        if (d() instanceof io.sentry.N) {
            io.sentry.N n6 = (io.sentry.N) d();
            if (d6 != null && n6 != null) {
                n6.f8591a.add(d6.getValue());
                return false;
            }
            return false;
        }
        return false;
    }

    public boolean f(io.sentry.L l4) {
        Object g6 = l4.g();
        if (d() == null && g6 != null) {
            this.f1381a.add(new io.sentry.Q(g6));
            return true;
        }
        if (d() instanceof io.sentry.P) {
            io.sentry.P p6 = (io.sentry.P) d();
            g();
            ((io.sentry.O) d()).f8598a.put(p6.f8603a, g6);
            return false;
        }
        if (d() instanceof io.sentry.N) {
            ((io.sentry.N) d()).f8591a.add(g6);
            return false;
        }
        return false;
    }

    public void g() {
        ArrayList arrayList = this.f1381a;
        if (arrayList.isEmpty()) {
            return;
        }
        arrayList.remove(arrayList.size() - 1);
    }

    public C0111y0(List list) {
        this.f1381a = new ArrayList(list);
    }
}
