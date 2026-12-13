package c5;

import B2.v;
import J5.B;
import a7.C0363a;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import androidx.lifecycle.G;
import g5.C0762e;
import g5.C0764g;
import j5.AbstractC0876n;
import j5.C0869g;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import o5.q;
import o5.s;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.apache.tika.parser.external.ExternalParsersConfigReaderMetKeys;
import org.json.JSONException;
import org.json.JSONTokener;
import r2.AbstractC1195i;
import s3.k;
import u7.AbstractC1330t;

/* renamed from: c5.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0539h {

    /* renamed from: e, reason: collision with root package name */
    public static final Charset f9844e = Charset.forName("UTF-8");

    /* renamed from: a, reason: collision with root package name */
    public final SQLiteDatabase f9845a;

    /* renamed from: b, reason: collision with root package name */
    public final k f9846b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f9847c;

    /* renamed from: d, reason: collision with root package name */
    public long f9848d = 0;

    public C0539h(Context context, C0762e c0762e, String str) {
        try {
            String encode = URLEncoder.encode(str, "utf-8");
            this.f9846b = c0762e.b("Persistence");
            try {
                SQLiteDatabase writableDatabase = new C0538g(context, encode, null, 2).getWritableDatabase();
                writableDatabase.rawQuery("PRAGMA locking_mode = EXCLUSIVE", null).close();
                writableDatabase.beginTransaction();
                writableDatabase.endTransaction();
                this.f9845a = writableDatabase;
            } catch (SQLiteException e9) {
                if (!(e9 instanceof SQLiteDatabaseLockedException)) {
                    throw e9;
                }
                throw new b5.d("Failed to gain exclusive lock to Firebase Database's offline persistence. This generally means you are using Firebase Database from multiple processes in your app. Keep in mind that multi-process Android apps execute the code in your Application class in all processes, so you may need to avoid initializing FirebaseDatabase in your Application class. If you are intentionally using Firebase Database from multiple processes, you can only enable offline persistence (i.e. call setPersistenceEnabled(true)) in one of them.", e9);
            }
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static String b(Collection collection) {
        StringBuilder sb = new StringBuilder();
        Iterator it = collection.iterator();
        boolean z8 = true;
        while (it.hasNext()) {
            long longValue = ((Long) it.next()).longValue();
            if (!z8) {
                sb.append(",");
            }
            sb.append(longValue);
            z8 = false;
        }
        return sb.toString();
    }

    public static s c(byte[] bArr) {
        Charset charset = f9844e;
        try {
            try {
                return AbstractC1195i.a(p8.a.C(new JSONTokener(new String(bArr, charset)).nextValue()), o5.k.f14683e);
            } catch (JSONException e9) {
                throw new IOException(e9);
            }
        } catch (IOException e10) {
            throw new RuntimeException("Could not deserialize node: ".concat(new String(bArr, charset)), e10);
        }
    }

    public static byte[] e(List list) {
        Iterator it = list.iterator();
        int i9 = 0;
        while (it.hasNext()) {
            i9 += ((byte[]) it.next()).length;
        }
        byte[] bArr = new byte[i9];
        Iterator it2 = list.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            byte[] bArr2 = (byte[]) it2.next();
            System.arraycopy(bArr2, 0, bArr, i10, bArr2.length);
            i10 += bArr2.length;
        }
        return bArr;
    }

    public static String i(C0764g c0764g, int i9) {
        return k(c0764g) + String.format(Locale.US, ".part-%04d", Integer.valueOf(i9));
    }

    public static String j(String str) {
        AbstractC0876n.b("Path keys must end with a '/'", str.endsWith("/"));
        return str.substring(0, str.length() - 1) + '0';
    }

    public static String k(C0764g c0764g) {
        if (c0764g.isEmpty()) {
            return "/";
        }
        return c0764g.toString() + "/";
    }

    public static byte[] r(Object obj) {
        try {
            return p8.a.z(obj).getBytes(f9844e);
        } catch (IOException e9) {
            throw new RuntimeException("Could not serialize leaf node", e9);
        }
    }

    public static ArrayList t(byte[] bArr) {
        int length = ((bArr.length - 1) / 262144) + 1;
        ArrayList arrayList = new ArrayList(length);
        for (int i9 = 0; i9 < length; i9++) {
            int i10 = i9 * 262144;
            int min = Math.min(262144, bArr.length - i10);
            byte[] bArr2 = new byte[min];
            System.arraycopy(bArr, i10, bArr2, 0, min);
            arrayList.add(bArr2);
        }
        return arrayList;
    }

    public final void a() {
        AbstractC0876n.b("runInTransaction called when an existing transaction is already in progress.", !this.f9847c);
        k kVar = this.f9846b;
        if (kVar.N()) {
            kVar.t("Starting transaction.", null, new Object[0]);
        }
        this.f9845a.beginTransaction();
        this.f9847c = true;
        this.f9848d = System.currentTimeMillis();
    }

    public final void d() {
        this.f9845a.endTransaction();
        this.f9847c = false;
        long currentTimeMillis = System.currentTimeMillis() - this.f9848d;
        k kVar = this.f9846b;
        if (kVar.N()) {
            Locale locale = Locale.US;
            kVar.t("Transaction completed. Elapsed: " + currentTimeMillis + "ms", null, new Object[0]);
        }
    }

    public final s f(C0764g c0764g) {
        long j9;
        s c3;
        C0764g c0764g2;
        C0539h c0539h = this;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long currentTimeMillis = System.currentTimeMillis();
        Cursor g2 = c0539h.g(c0764g, new String[]{"path", MimeTypesReaderMetKeys.MATCH_VALUE_ATTR});
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        long currentTimeMillis3 = System.currentTimeMillis();
        while (g2.moveToNext()) {
            try {
                arrayList.add(g2.getString(0));
                arrayList2.add(g2.getBlob(1));
            } catch (Throwable th) {
                g2.close();
                throw th;
            }
        }
        g2.close();
        long currentTimeMillis4 = System.currentTimeMillis() - currentTimeMillis3;
        long currentTimeMillis5 = System.currentTimeMillis();
        s sVar = o5.k.f14683e;
        HashMap hashMap = new HashMap();
        int i9 = 0;
        boolean z8 = false;
        while (true) {
            int size = arrayList2.size();
            long j10 = currentTimeMillis;
            k kVar = c0539h.f9846b;
            if (i9 >= size) {
                long j11 = currentTimeMillis5;
                for (Map.Entry entry : hashMap.entrySet()) {
                    sVar = sVar.f(C0764g.B(c0764g, (C0764g) entry.getKey()), (s) entry.getValue());
                }
                long currentTimeMillis6 = System.currentTimeMillis() - j11;
                long currentTimeMillis7 = System.currentTimeMillis() - j10;
                if (kVar.N()) {
                    Locale locale = Locale.US;
                    StringBuilder o8 = v.o("Loaded a total of ", arrayList2.size(), " rows for a total of ", p8.a.q(sVar), " nodes at ");
                    o8.append(c0764g);
                    o8.append(" in ");
                    o8.append(currentTimeMillis7);
                    o8.append("ms (Query: ");
                    o8.append(currentTimeMillis2);
                    o8.append("ms, Loading: ");
                    o8.append(currentTimeMillis4);
                    o8.append("ms, Serializing: ");
                    o8.append(currentTimeMillis6);
                    o8.append("ms)");
                    kVar.t(o8.toString(), null, new Object[0]);
                }
                return sVar;
            }
            if (((String) arrayList.get(i9)).endsWith(".part-0000")) {
                j9 = currentTimeMillis5;
                c0764g2 = new C0764g(v.j(10, 0, (String) arrayList.get(i9)));
                int i10 = i9 + 1;
                String k2 = k(c0764g2);
                if (!((String) arrayList.get(i9)).startsWith(k2)) {
                    throw new IllegalStateException("Extracting split nodes needs to start with path prefix");
                }
                while (i10 < arrayList.size() && ((String) arrayList.get(i10)).equals(i(c0764g2, i10 - i9))) {
                    i10++;
                }
                if (i10 < arrayList.size()) {
                    if (((String) arrayList.get(i10)).startsWith(k2 + ".part-")) {
                        throw new IllegalStateException("Run did not finish with all parts");
                    }
                }
                int i11 = i10 - i9;
                if (kVar.N()) {
                    kVar.t(U4.e.g("Loading split node with ", i11, " parts."), null, new Object[0]);
                }
                int i12 = i11 + i9;
                c3 = c(e(arrayList2.subList(i9, i12)));
                i9 = i12 - 1;
            } else {
                j9 = currentTimeMillis5;
                c3 = c((byte[]) arrayList2.get(i9));
                c0764g2 = new C0764g((String) arrayList.get(i9));
            }
            if (c0764g2.y() != null && c0764g2.y().equals(o5.c.f14662d)) {
                hashMap.put(c0764g2, c3);
            } else if (c0764g2.x(c0764g)) {
                AbstractC0876n.b("Descendants of path must come after ancestors.", !z8);
                sVar = c3.m(C0764g.B(c0764g2, c0764g));
            } else {
                if (!c0764g.x(c0764g2)) {
                    throw new IllegalStateException("Loading an unrelated row with path " + c0764g2 + " for " + c0764g);
                }
                sVar = sVar.f(C0764g.B(c0764g, c0764g2), c3);
                z8 = true;
            }
            i9++;
            c0539h = this;
            currentTimeMillis = j10;
            currentTimeMillis5 = j9;
        }
    }

    public final Cursor g(C0764g c0764g, String[] strArr) {
        String k2 = k(c0764g);
        String j9 = j(k2);
        int size = c0764g.size() + 3;
        String[] strArr2 = new String[size];
        int i9 = 0;
        AbstractC0876n.c(size >= c0764g.size() + 1);
        StringBuilder sb = new StringBuilder("(");
        C0764g c0764g2 = c0764g;
        while (!c0764g2.isEmpty()) {
            sb.append("path = ? OR ");
            strArr2[i9] = k(c0764g2);
            c0764g2 = c0764g2.A();
            i9++;
        }
        sb.append("path = ?)");
        strArr2[i9] = k(C0764g.f12192d);
        String c3 = AbstractC1330t.c(sb.toString(), " OR (path > ? AND path < ?)");
        strArr2[c0764g.size() + 1] = k2;
        strArr2[c0764g.size() + 2] = j9;
        return this.f9845a.query("serverCache", strArr, c3, strArr2, null, null, "path");
    }

    public final HashSet h(Set set) {
        k kVar = this.f9846b;
        String[] strArr = {ExternalParsersConfigReaderMetKeys.METADATA_KEY_ATTR};
        long currentTimeMillis = System.currentTimeMillis();
        Cursor query = this.f9845a.query(true, "trackedKeys", strArr, "id IN (" + b(set) + ")", null, null, null, null, null);
        HashSet hashSet = new HashSet();
        while (query.moveToNext()) {
            try {
                hashSet.add(o5.c.b(query.getString(0)));
            } catch (Throwable th) {
                query.close();
                throw th;
            }
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (kVar.N()) {
            Locale locale = Locale.US;
            kVar.t("Loaded " + hashSet.size() + " tracked queries keys for tracked queries " + set.toString() + " in " + currentTimeMillis2 + "ms", null, new Object[0]);
        }
        query.close();
        return hashSet;
    }

    public final void l(C0764g c0764g, C0764g c0764g2, C0869g c0869g, C0869g c0869g2, i5.c cVar, ArrayList arrayList) {
        Object obj;
        Object obj2 = c0869g.f13393a;
        C0869g c0869g3 = cVar.f12564a;
        if (obj2 == null) {
            for (Map.Entry entry : c0869g.f13394b) {
                o5.c cVar2 = (o5.c) entry.getKey();
                C0869g x8 = c0869g3.x((o5.c) entry.getKey());
                if (x8.f13393a == null && (obj = c0869g3.f13393a) != null) {
                    x8 = x8.B(C0764g.f12192d, (Boolean) obj);
                }
                l(c0764g, c0764g2.v(cVar2), (C0869g) entry.getValue(), c0869g2.x(cVar2), new i5.c(x8), arrayList);
            }
            return;
        }
        G g2 = new G(new C0363a(c0869g2, 3), 14);
        c0869g3.getClass();
        C0764g c0764g3 = C0764g.f12192d;
        Integer num = (Integer) c0869g3.v(c0764g3, g2, 0);
        if (num.intValue() > 0) {
            C0764g k2 = c0764g.k(c0764g2);
            k kVar = this.f9846b;
            if (kVar.N()) {
                Locale locale = Locale.US;
                kVar.t("Need to rewrite " + num + " nodes below path " + k2, null, new Object[0]);
            }
            G g9 = new G(new B(c0869g2, arrayList, c0764g2, f(k2), 20), 14);
            c0869g3.getClass();
            c0869g3.v(c0764g3, g9, null);
        }
    }

    public final int m(C0764g c0764g) {
        String k2 = k(c0764g);
        return this.f9845a.delete("serverCache", "path >= ? AND path < ?", new String[]{k2, j(k2)});
    }

    public final void n(long j9) {
        v();
        long currentTimeMillis = System.currentTimeMillis();
        ContentValues contentValues = new ContentValues();
        contentValues.put("active", Boolean.FALSE);
        contentValues.put("lastUse", Long.valueOf(j9));
        this.f9845a.updateWithOnConflict("trackedQueries", contentValues, "active = 1", new String[0], 5);
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        k kVar = this.f9846b;
        if (kVar.N()) {
            Locale locale = Locale.US;
            kVar.t("Reset active tracked queries in " + currentTimeMillis2 + "ms", null, new Object[0]);
        }
    }

    public final int o(C0764g c0764g, s sVar) {
        long g2 = p8.a.g(sVar);
        if (!(sVar instanceof o5.f) || g2 <= 16384) {
            p(c0764g, sVar);
            return 1;
        }
        k kVar = this.f9846b;
        int i9 = 0;
        if (kVar.N()) {
            Locale locale = Locale.US;
            kVar.t("Node estimated serialized size at path " + c0764g + " of " + g2 + " bytes exceeds limit of 16384 bytes. Splitting up.", null, new Object[0]);
        }
        Iterator it = sVar.iterator();
        while (it.hasNext()) {
            q qVar = (q) it.next();
            i9 += o(c0764g.v(qVar.f14694a), qVar.f14695b);
        }
        if (!sVar.g().isEmpty()) {
            p(c0764g.v(o5.c.f14662d), sVar.g());
            i9++;
        }
        p(c0764g, o5.k.f14683e);
        return i9 + 1;
    }

    public final void p(C0764g c0764g, s sVar) {
        byte[] r9 = r(sVar.s(true));
        int length = r9.length;
        SQLiteDatabase sQLiteDatabase = this.f9845a;
        if (length < 262144) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("path", k(c0764g));
            contentValues.put(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, r9);
            sQLiteDatabase.insertWithOnConflict("serverCache", null, contentValues, 5);
            return;
        }
        ArrayList t5 = t(r9);
        k kVar = this.f9846b;
        if (kVar.N()) {
            kVar.t("Saving huge leaf node with " + t5.size() + " parts.", null, new Object[0]);
        }
        for (int i9 = 0; i9 < t5.size(); i9++) {
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("path", i(c0764g, i9));
            contentValues2.put(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, (byte[]) t5.get(i9));
            sQLiteDatabase.insertWithOnConflict("serverCache", null, contentValues2, 5);
        }
    }

    public final void q(C0764g c0764g, long j9, String str, byte[] bArr) {
        v();
        String[] strArr = {String.valueOf(j9)};
        SQLiteDatabase sQLiteDatabase = this.f9845a;
        sQLiteDatabase.delete("writes", "id = ?", strArr);
        if (bArr.length < 262144) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", Long.valueOf(j9));
            contentValues.put("path", k(c0764g));
            contentValues.put("type", str);
            contentValues.put("part", (Integer) null);
            contentValues.put("node", bArr);
            sQLiteDatabase.insertWithOnConflict("writes", null, contentValues, 5);
            return;
        }
        ArrayList t5 = t(bArr);
        for (int i9 = 0; i9 < t5.size(); i9++) {
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("id", Long.valueOf(j9));
            contentValues2.put("path", k(c0764g));
            contentValues2.put("type", str);
            contentValues2.put("part", Integer.valueOf(i9));
            contentValues2.put("node", (byte[]) t5.get(i9));
            sQLiteDatabase.insertWithOnConflict("writes", null, contentValues2, 5);
        }
    }

    public final long s() {
        Cursor rawQuery = this.f9845a.rawQuery("SELECT sum(length(value) + length(path)) FROM serverCache", null);
        try {
            if (rawQuery.moveToFirst()) {
                return rawQuery.getLong(0);
            }
            throw new IllegalStateException("Couldn't read database result!");
        } finally {
            rawQuery.close();
        }
    }

    public final void u(C0764g c0764g, s sVar, boolean z8) {
        int i9;
        int i10;
        long currentTimeMillis = System.currentTimeMillis();
        if (z8) {
            Iterator it = sVar.iterator();
            int i11 = 0;
            int i12 = 0;
            while (it.hasNext()) {
                q qVar = (q) it.next();
                i12 += m(c0764g.v(qVar.f14694a));
                i11 += o(c0764g.v(qVar.f14694a), qVar.f14695b);
            }
            i9 = i11;
            i10 = i12;
        } else {
            i10 = m(c0764g);
            i9 = o(c0764g, sVar);
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        k kVar = this.f9846b;
        if (kVar.N()) {
            Locale locale = Locale.US;
            String c0764g2 = c0764g.toString();
            StringBuilder o8 = v.o("Persisted a total of ", i9, " rows and deleted ", i10, " rows for a set at ");
            o8.append(c0764g2);
            o8.append(" in ");
            o8.append(currentTimeMillis2);
            o8.append("ms");
            kVar.t(o8.toString(), null, new Object[0]);
        }
    }

    public final void v() {
        AbstractC0876n.b("Transaction expected to already be in progress.", this.f9847c);
    }
}
