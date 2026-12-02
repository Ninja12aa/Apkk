package androidx.room;

import android.app.ActivityManager;
import android.content.Context;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import android.util.Log;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteStatement;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    protected volatile SupportSQLiteDatabase f4387a;

    /* renamed from: b, reason: collision with root package name */
    private Executor f4388b;

    /* renamed from: c, reason: collision with root package name */
    private Executor f4389c;

    /* renamed from: d, reason: collision with root package name */
    private SupportSQLiteOpenHelper f4390d;

    /* renamed from: f, reason: collision with root package name */
    private boolean f4392f;

    /* renamed from: g, reason: collision with root package name */
    boolean f4393g;

    /* renamed from: h, reason: collision with root package name */
    protected List f4394h;

    /* renamed from: i, reason: collision with root package name */
    private final ReentrantReadWriteLock f4395i = new ReentrantReadWriteLock();

    /* renamed from: j, reason: collision with root package name */
    private final ThreadLocal f4396j = new ThreadLocal();

    /* renamed from: k, reason: collision with root package name */
    private final Map f4397k = new ConcurrentHashMap();

    /* renamed from: e, reason: collision with root package name */
    private final androidx.room.c f4391e = e();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final Class f4398a;

        /* renamed from: b, reason: collision with root package name */
        private final String f4399b;

        /* renamed from: c, reason: collision with root package name */
        private final Context f4400c;

        /* renamed from: d, reason: collision with root package name */
        private ArrayList f4401d;

        /* renamed from: e, reason: collision with root package name */
        private Executor f4402e;

        /* renamed from: f, reason: collision with root package name */
        private Executor f4403f;

        /* renamed from: g, reason: collision with root package name */
        private SupportSQLiteOpenHelper.Factory f4404g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f4405h;

        /* renamed from: j, reason: collision with root package name */
        private boolean f4407j;

        /* renamed from: l, reason: collision with root package name */
        private boolean f4409l;

        /* renamed from: n, reason: collision with root package name */
        private Set f4411n;

        /* renamed from: o, reason: collision with root package name */
        private Set f4412o;

        /* renamed from: p, reason: collision with root package name */
        private String f4413p;

        /* renamed from: q, reason: collision with root package name */
        private File f4414q;

        /* renamed from: i, reason: collision with root package name */
        private c f4406i = c.AUTOMATIC;

        /* renamed from: k, reason: collision with root package name */
        private boolean f4408k = true;

        /* renamed from: m, reason: collision with root package name */
        private final d f4410m = new d();

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(Context context, Class cls, String str) {
            this.f4400c = context;
            this.f4398a = cls;
            this.f4399b = str;
        }

        public a a(b bVar) {
            if (this.f4401d == null) {
                this.f4401d = new ArrayList();
            }
            this.f4401d.add(bVar);
            return this;
        }

        public a b(c0.a... aVarArr) {
            if (this.f4412o == null) {
                this.f4412o = new HashSet();
            }
            for (c0.a aVar : aVarArr) {
                this.f4412o.add(Integer.valueOf(aVar.f5690a));
                this.f4412o.add(Integer.valueOf(aVar.f5691b));
            }
            this.f4410m.b(aVarArr);
            return this;
        }

        public a c() {
            this.f4405h = true;
            return this;
        }

        public f d() {
            Executor executor;
            if (this.f4400c != null) {
                if (this.f4398a != null) {
                    Executor executor2 = this.f4402e;
                    if (executor2 == null && this.f4403f == null) {
                        Executor f6 = g.c.f();
                        this.f4403f = f6;
                        this.f4402e = f6;
                    } else if (executor2 != null && this.f4403f == null) {
                        this.f4403f = executor2;
                    } else if (executor2 == null && (executor = this.f4403f) != null) {
                        this.f4402e = executor;
                    }
                    Set<Integer> set = this.f4412o;
                    if (set != null && this.f4411n != null) {
                        for (Integer num : set) {
                            if (this.f4411n.contains(num)) {
                                throw new IllegalArgumentException("Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: " + num);
                            }
                        }
                    }
                    if (this.f4404g == null) {
                        this.f4404g = new g0.c();
                    }
                    String str = this.f4413p;
                    if (str != null || this.f4414q != null) {
                        if (this.f4399b != null) {
                            if (str != null && this.f4414q != null) {
                                throw new IllegalArgumentException("Both createFromAsset() and createFromFile() was called on this Builder but the database can only be created using one of the two configurations.");
                            }
                            this.f4404g = new i(str, this.f4414q, this.f4404g);
                        } else {
                            throw new IllegalArgumentException("Cannot create from asset or file for an in-memory database.");
                        }
                    }
                    Context context = this.f4400c;
                    androidx.room.a aVar = new androidx.room.a(context, this.f4399b, this.f4404g, this.f4410m, this.f4401d, this.f4405h, this.f4406i.b(context), this.f4402e, this.f4403f, this.f4407j, this.f4408k, this.f4409l, this.f4411n, this.f4413p, this.f4414q);
                    f fVar = (f) e.b(this.f4398a, "_Impl");
                    fVar.l(aVar);
                    return fVar;
                }
                throw new IllegalArgumentException("Must provide an abstract class that extends RoomDatabase");
            }
            throw new IllegalArgumentException("Cannot provide null context for the database.");
        }

        public a e() {
            this.f4408k = false;
            this.f4409l = true;
            return this;
        }

        public a f(SupportSQLiteOpenHelper.Factory factory) {
            this.f4404g = factory;
            return this;
        }

        public a g(Executor executor) {
            this.f4402e = executor;
            return this;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public enum c {
        AUTOMATIC,
        TRUNCATE,
        WRITE_AHEAD_LOGGING;

        private static boolean a(ActivityManager activityManager) {
            return activityManager.isLowRamDevice();
        }

        c b(Context context) {
            if (this != AUTOMATIC) {
                return this;
            }
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null && !a(activityManager)) {
                return WRITE_AHEAD_LOGGING;
            }
            return TRUNCATE;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a, reason: collision with root package name */
        private HashMap f4419a = new HashMap();

        private void a(c0.a aVar) {
            int i6 = aVar.f5690a;
            int i7 = aVar.f5691b;
            TreeMap treeMap = (TreeMap) this.f4419a.get(Integer.valueOf(i6));
            if (treeMap == null) {
                treeMap = new TreeMap();
                this.f4419a.put(Integer.valueOf(i6), treeMap);
            }
            c0.a aVar2 = (c0.a) treeMap.get(Integer.valueOf(i7));
            if (aVar2 != null) {
                Log.w("ROOM", "Overriding migration " + aVar2 + " with " + aVar);
            }
            treeMap.put(Integer.valueOf(i7), aVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:39:0x0052, code lost:
        
            return r6;
         */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0016 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:5:0x0017  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private List d(List list, boolean z6, int i6, int i7) {
            TreeMap treeMap;
            Set<Integer> keySet;
            int i8;
            boolean z7;
            while (true) {
                if (z6) {
                    if (i6 >= i7) {
                        break;
                    }
                    treeMap = (TreeMap) this.f4419a.get(Integer.valueOf(i6));
                    if (treeMap != null) {
                        return null;
                    }
                    if (z6) {
                        keySet = treeMap.descendingKeySet();
                    } else {
                        keySet = treeMap.keySet();
                    }
                    for (Integer num : keySet) {
                        i8 = num.intValue();
                        if (z6) {
                            if (i8 <= i7 && i8 > i6) {
                                list.add(treeMap.get(num));
                                z7 = true;
                                break;
                            }
                        } else if (i8 >= i7 && i8 < i6) {
                            list.add(treeMap.get(num));
                            z7 = true;
                            break;
                        }
                    }
                    i8 = i6;
                    z7 = false;
                    if (!z7) {
                        return null;
                    }
                    i6 = i8;
                } else {
                    if (i6 <= i7) {
                        break;
                    }
                    treeMap = (TreeMap) this.f4419a.get(Integer.valueOf(i6));
                    if (treeMap != null) {
                    }
                }
            }
        }

        public void b(c0.a... aVarArr) {
            for (c0.a aVar : aVarArr) {
                a(aVar);
            }
        }

        public List c(int i6, int i7) {
            boolean z6;
            if (i6 == i7) {
                return Collections.EMPTY_LIST;
            }
            if (i7 > i6) {
                z6 = true;
            } else {
                z6 = false;
            }
            return d(new ArrayList(), z6, i6, i7);
        }
    }

    private static boolean n() {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return true;
        }
        return false;
    }

    public void a() {
        if (this.f4392f || !n()) {
        } else {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public void b() {
        if (!k() && this.f4396j.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    public void c() {
        a();
        SupportSQLiteDatabase I = this.f4390d.I();
        this.f4391e.m(I);
        I.d();
    }

    public SupportSQLiteStatement d(String str) {
        a();
        b();
        return this.f4390d.I().p(str);
    }

    protected abstract androidx.room.c e();

    protected abstract SupportSQLiteOpenHelper f(androidx.room.a aVar);

    public void g() {
        this.f4390d.I().L();
        if (!k()) {
            this.f4391e.f();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Lock h() {
        return this.f4395i.readLock();
    }

    public SupportSQLiteOpenHelper i() {
        return this.f4390d;
    }

    public Executor j() {
        return this.f4388b;
    }

    public boolean k() {
        return this.f4390d.I().a0();
    }

    public void l(androidx.room.a aVar) {
        boolean z6;
        SupportSQLiteOpenHelper f6 = f(aVar);
        this.f4390d = f6;
        if (f6 instanceof h) {
            ((h) f6).c(aVar);
        }
        if (aVar.f4331g == c.WRITE_AHEAD_LOGGING) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.f4390d.setWriteAheadLoggingEnabled(z6);
        this.f4394h = aVar.f4329e;
        this.f4388b = aVar.f4332h;
        this.f4389c = new j(aVar.f4333i);
        this.f4392f = aVar.f4330f;
        this.f4393g = z6;
        if (aVar.f4334j) {
            this.f4391e.i(aVar.f4326b, aVar.f4327c);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void m(SupportSQLiteDatabase supportSQLiteDatabase) {
        this.f4391e.d(supportSQLiteDatabase);
    }

    public boolean o() {
        SupportSQLiteDatabase supportSQLiteDatabase = this.f4387a;
        if (supportSQLiteDatabase != null && supportSQLiteDatabase.isOpen()) {
            return true;
        }
        return false;
    }

    public Cursor p(SupportSQLiteQuery supportSQLiteQuery) {
        return q(supportSQLiteQuery, null);
    }

    public Cursor q(SupportSQLiteQuery supportSQLiteQuery, CancellationSignal cancellationSignal) {
        a();
        b();
        if (cancellationSignal != null) {
            return this.f4390d.I().v(supportSQLiteQuery, cancellationSignal);
        }
        return this.f4390d.I().U(supportSQLiteQuery);
    }

    public void r() {
        this.f4390d.I().E();
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class b {
        public void a(SupportSQLiteDatabase supportSQLiteDatabase) {
        }

        public void b(SupportSQLiteDatabase supportSQLiteDatabase) {
        }

        public void c(SupportSQLiteDatabase supportSQLiteDatabase) {
        }
    }
}
