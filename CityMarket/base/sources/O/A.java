package O;

import androidx.camera.core.C1432t;
import androidx.camera.core.CameraState;
import androidx.camera.core.InterfaceC1434v;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.utils.executor.SequentialExecutor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.ReversedList;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraPresenceProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"LO/A;", "", "Ljava/util/concurrent/Executor;", "backgroundExecutor", "Ljava/util/concurrent/ScheduledExecutorService;", "scheduledExecutor", "<init>", "(Ljava/util/concurrent/Executor;Ljava/util/concurrent/ScheduledExecutorService;)V", "b", "c", "a", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class A {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f5247p = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Executor f5248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ScheduledExecutorService f5249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Object f5250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Object f5251d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public ScheduledFuture<?> f5252e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public InterfaceC0968t f5253f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public D f5254g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public c0<List<C1432t>> f5255h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public H f5256i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final c f5257j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public volatile Object f5258k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final AtomicBoolean f5259l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final CopyOnWriteArrayList<U> f5260m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final CopyOnWriteArrayList<b> f5261n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f5262o;

    /* JADX INFO: compiled from: CameraPresenceProvider.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"LO/A$a;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "", "MAX_SCAN_RETRIES", "I", "", "RETRY_DELAY_MS", "J", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: CameraPresenceProvider.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LO/A$b;", "", "Landroidx/camera/core/v;", "listener", "Ljava/util/concurrent/Executor;", "executor", "<init>", "(Landroidx/camera/core/v;Ljava/util/concurrent/Executor;)V", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final InterfaceC1434v f5263a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final Executor f5264b;

        public b(@NotNull InterfaceC1434v listener, @NotNull Executor executor) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            Intrinsics.checkNotNullParameter(executor, "executor");
            this.f5263a = listener;
            this.f5264b = executor;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.a(this.f5263a, bVar.f5263a) && Intrinsics.a(this.f5264b, bVar.f5264b);
        }

        public final int hashCode() {
            return this.f5264b.hashCode() + (this.f5263a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            return "ListenerWrapper(listener=" + this.f5263a + ", executor=" + this.f5264b + ')';
        }
    }

    /* JADX INFO: compiled from: CameraPresenceProvider.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LO/A$c;", "LO/c0$a;", "", "Landroidx/camera/core/t;", "<init>", "(LO/A;)V", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class c implements c0.a<List<? extends C1432t>> {
        public c() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [O.t, O.v] */
        /* JADX WARN: Type inference failed for: r4v0, types: [kotlin.collections.z] */
        /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r4v11, types: [java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r6v1, types: [O.t$a] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // O.c0.a
        public final void a(List<? extends C1432t> list) {
            A a10;
            ?? r10;
            D d10;
            H h10;
            ?? arrayList;
            List<? extends C1432t> list2 = list;
            if (!A.this.f5259l.get() || (r10 = (a10 = A.this).f5253f) == 0 || (d10 = a10.f5254g) == null || (h10 = a10.f5256i) == null) {
                return;
            }
            if (list2 != null) {
                List<? extends C1432t> list3 = list2;
                arrayList = new ArrayList(p174kotlin.collections.q.m(list3, 10));
                Iterator it = list3.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C1432t) it.next()).a());
                }
            } else {
                arrayList = EmptyList.f31207a;
            }
            if (r10 instanceof InterfaceC0968t.a) {
                try {
                    Object obj = A.this.f5258k;
                    List<String> listC = ((InterfaceC0968t.a) r10).c(arrayList);
                    Intrinsics.checkNotNullExpressionValue(listC, "getAvailableCameraIds(...)");
                    List<String> list4 = listC;
                    ArrayList arrayList2 = new ArrayList(p174kotlin.collections.q.m(list4, 10));
                    for (String str : list4) {
                        Intrinsics.c(str);
                        arrayList2.add(C1432t.a.a(str, null, null));
                    }
                    Set setE = p174kotlin.collections.O.e(CollectionsKt.l0((Iterable) obj), CollectionsKt.l0(arrayList2));
                    if (!setE.isEmpty()) {
                        LinkedHashSet<CameraInternal> linkedHashSetH = d10.h();
                        Intrinsics.checkNotNullExpressionValue(linkedHashSetH, "getCameras(...)");
                        if (h10.c(linkedHashSetH, setE)) {
                            androidx.camera.core.h0.f("CameraPresencePrvdr", "Camera removal update invalid. Aborting.");
                            return;
                        }
                    }
                } catch (Exception e10) {
                    androidx.camera.core.h0.g("CameraPresencePrvdr", "Failed to interrogate camera factory. Falling back to full update.", e10);
                }
            }
            try {
                r10.e(arrayList);
                Set<String> setB = r10.b();
                Intrinsics.checkNotNullExpressionValue(setB, "getAvailableCameraIds(...)");
                ArrayList arrayList3 = new ArrayList(p174kotlin.collections.q.m(setB, 10));
                for (String str2 : setB) {
                    Intrinsics.c(str2);
                    arrayList3.add(C1432t.a.a(str2, null, null));
                }
                if (arrayList3.equals(A.this.f5258k)) {
                    return;
                }
                A a11 = A.this;
                List listI0 = CollectionsKt.i0((Iterable) a11.f5258k);
                if (arrayList3.equals(listI0)) {
                    return;
                }
                synchronized (a11.f5251d) {
                    try {
                        if (a11.f5252e != null) {
                            androidx.camera.core.h0.a("CameraPresencePrvdr", "Camera list updated. Cancelling any pending retries.");
                            ScheduledFuture<?> scheduledFuture = a11.f5252e;
                            Intrinsics.c(scheduledFuture);
                            scheduledFuture.cancel(false);
                            a11.f5252e = null;
                        }
                        Unit unit = Unit.f31176a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                List list5 = listI0;
                Set setL0 = CollectionsKt.l0(list5);
                Set setL1 = CollectionsKt.l0(arrayList3);
                Set<C1432t> setE2 = p174kotlin.collections.O.e(setL1, setL0);
                Set<C1432t> setE3 = p174kotlin.collections.O.e(setL0, setL1);
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList(p174kotlin.collections.q.m(arrayList3, 10));
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    arrayList5.add(((C1432t) it2.next()).a());
                }
                try {
                    Iterator it3 = setE3.iterator();
                    while (it3.hasNext()) {
                        a11.c(((C1432t) it3.next()).a());
                    }
                    D d11 = a11.f5254g;
                    if (d11 != null) {
                        androidx.camera.core.h0.a("CameraPresencePrvdr", "Updating CameraRepository...");
                        d11.c(arrayList5);
                        arrayList4.add(d11);
                        androidx.camera.core.h0.a("CameraPresencePrvdr", "CameraRepository updated successfully.");
                    }
                    if (!a11.f5260m.isEmpty()) {
                        androidx.camera.core.h0.a("CameraPresencePrvdr", "Updating " + a11.f5260m.size() + " dependent listeners...");
                        for (U u10 : a11.f5260m) {
                            u10.c(arrayList5);
                            arrayList4.add(u10);
                        }
                    }
                    a11.f5258k = arrayList3;
                    Iterator it4 = setE2.iterator();
                    while (it4.hasNext()) {
                        a11.a(((C1432t) it4.next()).a());
                    }
                    a11.b(setE2, setE3);
                } catch (Exception e11) {
                    androidx.camera.core.h0.c("CameraPresencePrvdr", "A core module failed to update. Rolling back changes.", e11);
                    ArrayList arrayList6 = new ArrayList(p174kotlin.collections.q.m(list5, 10));
                    Iterator it5 = list5.iterator();
                    while (it5.hasNext()) {
                        arrayList6.add(((C1432t) it5.next()).a());
                    }
                    Intrinsics.checkNotNullParameter(arrayList4, "<this>");
                    Iterator it6 = new ReversedList(arrayList4).iterator();
                    while (true) {
                        ReversedList.a aVar = (ReversedList.a) it6;
                        if (!aVar.f31185a.hasPrevious()) {
                            break;
                        }
                        U u11 = (U) aVar.f31185a.previous();
                        try {
                            u11.c(arrayList6);
                        } catch (Exception e12) {
                            androidx.camera.core.h0.c("CameraPresencePrvdr", "Failed to rollback listener: " + u11, e12);
                        }
                    }
                    Iterator it7 = setE3.iterator();
                    while (it7.hasNext()) {
                        a11.a(((C1432t) it7.next()).a());
                    }
                    Iterator it8 = setE2.iterator();
                    while (it8.hasNext()) {
                        a11.c(((C1432t) it8.next()).a());
                    }
                }
            } catch (Exception e13) {
                androidx.camera.core.h0.g("CameraPresencePrvdr", "CameraFactory failed to update. The camera list may be stale until the next update.", e13);
            }
        }

        @Override // O.c0.a
        public final void onError(@NotNull Throwable t10) {
            Intrinsics.checkNotNullParameter(t10, "t");
            A a10 = A.this;
            if (a10.f5259l.get()) {
                androidx.camera.core.h0.c("CameraPresencePrvdr", "Error from source camera presence observable. Triggering refresh.", t10);
                c0<List<C1432t>> c0Var = a10.f5255h;
                if (c0Var != null) {
                    c0Var.b();
                }
            }
        }
    }

    static {
        new a(null);
    }

    public A(@NotNull Executor backgroundExecutor, @NotNull ScheduledExecutorService scheduledExecutor) {
        Intrinsics.checkNotNullParameter(backgroundExecutor, "backgroundExecutor");
        Intrinsics.checkNotNullParameter(scheduledExecutor, "scheduledExecutor");
        this.f5248a = backgroundExecutor;
        this.f5249b = scheduledExecutor;
        this.f5250c = new Object();
        this.f5251d = new Object();
        this.f5257j = new c();
        this.f5258k = EmptyList.f31207a;
        this.f5259l = new AtomicBoolean(false);
        this.f5260m = new CopyOnWriteArrayList<>();
        this.f5261n = new CopyOnWriteArrayList<>();
        this.f5262o = new LinkedHashMap();
    }

    public final void a(String str) {
        D d10 = this.f5254g;
        if (d10 == null) {
            return;
        }
        try {
            CameraInternal cameraInternalG = d10.g(str);
            Intrinsics.checkNotNullExpressionValue(cameraInternalG, "getCamera(...)");
            InterfaceC0969u interfaceC0969uP = cameraInternalG.p();
            Intrinsics.checkNotNullExpressionValue(interfaceC0969uP, "getCameraInfoInternal(...)");
            e(interfaceC0969uP);
        } catch (IllegalArgumentException unused) {
            androidx.camera.core.h0.f("CameraPresencePrvdr", "CameraInternal not found for " + str + ". Cannot setup state observer.");
        }
    }

    public final void b(Set<C1432t> set, Set<C1432t> set2) {
        boolean zIsEmpty = set.isEmpty();
        CopyOnWriteArrayList<b> copyOnWriteArrayList = this.f5261n;
        if (!zIsEmpty) {
            androidx.camera.core.h0.d("CameraPresencePrvdr", "Notifying " + set.size() + " cameras added.");
            for (b bVar : copyOnWriteArrayList) {
                bVar.f5264b.execute(new A3.f(9, bVar, set));
            }
        }
        if (set2.isEmpty()) {
            return;
        }
        androidx.camera.core.h0.d("CameraPresencePrvdr", "Notifying " + set2.size() + " cameras removed.");
        for (b bVar2 : copyOnWriteArrayList) {
            bVar2.f5264b.execute(new A3.d(9, bVar2, set2));
        }
    }

    public final void c(String str) {
        synchronized (this.f5250c) {
            androidx.lifecycle.A a10 = (androidx.lifecycle.A) this.f5262o.remove(str);
            D d10 = this.f5254g;
            if (a10 != null && d10 != null) {
                try {
                    CameraInternal cameraInternalG = d10.g(str);
                    Intrinsics.checkNotNullExpressionValue(cameraInternalG, "getCamera(...)");
                    androidx.camera.core.impl.utils.executor.a.d().execute(new A3.d(10, cameraInternalG, a10));
                    androidx.camera.core.h0.a("CameraPresencePrvdr", "Removed state observer for: " + str);
                } catch (IllegalArgumentException unused) {
                }
            }
            Unit unit = Unit.f31176a;
        }
    }

    public final void d(int i10, List<C1432t> list) {
        if (i10 > 0 && this.f5259l.get()) {
            this.f5252e = this.f5249b.schedule(new RunnableC0974z(this, list, i10), i10 == 3 ? 0L : 400L, TimeUnit.MILLISECONDS);
        } else if (i10 <= 0) {
            androidx.camera.core.h0.f("CameraPresencePrvdr", "Exhausted all retries for camera list refresh.");
        }
    }

    public final void e(InterfaceC0969u interfaceC0969u) {
        final String strG = interfaceC0969u.g();
        Intrinsics.checkNotNullExpressionValue(strG, "getCameraId(...)");
        if (this.f5259l.get()) {
            synchronized (this.f5250c) {
                if (this.f5262o.containsKey(strG)) {
                    return;
                }
                androidx.lifecycle.A a10 = new androidx.lifecycle.A() { // from class: O.x
                    @Override // androidx.lifecycle.A
                    public final void a(Object obj) {
                        CameraState cameraState = (CameraState) obj;
                        A a11 = this.f5414a;
                        if (!a11.f5259l.get()) {
                            androidx.camera.core.h0.a("CameraPresencePrvdr", "Ignore camera state change handling since already stop monitoring");
                            return;
                        }
                        if (cameraState.a() != null) {
                            StringBuilder sb2 = new StringBuilder("Camera ");
                            sb2.append(strG);
                            sb2.append(" state changed to ");
                            sb2.append(cameraState.b());
                            sb2.append(" with error: ");
                            CameraState.a aVarA = cameraState.a();
                            sb2.append(aVarA != null ? Integer.valueOf(aVarA.b()) : null);
                            sb2.append(". Triggering refresh.");
                            androidx.camera.core.h0.f("CameraPresencePrvdr", sb2.toString());
                            a11.f5248a.execute(new RunnableC0973y(a11, 0));
                        }
                    }
                };
                androidx.camera.core.impl.utils.executor.a.d().execute(new A3.d(11, interfaceC0969u, a10));
                this.f5262o.put(strG, a10);
                androidx.camera.core.h0.a("CameraPresencePrvdr", "Registered state observer for camera: " + strG);
                Unit unit = Unit.f31176a;
            }
        }
    }

    public final void f() {
        if (!this.f5259l.getAndSet(false)) {
            androidx.camera.core.h0.a("CameraPresencePrvdr", "Shutdown called when not monitoring. Ignoring.");
            return;
        }
        androidx.camera.core.h0.d("CameraPresencePrvdr", "Shutting down CameraPresenceProvider monitoring.");
        synchronized (this.f5251d) {
            try {
                ScheduledFuture<?> scheduledFuture = this.f5252e;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                this.f5252e = null;
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
        c0<List<C1432t>> c0Var = this.f5255h;
        if (c0Var != null) {
            c0Var.a(this.f5257j);
        }
        synchronized (this.f5250c) {
            if (!this.f5262o.isEmpty()) {
                Map mapO = p174kotlin.collections.I.o(this.f5262o);
                this.f5262o.clear();
                D d10 = this.f5254g;
                if (d10 != null) {
                    LinkedHashSet<CameraInternal> linkedHashSetH = d10.h();
                    Intrinsics.checkNotNullExpressionValue(linkedHashSetH, "getCameras(...)");
                    ArrayList arrayList = new ArrayList();
                    for (CameraInternal cameraInternal : linkedHashSetH) {
                        InterfaceC0969u interfaceC0969uP = cameraInternal != null ? cameraInternal.p() : null;
                        if (interfaceC0969uP != null) {
                            arrayList.add(interfaceC0969uP);
                        }
                    }
                    androidx.camera.core.h0.a("CameraPresencePrvdr", "Clearing all " + mapO.size() + " state observers.");
                    for (Map.Entry entry : mapO.entrySet()) {
                        androidx.camera.core.impl.utils.executor.a.d().execute(new RunnableC0950a(1, arrayList, (androidx.lifecycle.A) entry.getValue(), (String) entry.getKey()));
                    }
                }
            }
        }
        this.f5256i = null;
        this.f5260m.clear();
        this.f5261n.clear();
        this.f5258k = EmptyList.f31207a;
        this.f5253f = null;
        this.f5254g = null;
    }

    public final void g(@NotNull H cameraValidator, @NotNull InterfaceC0968t cameraFactory, @NotNull D cameraRepository) {
        Intrinsics.checkNotNullParameter(cameraValidator, "cameraValidator");
        Intrinsics.checkNotNullParameter(cameraFactory, "cameraFactory");
        Intrinsics.checkNotNullParameter(cameraRepository, "cameraRepository");
        if (this.f5259l.compareAndSet(false, true)) {
            androidx.camera.core.h0.d("CameraPresencePrvdr", "Starting CameraPresenceProvider monitoring.");
            this.f5256i = cameraValidator;
            Set<String> setB = cameraFactory.b();
            Intrinsics.checkNotNullExpressionValue(setB, "getAvailableCameraIds(...)");
            ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(setB, 10));
            for (String str : setB) {
                Intrinsics.c(str);
                arrayList.add(C1432t.a.a(str, null, null));
            }
            this.f5258k = arrayList;
            this.f5253f = cameraFactory;
            this.f5254g = cameraRepository;
            this.f5255h = cameraFactory.getF37201f();
            this.f5248a.execute(new RunnableC0973y(this, 1));
            c0<List<C1432t>> c0Var = this.f5255h;
            if (c0Var != null) {
                c0Var.c(new SequentialExecutor(this.f5248a), this.f5257j);
            }
        }
    }
}
