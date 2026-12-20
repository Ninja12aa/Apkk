package androidx.camera.camera2.pipe.internal;

import E.C0564e;
import E.InterfaceC0563d;
import E.InterfaceC0565f;
import E.InterfaceC0569j;
import G.y;
import android.content.Context;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3273d;
import p316te.G;

/* JADX INFO: compiled from: CameraBackendsImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u000fB=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Landroidx/camera/camera2/pipe/internal/a;", "LE/f;", "LE/e;", "defaultBackendId", "", "LE/d;", "cameraBackends", "Landroid/content/Context;", "cameraPipeContext", "LG/y;", "threads", "Landroidx/camera/camera2/pipe/internal/CameraPipeLifetime;", "cameraPipeLifetime", "<init>", "(Ljava/lang/String;Ljava/util/Map;Landroid/content/Context;LG/y;Landroidx/camera/camera2/pipe/internal/CameraPipeLifetime;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "b", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a implements InterfaceC0565f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Map<C0564e, InterfaceC0563d> f13190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Context f13191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final y f13192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Object f13193d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f13194e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.b f13195f;

    /* JADX INFO: renamed from: androidx.camera.camera2.pipe.internal.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CameraBackendsImpl.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.pipe.internal.CameraBackendsImpl$1$1", f = "CameraBackendsImpl.kt", l = {47}, m = "invokeSuspend", v = 1)
    public static final class C0172a extends p077ed.i implements Function2<G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f13196a;

        public C0172a(p045cd.b<? super C0172a> bVar) {
            super(2, bVar);
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return a.this.new C0172a(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((C0172a) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f13196a;
            if (i10 == 0) {
                kotlin.q.b(obj);
                this.f13196a = 1;
                a aVar = a.this;
                aVar.getClass();
                G.i.f2339a.getClass();
                if (G.i.f2340b) {
                    Log.d("CXCP", "CameraBackends#shutdown");
                }
                LinkedHashMap linkedHashMap = aVar.f13194e;
                ArrayList arrayList = new ArrayList(linkedHashMap.size());
                Iterator it = linkedHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    arrayList.add(((androidx.camera.camera2.pipe.b) ((Map.Entry) it.next()).getValue()).i());
                }
                Object objB = C3273d.b(arrayList, this);
                if (objB != CoroutineSingletons.COROUTINE_SUSPENDED) {
                    objB = Unit.f31176a;
                }
                if (objB == obj2) {
                    return obj2;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.q.b(obj);
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: CameraBackendsImpl.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/camera/camera2/pipe/internal/a$b;", "LE/j;", "Landroid/content/Context;", "appContext", "LG/y;", "threads", "LE/f;", "cameraBackends", "<init>", "(Landroid/content/Context;LG/y;LE/f;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements InterfaceC0569j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final InterfaceC0565f f13198a;

        public b(@NotNull Context appContext, @NotNull y threads, @NotNull InterfaceC0565f cameraBackends) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            Intrinsics.checkNotNullParameter(threads, "threads");
            Intrinsics.checkNotNullParameter(cameraBackends, "cameraBackends");
            this.f13198a = cameraBackends;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private a(String defaultBackendId, Map<C0564e, ? extends InterfaceC0563d> cameraBackends, Context cameraPipeContext, y threads, CameraPipeLifetime cameraPipeLifetime) {
        Intrinsics.checkNotNullParameter(defaultBackendId, "defaultBackendId");
        Intrinsics.checkNotNullParameter(cameraBackends, "cameraBackends");
        Intrinsics.checkNotNullParameter(cameraPipeContext, "cameraPipeContext");
        Intrinsics.checkNotNullParameter(threads, "threads");
        Intrinsics.checkNotNullParameter(cameraPipeLifetime, "cameraPipeLifetime");
        this.f13190a = cameraBackends;
        this.f13191b = cameraPipeContext;
        this.f13192c = threads;
        this.f13193d = new Object();
        this.f13194e = new LinkedHashMap();
        cameraPipeLifetime.a(CameraPipeLifetime.ShutdownType.CAMERA, new C6.h(this, 13));
        androidx.camera.camera2.pipe.b bVarB = b(defaultBackendId);
        if (bVarB != null) {
            this.f13195f = bVarB;
            return;
        }
        throw new IllegalStateException(("Failed to load the default backend for " + ((Object) C0564e.b(defaultBackendId)) + "! Available backends are " + cameraBackends.keySet()).toString());
    }

    public /* synthetic */ a(String str, Map map, Context context, y yVar, CameraPipeLifetime cameraPipeLifetime, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, map, context, yVar, cameraPipeLifetime);
    }

    @Override // E.InterfaceC0565f
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final androidx.camera.camera2.pipe.b getF13195f() {
        return this.f13195f;
    }

    @Override // E.InterfaceC0565f
    @Nullable
    public final androidx.camera.camera2.pipe.b b(@NotNull String backendId) {
        Intrinsics.checkNotNullParameter(backendId, "backendId");
        synchronized (this.f13193d) {
            try {
                androidx.camera.camera2.pipe.b bVar = (androidx.camera.camera2.pipe.b) this.f13194e.get(C0564e.a(backendId));
                if (bVar != null) {
                    return bVar;
                }
                InterfaceC0563d interfaceC0563d = this.f13190a.get(C0564e.a(backendId));
                androidx.camera.camera2.pipe.b bVarA = interfaceC0563d != null ? interfaceC0563d.a(new b(this.f13191b, this.f13192c, this)) : null;
                if (bVarA != null) {
                    bVarA.d();
                    if (!Intrinsics.a(backendId, "CXCP-Camera2")) {
                        StringBuilder sb2 = new StringBuilder("Unexpected backend id! Expected ");
                        sb2.append((Object) C0564e.b(backendId));
                        sb2.append(" but it was actually ");
                        bVarA.d();
                        sb2.append((Object) C0564e.b("CXCP-Camera2"));
                        throw new IllegalStateException(sb2.toString().toString());
                    }
                    this.f13194e.put(C0564e.a(backendId), bVarA);
                }
                return bVarA;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
