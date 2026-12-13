package i5;

import a1.C0355g;
import android.content.ContentValues;
import android.database.Cursor;
import c5.C0539h;
import g5.C0764g;
import j5.AbstractC0876n;
import j5.C0869g;
import j5.InterfaceC0872j;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import l5.h;
import l5.i;
import s3.k;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: e, reason: collision with root package name */
    public static final C0355g f12570e = new C0355g(20);

    /* renamed from: f, reason: collision with root package name */
    public static final Y7.b f12571f = new Y7.b(21);

    /* renamed from: g, reason: collision with root package name */
    public static final C0355g f12572g = new C0355g(21);

    /* renamed from: a, reason: collision with root package name */
    public C0869g f12573a = new C0869g(null);

    /* renamed from: b, reason: collision with root package name */
    public final C0539h f12574b;

    /* renamed from: c, reason: collision with root package name */
    public final k f12575c;

    /* renamed from: d, reason: collision with root package name */
    public long f12576d;

    public e(C0539h c0539h, k kVar, Y7.b bVar) {
        this.f12576d = 0L;
        this.f12574b = c0539h;
        this.f12575c = kVar;
        try {
            c0539h.a();
            c0539h.n(System.currentTimeMillis());
            c0539h.f9845a.setTransactionSuccessful();
            c0539h.d();
            k kVar2 = c0539h.f9846b;
            long currentTimeMillis = System.currentTimeMillis();
            Cursor query = c0539h.f9845a.query("trackedQueries", new String[]{"id", "path", "queryParams", "lastUse", "complete", "active"}, null, null, null, null, "id");
            ArrayList arrayList = new ArrayList();
            while (query.moveToNext()) {
                try {
                    try {
                        arrayList.add(new d(query.getLong(0), i.b(new C0764g(query.getString(1)), p8.a.u(query.getString(2))), query.getLong(3), query.getInt(4) != 0, query.getInt(5) != 0));
                    } catch (IOException e9) {
                        throw new RuntimeException(e9);
                    }
                } catch (Throwable th) {
                    query.close();
                    throw th;
                }
            }
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            if (kVar2.N()) {
                Locale locale = Locale.US;
                kVar2.t("Loaded " + arrayList.size() + " tracked queries in " + currentTimeMillis2 + "ms", null, new Object[0]);
            }
            query.close();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                d dVar = (d) it.next();
                this.f12576d = Math.max(dVar.f12565a + 1, this.f12576d);
                a(dVar);
            }
        } catch (Throwable th2) {
            c0539h.d();
            throw th2;
        }
    }

    public static i e(i iVar) {
        return iVar.f14190b.h() ? i.a(iVar.f14189a) : iVar;
    }

    public final void a(d dVar) {
        i iVar = dVar.f12566b;
        boolean z8 = true;
        AbstractC0876n.b("Can't have tracked non-default query that loads all data", !iVar.f14190b.h() || iVar.c());
        Map map = (Map) this.f12573a.w(iVar.f14189a);
        if (map == null) {
            map = new HashMap();
            this.f12573a = this.f12573a.B(iVar.f14189a, map);
        }
        h hVar = iVar.f14190b;
        d dVar2 = (d) map.get(hVar);
        if (dVar2 != null && dVar2.f12565a != dVar.f12565a) {
            z8 = false;
        }
        AbstractC0876n.c(z8);
        map.put(hVar, dVar);
    }

    public final d b(i iVar) {
        i e9 = e(iVar);
        Map map = (Map) this.f12573a.w(e9.f14189a);
        if (map != null) {
            return (d) map.get(e9.f14190b);
        }
        return null;
    }

    public final ArrayList c(InterfaceC0872j interfaceC0872j) {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f12573a.iterator();
        while (it.hasNext()) {
            for (d dVar : ((Map) ((Map.Entry) it.next()).getValue()).values()) {
                if (interfaceC0872j.g(dVar)) {
                    arrayList.add(dVar);
                }
            }
        }
        return arrayList;
    }

    public final boolean d(i iVar) {
        Map map;
        C0869g c0869g = this.f12573a;
        C0355g c0355g = f12570e;
        C0764g c0764g = iVar.f14189a;
        if (!(c0869g.k(c0764g, c0355g) != null)) {
            h hVar = iVar.f14190b;
            if (hVar.h() || (map = (Map) this.f12573a.w(c0764g)) == null || !map.containsKey(hVar) || !((d) map.get(hVar)).f12568d) {
                return false;
            }
        }
        return true;
    }

    public final void f(d dVar) {
        a(dVar);
        C0539h c0539h = this.f12574b;
        c0539h.v();
        long currentTimeMillis = System.currentTimeMillis();
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Long.valueOf(dVar.f12565a));
        i iVar = dVar.f12566b;
        contentValues.put("path", C0539h.k(iVar.f14189a));
        h hVar = iVar.f14190b;
        if (hVar.f14188h == null) {
            try {
                hVar.f14188h = p8.a.z(hVar.b());
            } catch (IOException e9) {
                throw new RuntimeException(e9);
            }
        }
        contentValues.put("queryParams", hVar.f14188h);
        contentValues.put("lastUse", Long.valueOf(dVar.f12567c));
        contentValues.put("complete", Boolean.valueOf(dVar.f12568d));
        contentValues.put("active", Boolean.valueOf(dVar.f12569e));
        c0539h.f9845a.insertWithOnConflict("trackedQueries", null, contentValues, 5);
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        k kVar = c0539h.f9846b;
        if (kVar.N()) {
            Locale locale = Locale.US;
            kVar.t("Saved new tracked query in " + currentTimeMillis2 + "ms", null, new Object[0]);
        }
    }

    public final void g(i iVar, boolean z8) {
        d dVar;
        i e9 = e(iVar);
        d b9 = b(e9);
        long currentTimeMillis = System.currentTimeMillis();
        if (b9 != null) {
            i iVar2 = b9.f12566b;
            if (iVar2.f14190b.h() && !iVar2.c()) {
                throw new IllegalArgumentException("Can't create TrackedQuery for a non-default query that loads all data");
            }
            dVar = new d(b9.f12565a, iVar2, currentTimeMillis, b9.f12568d, z8);
        } else {
            AbstractC0876n.b("If we're setting the query to inactive, we should already be tracking it!", z8);
            long j9 = this.f12576d;
            this.f12576d = 1 + j9;
            dVar = new d(j9, e9, currentTimeMillis, false, z8);
        }
        f(dVar);
    }
}
