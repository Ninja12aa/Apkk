package androidx.room;

import B.q;
import N1.C0914b;
import android.app.ActivityManager;
import android.content.Context;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import android.util.Log;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.EmptySet;
import p174kotlin.collections.I;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p207n1.l;
import p287s1.h;
import p287s1.j;

/* JADX INFO: compiled from: RoomDatabase.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b&\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\n"}, d2 = {"Landroidx/room/RoomDatabase;", "", "<init>", "()V", "a", "b", "c", "JournalMode", "d", "e", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class RoomDatabase {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f15922m = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public volatile p303t1.b f15923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Executor f15924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public h f15925c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f15927e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public List<? extends b> f15928f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public p207n1.a f15931i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final Map<String, Object> f15933k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f15934l;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final l f15926d = d();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f15929g = new LinkedHashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final ReentrantReadWriteLock f15930h = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final ThreadLocal<Integer> f15932j = new ThreadLocal<>();

    /* JADX INFO: compiled from: RoomDatabase.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0015\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\tH\u0000¢\u0006\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Landroidx/room/RoomDatabase$JournalMode;", "", "(Ljava/lang/String;I)V", "isLowRamDevice", "", "activityManager", "Landroid/app/ActivityManager;", "resolve", "context", "Landroid/content/Context;", "resolve$room_runtime_release", "AUTOMATIC", "TRUNCATE", "WRITE_AHEAD_LOGGING", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum JournalMode {
        AUTOMATIC,
        TRUNCATE,
        WRITE_AHEAD_LOGGING;

        private final boolean isLowRamDevice(ActivityManager activityManager) {
            int i10 = p287s1.c.f35738a;
            Intrinsics.checkNotNullParameter(activityManager, "activityManager");
            return activityManager.isLowRamDevice();
        }

        @NotNull
        public final JournalMode resolve$room_runtime_release(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (this != AUTOMATIC) {
                return this;
            }
            Object systemService = context.getSystemService("activity");
            Intrinsics.d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            return !isLowRamDevice((ActivityManager) systemService) ? WRITE_AHEAD_LOGGING : TRUNCATE;
        }
    }

    /* JADX INFO: compiled from: RoomDatabase.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B)\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/room/RoomDatabase$a;", "Landroidx/room/RoomDatabase;", "T", "", "Landroid/content/Context;", "context", "Ljava/lang/Class;", "klass", "", Constants.NAME, "<init>", "(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static class a<T extends RoomDatabase> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final Context f15935a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final Class<T> f15936b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final String f15937c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final ArrayList f15938d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public final ArrayList f15939e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @NotNull
        public final ArrayList f15940f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Nullable
        public Executor f15941g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @Nullable
        public Executor f15942h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @Nullable
        public q f15943i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f15944j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @NotNull
        public final JournalMode f15945k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f15946l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f15947m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final long f15948n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        @NotNull
        public final d f15949o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        @NotNull
        public final LinkedHashSet f15950p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        @Nullable
        public HashSet f15951q;

        public a(@NotNull Context context, @NotNull Class<T> klass, @Nullable String str) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(klass, "klass");
            this.f15935a = context;
            this.f15936b = klass;
            this.f15937c = str;
            this.f15938d = new ArrayList();
            this.f15939e = new ArrayList();
            this.f15940f = new ArrayList();
            this.f15945k = JournalMode.AUTOMATIC;
            this.f15946l = true;
            this.f15948n = -1L;
            this.f15949o = new d();
            this.f15950p = new LinkedHashSet();
        }

        @NotNull
        public final void a(@NotNull p223o1.a... migrations) {
            Intrinsics.checkNotNullParameter(migrations, "migrations");
            if (this.f15951q == null) {
                this.f15951q = new HashSet();
            }
            for (p223o1.a aVar : migrations) {
                HashSet hashSet = this.f15951q;
                Intrinsics.c(hashSet);
                hashSet.add(Integer.valueOf(aVar.f33834a));
                HashSet hashSet2 = this.f15951q;
                Intrinsics.c(hashSet2);
                hashSet2.add(Integer.valueOf(aVar.f33835b));
            }
            this.f15949o.a((p223o1.a[]) Arrays.copyOf(migrations, migrations.length));
        }
    }

    /* JADX INFO: compiled from: RoomDatabase.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/room/RoomDatabase$b;", "", "<init>", "()V", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static abstract class b {
        public void a(@NotNull p303t1.b db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
        }
    }

    /* JADX INFO: compiled from: RoomDatabase.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/room/RoomDatabase$c;", "", "<init>", "()V", "", "MAX_BIND_PARAMETER_CNT", "I", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class c {
        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: RoomDatabase.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/room/RoomDatabase$d;", "", "<init>", "()V", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final LinkedHashMap f15952a = new LinkedHashMap();

        public final void a(@NotNull p223o1.a... migrations) {
            Intrinsics.checkNotNullParameter(migrations, "migrations");
            for (p223o1.a aVar : migrations) {
                int i10 = aVar.f33834a;
                LinkedHashMap linkedHashMap = this.f15952a;
                Integer numValueOf = Integer.valueOf(i10);
                Object treeMap = linkedHashMap.get(numValueOf);
                if (treeMap == null) {
                    treeMap = new TreeMap();
                    linkedHashMap.put(numValueOf, treeMap);
                }
                TreeMap treeMap2 = (TreeMap) treeMap;
                int i11 = aVar.f33835b;
                if (treeMap2.containsKey(Integer.valueOf(i11))) {
                    Log.w("ROOM", "Overriding migration " + treeMap2.get(Integer.valueOf(i11)) + " with " + aVar);
                }
                treeMap2.put(Integer.valueOf(i11), aVar);
            }
        }
    }

    /* JADX INFO: compiled from: RoomDatabase.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/room/RoomDatabase$e;", "", "<init>", "()V", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static abstract class e {
    }

    /* JADX INFO: compiled from: RoomDatabase.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ls1/g;", "it", "", "invoke", "(Ls1/g;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class f extends Lambda implements Function1<p287s1.g, Object> {
        public f() {
            super(1);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p287s1.g gVar) {
            p287s1.g it = gVar;
            Intrinsics.checkNotNullParameter(it, "it");
            int i10 = RoomDatabase.f15922m;
            RoomDatabase roomDatabase = RoomDatabase.this;
            roomDatabase.a();
            p287s1.g gVarC0 = roomDatabase.h().c0();
            roomDatabase.f15926d.e(gVarC0);
            if (gVarC0.R0()) {
                gVarC0.Z();
                return null;
            }
            gVarC0.s();
            return null;
        }
    }

    /* JADX INFO: compiled from: RoomDatabase.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ls1/g;", "it", "", "invoke", "(Ls1/g;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class g extends Lambda implements Function1<p287s1.g, Object> {
        public g() {
            super(1);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p287s1.g gVar) {
            p287s1.g it = gVar;
            Intrinsics.checkNotNullParameter(it, "it");
            int i10 = RoomDatabase.f15922m;
            RoomDatabase.this.k();
            return null;
        }
    }

    static {
        new c(null);
    }

    public RoomDatabase() {
        Map<String, Object> mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(mutableMapOf())");
        this.f15933k = mapSynchronizedMap;
        this.f15934l = new LinkedHashMap();
    }

    public static Object p(Class cls, h hVar) {
        if (cls.isInstance(hVar)) {
            return hVar;
        }
        if (hVar instanceof p207n1.f) {
            return p(cls, ((p207n1.f) hVar).a());
        }
        return null;
    }

    public final void a() {
        if (this.f15927e) {
            return;
        }
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public final void b() {
        if (!h().c0().J0() && this.f15932j.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    public final void c() {
        a();
        p207n1.a aVar = this.f15931i;
        if (aVar != null) {
            aVar.b(new f());
            return;
        }
        a();
        p287s1.g gVarC0 = h().c0();
        this.f15926d.e(gVarC0);
        if (gVarC0.R0()) {
            gVarC0.Z();
        } else {
            gVarC0.s();
        }
    }

    @NotNull
    public abstract l d();

    @NotNull
    public abstract h e(@NotNull p207n1.e eVar);

    public final void f() {
        p207n1.a aVar = this.f15931i;
        if (aVar == null) {
            k();
        } else {
            aVar.b(new g());
        }
    }

    @NotNull
    public List g(@NotNull LinkedHashMap autoMigrationSpecs) {
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        return EmptyList.f31207a;
    }

    @NotNull
    public final h h() {
        h hVar = this.f15925c;
        if (hVar != null) {
            return hVar;
        }
        Intrinsics.l("internalOpenHelper");
        throw null;
    }

    @NotNull
    public Set<Class<? extends C0914b>> i() {
        return EmptySet.f31178a;
    }

    @NotNull
    public Map<Class<?>, List<Class<?>>> j() {
        return I.f();
    }

    public final void k() {
        h().c0().k0();
        if (h().c0().J0()) {
            return;
        }
        l lVar = this.f15926d;
        if (lVar.f33486g.compareAndSet(false, true)) {
            p207n1.a aVar = lVar.f33485f;
            if (aVar != null) {
                aVar.c();
            }
            Executor executor = lVar.f33480a.f15924b;
            if (executor != null) {
                executor.execute(lVar.f33493n);
            } else {
                Intrinsics.l("internalQueryExecutor");
                throw null;
            }
        }
    }

    public final boolean l() {
        Boolean boolValueOf;
        boolean zIsOpen;
        p207n1.a aVar = this.f15931i;
        if (aVar == null) {
            p303t1.b bVar = this.f15923a;
            if (bVar != null) {
                zIsOpen = bVar.f36027a.isOpen();
            } else {
                boolValueOf = null;
            }
            return Intrinsics.a(boolValueOf, Boolean.TRUE);
        }
        zIsOpen = !aVar.f33437j;
        boolValueOf = Boolean.valueOf(zIsOpen);
        return Intrinsics.a(boolValueOf, Boolean.TRUE);
    }

    @NotNull
    public final Cursor m(@NotNull j query, @Nullable CancellationSignal cancellationSignal) {
        Intrinsics.checkNotNullParameter(query, "query");
        a();
        b();
        return cancellationSignal != null ? h().c0().x(query, cancellationSignal) : h().c0().T(query);
    }

    public final <V> V n(@NotNull Callable<V> body) {
        Intrinsics.checkNotNullParameter(body, "body");
        c();
        try {
            V vCall = body.call();
            o();
            return vCall;
        } finally {
            f();
        }
    }

    public final void o() {
        h().c0().Y();
    }
}
