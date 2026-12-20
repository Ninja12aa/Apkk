package androidx.room;

import android.app.ActivityManager;
import android.content.Context;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import t0.c;

/* loaded from: classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    protected volatile t0.b f4520a;

    /* renamed from: b, reason: collision with root package name */
    private Executor f4521b;

    /* renamed from: c, reason: collision with root package name */
    private Executor f4522c;

    /* renamed from: d, reason: collision with root package name */
    private t0.c f4523d;

    /* renamed from: f, reason: collision with root package name */
    private boolean f4525f;

    /* renamed from: g, reason: collision with root package name */
    boolean f4526g;

    /* renamed from: h, reason: collision with root package name */
    protected List f4527h;

    /* renamed from: i, reason: collision with root package name */
    private final ReentrantReadWriteLock f4528i = new ReentrantReadWriteLock();

    /* renamed from: j, reason: collision with root package name */
    private final ThreadLocal f4529j = new ThreadLocal();

    /* renamed from: k, reason: collision with root package name */
    private final Map f4530k = new ConcurrentHashMap();

    /* renamed from: e, reason: collision with root package name */
    private final e f4524e = e();

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final Class f4531a;

        /* renamed from: b, reason: collision with root package name */
        private final String f4532b;

        /* renamed from: c, reason: collision with root package name */
        private final Context f4533c;

        /* renamed from: d, reason: collision with root package name */
        private ArrayList f4534d;

        /* renamed from: e, reason: collision with root package name */
        private Executor f4535e;

        /* renamed from: f, reason: collision with root package name */
        private Executor f4536f;

        /* renamed from: g, reason: collision with root package name */
        private c.InterfaceC0289c f4537g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f4538h;

        /* renamed from: j, reason: collision with root package name */
        private boolean f4540j;

        /* renamed from: l, reason: collision with root package name */
        private boolean f4542l;

        /* renamed from: n, reason: collision with root package name */
        private Set f4544n;

        /* renamed from: o, reason: collision with root package name */
        private Set f4545o;

        /* renamed from: p, reason: collision with root package name */
        private String f4546p;

        /* renamed from: q, reason: collision with root package name */
        private File f4547q;

        /* renamed from: i, reason: collision with root package name */
        private c f4539i = c.AUTOMATIC;

        /* renamed from: k, reason: collision with root package name */
        private boolean f4541k = true;

        /* renamed from: m, reason: collision with root package name */
        private final d f4543m = new d();

        a(Context context, Class cls, String str) {
            this.f4533c = context;
            this.f4531a = cls;
            this.f4532b = str;
        }

        public a a(b bVar) {
            if (this.f4534d == null) {
                this.f4534d = new ArrayList();
            }
            this.f4534d.add(bVar);
            return this;
        }

        public a b(q0.a... aVarArr) {
            if (this.f4545o == null) {
                this.f4545o = new HashSet();
            }
            for (q0.a aVar : aVarArr) {
                this.f4545o.add(Integer.valueOf(aVar.f32844a));
                this.f4545o.add(Integer.valueOf(aVar.f32845b));
            }
            this.f4543m.b(aVarArr);
            return this;
        }

        public a c() {
            this.f4538h = true;
            return this;
        }

        /* JADX WARN: Code restructure failed: missing block: B:51:0x0028, code lost:
        
            if (r1 != null) goto L11;
         */
        /* JADX WARN: Removed duplicated region for block: B:18:0x003d  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0067  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x007a  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00d4  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public h d() {
            Executor executor;
            Set<Integer> set;
            String str;
            if (this.f4533c == null) {
                throw new IllegalArgumentException("Cannot provide null context for the database.");
            }
            if (this.f4531a == null) {
                throw new IllegalArgumentException("Must provide an abstract class that extends RoomDatabase");
            }
            Executor executor2 = this.f4535e;
            if (executor2 != null || this.f4536f != null) {
                if (executor2 != null && this.f4536f == null) {
                    this.f4536f = executor2;
                } else if (executor2 == null) {
                    executor = this.f4536f;
                }
                set = this.f4545o;
                if (set != null && this.f4544n != null) {
                    for (Integer num : set) {
                        if (this.f4544n.contains(num)) {
                            throw new IllegalArgumentException("Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: " + num);
                        }
                    }
                }
                if (this.f4537g == null) {
                    this.f4537g = new u0.c();
                }
                str = this.f4546p;
                if (str == null || this.f4547q != null) {
                    if (this.f4532b != null) {
                        throw new IllegalArgumentException("Cannot create from asset or file for an in-memory database.");
                    }
                    if (str != null && this.f4547q != null) {
                        throw new IllegalArgumentException("Both createFromAsset() and createFromFile() was called on this Builder but the database can only be created using one of the two configurations.");
                    }
                    this.f4537g = new k(str, this.f4547q, this.f4537g);
                }
                Context context = this.f4533c;
                androidx.room.a aVar = new androidx.room.a(context, this.f4532b, this.f4537g, this.f4543m, this.f4534d, this.f4538h, this.f4539i.b(context), this.f4535e, this.f4536f, this.f4540j, this.f4541k, this.f4542l, this.f4544n, this.f4546p, this.f4547q);
                h hVar = (h) g.b(this.f4531a, "_Impl");
                hVar.l(aVar);
                return hVar;
            }
            executor = k.c.f();
            this.f4536f = executor;
            this.f4535e = executor;
            set = this.f4545o;
            if (set != null) {
                while (r1.hasNext()) {
                }
            }
            if (this.f4537g == null) {
            }
            str = this.f4546p;
            if (str == null) {
            }
            if (this.f4532b != null) {
            }
        }

        public a e() {
            this.f4541k = false;
            this.f4542l = true;
            return this;
        }

        public a f(c.InterfaceC0289c interfaceC0289c) {
            this.f4537g = interfaceC0289c;
            return this;
        }

        public a g(Executor executor) {
            this.f4535e = executor;
            return this;
        }
    }

    public static abstract class b {
        public void a(t0.b bVar) {
        }

        public void b(t0.b bVar) {
        }

        public void c(t0.b bVar) {
        }
    }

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
            return (activityManager == null || a(activityManager)) ? TRUNCATE : WRITE_AHEAD_LOGGING;
        }
    }

    public static class d {

        /* renamed from: a, reason: collision with root package name */
        private HashMap f4552a = new HashMap();

        private void a(q0.a aVar) {
            int i10 = aVar.f32844a;
            int i11 = aVar.f32845b;
            TreeMap treeMap = (TreeMap) this.f4552a.get(Integer.valueOf(i10));
            if (treeMap == null) {
                treeMap = new TreeMap();
                this.f4552a.put(Integer.valueOf(i10), treeMap);
            }
            q0.a aVar2 = (q0.a) treeMap.get(Integer.valueOf(i11));
            if (aVar2 != null) {
                Log.w("ROOM", "Overriding migration " + aVar2 + " with " + aVar);
            }
            treeMap.put(Integer.valueOf(i11), aVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:39:0x0056, code lost:
        
            return r5;
         */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0016 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:5:0x0017  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private List d(List list, boolean z10, int i10, int i11) {
            TreeMap treeMap;
            int i12;
            boolean z11;
            while (true) {
                if (z10) {
                    if (i10 >= i11) {
                        break;
                    }
                    treeMap = (TreeMap) this.f4552a.get(Integer.valueOf(i10));
                    if (treeMap != null) {
                        return null;
                    }
                    Iterator it = (z10 ? treeMap.descendingKeySet() : treeMap.keySet()).iterator();
                    while (it.hasNext()) {
                        i12 = ((Integer) it.next()).intValue();
                        if (!z10) {
                            if (i12 >= i11 && i12 < i10) {
                                list.add(treeMap.get(Integer.valueOf(i12)));
                                z11 = true;
                                break;
                            }
                        } else if (i12 <= i11 && i12 > i10) {
                            list.add(treeMap.get(Integer.valueOf(i12)));
                            z11 = true;
                            break;
                        }
                    }
                    i12 = i10;
                    z11 = false;
                    if (!z11) {
                        return null;
                    }
                    i10 = i12;
                } else {
                    if (i10 <= i11) {
                        break;
                    }
                    treeMap = (TreeMap) this.f4552a.get(Integer.valueOf(i10));
                    if (treeMap != null) {
                    }
                }
            }
        }

        public void b(q0.a... aVarArr) {
            for (q0.a aVar : aVarArr) {
                a(aVar);
            }
        }

        public List c(int i10, int i11) {
            if (i10 == i11) {
                return Collections.emptyList();
            }
            return d(new ArrayList(), i11 > i10, i10, i11);
        }
    }

    private static boolean n() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public void a() {
        if (!this.f4525f && n()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public void b() {
        if (!k() && this.f4529j.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    public void c() {
        a();
        t0.b h02 = this.f4523d.h0();
        this.f4524e.m(h02);
        h02.q();
    }

    public t0.f d(String str) {
        a();
        b();
        return this.f4523d.h0().E(str);
    }

    protected abstract e e();

    protected abstract t0.c f(androidx.room.a aVar);

    public void g() {
        this.f4523d.h0().m0();
        if (k()) {
            return;
        }
        this.f4524e.f();
    }

    Lock h() {
        return this.f4528i.readLock();
    }

    public t0.c i() {
        return this.f4523d;
    }

    public Executor j() {
        return this.f4521b;
    }

    public boolean k() {
        return this.f4523d.h0().D0();
    }

    public void l(androidx.room.a aVar) {
        t0.c f10 = f(aVar);
        this.f4523d = f10;
        if (f10 instanceof j) {
            ((j) f10).b(aVar);
        }
        boolean z10 = aVar.f4462g == c.WRITE_AHEAD_LOGGING;
        this.f4523d.setWriteAheadLoggingEnabled(z10);
        this.f4527h = aVar.f4460e;
        this.f4521b = aVar.f4463h;
        this.f4522c = new l(aVar.f4464i);
        this.f4525f = aVar.f4461f;
        this.f4526g = z10;
        if (aVar.f4465j) {
            this.f4524e.i(aVar.f4457b, aVar.f4458c);
        }
    }

    protected void m(t0.b bVar) {
        this.f4524e.d(bVar);
    }

    public boolean o() {
        t0.b bVar = this.f4520a;
        return bVar != null && bVar.isOpen();
    }

    public Cursor p(t0.e eVar) {
        return q(eVar, null);
    }

    public Cursor q(t0.e eVar, CancellationSignal cancellationSignal) {
        a();
        b();
        return cancellationSignal != null ? this.f4523d.h0().T(eVar, cancellationSignal) : this.f4523d.h0().c0(eVar);
    }

    public void r() {
        this.f4523d.h0().W();
    }
}
