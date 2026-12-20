package p069e5;

import B.r;
import U4.c;
import W.d;
import X.e;
import X4.i;
import X4.n;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p116h5.a;

/* JADX INFO: compiled from: SQLiteEventStore.java */
/* JADX INFO: loaded from: classes.dex */
public class n implements d, p085f5.b, p069e5.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final U4.c f26713f = U4.c.a("proto");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f26714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p100g5.a f26715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p100g5.a f26716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f26717d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Yc.a<String> f26718e;

    /* JADX INFO: compiled from: SQLiteEventStore.java */
    public interface b<T, U> {
        U apply(T t10);
    }

    /* JADX INFO: compiled from: SQLiteEventStore.java */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f26719a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f26720b;

        private c(String str, String str2) {
            this.f26719a = str;
            this.f26720b = str2;
        }
    }

    public n(p100g5.a aVar, p100g5.a aVar2, e eVar, s sVar, Yc.a<String> aVar3) {
        this.f26714a = sVar;
        this.f26715b = aVar;
        this.f26716c = aVar2;
        this.f26717d = eVar;
        this.f26718e = aVar3;
    }

    public static Long k(SQLiteDatabase sQLiteDatabase, X4.n nVar) {
        StringBuilder sb2 = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(nVar.b(), String.valueOf(p116h5.a.a(nVar.d()))));
        if (nVar.c() != null) {
            sb2.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(nVar.c(), 0));
        } else {
            sb2.append(" and extras is null");
        }
        Cursor cursorQuery = sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb2.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null);
        try {
            return !cursorQuery.moveToNext() ? null : Long.valueOf(cursorQuery.getLong(0));
        } finally {
            cursorQuery.close();
        }
    }

    public static String n(ArrayList arrayList) {
        StringBuilder sb2 = new StringBuilder("(");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            sb2.append(((j) it.next()).b());
            if (it.hasNext()) {
                sb2.append(',');
            }
        }
        sb2.append(')');
        return sb2.toString();
    }

    public static <T> T o(Cursor cursor, b<Cursor, T> bVar) {
        try {
            return bVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    @Override // p069e5.d
    public final long O0(X4.n nVar) {
        Cursor cursorRawQuery = j().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{nVar.b(), String.valueOf(p116h5.a.a(nVar.d()))});
        try {
            return (cursorRawQuery.moveToNext() ? Long.valueOf(cursorRawQuery.getLong(0)) : 0L).longValue();
        } finally {
            cursorRawQuery.close();
        }
    }

    @Override // p069e5.d
    public final Iterable<X4.n> R() {
        SQLiteDatabase sQLiteDatabaseJ = j();
        sQLiteDatabaseJ.beginTransaction();
        try {
            List list = (List) o(sQLiteDatabaseJ.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), new android.support.v4.media.session.c(17));
            sQLiteDatabaseJ.setTransactionSuccessful();
            return list;
        } finally {
            sQLiteDatabaseJ.endTransaction();
        }
    }

    @Override // p069e5.d
    public final p069e5.b V(X4.n nVar, i iVar) {
        p021b5.a.b("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", nVar.d(), iVar.m(), nVar.b());
        long jLongValue = ((Long) l(new d(1, this, iVar, nVar))).longValue();
        if (jLongValue < 1) {
            return null;
        }
        return new p069e5.b(jLongValue, nVar, iVar);
    }

    @Override // p069e5.d
    public final void W0(ArrayList arrayList) {
        if (arrayList.iterator().hasNext()) {
            j().compileStatement("DELETE FROM events WHERE _id in " + n(arrayList)).execute();
        }
    }

    @Override // p069e5.c
    public final void a() {
        l(new r(this, 24));
    }

    @Override // p085f5.b
    public final <T> T b(f5.b.a<T> aVar) {
        SQLiteDatabase sQLiteDatabaseJ = j();
        p100g5.a aVar2 = this.f26716c;
        long jA = aVar2.a();
        while (true) {
            try {
                sQLiteDatabaseJ.beginTransaction();
                try {
                    T tExecute = aVar.execute();
                    sQLiteDatabaseJ.setTransactionSuccessful();
                    return tExecute;
                } finally {
                    sQLiteDatabaseJ.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e10) {
                if (aVar2.a() >= ((long) this.f26717d.a()) + jA) {
                    throw new p085f5.a("Timed out while trying to acquire the lock.", e10);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    @Override // p069e5.c
    public final p005a5.a c() {
        int i10 = p005a5.a.f10510e;
        p005a5.a.C0145a c0145a = new p005a5.a.C0145a();
        HashMap map = new HashMap();
        SQLiteDatabase sQLiteDatabaseJ = j();
        sQLiteDatabaseJ.beginTransaction();
        try {
            p005a5.a aVar = (p005a5.a) o(sQLiteDatabaseJ.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new e(this, map, c0145a));
            sQLiteDatabaseJ.setTransactionSuccessful();
            return aVar;
        } finally {
            sQLiteDatabaseJ.endTransaction();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f26714a.close();
    }

    @Override // p069e5.c
    public final void e(final long j10, final LogEventDropped.Reason reason, final String str) {
        l(new b() { // from class: e5.m
            @Override // e5.n.b
            public final Object apply(Object obj) {
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                c cVar = n.f26713f;
                LogEventDropped.Reason reason2 = reason;
                String string = Integer.toString(reason2.getNumber());
                String str2 = str;
                boolean zBooleanValue = ((Boolean) n.o(sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str2, string}), new android.support.v4.media.session.c(18))).booleanValue();
                long j11 = j10;
                if (zBooleanValue) {
                    sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j11 + " WHERE log_source = ? AND reason = ?", new String[]{str2, Integer.toString(reason2.getNumber())});
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("log_source", str2);
                    contentValues.put(Constants.REASON, Integer.valueOf(reason2.getNumber()));
                    contentValues.put("events_dropped_count", Long.valueOf(j11));
                    sQLiteDatabase.insert("log_event_dropped", null, contentValues);
                }
                return null;
            }
        });
    }

    @Override // p069e5.d
    public final int h() {
        long jA = this.f26715b.a() - this.f26717d.b();
        SQLiteDatabase sQLiteDatabaseJ = j();
        sQLiteDatabaseJ.beginTransaction();
        try {
            String[] strArr = {String.valueOf(jA)};
            Cursor cursorRawQuery = sQLiteDatabaseJ.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
            while (cursorRawQuery.moveToNext()) {
                try {
                    e(cursorRawQuery.getInt(0), LogEventDropped.Reason.MESSAGE_TOO_OLD, cursorRawQuery.getString(1));
                } catch (Throwable th) {
                    cursorRawQuery.close();
                    throw th;
                }
            }
            cursorRawQuery.close();
            int iDelete = sQLiteDatabaseJ.delete("events", "timestamp_ms < ?", strArr);
            sQLiteDatabaseJ.setTransactionSuccessful();
            sQLiteDatabaseJ.endTransaction();
            return iDelete;
        } catch (Throwable th2) {
            sQLiteDatabaseJ.endTransaction();
            throw th2;
        }
    }

    public final SQLiteDatabase j() {
        s sVar = this.f26714a;
        Objects.requireNonNull(sVar);
        p100g5.a aVar = this.f26716c;
        long jA = aVar.a();
        while (true) {
            try {
                return sVar.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e10) {
                if (aVar.a() >= ((long) this.f26717d.a()) + jA) {
                    throw new p085f5.a("Timed out while trying to open db.", e10);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    public final <T> T l(b<SQLiteDatabase, T> bVar) {
        SQLiteDatabase sQLiteDatabaseJ = j();
        sQLiteDatabaseJ.beginTransaction();
        try {
            T tApply = bVar.apply(sQLiteDatabaseJ);
            sQLiteDatabaseJ.setTransactionSuccessful();
            return tApply;
        } finally {
            sQLiteDatabaseJ.endTransaction();
        }
    }

    public final ArrayList m(SQLiteDatabase sQLiteDatabase, X4.n nVar, int i10) {
        ArrayList arrayList = new ArrayList();
        Long lK = k(sQLiteDatabase, nVar);
        if (lK == null) {
            return arrayList;
        }
        o(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob", "experiment_ids_encrypted_list_blob", "pseudonymous_id_update_receiver_class_name"}, "context_id = ?", new String[]{lK.toString()}, null, null, null, String.valueOf(i10)), new d(2, this, arrayList, nVar));
        return arrayList;
    }

    @Override // p069e5.d
    public final void m0(ArrayList arrayList) {
        if (arrayList.iterator().hasNext()) {
            String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + n(arrayList);
            SQLiteDatabase sQLiteDatabaseJ = j();
            sQLiteDatabaseJ.beginTransaction();
            try {
                sQLiteDatabaseJ.compileStatement(str).execute();
                Cursor cursorRawQuery = sQLiteDatabaseJ.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                while (cursorRawQuery.moveToNext()) {
                    try {
                        e(cursorRawQuery.getInt(0), LogEventDropped.Reason.MAX_RETRIES_REACHED, cursorRawQuery.getString(1));
                    } catch (Throwable th) {
                        cursorRawQuery.close();
                        throw th;
                    }
                }
                cursorRawQuery.close();
                sQLiteDatabaseJ.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                sQLiteDatabaseJ.setTransactionSuccessful();
                sQLiteDatabaseJ.endTransaction();
            } catch (Throwable th2) {
                sQLiteDatabaseJ.endTransaction();
                throw th2;
            }
        }
    }

    @Override // p069e5.d
    public final void u0(final long j10, final X4.n nVar) {
        l(new b() { // from class: e5.l
            @Override // e5.n.b
            public final Object apply(Object obj) {
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                c cVar = n.f26713f;
                ContentValues contentValues = new ContentValues();
                contentValues.put("next_request_ms", Long.valueOf(j10));
                n nVar2 = nVar;
                if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{nVar2.b(), String.valueOf(a.a(nVar2.d()))}) < 1) {
                    contentValues.put("backend_name", nVar2.b());
                    contentValues.put("priority", Integer.valueOf(a.a(nVar2.d())));
                    sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                return null;
            }
        });
    }

    @Override // p069e5.d
    public final Iterable<j> z(X4.n nVar) {
        return (Iterable) l(new Cc.a(6, this, nVar));
    }

    @Override // p069e5.d
    public final boolean z0(X4.n nVar) {
        return ((Boolean) l(new D.e(15, this, nVar))).booleanValue();
    }
}
