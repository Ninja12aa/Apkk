package n6;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import org.apache.commons.collections4.map.LinkedMap;

/* loaded from: classes.dex */
public class b {

    /* renamed from: d, reason: collision with root package name */
    private static final boolean f31649d = h2.j.f28512a;

    /* renamed from: a, reason: collision with root package name */
    LinkedMap f31650a;

    /* renamed from: b, reason: collision with root package name */
    d f31651b;

    /* renamed from: c, reason: collision with root package name */
    int f31652c = 0;

    class a {

        /* renamed from: a, reason: collision with root package name */
        private ArrayList f31653a = new ArrayList();

        a() {
        }

        Iterator a() {
            return this.f31653a.iterator();
        }

        g b() {
            return (g) this.f31653a.remove(r0.size() - 1);
        }

        void c(g gVar) {
            this.f31653a.add(gVar);
        }

        int d() {
            return this.f31653a.size();
        }
    }

    b(int i10, d dVar) {
        this.f31650a = new LinkedMap(i10);
        this.f31651b = dVar;
    }

    private g e(a aVar) {
        g b10 = aVar.b();
        this.f31652c--;
        if (aVar.d() == 0) {
            this.f31650a.remove(d(b10));
        }
        return b10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    void a(g gVar) {
        String d10 = d(gVar);
        a aVar = (a) this.f31650a.get(d10);
        if (aVar == null) {
            aVar = new a();
            this.f31650a.put(d10, aVar);
        }
        aVar.c(gVar);
        this.f31652c++;
    }

    void b() {
        Iterator it = this.f31650a.values().iterator();
        while (it.hasNext()) {
            Iterator a10 = ((a) it.next()).a();
            while (a10.hasNext()) {
                g gVar = (g) a10.next();
                gVar.close();
                if (f31649d) {
                    this.f31651b.X(1, "GX: Dropping free cursor " + gVar.v());
                }
            }
        }
        this.f31650a.clear();
        this.f31652c = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    g c(String str) {
        a aVar = (a) this.f31650a.get(str);
        if (aVar == null) {
            return null;
        }
        return e(aVar);
    }

    String d(g gVar) {
        return gVar.v();
    }

    /* JADX WARN: Multi-variable type inference failed */
    void f(g gVar) {
        String d10 = d(gVar);
        a aVar = (a) this.f31650a.get(d10);
        if (aVar == null) {
            return;
        }
        this.f31652c -= aVar.d();
        this.f31650a.remove(d10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    void g() {
        LinkedMap linkedMap = this.f31650a;
        Iterator a10 = ((a) linkedMap.get(linkedMap.firstKey())).a();
        g gVar = null;
        while (a10.hasNext()) {
            gVar = (g) a10.next();
            this.f31652c--;
            try {
                gVar.close();
                if (f31649d) {
                    this.f31651b.X(1, "GX: Dropping older cursor free " + this.f31652c + " - " + gVar.v());
                }
            } catch (SQLException unused) {
                if (f31649d) {
                    this.f31651b.X(1, "GX: Cannot close cursor " + gVar.v());
                }
            }
        }
        this.f31650a.remove(d(gVar));
    }

    int h() {
        return this.f31652c;
    }
}
