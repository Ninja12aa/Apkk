package R9;

import Ca.p;
import Ea.k;
import Fa.j;
import T9.o;
import T9.r;
import com.onesignal.common.threading.z;
import io.flutter.Build;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.EmptyList;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OneSignalCrashUploaderWrapper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"LR9/f;", "LM9/b;", "Ln9/e;", "applicationService", "Lz9/b;", "featureManager", "<init>", "(Ln9/e;Lz9/b;)V", "a", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class f implements M9.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p215n9.e f6516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p406z9.b f6517b;

    /* JADX INFO: compiled from: OneSignalCrashUploaderWrapper.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LR9/f$a;", "", "<init>", "()V", "", "MAX_INVENTORY_SAMPLE", "I", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: OneSignalCrashUploaderWrapper.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @p077ed.e(c = "com.onesignal.debug.internal.crash.OneSignalCrashUploaderWrapper$start$1", f = "OneSignalCrashUploaderWrapper.kt", l = {Build.API_LEVELS.API_36}, m = "invokeSuspend")
    public static final class b extends p077ed.i implements Function1<p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f6518a;

        public b(p045cd.b<? super b> bVar) {
            super(1, bVar);
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
            return f.this.new b(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super Unit> bVar) {
            return ((b) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f6518a;
            f fVar = f.this;
            try {
                if (i10 == 0) {
                    q.b(obj);
                    f.a(fVar, "before-upload");
                    this.f6518a = 1;
                    if (f.b(fVar, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    q.b(obj);
                }
                f.a(fVar, "after-cleanup");
            } catch (CancellationException e10) {
                throw e10;
            } catch (Throwable th) {
                Dc.a.r(th, new StringBuilder("OneSignal: Crash uploader failed to start: "), th);
            }
            return Unit.f31176a;
        }
    }

    static {
        new a(null);
    }

    public f(@NotNull p215n9.e applicationService, @NotNull p406z9.b featureManager) {
        Intrinsics.checkNotNullParameter(applicationService, "applicationService");
        Intrinsics.checkNotNullParameter(featureManager, "featureManager");
        this.f6516a = applicationService;
        this.f6517b = featureManager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v11, types: [kotlin.collections.z] */
    /* JADX WARN: Type inference failed for: r12v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    public static final void a(f fVar, String str) {
        ?? arrayList;
        fVar.getClass();
        try {
            String strB = T9.q.b(fVar.f6516a.f());
            long jCurrentTimeMillis = System.currentTimeMillis();
            File[] fileArrListFiles = new File(strB).listFiles();
            if (fileArrListFiles != null) {
                ArrayList<File> arrayList2 = new ArrayList();
                for (File file : fileArrListFiles) {
                    if (file.isFile()) {
                        arrayList2.add(file);
                    }
                }
                arrayList = new ArrayList(p174kotlin.collections.q.m(arrayList2, 10));
                for (File file2 : arrayList2) {
                    String name = file2.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    long jLastModified = file2.lastModified();
                    Long lValueOf = Long.valueOf(jLastModified);
                    if (jLastModified <= 0) {
                        lValueOf = null;
                    }
                    arrayList.add(new Ea.a(name, lValueOf, file2.length()));
                }
            } else {
                arrayList = 0;
            }
            if (arrayList == 0) {
                arrayList = EmptyList.f31207a;
            }
            Ea.c.f1692a.getClass();
            S9.a.d(Ea.c.b(str, strB, arrayList, jCurrentTimeMillis, Ea.c.f1693b), null);
        } catch (Throwable th) {
            Dc.a.r(th, new StringBuilder("OneSignal: Crash storage inventory failed: "), th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object b(f fVar, p077ed.c cVar) throws Throwable {
        g gVar;
        j remote;
        fVar.getClass();
        if (cVar instanceof g) {
            gVar = (g) cVar;
            int i10 = gVar.f6524e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f6524e = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(fVar, cVar);
            }
        } else {
            gVar = new g(fVar, cVar);
        }
        Object obj = gVar.f6522c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = gVar.f6524e;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j jVar = gVar.f6521b;
            f fVar2 = gVar.f6520a;
            try {
                q.b(obj);
                remote = jVar;
                fVar = fVar2;
                fVar.getClass();
                try {
                    remote.shutdown();
                } catch (Throwable th) {
                    Dc.a.r(th, new StringBuilder("OneSignal: Crash uploader telemetry failed to shut down: "), th);
                }
                return Unit.f31176a;
            } catch (Throwable th2) {
                th = th2;
                remote = jVar;
                fVar = fVar2;
                fVar.getClass();
                try {
                    remote.shutdown();
                } catch (Throwable th3) {
                    Dc.a.r(th3, new StringBuilder("OneSignal: Crash uploader telemetry failed to shut down: "), th3);
                }
                throw th;
            }
        }
        q.b(obj);
        o platformProvider = T9.q.a(new i(fVar), fVar.f6516a.f());
        T9.d logger = new T9.d();
        r rVar = new r(logger, new h(platformProvider));
        p.f1022a.getClass();
        remote = p.a(platformProvider, rVar);
        try {
            T9.e fileStore = new T9.e(platformProvider.h());
            Intrinsics.checkNotNullParameter(platformProvider, "platformProvider");
            Intrinsics.checkNotNullParameter(remote, "remote");
            Intrinsics.checkNotNullParameter(fileStore, "fileStore");
            Intrinsics.checkNotNullParameter(logger, "logger");
            k kVar = new k(platformProvider, remote, fileStore, logger);
            gVar.f6520a = fVar;
            gVar.f6521b = remote;
            gVar.f6524e = 1;
            if (kVar.d(gVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
            fVar.getClass();
            remote.shutdown();
            return Unit.f31176a;
        } catch (Throwable th4) {
            th = th4;
            fVar.getClass();
            remote.shutdown();
            throw th;
        }
    }

    @Override // M9.b
    public final void start() {
        e.f6514a.getClass();
        if (e.f6515b) {
            z zVar = z.f25743a;
            b bVar = new b(null);
            zVar.getClass();
            z.c(bVar);
        }
    }
}
