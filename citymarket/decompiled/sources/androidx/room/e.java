package androidx.room;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import com.google.api.client.http.HttpMethods;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;

/* loaded from: classes.dex */
public class e {

    /* renamed from: m, reason: collision with root package name */
    private static final String[] f4475m = {"UPDATE", HttpMethods.DELETE, "INSERT"};

    /* renamed from: b, reason: collision with root package name */
    final String[] f4477b;

    /* renamed from: c, reason: collision with root package name */
    private Map f4478c;

    /* renamed from: d, reason: collision with root package name */
    final h f4479d;

    /* renamed from: g, reason: collision with root package name */
    volatile t0.f f4482g;

    /* renamed from: h, reason: collision with root package name */
    private b f4483h;

    /* renamed from: i, reason: collision with root package name */
    private final androidx.room.d f4484i;

    /* renamed from: k, reason: collision with root package name */
    private f f4486k;

    /* renamed from: e, reason: collision with root package name */
    AtomicBoolean f4480e = new AtomicBoolean(false);

    /* renamed from: f, reason: collision with root package name */
    private volatile boolean f4481f = false;

    /* renamed from: j, reason: collision with root package name */
    final l.b f4485j = new l.b();

    /* renamed from: l, reason: collision with root package name */
    Runnable f4487l = new a();

    /* renamed from: a, reason: collision with root package name */
    final HashMap f4476a = new HashMap();

    class a implements Runnable {
        a() {
        }

