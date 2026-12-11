package t2;

import D.Y;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import com.google.firebase.analytics.FirebaseAnalytics;
import j2.C1467c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import p2.EnumC1677c;
import u2.C1788a;
import u2.InterfaceC1789b;
import u2.InterfaceC1790c;
import v2.InterfaceC1810a;
import w2.AbstractC1843a;

/* renamed from: t2.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1748h implements InterfaceC1744d, InterfaceC1790c, InterfaceC1743c {

    /* renamed from: X, reason: collision with root package name */
    public static final C1467c f11826X = new C1467c("proto");

    /* renamed from: S, reason: collision with root package name */
    public final j f11827S;

    /* renamed from: T, reason: collision with root package name */
    public final InterfaceC1810a f11828T;

    /* renamed from: U, reason: collision with root package name */
    public final InterfaceC1810a f11829U;

    /* renamed from: V, reason: collision with root package name */
    public final C1741a f11830V;

    /* renamed from: W, reason: collision with root package name */
    public final E4.a f11831W;

    public C1748h(InterfaceC1810a interfaceC1810a, InterfaceC1810a interfaceC1810a2, C1741a c1741a, j jVar, E4.a aVar) {
        this.f11827S = jVar;
        this.f11828T = interfaceC1810a;
        this.f11829U = interfaceC1810a2;
        this.f11830V = c1741a;
        this.f11831W = aVar;
    }

    public static Long c(SQLiteDatabase sQLiteDatabase, m2.j jVar) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(jVar.f10895a, String.valueOf(AbstractC1843a.a(jVar.f10897c))));
        byte[] bArr = jVar.f10896b;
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

    public static String m(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((C1742b) it.next()).f11819a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static Object n(Cursor cursor, InterfaceC1746f interfaceC1746f) {
        try {
            return interfaceC1746f.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public final SQLiteDatabase a() {
        j jVar = this.f11827S;
        Objects.requireNonNull(jVar);
        InterfaceC1810a interfaceC1810a = this.f11829U;
        long a3 = interfaceC1810a.a();
        while (true) {
            try {
                return jVar.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e6) {
                if (interfaceC1810a.a() >= this.f11830V.f11816c + a3) {
                    throw new C1788a("Timed out while trying to open db.", e6);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f11827S.close();
    }

    public final Object d(InterfaceC1746f interfaceC1746f) {
        SQLiteDatabase a3 = a();
        a3.beginTransaction();
        try {
            Object apply = interfaceC1746f.apply(a3);
            a3.setTransactionSuccessful();
            return apply;
        } finally {
            a3.endTransaction();
        }
    }

    public final ArrayList f(SQLiteDatabase sQLiteDatabase, m2.j jVar, int i5) {
        ArrayList arrayList = new ArrayList();
        Long c6 = c(sQLiteDatabase, jVar);
        if (c6 == null) {
            return arrayList;
        }
        n(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline", FirebaseAnalytics.Param.PRODUCT_ID, "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{c6.toString()}, null, null, null, String.valueOf(i5)), new Y(this, arrayList, jVar, 8));
        return arrayList;
    }

    public final void i(long j, EnumC1677c enumC1677c, String str) {
        d(new H.e(str, enumC1677c, j, 4));
    }

    public final Object k(InterfaceC1789b interfaceC1789b) {
        SQLiteDatabase a3 = a();
        InterfaceC1810a interfaceC1810a = this.f11829U;
        long a6 = interfaceC1810a.a();
        while (true) {
            try {
                a3.beginTransaction();
                try {
                    Object a7 = interfaceC1789b.a();
                    a3.setTransactionSuccessful();
                    return a7;
                } finally {
                    a3.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e6) {
                if (interfaceC1810a.a() >= this.f11830V.f11816c + a6) {
                    throw new C1788a("Timed out while trying to acquire the lock.", e6);
                }
                SystemClock.sleep(50L);
            }
        }
    }
}
