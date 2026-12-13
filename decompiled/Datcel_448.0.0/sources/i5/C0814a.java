package i5;

import B.g;
import B2.v;
import Y6.f;
import a1.C0355g;
import a1.u;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import c5.C0539h;
import g5.C0759b;
import g5.C0762e;
import g5.C0764g;
import g5.H;
import j5.AbstractC0876n;
import j5.C0867e;
import j5.C0869g;
import j5.C0870h;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import l5.C0978a;
import l5.h;
import l5.i;
import o5.m;
import o5.s;
import org.apache.tika.parser.external.ExternalParsersConfigReaderMetKeys;
import org.json.JSONException;
import org.json.JSONTokener;
import r2.AbstractC1195i;
import s3.k;

/* renamed from: i5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0814a implements b {

    /* renamed from: a, reason: collision with root package name */
    public final C0539h f12555a;

    /* renamed from: b, reason: collision with root package name */
    public final e f12556b;

    /* renamed from: c, reason: collision with root package name */
    public final k f12557c;

    /* renamed from: d, reason: collision with root package name */
    public final u f12558d;

    /* renamed from: e, reason: collision with root package name */
    public long f12559e;

    public C0814a(C0762e c0762e, C0539h c0539h, u uVar) {
        Y7.b bVar = new Y7.b(23);
        this.f12559e = 0L;
        this.f12555a = c0539h;
        k b9 = c0762e.b("Persistence");
        this.f12557c = b9;
        this.f12556b = new e(c0539h, b9, bVar);
        this.f12558d = uVar;
    }

    @Override // i5.b
    public final void a(C0764g c0764g, C0759b c0759b) {
        Iterator it = c0759b.f12170a.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            p(c0764g.k((C0764g) entry.getKey()), (s) entry.getValue());
        }
    }

    @Override // i5.b
    public final void b(C0764g c0764g, C0759b c0759b) {
        C0539h c0539h = this.f12555a;
        c0539h.v();
        long currentTimeMillis = System.currentTimeMillis();
        Iterator it = c0759b.f12170a.iterator();
        int i9 = 0;
        int i10 = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            i9 += c0539h.m(c0764g.k((C0764g) entry.getKey()));
            i10 += c0539h.o(c0764g.k((C0764g) entry.getKey()), (s) entry.getValue());
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        k kVar = c0539h.f9846b;
        if (kVar.N()) {
            Locale locale = Locale.US;
            String c0764g2 = c0764g.toString();
            StringBuilder o8 = v.o("Persisted a total of ", i10, " rows and deleted ", i9, " rows for a merge at ");
            o8.append(c0764g2);
            o8.append(" in ");
            o8.append(currentTimeMillis2);
            o8.append("ms");
            kVar.t(o8.toString(), null, new Object[0]);
        }
        q();
    }

    @Override // i5.b
    public final void c(i iVar, s sVar) {
        boolean h9 = iVar.f14190b.h();
        C0539h c0539h = this.f12555a;
        C0764g c0764g = iVar.f14189a;
        if (h9) {
            c0539h.v();
            c0539h.u(c0764g, sVar, false);
        } else {
            c0539h.v();
            c0539h.u(c0764g, sVar, true);
        }
        j(iVar);
        q();
    }

    @Override // i5.b
    public final void d(i iVar) {
        this.f12556b.g(iVar, true);
    }

    @Override // i5.b
    public final Object e(Callable callable) {
        C0539h c0539h = this.f12555a;
        c0539h.a();
        try {
            Object call = callable.call();
            c0539h.f9845a.setTransactionSuccessful();
            return call;
        } finally {
        }
    }

    @Override // i5.b
    public final void f(i iVar, HashSet hashSet) {
        AbstractC0876n.b("We should only track keys for filtered queries.", !iVar.f14190b.h());
        d b9 = this.f12556b.b(iVar);
        AbstractC0876n.b("We only expect tracked keys for currently-active queries.", b9 != null && b9.f12569e);
        long j9 = b9.f12565a;
        C0539h c0539h = this.f12555a;
        c0539h.v();
        long currentTimeMillis = System.currentTimeMillis();
        String[] strArr = {String.valueOf(j9)};
        SQLiteDatabase sQLiteDatabase = c0539h.f9845a;
        sQLiteDatabase.delete("trackedKeys", "id = ?", strArr);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            o5.c cVar = (o5.c) it.next();
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", Long.valueOf(j9));
            contentValues.put(ExternalParsersConfigReaderMetKeys.METADATA_KEY_ATTR, cVar.f14664a);
            sQLiteDatabase.insertWithOnConflict("trackedKeys", null, contentValues, 5);
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        k kVar = c0539h.f9846b;
        if (kVar.N()) {
            Locale locale = Locale.US;
            kVar.t("Set " + hashSet.size() + " tracked query keys for tracked query " + j9 + " in " + currentTimeMillis2 + "ms", null, new Object[0]);
        }
    }

    @Override // i5.b
    public final void g() {
        C0539h c0539h = this.f12555a;
        c0539h.v();
        long currentTimeMillis = System.currentTimeMillis();
        int delete = c0539h.f9845a.delete("writes", null, null);
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        k kVar = c0539h.f9846b;
        if (kVar.N()) {
            Locale locale = Locale.US;
            kVar.t("Deleted " + delete + " (all) write(s) in " + currentTimeMillis2 + "ms", null, new Object[0]);
        }
    }

    @Override // i5.b
    public final void h(long j9) {
        C0539h c0539h = this.f12555a;
        c0539h.v();
        long currentTimeMillis = System.currentTimeMillis();
        int delete = c0539h.f9845a.delete("writes", "id = ?", new String[]{String.valueOf(j9)});
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        k kVar = c0539h.f9846b;
        if (kVar.N()) {
            Locale locale = Locale.US;
            kVar.t("Deleted " + delete + " write(s) with writeId " + j9 + " in " + currentTimeMillis2 + "ms", null, new Object[0]);
        }
    }

    @Override // i5.b
    public final C0978a i(i iVar) {
        HashSet<o5.c> hashSet;
        boolean z8;
        d dVar;
        e eVar = this.f12556b;
        boolean d4 = eVar.d(iVar);
        C0539h c0539h = this.f12555a;
        C0764g c0764g = iVar.f14189a;
        h hVar = iVar.f14190b;
        if (d4) {
            d b9 = eVar.b(iVar);
            hashSet = (hVar.h() || b9 == null || !b9.f12568d) ? null : c0539h.h(Collections.singleton(Long.valueOf(b9.f12565a)));
            z8 = true;
        } else {
            AbstractC0876n.b("Path is fully complete.", !eVar.d(i.a(c0764g)));
            hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            Map map = (Map) eVar.f12573a.w(c0764g);
            if (map != null) {
                for (d dVar2 : map.values()) {
                    if (!dVar2.f12566b.f14190b.h()) {
                        hashSet2.add(Long.valueOf(dVar2.f12565a));
                    }
                }
            }
            if (!hashSet2.isEmpty()) {
                hashSet.addAll(eVar.f12574b.h(hashSet2));
            }
            for (Map.Entry entry : eVar.f12573a.D(c0764g).f13394b) {
                o5.c cVar = (o5.c) entry.getKey();
                Object obj = ((C0869g) entry.getValue()).f13393a;
                if (obj != null && (dVar = (d) ((Map) obj).get(h.f14180i)) != null && dVar.f12568d) {
                    hashSet.add(cVar);
                }
            }
            z8 = false;
        }
        s f9 = c0539h.f(c0764g);
        if (hashSet == null) {
            return new C0978a(new m(f9, hVar.f14187g), z8, false);
        }
        s sVar = o5.k.f14683e;
        for (o5.c cVar2 : hashSet) {
            sVar = sVar.l(cVar2, f9.r(cVar2));
        }
        return new C0978a(new m(sVar, hVar.f14187g), z8, true);
    }

    @Override // i5.b
    public final void j(i iVar) {
        boolean h9 = iVar.f14190b.h();
        e eVar = this.f12556b;
        if (h9) {
            C0869g D8 = eVar.f12573a.D(iVar.f14189a);
            f fVar = new f(eVar, 16);
            D8.getClass();
            D8.v(C0764g.f12192d, fVar, null);
            return;
        }
        eVar.getClass();
        d b9 = eVar.b(e.e(iVar));
        if (b9 == null || b9.f12568d) {
            return;
        }
        eVar.f(new d(b9.f12565a, b9.f12566b, b9.f12567c, true, b9.f12569e));
    }

    @Override // i5.b
    public final List k() {
        byte[] e9;
        H h9;
        C0539h c0539h = this.f12555a;
        k kVar = c0539h.f9846b;
        long currentTimeMillis = System.currentTimeMillis();
        Cursor query = c0539h.f9845a.query("writes", new String[]{"id", "path", "type", "part", "node"}, null, null, null, null, "id, part");
        ArrayList arrayList = new ArrayList();
        while (query.moveToNext()) {
            try {
                try {
                    long j9 = query.getLong(0);
                    C0764g c0764g = new C0764g(query.getString(1));
                    String string = query.getString(2);
                    if (query.isNull(3)) {
                        e9 = query.getBlob(4);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        do {
                            arrayList2.add(query.getBlob(4));
                            if (!query.moveToNext()) {
                                break;
                            }
                        } while (query.getLong(0) == j9);
                        query.moveToPrevious();
                        e9 = C0539h.e(arrayList2);
                    }
                    try {
                        Object C8 = p8.a.C(new JSONTokener(new String(e9, C0539h.f9844e)).nextValue());
                        if ("o".equals(string)) {
                            h9 = new H(j9, c0764g, AbstractC1195i.a(C8, o5.k.f14683e), true);
                        } else {
                            if (!"m".equals(string)) {
                                throw new IllegalStateException("Got invalid write type: " + string);
                            }
                            h9 = new H(j9, C0759b.z((Map) C8), c0764g);
                        }
                        arrayList.add(h9);
                    } catch (JSONException e10) {
                        throw new IOException(e10);
                    }
                } catch (IOException e11) {
                    throw new RuntimeException("Failed to load writes", e11);
                }
            } catch (Throwable th) {
                query.close();
                throw th;
            }
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (kVar.N()) {
            Locale locale = Locale.US;
            kVar.t("Loaded " + arrayList.size() + " writes in " + currentTimeMillis2 + "ms", null, new Object[0]);
        }
        query.close();
        return arrayList;
    }

    @Override // i5.b
    public final void l(i iVar) {
        this.f12556b.g(iVar, false);
    }

    @Override // i5.b
    public final void m(C0764g c0764g, s sVar, long j9) {
        C0539h c0539h = this.f12555a;
        c0539h.v();
        long currentTimeMillis = System.currentTimeMillis();
        c0539h.q(c0764g, j9, "o", C0539h.r(sVar.s(true)));
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        k kVar = c0539h.f9846b;
        if (kVar.N()) {
            Locale locale = Locale.US;
            kVar.t("Persisted user overwrite in " + currentTimeMillis2 + "ms", null, new Object[0]);
        }
    }

    @Override // i5.b
    public final void n(i iVar, HashSet hashSet, HashSet hashSet2) {
        SQLiteDatabase sQLiteDatabase;
        AbstractC0876n.b("We should only track keys for filtered queries.", !iVar.f14190b.h());
        d b9 = this.f12556b.b(iVar);
        AbstractC0876n.b("We only expect tracked keys for currently-active queries.", b9 != null && b9.f12569e);
        long j9 = b9.f12565a;
        C0539h c0539h = this.f12555a;
        c0539h.v();
        long currentTimeMillis = System.currentTimeMillis();
        String valueOf = String.valueOf(j9);
        Iterator it = hashSet2.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            sQLiteDatabase = c0539h.f9845a;
            if (!hasNext) {
                break;
            } else {
                sQLiteDatabase.delete("trackedKeys", "id = ? AND key = ?", new String[]{valueOf, ((o5.c) it.next()).f14664a});
            }
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            o5.c cVar = (o5.c) it2.next();
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", Long.valueOf(j9));
            contentValues.put(ExternalParsersConfigReaderMetKeys.METADATA_KEY_ATTR, cVar.f14664a);
            sQLiteDatabase.insertWithOnConflict("trackedKeys", null, contentValues, 5);
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        k kVar = c0539h.f9846b;
        if (kVar.N()) {
            Locale locale = Locale.US;
            StringBuilder o8 = v.o("Updated tracked query keys (", hashSet.size(), " added, ", hashSet2.size(), " removed) for tracked query id ");
            o8.append(j9);
            o8.append(" in ");
            o8.append(currentTimeMillis2);
            o8.append("ms");
            kVar.t(o8.toString(), null, new Object[0]);
        }
    }

    @Override // i5.b
    public final void o(long j9, C0759b c0759b, C0764g c0764g) {
        C0539h c0539h = this.f12555a;
        c0539h.v();
        long currentTimeMillis = System.currentTimeMillis();
        c0539h.q(c0764g, j9, "m", C0539h.r(c0759b.B()));
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        k kVar = c0539h.f9846b;
        if (kVar.N()) {
            Locale locale = Locale.US;
            kVar.t("Persisted user merge in " + currentTimeMillis2 + "ms", null, new Object[0]);
        }
    }

    @Override // i5.b
    public final void p(C0764g c0764g, s sVar) {
        d dVar;
        e eVar = this.f12556b;
        if (eVar.f12573a.A(c0764g, e.f12571f) != null) {
            return;
        }
        C0539h c0539h = this.f12555a;
        c0539h.v();
        c0539h.u(c0764g, sVar, false);
        if (eVar.f12573a.k(c0764g, e.f12570e) != null) {
            return;
        }
        i a2 = i.a(c0764g);
        d b9 = eVar.b(a2);
        if (b9 == null) {
            long j9 = eVar.f12576d;
            eVar.f12576d = 1 + j9;
            dVar = new d(j9, a2, System.currentTimeMillis(), true, false);
        } else {
            AbstractC0876n.b("This should have been handled above!", !b9.f12568d);
            dVar = new d(b9.f12565a, b9.f12566b, b9.f12567c, true, b9.f12569e);
        }
        eVar.f(dVar);
    }

    public final void q() {
        C0869g c0869g;
        u uVar;
        Object obj;
        boolean z8;
        k kVar;
        int i9;
        int i10;
        C0814a c0814a = this;
        long j9 = c0814a.f12559e + 1;
        c0814a.f12559e = j9;
        u uVar2 = c0814a.f12558d;
        uVar2.getClass();
        long j10 = 1000;
        if (j9 > 1000) {
            k kVar2 = c0814a.f12557c;
            if (kVar2.N()) {
                kVar2.t("Reached prune check threshold.", null, new Object[0]);
            }
            c0814a.f12559e = 0L;
            C0539h c0539h = c0814a.f12555a;
            long s5 = c0539h.s();
            if (kVar2.N()) {
                kVar2.t("Cache size: " + s5, null, new Object[0]);
            }
            boolean z9 = true;
            while (z9) {
                C0355g c0355g = e.f12572g;
                e eVar = c0814a.f12556b;
                long size = eVar.c(c0355g).size();
                if (s5 <= uVar2.f8384a && size <= j10) {
                    return;
                }
                ArrayList c3 = eVar.c(c0355g);
                long size2 = c3.size() - Math.min((long) Math.floor(r7 * 0.8f), j10);
                c cVar = new c();
                k kVar3 = eVar.f12575c;
                if (kVar3.N()) {
                    kVar3.t("Pruning old queries.  Prunable: " + c3.size() + " Count to prune: " + size2, null, new Object[0]);
                }
                Collections.sort(c3, new g(5));
                for (int i11 = 0; i11 < size2; i11++) {
                    d dVar = (d) c3.get(i11);
                    C0764g c0764g = dVar.f12566b.f14189a;
                    C0355g c0355g2 = c.f12560b;
                    C0869g c0869g2 = cVar.f12564a;
                    if (c0869g2.A(c0764g, c0355g2) != null) {
                        throw new IllegalArgumentException("Can't prune path that was kept previously!");
                    }
                    if (c0869g2.A(c0764g, c.f12561c) == null) {
                        cVar = new c(c0869g2.C(c0764g, c.f12562d));
                    }
                    i e9 = e.e(dVar.f12566b);
                    d b9 = eVar.b(e9);
                    AbstractC0876n.b("Query must exist to be removed.", b9 != null);
                    long j11 = b9.f12565a;
                    C0539h c0539h2 = eVar.f12574b;
                    c0539h2.v();
                    String valueOf = String.valueOf(j11);
                    SQLiteDatabase sQLiteDatabase = c0539h2.f9845a;
                    sQLiteDatabase.delete("trackedQueries", "id = ?", new String[]{valueOf});
                    sQLiteDatabase.delete("trackedKeys", "id = ?", new String[]{valueOf});
                    C0869g c0869g3 = eVar.f12573a;
                    C0764g c0764g2 = e9.f14189a;
                    Map map = (Map) c0869g3.w(c0764g2);
                    map.remove(e9.f14190b);
                    if (map.isEmpty()) {
                        eVar.f12573a = eVar.f12573a.z(c0764g2);
                    }
                }
                for (int i12 = (int) size2; i12 < c3.size(); i12++) {
                    C0764g c0764g3 = ((d) c3.get(i12)).f12566b.f14189a;
                    C0355g c0355g3 = c.f12560b;
                    C0869g c0869g4 = cVar.f12564a;
                    if (c0869g4.A(c0764g3, c0355g3) == null) {
                        cVar = new c(c0869g4.C(c0764g3, c.f12563e));
                    }
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = eVar.f12573a.iterator();
                while (it.hasNext()) {
                    for (d dVar2 : ((Map) ((Map.Entry) it.next()).getValue()).values()) {
                        if (dVar2.f12569e) {
                            arrayList.add(dVar2);
                        }
                    }
                }
                if (kVar3.N()) {
                    kVar3.t("Unprunable queries: " + arrayList.size(), null, new Object[0]);
                }
                Iterator it2 = arrayList.iterator();
                c cVar2 = cVar;
                while (true) {
                    boolean hasNext = it2.hasNext();
                    c0869g = cVar2.f12564a;
                    if (!hasNext) {
                        break;
                    }
                    C0764g c0764g4 = ((d) it2.next()).f12566b.f14189a;
                    if (c0869g.A(c0764g4, c.f12560b) == null) {
                        cVar2 = new c(c0869g.C(c0764g4, c.f12563e));
                    }
                }
                if (c0869g.i()) {
                    C0764g c0764g5 = C0764g.f12192d;
                    if (c0869g.i()) {
                        c0539h.v();
                        long currentTimeMillis = System.currentTimeMillis();
                        Cursor g2 = c0539h.g(c0764g5, new String[]{"rowid", "path"});
                        C0869g c0869g5 = new C0869g(null);
                        C0869g c0869g6 = new C0869g(null);
                        while (true) {
                            boolean moveToNext = g2.moveToNext();
                            kVar = c0539h.f9846b;
                            if (!moveToNext) {
                                break;
                            }
                            long j12 = g2.getLong(0);
                            u uVar3 = uVar2;
                            C0764g c0764g6 = new C0764g(g2.getString(1));
                            if (c0764g5.x(c0764g6)) {
                                C0764g B8 = C0764g.B(c0764g5, c0764g6);
                                Boolean bool = (Boolean) c0869g.y(B8);
                                if (bool == null || !bool.booleanValue()) {
                                    Boolean bool2 = (Boolean) c0869g.y(B8);
                                    if (bool2 == null || bool2.booleanValue()) {
                                        kVar.X("We are pruning at " + c0764g5 + " and have data at " + c0764g6 + " that isn't marked for pruning or keeping. Ignoring.");
                                    } else {
                                        c0869g6 = c0869g6.B(B8, Long.valueOf(j12));
                                    }
                                } else {
                                    c0869g5 = c0869g5.B(B8, Long.valueOf(j12));
                                }
                            } else {
                                kVar.X("We are pruning at " + c0764g5 + " but we have data stored higher up at " + c0764g6 + ". Ignoring.");
                            }
                            uVar2 = uVar3;
                        }
                        uVar = uVar2;
                        if (c0869g5.isEmpty()) {
                            i9 = 0;
                            i10 = 0;
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            C0764g c0764g7 = C0764g.f12192d;
                            c0539h.l(c0764g5, c0764g7, c0869g5, c0869g6, cVar2, arrayList2);
                            ArrayList arrayList3 = new ArrayList();
                            c0869g5.v(c0764g7, new C0867e(arrayList3), null);
                            c0539h.f9845a.delete("serverCache", "rowid IN (" + C0539h.b(arrayList3) + ")", null);
                            Iterator it3 = arrayList2.iterator();
                            while (it3.hasNext()) {
                                C0870h c0870h = (C0870h) it3.next();
                                c0539h.o(c0764g5.k((C0764g) c0870h.f13395a), (s) c0870h.f13396b);
                            }
                            i9 = arrayList3.size();
                            i10 = arrayList2.size();
                        }
                        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                        if (kVar.N()) {
                            Locale locale = Locale.US;
                            kVar.t(U4.e.j(v.o("Pruned ", i9, " rows with ", i10, " nodes resaved in "), currentTimeMillis2, "ms"), null, new Object[0]);
                        }
                    } else {
                        uVar = uVar2;
                    }
                } else {
                    uVar = uVar2;
                    z9 = false;
                }
                s5 = c0539h.s();
                if (kVar2.N()) {
                    z8 = false;
                    obj = null;
                    kVar2.t("Cache size after prune: " + s5, null, new Object[0]);
                } else {
                    obj = null;
                    z8 = false;
                }
                c0814a = this;
                uVar2 = uVar;
                j10 = 1000;
            }
        }
    }
}
