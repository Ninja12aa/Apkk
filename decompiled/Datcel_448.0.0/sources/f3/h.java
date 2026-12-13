package f3;

import J5.C0138p;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import b3.EnumC0438c;
import g3.C0753a;
import g3.InterfaceC0754b;
import h3.InterfaceC0781a;
import i3.AbstractC0810a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes.dex */
public final class h implements d, g3.c, c {

    /* renamed from: f, reason: collision with root package name */
    public static final V2.c f11956f = new V2.c("proto");

    /* renamed from: a, reason: collision with root package name */
    public final j f11957a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0781a f11958b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC0781a f11959c;

    /* renamed from: d, reason: collision with root package name */
    public final C0722a f11960d;

    /* renamed from: e, reason: collision with root package name */
    public final w7.a f11961e;

    public h(InterfaceC0781a interfaceC0781a, InterfaceC0781a interfaceC0781a2, C0722a c0722a, j jVar, w7.a aVar) {
        this.f11957a = jVar;
        this.f11958b = interfaceC0781a;
        this.f11959c = interfaceC0781a2;
        this.f11960d = c0722a;
        this.f11961e = aVar;
    }

    public static Long b(SQLiteDatabase sQLiteDatabase, Y2.i iVar) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(iVar.f7864a, String.valueOf(AbstractC0810a.a(iVar.f7866c))));
        byte[] bArr = iVar.f7865b;
        if (bArr != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(bArr, 0));
        } else {
            sb.append(" and extras is null");
        }
        Cursor query = sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null);
        try {
            return !query.moveToNext() ? null : Long.valueOf(query.getLong(0));
        } finally {
            query.close();
        }
    }

    public static String g(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((b) it.next()).f11949a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static Object h(Cursor cursor, f fVar) {
        try {
            return fVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public final SQLiteDatabase a() {
        j jVar = this.f11957a;
        Objects.requireNonNull(jVar);
        InterfaceC0781a interfaceC0781a = this.f11959c;
        long d4 = interfaceC0781a.d();
        while (true) {
            try {
                return jVar.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e9) {
                if (interfaceC0781a.d() >= this.f11960d.f11946c + d4) {
                    throw new C0753a("Timed out while trying to open db.", e9);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    public final Object c(f fVar) {
        SQLiteDatabase a2 = a();
        a2.beginTransaction();
        try {
            Object apply = fVar.apply(a2);
            a2.setTransactionSuccessful();
            return apply;
        } finally {
            a2.endTransaction();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f11957a.close();
    }

    public final ArrayList d(SQLiteDatabase sQLiteDatabase, Y2.i iVar, int i9) {
        ArrayList arrayList = new ArrayList();
        Long b9 = b(sQLiteDatabase, iVar);
        if (b9 == null) {
            return arrayList;
        }
        h(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"}, "context_id = ?", new String[]{b9.toString()}, null, null, null, String.valueOf(i9)), new C0138p(this, arrayList, iVar, 4));
        return arrayList;
    }

    public final void e(long j9, EnumC0438c enumC0438c, String str) {
        c(new e3.h(str, j9, enumC0438c));
    }

    public final Object f(InterfaceC0754b interfaceC0754b) {
        SQLiteDatabase a2 = a();
        InterfaceC0781a interfaceC0781a = this.f11959c;
        long d4 = interfaceC0781a.d();
        while (true) {
            try {
                a2.beginTransaction();
                try {
                    Object c3 = interfaceC0754b.c();
                    a2.setTransactionSuccessful();
                    return c3;
                } finally {
                    a2.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e9) {
                if (interfaceC0781a.d() >= this.f11960d.f11946c + d4) {
                    throw new C0753a("Timed out while trying to acquire the lock.", e9);
                }
                SystemClock.sleep(50L);
            }
        }
    }
}
