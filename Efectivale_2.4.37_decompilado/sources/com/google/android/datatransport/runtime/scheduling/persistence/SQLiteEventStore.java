package com.google.android.datatransport.runtime.scheduling.persistence;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import com.google.android.datatransport.runtime.f;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import com.google.android.datatransport.runtime.time.Clock;
import com.google.android.datatransport.runtime.time.Monotonic;
import com.google.android.datatransport.runtime.time.WallTime;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class SQLiteEventStore implements EventStore, SynchronizationGuard {

    /* renamed from: h, reason: collision with root package name */
    private static final c1.b f6869h = c1.b.b("proto");

    /* renamed from: b, reason: collision with root package name */
    private final SchemaManager f6870b;

    /* renamed from: e, reason: collision with root package name */
    private final Clock f6871e;

    /* renamed from: f, reason: collision with root package name */
    private final Clock f6872f;

    /* renamed from: g, reason: collision with root package name */
    private final c f6873g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface Function<T, U> {
        Object apply(Object obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface Producer<T> {
        Object a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        final String f6874a;

        /* renamed from: b, reason: collision with root package name */
        final String f6875b;

        private b(String str, String str2) {
            this.f6874a = str;
            this.f6875b = str2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Inject
    public SQLiteEventStore(@WallTime Clock clock, @Monotonic Clock clock2, c cVar, SchemaManager schemaManager) {
        this.f6870b = schemaManager;
        this.f6871e = clock;
        this.f6872f = clock2;
        this.f6873g = cVar;
    }

    private long A0() {
        return y0().compileStatement("PRAGMA page_size").simpleQueryForLong();
    }

    private Long B0(SQLiteDatabase sQLiteDatabase, com.google.android.datatransport.runtime.k kVar) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(kVar.b(), String.valueOf(k1.a.a(kVar.d()))));
        if (kVar.c() != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(kVar.c(), 0));
        } else {
            sb.append(" and extras is null");
        }
        return (Long) M0(sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null), new Function() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.k
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
            public final Object apply(Object obj) {
                return SQLiteEventStore.d0((Cursor) obj);
            }
        });
    }

    private boolean D0() {
        if (z0() * A0() >= this.f6873g.f()) {
            return true;
        }
        return false;
    }

    private List E0(List list, Map map) {
        ListIterator listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            h hVar = (h) listIterator.next();
            if (map.containsKey(Long.valueOf(hVar.c()))) {
                f.a l6 = hVar.b().l();
                for (b bVar : (Set) map.get(Long.valueOf(hVar.c()))) {
                    l6.c(bVar.f6874a, bVar.f6875b);
                }
                listIterator.set(h.a(hVar.c(), hVar.d(), l6.d()));
            }
        }
        return list;
    }

    private List F0(SQLiteDatabase sQLiteDatabase, final com.google.android.datatransport.runtime.k kVar) {
        final ArrayList arrayList = new ArrayList();
        Long B0 = B0(sQLiteDatabase, kVar);
        if (B0 == null) {
            return arrayList;
        }
        M0(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"}, "context_id = ?", new String[]{B0.toString()}, null, null, null, String.valueOf(this.f6873g.d())), new Function() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.p
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
            public final Object apply(Object obj) {
                return SQLiteEventStore.m0(SQLiteEventStore.this, arrayList, kVar, (Cursor) obj);
            }
        });
        return arrayList;
    }

    private Map G0(SQLiteDatabase sQLiteDatabase, List list) {
        final HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i6 = 0; i6 < list.size(); i6++) {
            sb.append(((h) list.get(i6)).c());
            if (i6 < list.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        M0(sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null), new Function() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.o
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
            public final Object apply(Object obj) {
                return SQLiteEventStore.j(hashMap, (Cursor) obj);
            }
        });
        return hashMap;
    }

    private static byte[] H0(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    private byte[] I0(long j6) {
        return (byte[]) M0(y0().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j6)}, null, null, "sequence_num"), new Function() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.q
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
            public final Object apply(Object obj) {
                return SQLiteEventStore.v0((Cursor) obj);
            }
        });
    }

    private Object J0(Producer producer, Function function) {
        long a7 = this.f6872f.a();
        while (true) {
            try {
                return producer.a();
            } catch (SQLiteDatabaseLockedException e6) {
                if (this.f6872f.a() >= this.f6873g.b() + a7) {
                    return function.apply(e6);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    private static c1.b K0(String str) {
        if (str == null) {
            return f6869h;
        }
        return c1.b.b(str);
    }

    private static String L0(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((h) it.next()).c());
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    static Object M0(Cursor cursor, Function function) {
        try {
            return function.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public static /* synthetic */ Object R(long j6, com.google.android.datatransport.runtime.k kVar, SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j6));
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{kVar.b(), String.valueOf(k1.a.a(kVar.d()))}) < 1) {
            contentValues.put("backend_name", kVar.b());
            contentValues.put("priority", Integer.valueOf(k1.a.a(kVar.d())));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    public static /* synthetic */ Object S(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        return null;
    }

    public static /* synthetic */ Object T(String str, SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.compileStatement(str).execute();
        sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
        return null;
    }

    public static /* synthetic */ Long W(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return 0L;
    }

    public static /* synthetic */ List b0(SQLiteDatabase sQLiteDatabase) {
        return (List) M0(sQLiteDatabase.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), new Function() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.w
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
            public final Object apply(Object obj) {
                return SQLiteEventStore.f0((Cursor) obj);
            }
        });
    }

    public static /* synthetic */ Long c(SQLiteEventStore sQLiteEventStore, com.google.android.datatransport.runtime.k kVar, com.google.android.datatransport.runtime.f fVar, SQLiteDatabase sQLiteDatabase) {
        boolean z6;
        byte[] bArr;
        if (sQLiteEventStore.D0()) {
            return -1L;
        }
        long x02 = sQLiteEventStore.x0(sQLiteDatabase, kVar);
        int e6 = sQLiteEventStore.f6873g.e();
        byte[] a7 = fVar.e().a();
        if (a7.length <= e6) {
            z6 = true;
        } else {
            z6 = false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("context_id", Long.valueOf(x02));
        contentValues.put("transport_name", fVar.j());
        contentValues.put("timestamp_ms", Long.valueOf(fVar.f()));
        contentValues.put("uptime_ms", Long.valueOf(fVar.k()));
        contentValues.put("payload_encoding", fVar.e().b().a());
        contentValues.put("code", fVar.d());
        contentValues.put("num_attempts", (Integer) 0);
        contentValues.put("inline", Boolean.valueOf(z6));
        if (z6) {
            bArr = a7;
        } else {
            bArr = new byte[0];
        }
        contentValues.put("payload", bArr);
        long insert = sQLiteDatabase.insert("events", null, contentValues);
        if (!z6) {
            int ceil = (int) Math.ceil(a7.length / e6);
            for (int i6 = 1; i6 <= ceil; i6++) {
                byte[] copyOfRange = Arrays.copyOfRange(a7, (i6 - 1) * e6, Math.min(i6 * e6, a7.length));
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("event_id", Long.valueOf(insert));
                contentValues2.put("sequence_num", Integer.valueOf(i6));
                contentValues2.put("bytes", copyOfRange);
                sQLiteDatabase.insert("event_payloads", null, contentValues2);
            }
        }
        for (Map.Entry entry : fVar.i().entrySet()) {
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("event_id", Long.valueOf(insert));
            contentValues3.put("name", (String) entry.getKey());
            contentValues3.put("value", (String) entry.getValue());
            sQLiteDatabase.insert("event_metadata", null, contentValues3);
        }
        return Long.valueOf(insert);
    }

    public static /* synthetic */ Long d0(Cursor cursor) {
        if (!cursor.moveToNext()) {
            return null;
        }
        return Long.valueOf(cursor.getLong(0));
    }

    public static /* synthetic */ List f0(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(com.google.android.datatransport.runtime.k.a().b(cursor.getString(1)).d(k1.a.b(cursor.getInt(2))).c(H0(cursor.getString(3))).a());
        }
        return arrayList;
    }

    public static /* synthetic */ Object j(Map map, Cursor cursor) {
        while (true) {
            if (!cursor.moveToNext()) {
                return null;
            }
            long j6 = cursor.getLong(0);
            Set set = (Set) map.get(Long.valueOf(j6));
            if (set == null) {
                set = new HashSet();
                map.put(Long.valueOf(j6), set);
            }
            set.add(new b(cursor.getString(1), cursor.getString(2)));
        }
    }

    public static /* synthetic */ SQLiteDatabase m(Throwable th) {
        throw new i1.a("Timed out while trying to open db.", th);
    }

    public static /* synthetic */ Object m0(SQLiteEventStore sQLiteEventStore, List list, com.google.android.datatransport.runtime.k kVar, Cursor cursor) {
        sQLiteEventStore.getClass();
        while (cursor.moveToNext()) {
            boolean z6 = false;
            long j6 = cursor.getLong(0);
            if (cursor.getInt(7) != 0) {
                z6 = true;
            }
            f.a k6 = com.google.android.datatransport.runtime.f.a().j(cursor.getString(1)).i(cursor.getLong(2)).k(cursor.getLong(3));
            if (z6) {
                k6.h(new com.google.android.datatransport.runtime.e(K0(cursor.getString(4)), cursor.getBlob(5)));
            } else {
                k6.h(new com.google.android.datatransport.runtime.e(K0(cursor.getString(4)), sQLiteEventStore.I0(j6)));
            }
            if (!cursor.isNull(6)) {
                k6.g(Integer.valueOf(cursor.getInt(6)));
            }
            list.add(h.a(j6, kVar, k6.d()));
        }
        return null;
    }

    public static /* synthetic */ List t0(SQLiteEventStore sQLiteEventStore, com.google.android.datatransport.runtime.k kVar, SQLiteDatabase sQLiteDatabase) {
        List F0 = sQLiteEventStore.F0(sQLiteDatabase, kVar);
        return sQLiteEventStore.E0(F0, sQLiteEventStore.G0(sQLiteDatabase, F0));
    }

    public static /* synthetic */ Object u0(Throwable th) {
        throw new i1.a("Timed out while trying to acquire the lock.", th);
    }

    public static /* synthetic */ byte[] v0(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        int i6 = 0;
        while (cursor.moveToNext()) {
            byte[] blob = cursor.getBlob(0);
            arrayList.add(blob);
            i6 += blob.length;
        }
        byte[] bArr = new byte[i6];
        int i7 = 0;
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            byte[] bArr2 = (byte[]) arrayList.get(i8);
            System.arraycopy(bArr2, 0, bArr, i7, bArr2.length);
            i7 += bArr2.length;
        }
        return bArr;
    }

    private void w0(final SQLiteDatabase sQLiteDatabase) {
        J0(new Producer() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.i
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Producer
            public final Object a() {
                return SQLiteEventStore.S(sQLiteDatabase);
            }
        }, new Function() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.r
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
            public final Object apply(Object obj) {
                return SQLiteEventStore.u0((Throwable) obj);
            }
        });
    }

    private long x0(SQLiteDatabase sQLiteDatabase, com.google.android.datatransport.runtime.k kVar) {
        Long B0 = B0(sQLiteDatabase, kVar);
        if (B0 != null) {
            return B0.longValue();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("backend_name", kVar.b());
        contentValues.put("priority", Integer.valueOf(k1.a.a(kVar.d())));
        contentValues.put("next_request_ms", (Integer) 0);
        if (kVar.c() != null) {
            contentValues.put("extras", Base64.encodeToString(kVar.c(), 0));
        }
        return sQLiteDatabase.insert("transport_contexts", null, contentValues);
    }

    public static /* synthetic */ Boolean y(SQLiteEventStore sQLiteEventStore, com.google.android.datatransport.runtime.k kVar, SQLiteDatabase sQLiteDatabase) {
        Long B0 = sQLiteEventStore.B0(sQLiteDatabase, kVar);
        if (B0 == null) {
            return Boolean.FALSE;
        }
        return (Boolean) M0(sQLiteEventStore.y0().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{B0.toString()}), new Function() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.n
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).moveToNext());
            }
        });
    }

    private long z0() {
        return y0().compileStatement("PRAGMA page_count").simpleQueryForLong();
    }

    Object C0(Function function) {
        SQLiteDatabase y02 = y0();
        y02.beginTransaction();
        try {
            Object apply = function.apply(y02);
            y02.setTransactionSuccessful();
            return apply;
        } finally {
            y02.endTransaction();
        }
    }

    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard
    public Object b(SynchronizationGuard.CriticalSection criticalSection) {
        SQLiteDatabase y02 = y0();
        w0(y02);
        try {
            Object execute = criticalSection.execute();
            y02.setTransactionSuccessful();
            return execute;
        } finally {
            y02.endTransaction();
        }
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    public h c0(final com.google.android.datatransport.runtime.k kVar, final com.google.android.datatransport.runtime.f fVar) {
        f1.a.b("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", kVar.d(), fVar.j(), kVar.b());
        long longValue = ((Long) C0(new Function() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.x
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
            public final Object apply(Object obj) {
                return SQLiteEventStore.c(SQLiteEventStore.this, kVar, fVar, (SQLiteDatabase) obj);
            }
        })).longValue();
        if (longValue < 1) {
            return null;
        }
        return h.a(longValue, kVar, fVar);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f6870b.close();
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    public int e() {
        final long a7 = this.f6871e.a() - this.f6873g.c();
        return ((Integer) C0(new Function() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.y
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
            public final Object apply(Object obj) {
                Integer valueOf;
                valueOf = Integer.valueOf(((SQLiteDatabase) obj).delete("events", "timestamp_ms < ?", new String[]{String.valueOf(a7)}));
                return valueOf;
            }
        })).intValue();
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    public void g(Iterable iterable) {
        if (!iterable.iterator().hasNext()) {
            return;
        }
        y0().compileStatement("DELETE FROM events WHERE _id in " + L0(iterable)).execute();
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    public long h0(com.google.android.datatransport.runtime.k kVar) {
        return ((Long) M0(y0().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{kVar.b(), String.valueOf(k1.a.a(kVar.d()))}), new Function() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.v
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
            public final Object apply(Object obj) {
                return SQLiteEventStore.W((Cursor) obj);
            }
        })).longValue();
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    public boolean k0(final com.google.android.datatransport.runtime.k kVar) {
        return ((Boolean) C0(new Function() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.l
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
            public final Object apply(Object obj) {
                return SQLiteEventStore.y(SQLiteEventStore.this, kVar, (SQLiteDatabase) obj);
            }
        })).booleanValue();
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    public void l0(Iterable iterable) {
        if (!iterable.iterator().hasNext()) {
            return;
        }
        final String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + L0(iterable);
        C0(new Function() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.z
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
            public final Object apply(Object obj) {
                return SQLiteEventStore.T(str, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    public Iterable q(final com.google.android.datatransport.runtime.k kVar) {
        return (Iterable) C0(new Function() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.j
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
            public final Object apply(Object obj) {
                return SQLiteEventStore.t0(SQLiteEventStore.this, kVar, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    public void t(final com.google.android.datatransport.runtime.k kVar, final long j6) {
        C0(new Function() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.m
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
            public final Object apply(Object obj) {
                return SQLiteEventStore.R(j6, kVar, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    public Iterable w() {
        return (Iterable) C0(new Function() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.u
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
            public final Object apply(Object obj) {
                return SQLiteEventStore.b0((SQLiteDatabase) obj);
            }
        });
    }

    SQLiteDatabase y0() {
        final SchemaManager schemaManager = this.f6870b;
        Objects.requireNonNull(schemaManager);
        return (SQLiteDatabase) J0(new Producer() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.s
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Producer
            public final Object a() {
                return SchemaManager.this.getWritableDatabase();
            }
        }, new Function() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.t
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
            public final Object apply(Object obj) {
                return SQLiteEventStore.m((Throwable) obj);
            }
        });
    }
}
