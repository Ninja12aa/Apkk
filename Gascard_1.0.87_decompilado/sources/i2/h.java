package i2;

import H.Z;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import e2.EnumC0921c;
import io.sentry.rrweb.RRWebOptionsEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import k2.InterfaceC1369a;
import l2.AbstractC1382a;
import r5.InterfaceC1637a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h implements InterfaceC1049d, j2.c, InterfaceC1048c {

    /* renamed from: Y, reason: collision with root package name */
    public static final Y1.c f7727Y = new Y1.c("proto");

    /* renamed from: H, reason: collision with root package name */
    public final j f7728H;

    /* renamed from: L, reason: collision with root package name */
    public final InterfaceC1369a f7729L;

    /* renamed from: M, reason: collision with root package name */
    public final InterfaceC1369a f7730M;

    /* renamed from: Q, reason: collision with root package name */
    public final C1046a f7731Q;

    /* renamed from: X, reason: collision with root package name */
    public final InterfaceC1637a f7732X;

    public h(InterfaceC1369a interfaceC1369a, InterfaceC1369a interfaceC1369a2, C1046a c1046a, j jVar, InterfaceC1637a interfaceC1637a) {
        this.f7728H = jVar;
        this.f7729L = interfaceC1369a;
        this.f7730M = interfaceC1369a2;
        this.f7731Q = c1046a;
        this.f7732X = interfaceC1637a;
    }

    public static String C(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((C1047b) it.next()).f7720a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static Object E(Cursor cursor, f fVar) {
        try {
            return fVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public static Long b(SQLiteDatabase sQLiteDatabase, b2.i iVar) {
        Long valueOf;
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(iVar.f6206a, String.valueOf(AbstractC1382a.a(iVar.f6208c))));
        byte[] bArr = iVar.f6207b;
        if (bArr != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(bArr, 0));
        } else {
            sb.append(" and extras is null");
        }
        Cursor query = sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null);
        try {
            if (!query.moveToNext()) {
                valueOf = null;
            } else {
                valueOf = Long.valueOf(query.getLong(0));
            }
            return valueOf;
        } finally {
            query.close();
        }
    }

    public final SQLiteDatabase a() {
        j jVar = this.f7728H;
        Objects.requireNonNull(jVar);
        InterfaceC1369a interfaceC1369a = this.f7730M;
        long d6 = interfaceC1369a.d();
        while (true) {
            try {
                return jVar.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e5) {
                if (interfaceC1369a.d() < this.f7731Q.f7717c + d6) {
                    SystemClock.sleep(50L);
                } else {
                    throw new RuntimeException("Timed out while trying to open db.", e5);
                }
            }
        }
    }

    public final Object c(f fVar) {
        SQLiteDatabase a6 = a();
        a6.beginTransaction();
        try {
            Object apply = fVar.apply(a6);
            a6.setTransactionSuccessful();
            return apply;
        } finally {
            a6.endTransaction();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f7728H.close();
    }

    public final ArrayList o(SQLiteDatabase sQLiteDatabase, b2.i iVar, int i6) {
        ArrayList arrayList = new ArrayList();
        Long b6 = b(sQLiteDatabase, iVar);
        if (b6 == null) {
            return arrayList;
        }
        E(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", RRWebOptionsEvent.JsonKeys.PAYLOAD, "code", "inline"}, "context_id = ?", new String[]{b6.toString()}, null, null, null, String.valueOf(i6)), new Z(this, arrayList, iVar, 4));
        return arrayList;
    }

    public final void q(long j, EnumC0921c enumC0921c, String str) {
        c(new K.e(j, str, enumC0921c));
    }

    public final Object t(j2.b bVar) {
        SQLiteDatabase a6 = a();
        InterfaceC1369a interfaceC1369a = this.f7730M;
        long d6 = interfaceC1369a.d();
        while (true) {
            try {
                a6.beginTransaction();
                try {
                    Object e5 = bVar.e();
                    a6.setTransactionSuccessful();
                    return e5;
                } finally {
                    a6.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e6) {
                if (interfaceC1369a.d() < this.f7731Q.f7717c + d6) {
                    SystemClock.sleep(50L);
                } else {
                    throw new RuntimeException("Timed out while trying to acquire the lock.", e6);
                }
            }
        }
    }
}