        private Set a() {
            HashSet hashSet = new HashSet();
            Cursor p10 = e.this.f4479d.p(new t0.a("SELECT * FROM room_table_modification_log WHERE invalidated = 1;"));
            while (p10.moveToNext()) {
                try {
                    hashSet.add(Integer.valueOf(p10.getInt(0)));
                } catch (Throwable th) {
                    p10.close();
                    throw th;
                }
            }
            p10.close();
            if (!hashSet.isEmpty()) {
                e.this.f4482g.D();
            }
            return hashSet;
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x0071  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00a0 A[ADDED_TO_REGION, ORIG_RETURN, RETURN] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            Lock h10 = e.this.f4479d.h();
            Set set = null;
            try {
                try {
                    h10.lock();
                } finally {
                    h10.unlock();
                }
            } catch (SQLiteException e10) {
                e = e10;
                Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e);
                h10.unlock();
                if (set == null) {
                    return;
                } else {
                    return;
                }
            } catch (IllegalStateException e11) {
                e = e11;
                Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e);
                h10.unlock();
                if (set == null) {
                }
            }
            if (!e.this.c()) {
                h10.unlock();
                return;
            }
            if (!e.this.f4480e.compareAndSet(true, false)) {
                h10.unlock();
                return;
            }
            if (e.this.f4479d.k()) {
                h10.unlock();
                return;
            }
            h hVar = e.this.f4479d;
            if (hVar.f4526g) {
                t0.b h02 = hVar.i().h0();
                h02.q();
                try {
                    set = a();
                    h02.W();
                    h02.m0();
                } catch (Throwable th) {
                    h02.m0();
                    throw th;
                }
            } else {
                set = a();
            }
            h10.unlock();
            if (set == null || set.isEmpty()) {
                return;
            }
            synchronized (e.this.f4485j) {
                try {
                    Iterator it = e.this.f4485j.iterator();
                    while (it.hasNext()) {
                        ((d) ((Map.Entry) it.next()).getValue()).a(set);
                    }
                } finally {
                }
            }
        }
    }

    static class b {

        /* renamed from: a, reason: collision with root package name */
        final long[] f4489a;

        /* renamed from: b, reason: collision with root package name */
        final boolean[] f4490b;

        /* renamed from: c, reason: collision with root package name */
        final int[] f4491c;

        /* renamed from: d, reason: collision with root package name */
        boolean f4492d;

        /* renamed from: e, reason: collision with root package name */
        boolean f4493e;

        b(int i10) {
            long[] jArr = new long[i10];
            this.f4489a = jArr;
            boolean[] zArr = new boolean[i10];
            this.f4490b = zArr;
            this.f4491c = new int[i10];
            Arrays.fill(jArr, 0L);
            Arrays.fill(zArr, false);
        }

        int[] a() {
            synchronized (this) {
                try {
                    if (this.f4492d && !this.f4493e) {
                        int length = this.f4489a.length;
                        int i10 = 0;
                        while (true) {
                            int i11 = 1;
                            if (i10 >= length) {
                                this.f4493e = true;
                                this.f4492d = false;
                                return this.f4491c;
                            }
                            boolean z10 = this.f4489a[i10] > 0;
                            boolean[] zArr = this.f4490b;
                            if (z10 != zArr[i10]) {
                                int[] iArr = this.f4491c;
                                if (!z10) {
                                    i11 = 2;
                                }
                                iArr[i10] = i11;
                            } else {
                                this.f4491c[i10] = 0;
                            }
                            zArr[i10] = z10;
                            i10++;
                        }
                    }
                    return null;
                } finally {
                }
            }
        }

        boolean b(int... iArr) {
            boolean z10;
            synchronized (this) {
                try {
                    z10 = false;
                    for (int i10 : iArr) {
                        long[] jArr = this.f4489a;
                        long j10 = jArr[i10];
                        jArr[i10] = 1 + j10;
                        if (j10 == 0) {
                            z10 = true;
                            this.f4492d = true;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z10;
        }

        boolean c(int... iArr) {
            boolean z10;
            synchronized (this) {
                try {
                    z10 = false;
                    for (int i10 : iArr) {
                        long[] jArr = this.f4489a;
                        long j10 = jArr[i10];
                        jArr[i10] = j10 - 1;
                        if (j10 == 1) {
                            z10 = true;
                            this.f4492d = true;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z10;
        }

        void d() {
            synchronized (this) {
                this.f4493e = false;
            }
        }
    }

    public static abstract class c {

        /* renamed from: a, reason: collision with root package name */
        final String[] f4494a;

        public c(String[] strArr) {
            this.f4494a = (String[]) Arrays.copyOf(strArr, strArr.length);
        }

        abstract boolean a();

        public abstract void b(Set set);
    }

    static class d {

        /* renamed from: a, reason: collision with root package name */
        final int[] f4495a;

        /* renamed from: b, reason: collision with root package name */
        private final String[] f4496b;

        /* renamed from: c, reason: collision with root package name */
        final c f4497c;

        /* renamed from: d, reason: collision with root package name */
        private final Set f4498d;

        d(c cVar, int[] iArr, String[] strArr) {
            Set set;
            this.f4497c = cVar;
            this.f4495a = iArr;
            this.f4496b = strArr;
            if (iArr.length == 1) {
                HashSet hashSet = new HashSet();
                hashSet.add(strArr[0]);
                set = Collections.unmodifiableSet(hashSet);
            } else {
                set = null;
            }
            this.f4498d = set;
        }

        void a(Set set) {
            int length = this.f4495a.length;
            Set set2 = null;
            for (int i10 = 0; i10 < length; i10++) {
                if (set.contains(Integer.valueOf(this.f4495a[i10]))) {
                    if (length == 1) {
                        set2 = this.f4498d;
                    } else {
                        if (set2 == null) {
                            set2 = new HashSet(length);
                        }
                        set2.add(this.f4496b[i10]);
                    }
                }
            }
            if (set2 != null) {
                this.f4497c.b(set2);
            }
        }

        void b(String[] strArr) {
            Set set = null;
            if (this.f4496b.length == 1) {
                int length = strArr.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        break;
                    }
                    if (strArr[i10].equalsIgnoreCase(this.f4496b[0])) {
                        set = this.f4498d;
                        break;
                    }
                    i10++;
                }
            } else {
                HashSet hashSet = new HashSet();
                for (String str : strArr) {
                    String[] strArr2 = this.f4496b;
                    int length2 = strArr2.length;
                    int i11 = 0;
                    while (true) {
                        if (i11 < length2) {
                            String str2 = strArr2[i11];
                            if (str2.equalsIgnoreCase(str)) {
                                hashSet.add(str2);
                                break;
                            }
                            i11++;
                        }
                    }
                }
                if (hashSet.size() > 0) {
                    set = hashSet;
                }
            }
            if (set != null) {
                this.f4497c.b(set);
            }
        }
    }

    public e(h hVar, Map map, Map map2, String... strArr) {
        this.f4479d = hVar;
        this.f4483h = new b(strArr.length);
        this.f4478c = map2;
        this.f4484i = new androidx.room.d(hVar);
        int length = strArr.length;
        this.f4477b = new String[length];
        for (int i10 = 0; i10 < length; i10++) {
            String str = strArr[i10];
            Locale locale = Locale.US;
            String lowerCase = str.toLowerCase(locale);
            this.f4476a.put(lowerCase, Integer.valueOf(i10));
            String str2 = (String) map.get(strArr[i10]);
            if (str2 != null) {
                this.f4477b[i10] = str2.toLowerCase(locale);
            } else {
                this.f4477b[i10] = lowerCase;
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            String str3 = (String) entry.getValue();
            Locale locale2 = Locale.US;
            String lowerCase2 = str3.toLowerCase(locale2);
            if (this.f4476a.containsKey(lowerCase2)) {
                String lowerCase3 = ((String) entry.getKey()).toLowerCase(locale2);
                HashMap hashMap = this.f4476a;
                hashMap.put(lowerCase3, hashMap.get(lowerCase2));
            }
        }
    }

    private static void b(StringBuilder sb2, String str, String str2) {
        sb2.append("`");
        sb2.append("room_table_modification_trigger_");
        sb2.append(str);
        sb2.append("_");
        sb2.append(str2);
        sb2.append("`");
    }

    private String[] h(String[] strArr) {
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            String lowerCase = str.toLowerCase(Locale.US);
            if (this.f4478c.containsKey(lowerCase)) {
                hashSet.addAll((Collection) this.f4478c.get(lowerCase));
            } else {
                hashSet.add(str);
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    private void j(t0.b bVar, int i10) {
        bVar.z("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i10 + ", 0)");
        String str = this.f4477b[i10];
        StringBuilder sb2 = new StringBuilder();
        for (String str2 : f4475m) {
            sb2.setLength(0);
            sb2.append("CREATE TEMP TRIGGER IF NOT EXISTS ");
            b(sb2, str, str2);
            sb2.append(" AFTER ");
            sb2.append(str2);
            sb2.append(" ON `");
            sb2.append(str);
            sb2.append("` BEGIN UPDATE ");
            sb2.append("room_table_modification_log");
            sb2.append(" SET ");
            sb2.append("invalidated");
            sb2.append(" = 1");
            sb2.append(" WHERE ");
            sb2.append("table_id");
            sb2.append(" = ");
            sb2.append(i10);
            sb2.append(" AND ");
            sb2.append("invalidated");
            sb2.append(" = 0");
            sb2.append("; END");
            bVar.z(sb2.toString());
        }
    }

    private void k(t0.b bVar, int i10) {
        String str = this.f4477b[i10];
        StringBuilder sb2 = new StringBuilder();
        for (String str2 : f4475m) {
            sb2.setLength(0);
            sb2.append("DROP TRIGGER IF EXISTS ");
            b(sb2, str, str2);
            bVar.z(sb2.toString());
        }
    }

    public void a(c cVar) {
        d dVar;
        String[] h10 = h(cVar.f4494a);
        int[] iArr = new int[h10.length];
        int length = h10.length;
        for (int i10 = 0; i10 < length; i10++) {
            Integer num = (Integer) this.f4476a.get(h10[i10].toLowerCase(Locale.US));
            if (num == null) {
                throw new IllegalArgumentException("There is no table with name " + h10[i10]);
            }
            iArr[i10] = num.intValue();
        }
        d dVar2 = new d(cVar, iArr, h10);
        synchronized (this.f4485j) {
            dVar = (d) this.f4485j.t(cVar, dVar2);
        }
        if (dVar == null && this.f4483h.b(iArr)) {
            l();
        }
    }

    boolean c() {
        if (!this.f4479d.o()) {
            return false;
        }
        if (!this.f4481f) {
            this.f4479d.i().h0();
        }
        if (this.f4481f) {
            return true;
        }
        Log.e("ROOM", "database is not initialized even though it is open");
        return false;
    }

    void d(t0.b bVar) {
        synchronized (this) {
            try {
                if (this.f4481f) {
                    Log.e("ROOM", "Invalidation tracker is initialized twice :/.");
                    return;
                }
                bVar.z("PRAGMA temp_store = MEMORY;");
                bVar.z("PRAGMA recursive_triggers='ON';");
                bVar.z("CREATE TEMP TABLE room_table_modification_log(table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
                m(bVar);
                this.f4482g = bVar.E("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1 ");
                this.f4481f = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e(String... strArr) {
        synchronized (this.f4485j) {
            try {
                Iterator it = this.f4485j.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (!((c) entry.getKey()).a()) {
                        ((d) entry.getValue()).b(strArr);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void f() {
        if (this.f4480e.compareAndSet(false, true)) {
            this.f4479d.j().execute(this.f4487l);
        }
    }

    public void g(c cVar) {
        d dVar;
        synchronized (this.f4485j) {
            dVar = (d) this.f4485j.u(cVar);
        }
        if (dVar == null || !this.f4483h.c(dVar.f4495a)) {
            return;
        }
        l();
    }

    void i(Context context, String str) {
        this.f4486k = new f(context, str, this, this.f4479d.j());
    }

    void l() {
        if (this.f4479d.o()) {
            m(this.f4479d.i().h0());
        }
    }

    void m(t0.b bVar) {
        if (bVar.D0()) {
            return;
        }
        while (true) {
            try {
                Lock h10 = this.f4479d.h();
                h10.lock();
                try {
                    int[] a10 = this.f4483h.a();
                    if (a10 == null) {
                        return;
                    }
                    int length = a10.length;
                    bVar.q();
                    for (int i10 = 0; i10 < length; i10++) {
                        try {
                            int i11 = a10[i10];
                            if (i11 == 1) {
                                j(bVar, i10);
                            } else if (i11 == 2) {
                                k(bVar, i10);
                            }
                        } finally {
                        }
                    }
                    bVar.W();
                    bVar.m0();
                    this.f4483h.d();
                } finally {
                    h10.unlock();
                }
            } catch (SQLiteException | IllegalStateException e10) {
                Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e10);
                return;
            }
        }
    }
}
