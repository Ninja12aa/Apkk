package N1;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.room.RoomDatabase;
import androidx.work.WorkManager;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import androidx.work.impl.utils.ForceStopRunnable;
import com.citymarket.nuevaapp.R;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.StringsKt;

/* JADX INFO: compiled from: WorkManagerImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class C extends WorkManager {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static C f4878k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static C f4879l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Object f4880m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f4881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.work.b f4882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WorkDatabase f4883c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public X1.a f4884d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List<s> f4885e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public q f4886f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public W1.m f4887g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4888h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public BroadcastReceiver.PendingResult f4889i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final T1.m f4890j;

    /* JADX INFO: compiled from: WorkManagerImpl.java */
    public static class a {
        private a() {
        }

        public static boolean a(Context context) {
            return context.isDeviceProtectedStorage();
        }
    }

    static {
        androidx.work.l.g("WorkManagerImpl");
        f4878k = null;
        f4879l = null;
        f4880m = new Object();
    }

    public C(@NonNull Context context, @NonNull androidx.work.b bVar, @NonNull X1.a aVar) {
        this(context, bVar, aVar, context.getResources().getBoolean(R.bool.workmanager_test_configuration));
    }

    public C(@NonNull Context context, @NonNull androidx.work.b bVar, @NonNull X1.a aVar, @NonNull WorkDatabase workDatabase) {
        Context applicationContext = context.getApplicationContext();
        androidx.work.l.a aVar2 = new androidx.work.l.a(bVar.f16049f);
        synchronized (androidx.work.l.f16164a) {
            androidx.work.l.f16165b = aVar2;
        }
        T1.m mVar = new T1.m(applicationContext, aVar);
        this.f4890j = mVar;
        String str = t.f4958a;
        Q1.b bVar2 = new Q1.b(applicationContext, this);
        W1.l.a(applicationContext, SystemJobService.class, true);
        androidx.work.l.e().a(t.f4958a, "Created SystemJobScheduler and enabled SystemJobService");
        List<s> listAsList = Arrays.asList(bVar2, new O1.c(applicationContext, bVar, mVar, this));
        d(context, bVar, aVar, workDatabase, listAsList, new q(context, bVar, aVar, workDatabase, listAsList));
    }

    public C(@NonNull Context context, @NonNull androidx.work.b bVar, @NonNull X1.a aVar, @NonNull WorkDatabase workDatabase, @NonNull List<s> list, @NonNull q qVar) {
        this(context, bVar, aVar, workDatabase, list, qVar, new T1.m(context.getApplicationContext(), aVar));
    }

    public C(@NonNull Context context, @NonNull androidx.work.b bVar, @NonNull X1.a aVar, @NonNull WorkDatabase workDatabase, @NonNull List<s> list, @NonNull q qVar, @NonNull T1.m mVar) {
        this.f4890j = mVar;
        d(context, bVar, aVar, workDatabase, list, qVar);
    }

    public C(@NonNull Context context, @NonNull androidx.work.b bVar, @NonNull X1.a aVar, boolean z10) {
        RoomDatabase.a aVar2;
        boolean zContainsKey;
        Context context2 = context.getApplicationContext();
        W1.o executor = ((X1.b) aVar).f9327a;
        WorkDatabase.f16087n.getClass();
        Intrinsics.checkNotNullParameter(context2, "context");
        Intrinsics.checkNotNullParameter(executor, "queryExecutor");
        if (z10) {
            int i10 = p207n1.o.f33520a;
            Intrinsics.checkNotNullParameter(context2, "context");
            Intrinsics.checkNotNullParameter(WorkDatabase.class, "klass");
            aVar2 = new RoomDatabase.a(context2, WorkDatabase.class, null);
            aVar2.f15944j = true;
        } else {
            int i11 = p207n1.o.f33520a;
            Intrinsics.checkNotNullParameter(context2, "context");
            Intrinsics.checkNotNullParameter(WorkDatabase.class, "klass");
            if (StringsKt.G("androidx.work.workdb")) {
                throw new IllegalArgumentException("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
            }
            RoomDatabase.a aVar3 = new RoomDatabase.a(context2, WorkDatabase.class, "androidx.work.workdb");
            aVar3.f15943i = new B.q(context2, 8);
            aVar2 = aVar3;
        }
        Intrinsics.checkNotNullParameter(executor, "executor");
        aVar2.f15941g = executor;
        C0915c callback = C0915c.f4925a;
        Intrinsics.checkNotNullParameter(callback, "callback");
        ArrayList arrayList = aVar2.f15938d;
        arrayList.add(callback);
        aVar2.a(i.f4930c);
        aVar2.a(new r(context2, 2, 3));
        aVar2.a(j.f4931c);
        aVar2.a(k.f4932c);
        aVar2.a(new r(context2, 5, 6));
        aVar2.a(l.f4933c);
        aVar2.a(m.f4934c);
        aVar2.a(n.f4935c);
        aVar2.a(new D(context2));
        aVar2.a(new r(context2, 10, 11));
        aVar2.a(C0918f.f4927c);
        aVar2.a(C0919g.f4928c);
        aVar2.a(h.f4929c);
        aVar2.f15946l = false;
        aVar2.f15947m = true;
        Executor executor2 = aVar2.f15941g;
        if (executor2 == null && aVar2.f15942h == null) {
            p269r.a aVar4 = p269r.b.f35419c;
            aVar2.f15942h = aVar4;
            aVar2.f15941g = aVar4;
        } else if (executor2 != null && aVar2.f15942h == null) {
            aVar2.f15942h = executor2;
        } else if (executor2 == null) {
            aVar2.f15941g = aVar2.f15942h;
        }
        HashSet hashSet = aVar2.f15951q;
        LinkedHashSet linkedHashSet = aVar2.f15950p;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (linkedHashSet.contains(Integer.valueOf(iIntValue))) {
                    throw new IllegalArgumentException(Dc.a.k(iIntValue, "Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: ").toString());
                }
            }
        }
        s1.h.c cVar = aVar2.f15943i;
        s1.h.c dVar = cVar == null ? new p303t1.d() : cVar;
        if (aVar2.f15948n > 0) {
            if (aVar2.f15937c == null) {
                throw new IllegalArgumentException("Cannot create auto-closing database for an in-memory database.");
            }
            throw new IllegalArgumentException("Required value was null.");
        }
        boolean z11 = aVar2.f15944j;
        RoomDatabase.JournalMode journalMode = aVar2.f15945k;
        Context context3 = aVar2.f15935a;
        RoomDatabase.JournalMode journalModeResolve$room_runtime_release = journalMode.resolve$room_runtime_release(context3);
        Executor executor3 = aVar2.f15941g;
        if (executor3 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        Executor executor4 = aVar2.f15942h;
        if (executor4 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        p207n1.e databaseConfiguration = new p207n1.e(context3, aVar2.f15937c, dVar, aVar2.f15949o, arrayList, z11, journalModeResolve$room_runtime_release, executor3, executor4, (Intent) null, aVar2.f15946l, aVar2.f15947m, linkedHashSet, (String) null, (File) null, (Callable<InputStream>) null, (RoomDatabase.e) null, aVar2.f15939e, aVar2.f15940f);
        int i12 = p207n1.o.f33520a;
        Class<T> klass = aVar2.f15936b;
        Intrinsics.checkNotNullParameter(klass, "klass");
        Intrinsics.checkNotNullParameter("_Impl", "suffix");
        Package r10 = klass.getPackage();
        Intrinsics.c(r10);
        String fullPackage = r10.getName();
        String canonicalName = klass.getCanonicalName();
        Intrinsics.c(canonicalName);
        Intrinsics.checkNotNullExpressionValue(fullPackage, "fullPackage");
        if (fullPackage.length() != 0) {
            canonicalName = canonicalName.substring(fullPackage.length() + 1);
            Intrinsics.checkNotNullExpressionValue(canonicalName, "this as java.lang.String).substring(startIndex)");
        }
        String str = p174kotlin.text.n.n(canonicalName, '.', '_') + "_Impl";
        try {
            Class<?> cls = Class.forName(fullPackage.length() == 0 ? str : fullPackage + '.' + str, true, klass.getClassLoader());
            Intrinsics.d(cls, "null cannot be cast to non-null type java.lang.Class<T of androidx.room.Room.getGeneratedImplementation>");
            RoomDatabase roomDatabase = (RoomDatabase) cls.newInstance();
            roomDatabase.getClass();
            Intrinsics.checkNotNullParameter(databaseConfiguration, "configuration");
            roomDatabase.f15925c = roomDatabase.e(databaseConfiguration);
            Set<Class<? extends C0914b>> setI = roomDatabase.i();
            BitSet bitSet = new BitSet();
            Iterator<Class<? extends C0914b>> it2 = setI.iterator();
            while (true) {
                boolean zHasNext = it2.hasNext();
                LinkedHashMap linkedHashMap = roomDatabase.f15929g;
                List<C0914b> list = databaseConfiguration.f33473q;
                if (zHasNext) {
                    Class<? extends C0914b> next = it2.next();
                    int size = list.size() - 1;
                    if (size < 0) {
                        size = -1;
                        break;
                    }
                    while (true) {
                        int i13 = size - 1;
                        if (next.isAssignableFrom(list.get(size).getClass())) {
                            bitSet.set(size);
                            break;
                        } else {
                            if (i13 < 0) {
                                size = -1;
                                break;
                            }
                            size = i13;
                        }
                    }
                    if (size < 0) {
                        throw new IllegalArgumentException(("A required auto migration spec (" + next.getCanonicalName() + ") is missing in the database configuration.").toString());
                    }
                    linkedHashMap.put(next, list.get(size));
                } else {
                    int size2 = list.size() - 1;
                    if (size2 >= 0) {
                        while (true) {
                            int i14 = size2 - 1;
                            if (!bitSet.get(size2)) {
                                throw new IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
                            }
                            if (i14 < 0) {
                                break;
                            } else {
                                size2 = i14;
                            }
                        }
                    }
                    for (p223o1.a aVar5 : roomDatabase.g(linkedHashMap)) {
                        int i15 = aVar5.f33834a;
                        RoomDatabase.d dVar2 = databaseConfiguration.f33460d;
                        LinkedHashMap linkedHashMap2 = dVar2.f15952a;
                        if (linkedHashMap2.containsKey(Integer.valueOf(i15))) {
                            Map map = (Map) linkedHashMap2.get(Integer.valueOf(i15));
                            zContainsKey = (map == null ? I.f() : map).containsKey(Integer.valueOf(aVar5.f33835b));
                        } else {
                            zContainsKey = false;
                        }
                        if (!zContainsKey) {
                            dVar2.a(aVar5);
                        }
                    }
                    p207n1.t tVar = (p207n1.t) RoomDatabase.p(p207n1.t.class, roomDatabase.h());
                    if (tVar != null) {
                        Intrinsics.checkNotNullParameter(databaseConfiguration, "databaseConfiguration");
                        tVar.f33547g = databaseConfiguration;
                    }
                    p207n1.b bVar2 = (p207n1.b) RoomDatabase.p(p207n1.b.class, roomDatabase.h());
                    p207n1.l lVar = roomDatabase.f15926d;
                    if (bVar2 != null) {
                        p207n1.a autoCloser = bVar2.f33441b;
                        roomDatabase.f15931i = autoCloser;
                        lVar.getClass();
                        Intrinsics.checkNotNullParameter(autoCloser, "autoCloser");
                        lVar.f33485f = autoCloser;
                        C6.h onAutoClose = new C6.h(lVar, 26);
                        autoCloser.getClass();
                        Intrinsics.checkNotNullParameter(onAutoClose, "onAutoClose");
                        autoCloser.f33430c = onAutoClose;
                    }
                    roomDatabase.h().setWriteAheadLoggingEnabled(databaseConfiguration.f33463g == RoomDatabase.JournalMode.WRITE_AHEAD_LOGGING);
                    roomDatabase.f15928f = databaseConfiguration.f33461e;
                    roomDatabase.f15924b = databaseConfiguration.f33464h;
                    new p207n1.v(databaseConfiguration.f33465i);
                    roomDatabase.f15927e = databaseConfiguration.f33462f;
                    Intent serviceIntent = databaseConfiguration.f33466j;
                    if (serviceIntent != null) {
                        String name = databaseConfiguration.f33458b;
                        if (name == null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        lVar.getClass();
                        Context context4 = databaseConfiguration.f33457a;
                        Intrinsics.checkNotNullParameter(context4, "context");
                        Intrinsics.checkNotNullParameter(name, "name");
                        Intrinsics.checkNotNullParameter(serviceIntent, "serviceIntent");
                        Executor executor5 = lVar.f33480a.f15924b;
                        if (executor5 == null) {
                            Intrinsics.l("internalQueryExecutor");
                            throw null;
                        }
                        new p207n1.n(context4, name, serviceIntent, lVar, executor5);
                    }
                    Map<Class<?>, List<Class<?>>> mapJ = roomDatabase.j();
                    BitSet bitSet2 = new BitSet();
                    Iterator<Map.Entry<Class<?>, List<Class<?>>>> it3 = mapJ.entrySet().iterator();
                    while (true) {
                        boolean zHasNext2 = it3.hasNext();
                        List<Object> list2 = databaseConfiguration.f33472p;
                        if (!zHasNext2) {
                            int size3 = list2.size() - 1;
                            if (size3 >= 0) {
                                while (true) {
                                    int i16 = size3 - 1;
                                    if (!bitSet2.get(size3)) {
                                        throw new IllegalArgumentException("Unexpected type converter " + list2.get(size3) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
                                    }
                                    if (i16 >= 0) {
                                        size3 = i16;
                                    }
                                }
                            }
                            this(context, bVar, aVar, (WorkDatabase) roomDatabase);
                            return;
                        }
                        Map.Entry<Class<?>, List<Class<?>>> next2 = it3.next();
                        Class<?> key = next2.getKey();
                        for (Class<?> cls2 : next2.getValue()) {
                            int size4 = list2.size() - 1;
                            if (size4 < 0) {
                                size4 = -1;
                                break;
                            }
                            while (true) {
                                int i17 = size4 - 1;
                                if (cls2.isAssignableFrom(list2.get(size4).getClass())) {
                                    bitSet2.set(size4);
                                    break;
                                } else {
                                    if (i17 < 0) {
                                        size4 = -1;
                                        break;
                                    }
                                    size4 = i17;
                                }
                            }
                            if (!(size4 >= 0)) {
                                throw new IllegalArgumentException(("A required type converter (" + cls2 + ") for " + key.getCanonicalName() + " is missing in the database configuration.").toString());
                            }
                            roomDatabase.f15934l.put(cls2, list2.get(size4));
                        }
                    }
                }
            }
        } catch (ClassNotFoundException unused) {
            throw new RuntimeException("Cannot find implementation for " + klass.getCanonicalName() + ". " + str + " does not exist");
        } catch (IllegalAccessException unused2) {
            throw new RuntimeException("Cannot access the constructor " + klass + ".canonicalName");
        } catch (InstantiationException unused3) {
            throw new RuntimeException("Failed to create an instance of " + klass + ".canonicalName");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    public static C b(@NonNull Context context) {
        C cB;
        Object obj = f4880m;
        synchronized (obj) {
            try {
                synchronized (obj) {
                    try {
                        cB = f4878k;
                        if (cB == null) {
                            cB = f4879l;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return cB;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (cB == null) {
            Context applicationContext = context.getApplicationContext();
            if (!(applicationContext instanceof androidx.work.b.InterfaceC0202b)) {
                throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
            }
            c(applicationContext, ((androidx.work.b.InterfaceC0202b) applicationContext).a());
            cB = b(applicationContext);
        }
        return cB;
    }

    public static void c(@NonNull Context context, @NonNull androidx.work.b bVar) {
        synchronized (f4880m) {
            try {
                C c10 = f4878k;
                if (c10 != null && f4879l != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
                if (c10 == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (f4879l == null) {
                        f4879l = new C(applicationContext, bVar, new X1.b(bVar.f16045b));
                    }
                    f4878k = f4879l;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NonNull
    public final androidx.work.n a(@NonNull List<? extends androidx.work.r> list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
        }
        return new w(this, list).a();
    }

    public final void d(@NonNull Context context, @NonNull androidx.work.b bVar, @NonNull X1.a aVar, @NonNull WorkDatabase workDatabase, @NonNull List<s> list, @NonNull q qVar) {
        Context applicationContext = context.getApplicationContext();
        this.f4881a = applicationContext;
        this.f4882b = bVar;
        this.f4884d = aVar;
        this.f4883c = workDatabase;
        this.f4885e = list;
        this.f4886f = qVar;
        this.f4887g = new W1.m(workDatabase);
        this.f4888h = false;
        if (a.a(applicationContext)) {
            throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
        }
        this.f4884d.a(new ForceStopRunnable(applicationContext, this));
    }

    public final void e() {
        synchronized (f4880m) {
            try {
                this.f4888h = true;
                BroadcastReceiver.PendingResult pendingResult = this.f4889i;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.f4889i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f() {
        ArrayList arrayListD;
        Context context = this.f4881a;
        String str = Q1.b.f6106e;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (jobScheduler != null && (arrayListD = Q1.b.d(context, jobScheduler)) != null && !arrayListD.isEmpty()) {
            Iterator it = arrayListD.iterator();
            while (it.hasNext()) {
                Q1.b.b(jobScheduler, ((JobInfo) it.next()).getId());
            }
        }
        this.f4883c.v().v();
        t.a(this.f4882b, this.f4883c, this.f4885e);
    }
}
