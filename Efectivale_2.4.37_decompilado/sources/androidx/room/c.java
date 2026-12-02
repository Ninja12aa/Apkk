package androidx.room;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteStatement;
import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class c {

    /* renamed from: m, reason: collision with root package name */
    private static final String[] f4342m = {"UPDATE", "DELETE", "INSERT"};

    /* renamed from: b, reason: collision with root package name */
    final String[] f4344b;

    /* renamed from: c, reason: collision with root package name */
    private Map f4345c;

    /* renamed from: d, reason: collision with root package name */
    final f f4346d;

    /* renamed from: g, reason: collision with root package name */
    volatile SupportSQLiteStatement f4349g;

    /* renamed from: h, reason: collision with root package name */
    private b f4350h;

    /* renamed from: i, reason: collision with root package name */
    private final androidx.room.b f4351i;

    /* renamed from: k, reason: collision with root package name */
    private androidx.room.d f4353k;

    /* renamed from: e, reason: collision with root package name */
    AtomicBoolean f4347e = new AtomicBoolean(false);

    /* renamed from: f, reason: collision with root package name */
    private volatile boolean f4348f = false;

    /* renamed from: j, reason: collision with root package name */
    final h.b f4352j = new h.b();

    /* renamed from: l, reason: collision with root package name */
    Runnable f4354l = new a();

    /* renamed from: a, reason: collision with root package name */
    final HashMap f4343a = new HashMap();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        private Set a() {
            HashSet hashSet = new HashSet();
            Cursor p6 = c.this.f4346d.p(new f0.a("SELECT * FROM room_table_modification_log WHERE invalidated = 1;"));
            while (p6.moveToNext()) {
                try {
                    hashSet.add(Integer.valueOf(p6.getInt(0)));
                } catch (Throwable th) {
                    p6.close();
                    throw th;
                }
            }
            p6.close();
            if (!hashSet.isEmpty()) {
                c.this.f4349g.o();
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
            Lock h6 = c.this.f4346d.h();
            Set set = null;
            try {
                try {
                    h6.lock();
                } finally {
                    h6.unlock();
                }
            } catch (SQLiteException e6) {
                e = e6;
                Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e);
                h6.unlock();
                if (set != null) {
                } else {
                    return;
                }
            } catch (IllegalStateException e7) {
                e = e7;
                Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e);
                h6.unlock();
                if (set != null) {
                }
            }
            if (!c.this.c()) {
                h6.unlock();
                return;
            }
            if (!c.this.f4347e.compareAndSet(true, false)) {
                h6.unlock();
                return;
            }
            if (c.this.f4346d.k()) {
                h6.unlock();
                return;
            }
            f fVar = c.this.f4346d;
            if (fVar.f4393g) {
                SupportSQLiteDatabase I = fVar.i().I();
                I.d();
                try {
                    set = a();
                    I.E();
                    I.L();
                } catch (Throwable th) {
                    I.L();
                    throw th;
                }
            } else {
                set = a();
            }
            h6.unlock();
            if (set != null && !set.isEmpty()) {
                synchronized (c.this.f4352j) {
                    try {
                        Iterator it = c.this.f4352j.iterator();
                        while (it.hasNext()) {
                            ((d) ((Map.Entry) it.next()).getValue()).a(set);
                        }
                    } finally {
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        final long[] f4356a;

        /* renamed from: b, reason: collision with root package name */
        final boolean[] f4357b;

        /* renamed from: c, reason: collision with root package name */
        final int[] f4358c;

        /* renamed from: d, reason: collision with root package name */
        boolean f4359d;

        /* renamed from: e, reason: collision with root package name */
        boolean f4360e;

        b(int i6) {
            long[] jArr = new long[i6];
            this.f4356a = jArr;
            boolean[] zArr = new boolean[i6];
            this.f4357b = zArr;
            this.f4358c = new int[i6];
            Arrays.fill(jArr, 0L);
            Arrays.fill(zArr, false);
        }

        int[] a() {
            boolean z6;
            synchronized (this) {
                try {
                    if (this.f4359d && !this.f4360e) {
                        int length = this.f4356a.length;
                        int i6 = 0;
                        while (true) {
                            int i7 = 1;
                            if (i6 < length) {
                                if (this.f4356a[i6] > 0) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                boolean[] zArr = this.f4357b;
                                if (z6 != zArr[i6]) {
                                    int[] iArr = this.f4358c;
                                    if (!z6) {
                                        i7 = 2;
                                    }
                                    iArr[i6] = i7;
                                } else {
                                    this.f4358c[i6] = 0;
                                }
                                zArr[i6] = z6;
                                i6++;
                            } else {
                                this.f4360e = true;
                                this.f4359d = false;
                                return this.f4358c;
                            }
                        }
                    }
                    return null;
                } finally {
                }
            }
        }

        boolean b(int... iArr) {
            boolean z6;
            synchronized (this) {
                try {
                    z6 = false;
                    for (int i6 : iArr) {
                        long[] jArr = this.f4356a;
                        long j6 = jArr[i6];
                        jArr[i6] = 1 + j6;
                        if (j6 == 0) {
                            z6 = true;
                            this.f4359d = true;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z6;
        }

        boolean c(int... iArr) {
            boolean z6;
            synchronized (this) {
                try {
                    z6 = false;
                    for (int i6 : iArr) {
                        long[] jArr = this.f4356a;
                        long j6 = jArr[i6];
                        jArr[i6] = j6 - 1;
                        if (j6 == 1) {
                            z6 = true;
                            this.f4359d = true;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z6;
        }

        void d() {
            synchronized (this) {
                this.f4360e = false;
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: androidx.room.c$c, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0054c {

        /* renamed from: a, reason: collision with root package name */
        final String[] f4361a;

        public AbstractC0054c(String[] strArr) {
            this.f4361a = (String[]) Arrays.copyOf(strArr, strArr.length);
        }

        abstract boolean a();

        public abstract void b(Set set);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class d {

        /* renamed from: a, reason: collision with root package name */
        final int[] f4362a;

        /* renamed from: b, reason: collision with root package name */
        private final String[] f4363b;

        /* renamed from: c, reason: collision with root package name */
        final AbstractC0054c f4364c;

        /* renamed from: d, reason: collision with root package name */
        private final Set f4365d;

        d(AbstractC0054c abstractC0054c, int[] iArr, String[] strArr) {
            this.f4364c = abstractC0054c;
            this.f4362a = iArr;
            this.f4363b = strArr;
            if (iArr.length == 1) {
                HashSet hashSet = new HashSet();
                hashSet.add(strArr[0]);
                this.f4365d = DesugarCollections.unmodifiableSet(hashSet);
                return;
            }
            this.f4365d = null;
        }

        void a(Set set) {
            int length = this.f4362a.length;
            Set set2 = null;
            for (int i6 = 0; i6 < length; i6++) {
                if (set.contains(Integer.valueOf(this.f4362a[i6]))) {
                    if (length == 1) {
                        set2 = this.f4365d;
                    } else {
                        if (set2 == null) {
                            set2 = new HashSet(length);
                        }
                        set2.add(this.f4363b[i6]);
                    }
                }
            }
            if (set2 != null) {
                this.f4364c.b(set2);
            }
        }

        void b(String[] strArr) {
            Set set = null;
            if (this.f4363b.length == 1) {
                int length = strArr.length;
                int i6 = 0;
                while (true) {
                    if (i6 >= length) {
                        break;
                    }
                    if (strArr[i6].equalsIgnoreCase(this.f4363b[0])) {
                        set = this.f4365d;
                        break;
                    }
                    i6++;
                }
            } else {
                HashSet hashSet = new HashSet();
                for (String str : strArr) {
                    String[] strArr2 = this.f4363b;
                    int length2 = strArr2.length;
                    int i7 = 0;
                    while (true) {
                        if (i7 < length2) {
                            String str2 = strArr2[i7];
                            if (str2.equalsIgnoreCase(str)) {
                                hashSet.add(str2);
                                break;
                            }
                            i7++;
                        }
                    }
                }
                if (hashSet.size() > 0) {
                    set = hashSet;
                }
            }
            if (set != null) {
                this.f4364c.b(set);
            }
        }
    }

    public c(f fVar, Map map, Map map2, String... strArr) {
        this.f4346d = fVar;
        this.f4350h = new b(strArr.length);
        this.f4345c = map2;
        this.f4351i = new androidx.room.b(fVar);
        int length = strArr.length;
        this.f4344b = new String[length];
        for (int i6 = 0; i6 < length; i6++) {
            String str = strArr[i6];
            Locale locale = Locale.US;
            String lowerCase = str.toLowerCase(locale);
            this.f4343a.put(lowerCase, Integer.valueOf(i6));
            String str2 = (String) map.get(strArr[i6]);
            if (str2 != null) {
                this.f4344b[i6] = str2.toLowerCase(locale);
            } else {
                this.f4344b[i6] = lowerCase;
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            String str3 = (String) entry.getValue();
            Locale locale2 = Locale.US;
            String lowerCase2 = str3.toLowerCase(locale2);
            if (this.f4343a.containsKey(lowerCase2)) {
                String lowerCase3 = ((String) entry.getKey()).toLowerCase(locale2);
                HashMap hashMap = this.f4343a;
                hashMap.put(lowerCase3, hashMap.get(lowerCase2));
            }
        }
    }

    private static void b(StringBuilder sb, String str, String str2) {
        sb.append("`");
        sb.append("room_table_modification_trigger_");
        sb.append(str);
        sb.append("_");
        sb.append(str2);
        sb.append("`");
    }

    private String[] h(String[] strArr) {
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            String lowerCase = str.toLowerCase(Locale.US);
            if (this.f4345c.containsKey(lowerCase)) {
                hashSet.addAll((Collection) this.f4345c.get(lowerCase));
            } else {
                hashSet.add(str);
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    private void j(SupportSQLiteDatabase supportSQLiteDatabase, int i6) {
        supportSQLiteDatabase.k("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i6 + ", 0)");
        String str = this.f4344b[i6];
        StringBuilder sb = new StringBuilder();
        for (String str2 : f4342m) {
            sb.setLength(0);
            sb.append("CREATE TEMP TRIGGER IF NOT EXISTS ");
            b(sb, str, str2);
            sb.append(" AFTER ");
            sb.append(str2);
            sb.append(" ON `");
            sb.append(str);
            sb.append("` BEGIN UPDATE ");
            sb.append("room_table_modification_log");
            sb.append(" SET ");
            sb.append("invalidated");
            sb.append(" = 1");
            sb.append(" WHERE ");
            sb.append("table_id");
            sb.append(" = ");
            sb.append(i6);
            sb.append(" AND ");
            sb.append("invalidated");
            sb.append(" = 0");
            sb.append("; END");
            supportSQLiteDatabase.k(sb.toString());
        }
    }

    private void k(SupportSQLiteDatabase supportSQLiteDatabase, int i6) {
        String str = this.f4344b[i6];
        StringBuilder sb = new StringBuilder();
        for (String str2 : f4342m) {
            sb.setLength(0);
            sb.append("DROP TRIGGER IF EXISTS ");
            b(sb, str, str2);
            supportSQLiteDatabase.k(sb.toString());
        }
    }

    public void a(AbstractC0054c abstractC0054c) {
        d dVar;
        String[] h6 = h(abstractC0054c.f4361a);
        int[] iArr = new int[h6.length];
        int length = h6.length;
        for (int i6 = 0; i6 < length; i6++) {
            Integer num = (Integer) this.f4343a.get(h6[i6].toLowerCase(Locale.US));
            if (num != null) {
                iArr[i6] = num.intValue();
            } else {
                throw new IllegalArgumentException("There is no table with name " + h6[i6]);
            }
        }
        d dVar2 = new d(abstractC0054c, iArr, h6);
        synchronized (this.f4352j) {
            dVar = (d) this.f4352j.f(abstractC0054c, dVar2);
        }
        if (dVar == null && this.f4350h.b(iArr)) {
            l();
        }
    }

    boolean c() {
        if (!this.f4346d.o()) {
            return false;
        }
        if (!this.f4348f) {
            this.f4346d.i().I();
        }
        if (!this.f4348f) {
            Log.e("ROOM", "database is not initialized even though it is open");
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(SupportSQLiteDatabase supportSQLiteDatabase) {
        synchronized (this) {
            try {
                if (this.f4348f) {
                    Log.e("ROOM", "Invalidation tracker is initialized twice :/.");
                    return;
                }
                supportSQLiteDatabase.k("PRAGMA temp_store = MEMORY;");
                supportSQLiteDatabase.k("PRAGMA recursive_triggers='ON';");
                supportSQLiteDatabase.k("CREATE TEMP TABLE room_table_modification_log(table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
                m(supportSQLiteDatabase);
                this.f4349g = supportSQLiteDatabase.p("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1 ");
                this.f4348f = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e(String... strArr) {
        synchronized (this.f4352j) {
            try {
                Iterator it = this.f4352j.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (!((AbstractC0054c) entry.getKey()).a()) {
                        ((d) entry.getValue()).b(strArr);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void f() {
        if (this.f4347e.compareAndSet(false, true)) {
            this.f4346d.j().execute(this.f4354l);
        }
    }

    public void g(AbstractC0054c abstractC0054c) {
        d dVar;
        synchronized (this.f4352j) {
            dVar = (d) this.f4352j.g(abstractC0054c);
        }
        if (dVar != null && this.f4350h.c(dVar.f4362a)) {
            l();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i(Context context, String str) {
        this.f4353k = new androidx.room.d(context, str, this, this.f4346d.j());
    }

    void l() {
        if (!this.f4346d.o()) {
            return;
        }
        m(this.f4346d.i().I());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m(SupportSQLiteDatabase supportSQLiteDatabase) {
        if (supportSQLiteDatabase.a0()) {
            return;
        }
        while (true) {
            try {
                Lock h6 = this.f4346d.h();
                h6.lock();
                try {
                    int[] a7 = this.f4350h.a();
                    if (a7 == null) {
                        return;
                    }
                    int length = a7.length;
                    supportSQLiteDatabase.d();
                    for (int i6 = 0; i6 < length; i6++) {
                        try {
                            int i7 = a7[i6];
                            if (i7 != 1) {
                                if (i7 == 2) {
                                    k(supportSQLiteDatabase, i6);
                                }
                            } else {
                                j(supportSQLiteDatabase, i6);
                            }
                        } finally {
                        }
                    }
                    supportSQLiteDatabase.E();
                    supportSQLiteDatabase.L();
                    this.f4350h.d();
                } finally {
                    h6.unlock();
                }
            } catch (SQLiteException | IllegalStateException e6) {
                Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e6);
                return;
            }
        }
    }
}
