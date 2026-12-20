package androidx.camera.camera2.pipe.compat;

import E.C0573n;
import E.C0575p;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.C2986p;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.C3304t;

/* JADX INFO: compiled from: Camera2DeviceManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001:\u0003\u000e\u000f\u0010B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Landroidx/camera/camera2/pipe/compat/h1;", "Landroidx/camera/camera2/pipe/compat/s0;", "LG/n;", "permissions", "Landroidx/camera/camera2/pipe/compat/t1;", "retryingCameraStateOpener", "Landroidx/camera/camera2/pipe/compat/p0;", "camera2DeviceCloser", "Landroidx/camera/camera2/pipe/compat/v0;", "camera2ErrorProcessor", "LG/y;", "threads", "<init>", "(LG/n;Landroidx/camera/camera2/pipe/compat/t1;Landroidx/camera/camera2/pipe/compat/p0;Landroidx/camera/camera2/pipe/compat/v0;LG/y;)V", "b", "c", "a", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class h1 implements InterfaceC1396s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final t1 f12909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final InterfaceC1391p0 f12910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final C1402v0 f12911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final p316te.G f12912d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final G.t<I0> f12913e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final LinkedHashSet f12914f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final ArrayList f12915g;

    /* JADX INFO: compiled from: Camera2DeviceManager.kt */
    public interface a {

        /* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.h1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Camera2DeviceManager.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/camera/camera2/pipe/compat/h1$a$a;", "Landroidx/camera/camera2/pipe/compat/h1$a;", "LE/n;", "lastCameraError", "<init>", "(LE/n;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class C0171a implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @Nullable
            public final C0573n f12916a;

            private C0171a(C0573n c0573n) {
                this.f12916a = c0573n;
            }

            public /* synthetic */ C0171a(C0573n c0573n, DefaultConstructorMarker defaultConstructorMarker) {
                this(c0573n);
            }

            public final boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0171a) && Intrinsics.a(this.f12916a, ((C0171a) obj).f12916a);
            }

            public final int hashCode() {
                C0573n c0573n = this.f12916a;
                if (c0573n == null) {
                    return 0;
                }
                return Integer.hashCode(c0573n.f1440a);
            }

            @NotNull
            public final String toString() {
                return "Error(lastCameraError=" + this.f12916a + ')';
            }
        }

        /* JADX INFO: compiled from: Camera2DeviceManager.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/camera/camera2/pipe/compat/h1$a$b;", "Landroidx/camera/camera2/pipe/compat/h1$a;", "Landroidx/camera/camera2/pipe/compat/b;", "activeCamera", "<init>", "(Landroidx/camera/camera2/pipe/compat/b;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class b implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            public final C1356b f12917a;

            public b(@NotNull C1356b activeCamera) {
                Intrinsics.checkNotNullParameter(activeCamera, "activeCamera");
                this.f12917a = activeCamera;
            }

            public final boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.a(this.f12917a, ((b) obj).f12917a);
            }

            public final int hashCode() {
                return this.f12917a.hashCode();
            }

            @NotNull
            public final String toString() {
                return "Success(activeCamera=" + this.f12917a + ')';
            }
        }
    }

    /* JADX INFO: compiled from: Camera2DeviceManager.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/camera/camera2/pipe/compat/h1$b;", "", "Landroidx/camera/camera2/pipe/compat/s1;", "request", "Landroidx/camera/camera2/pipe/compat/b;", "activeCamera", "LG/C;", "token", "<init>", "(Landroidx/camera/camera2/pipe/compat/s1;Landroidx/camera/camera2/pipe/compat/b;LG/C;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final s1 f12918a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final C1356b f12919b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final G.C f12920c;

        public b(@NotNull s1 request, @NotNull C1356b activeCamera, @NotNull G.C token) {
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(activeCamera, "activeCamera");
            Intrinsics.checkNotNullParameter(token, "token");
            this.f12918a = request;
            this.f12919b = activeCamera;
            this.f12920c = token;
        }
    }

    /* JADX INFO: compiled from: Camera2DeviceManager.kt */
    public interface c {

        /* JADX INFO: compiled from: Camera2DeviceManager.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/camera/camera2/pipe/compat/h1$c$a;", "Landroidx/camera/camera2/pipe/compat/h1$c;", "LE/n;", "lastCameraError", "<init>", "(LE/n;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class a implements c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @Nullable
            public final C0573n f12921a;

            private a(C0573n c0573n) {
                this.f12921a = c0573n;
            }

            public /* synthetic */ a(C0573n c0573n, DefaultConstructorMarker defaultConstructorMarker) {
                this(c0573n);
            }

            public final boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.a(this.f12921a, ((a) obj).f12921a);
            }

            public final int hashCode() {
                C0573n c0573n = this.f12921a;
                if (c0573n == null) {
                    return 0;
                }
                return Integer.hashCode(c0573n.f1440a);
            }

            @NotNull
            public final String toString() {
                return "Error(lastCameraError=" + this.f12921a + ')';
            }
        }

        /* JADX INFO: compiled from: Camera2DeviceManager.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/camera/camera2/pipe/compat/h1$c$b;", "Landroidx/camera/camera2/pipe/compat/h1$c;", "Landroidx/camera/camera2/pipe/compat/b;", "activeCamera", "LG/C;", "token", "<init>", "(Landroidx/camera/camera2/pipe/compat/b;LG/C;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class b implements c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            public final C1356b f12922a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @NotNull
            public final G.C f12923b;

            public b(@NotNull C1356b activeCamera, @NotNull G.C token) {
                Intrinsics.checkNotNullParameter(activeCamera, "activeCamera");
                Intrinsics.checkNotNullParameter(token, "token");
                this.f12922a = activeCamera;
                this.f12923b = token;
            }

            public final boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return Intrinsics.a(this.f12922a, bVar.f12922a) && Intrinsics.a(this.f12923b, bVar.f12923b);
            }

            public final int hashCode() {
                return this.f12923b.hashCode() + (this.f12922a.hashCode() * 31);
            }

            @NotNull
            public final String toString() {
                return "Success(activeCamera=" + this.f12922a + ", token=" + this.f12923b + ')';
            }
        }
    }

    /* JADX INFO: compiled from: Camera2DeviceManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class d extends C2986p implements Function1<List<I0>, Unit> {
        public d(Object obj) {
            super(1, obj, h1.class, "prune", "prune$camera_camera2_pipe(Ljava/util/List;)V", 0);
        }

        /* JADX WARN: Code duplicated, block: B:62:0x0147  */
        /* JADX WARN: Code duplicated, block: B:78:0x0180  */
        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(List<I0> list) {
            int iNextIndex;
            boolean z10;
            boolean z11;
            Integer numValueOf;
            boolean zContains;
            boolean z12 = true;
            List<I0> requests = list;
            Intrinsics.checkNotNullParameter(requests, "p0");
            ((h1) this.receiver).getClass();
            Intrinsics.checkNotNullParameter(requests, "requests");
            ArrayList arrayList = new ArrayList();
            for (Object obj : requests) {
                if (((I0) obj) instanceof p1) {
                    arrayList.add(obj);
                }
            }
            requests.removeAll(arrayList);
            Iterator it = CollectionsKt.X(arrayList).iterator();
            while (it.hasNext()) {
                requests.add(0, (I0) it.next());
            }
            ListIterator<I0> listIterator = requests.listIterator(requests.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    iNextIndex = -1;
                    break;
                }
                if (listIterator.previous() instanceof q1) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
            if (iNextIndex > 0) {
                I0 i10 = requests.get(iNextIndex);
                Intrinsics.d(i10, "null cannot be cast to non-null type androidx.camera.camera2.pipe.compat.RequestCloseAll");
                q1 q1Var = (q1) i10;
                for (int i11 = 0; i11 < iNextIndex; i11++) {
                    I0 i0Remove = requests.remove(0);
                    C3304t c3304t = i0Remove instanceof r1 ? ((r1) i0Remove).f13050b : i0Remove instanceof q1 ? ((q1) i0Remove).f13042a : null;
                    if (c3304t != null) {
                        q1Var.f13042a.L(new D7.b(c3304t, 8));
                    }
                    if (i0Remove instanceof s1) {
                        ((s1) i0Remove).f13053a.a(null);
                    }
                }
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i12 = 0;
            for (I0 i13 : requests) {
                int i14 = i12 + 1;
                if (i13 instanceof s1) {
                    s1 s1Var = (s1) i13;
                    String str = s1Var.f13053a.f12552a;
                    Set setL0 = CollectionsKt.l0(CollectionsKt.W(C0575p.a(str), s1Var.f13054b));
                    int size = requests.size();
                    int i15 = i14;
                    while (true) {
                        if (i15 < size) {
                            I0 i16 = requests.get(i15);
                            if (i16 instanceof r1) {
                                zContains = setL0.contains(C0575p.a(((r1) i16).f13049a));
                            } else if (i16 instanceof s1) {
                                boolean z13 = (s1Var.f13056d || !((s1) i16).f13056d) ? z12 : false;
                                s1 s1Var2 = (s1) i16;
                                String str2 = s1Var2.f13053a.f12552a;
                                Set setL1 = CollectionsKt.l0(CollectionsKt.W(C0575p.a(str2), s1Var2.f13054b));
                                if (!z13 || (!Intrinsics.a(str, str2) && Intrinsics.a(setL0, setL1))) {
                                    zContains = false;
                                } else {
                                    zContains = true;
                                }
                            } else {
                                zContains = false;
                            }
                            if (zContains) {
                                numValueOf = Integer.valueOf(i15);
                                z10 = true;
                            } else {
                                z12 = true;
                                i15++;
                            }
                        } else {
                            z10 = z12;
                            numValueOf = null;
                        }
                    }
                } else {
                    if (i13 instanceof r1) {
                        int size2 = requests.size();
                        int i17 = i14;
                        while (true) {
                            if (i17 < size2) {
                                I0 i18 = requests.get(i17);
                                if (i18 instanceof r1) {
                                    String str3 = ((r1) i18).f13049a;
                                    String str4 = ((r1) i13).f13049a;
                                    int i19 = C0575p.f1441b;
                                    if (Intrinsics.a(str3, str4)) {
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                    }
                                } else {
                                    z11 = false;
                                }
                                if (z11) {
                                    numValueOf = Integer.valueOf(i17);
                                    z10 = true;
                                } else {
                                    i17++;
                                }
                            }
                        }
                    }
                    z10 = true;
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    I0 i20 = requests.get(numValueOf.intValue());
                    G.i.f2339a.getClass();
                    if (G.i.f2340b) {
                        Log.d("CXCP", i13 + " is pruned by " + i20);
                    }
                    linkedHashSet.add(Integer.valueOf(i12));
                    if ((i13 instanceof r1) && (i20 instanceof r1)) {
                        ((r1) i20).f13050b.L(new A3.g((r1) i13, 6));
                    }
                }
                z12 = z10;
                i12 = i14;
            }
            ArrayList<I0> arrayList2 = new ArrayList();
            Iterator it2 = CollectionsKt.d0(linkedHashSet).iterator();
            while (it2.hasNext()) {
                arrayList2.add(requests.remove(((Number) it2.next()).intValue() - arrayList2.size()));
            }
            for (I0 i21 : arrayList2) {
                if (i21 instanceof s1) {
                    ((s1) i21).f13053a.a(null);
                }
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: Camera2DeviceManager.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/camera/camera2/pipe/compat/I0;", "it", "", "<anonymous>", "(Landroidx/camera/camera2/pipe/compat/I0;)V"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.pipe.compat.PruningCamera2DeviceManager$queue$2", f = "Camera2DeviceManager.kt", l = {190}, m = "invokeSuspend", v = 1)
    public static final class e extends p077ed.i implements Function2<I0, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12924a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f12925b;

        public e(p045cd.b<? super e> bVar) {
            super(2, bVar);
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            e eVar = h1.this.new e(bVar);
            eVar.f12925b = obj;
            return eVar;
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(I0 i10, p045cd.b<? super Unit> bVar) {
            return ((e) create(i10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            Object objH;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f12924a;
            if (i10 == 0) {
                kotlin.q.b(obj);
                I0 i11 = (I0) this.f12925b;
                this.f12924a = 1;
                h1 h1Var = h1.this;
                h1Var.getClass();
                if (i11 instanceof s1) {
                    objH = h1Var.j((s1) i11, this);
                    if (objH != coroutineSingletons) {
                        objH = Unit.f31176a;
                    }
                } else if (i11 instanceof p1) {
                    objH = h1Var.g((p1) i11, this);
                    if (objH != coroutineSingletons) {
                        objH = Unit.f31176a;
                    }
                } else if (i11 instanceof r1) {
                    objH = h1Var.i((r1) i11, this);
                    if (objH != coroutineSingletons) {
                        objH = Unit.f31176a;
                    }
                } else {
                    if (!(i11 instanceof q1)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    objH = h1Var.h((q1) i11, this);
                    if (objH != coroutineSingletons) {
                        objH = Unit.f31176a;
                    }
                }
                if (objH == coroutineSingletons) {
                    return coroutineSingletons;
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

    public h1(@NotNull G.n permissions, @NotNull t1 retryingCameraStateOpener, @NotNull InterfaceC1391p0 camera2DeviceCloser, @NotNull C1402v0 camera2ErrorProcessor, @NotNull G.y threads) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(retryingCameraStateOpener, "retryingCameraStateOpener");
        Intrinsics.checkNotNullParameter(camera2DeviceCloser, "camera2DeviceCloser");
        Intrinsics.checkNotNullParameter(camera2ErrorProcessor, "camera2ErrorProcessor");
        Intrinsics.checkNotNullParameter(threads, "threads");
        this.f12909a = retryingCameraStateOpener;
        this.f12910b = camera2DeviceCloser;
        this.f12911c = camera2ErrorProcessor;
        p316te.G scope = threads.f2390a;
        this.f12912d = scope;
        G.t.a aVar = G.t.f2369g;
        G.t<I0> tVar = new G.t<>(0, new d(this), null, new e(null), 5, null);
        aVar.getClass();
        Intrinsics.checkNotNullParameter(tVar, "<this>");
        Intrinsics.checkNotNullParameter(scope, "scope");
        if (!tVar.f2373d.a()) {
            throw new IllegalStateException("PruningProcessingQueue cannot be re-started!");
        }
        if (C3279g.e(scope, null, null, new G.s(tVar, null), 3).isCancelled()) {
            G.t.a(tVar, null);
        }
        this.f12913e = tVar;
        this.f12914f = new LinkedHashSet();
        this.f12915g = new ArrayList();
    }

    @Override // androidx.camera.camera2.pipe.compat.InterfaceC1396s0
    @NotNull
    public final C3304t a() {
        this.f12909a.c();
        q1 q1Var = new q1();
        boolean zB = this.f12913e.b(q1Var);
        C3304t c3304t = q1Var.f13042a;
        if (!zB) {
            G.i.f2339a.getClass();
            if (G.i.f2343e) {
                Log.e("CXCP", "Camera close all request failed!");
            }
            c3304t.W(Unit.f31176a);
        }
        return c3304t;
    }

    @Override // androidx.camera.camera2.pipe.compat.InterfaceC1396s0
    @Nullable
    public final G1 b(@NotNull String cameraId, @NotNull List sharedCameraIds, @NotNull H.l graphListener, @NotNull D7.a isForegroundObserver) {
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        Intrinsics.checkNotNullParameter(sharedCameraIds, "sharedCameraIds");
        Intrinsics.checkNotNullParameter(graphListener, "graphListener");
        Intrinsics.checkNotNullParameter(isForegroundObserver, "isForegroundObserver");
        G1 g10 = new G1(cameraId, graphListener, this.f12912d, null);
        if (this.f12913e.b(new s1(g10, sharedCameraIds, graphListener, false, isForegroundObserver))) {
            return g10;
        }
        G.i.f2339a.getClass();
        if (G.i.f2343e) {
            Log.e("CXCP", "Camera open request failed for " + ((Object) C0575p.c(cameraId)) + '!');
        }
        C0573n.f1426b.getClass();
        graphListener.c(new E.B.a(C0573n.f1438n, false, null));
        return null;
    }

    @Override // androidx.camera.camera2.pipe.compat.InterfaceC1396s0
    @NotNull
    public final C3304t c(@NotNull String cameraId) {
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        r1 r1Var = new r1(cameraId, null);
        boolean zB = this.f12913e.b(r1Var);
        C3304t c3304t = r1Var.f13050b;
        if (!zB) {
            G.i.f2339a.getClass();
            if (G.i.f2343e) {
                Log.e("CXCP", "Camera close by ID request failed for " + ((Object) C0575p.c(cameraId)) + '!');
            }
            c3304t.W(Unit.f31176a);
        }
        return c3304t;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0093  */
    /* JADX WARN: Code duplicated, block: B:29:0x009d  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:33:0x00af  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x00ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00e2 -> B:44:0x00e5). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:34:0x00b3
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object d(java.util.Set r10, p077ed.c r11) {
        /*
            Method dump skipped, instruction units count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.pipe.compat.h1.d(java.util.Set, ed.c):java.lang.Object");
    }

    public final Unit e(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            bVar.f12920c.release();
            this.f12915g.remove(bVar);
        }
        return Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(String str, List list, Function1 function1, p316te.G g10, p077ed.c cVar) {
        j1 j1Var;
        if (cVar instanceof j1) {
            j1Var = (j1) cVar;
            int i10 = j1Var.f12959f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                j1Var.f12959f = i10 - Integer.MIN_VALUE;
            } else {
                j1Var = new j1(this, cVar);
            }
        } else {
            j1Var = new j1(this, cVar);
        }
        Object objA = j1Var.f12957d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = j1Var.f12959f;
        if (i11 == 0) {
            kotlin.q.b(objA);
            G.i.f2339a.getClass();
            if (G.i.f2340b) {
                Log.d("CXCP", "Opening " + ((Object) C0575p.c(str)) + " with retries...");
            }
            j1Var.f12954a = str;
            j1Var.f12955b = list;
            j1Var.f12956c = g10;
            j1Var.f12959f = 1;
            objA = this.f12909a.a(str, this.f12910b, function1, j1Var);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g10 = j1Var.f12956c;
            list = j1Var.f12955b;
            str = j1Var.f12954a;
            kotlin.q.b(objA);
        }
        C1367e1 c1367e1 = (C1367e1) objA;
        C1371g c1371g = c1367e1.f12861a;
        if (c1371g == null) {
            return new a.C0171a(c1367e1.f12862b, null);
        }
        return new a.b(new C1356b(c1371g, CollectionsKt.l0(CollectionsKt.W(C0575p.a(str), list)), g10, new D7.a(this, 5)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(p1 p1Var, p077ed.c cVar) {
        k1 k1Var;
        if (cVar instanceof k1) {
            k1Var = (k1) cVar;
            int i10 = k1Var.f12969d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                k1Var.f12969d = i10 - Integer.MIN_VALUE;
            } else {
                k1Var = new k1(this, cVar);
            }
        } else {
            k1Var = new k1(this, cVar);
        }
        Object obj = k1Var.f12967b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = k1Var.f12969d;
        if (i11 != 0) {
            if (i11 == 1) {
                p1Var = k1Var.f12966a;
                kotlin.q.b(obj);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.q.b(obj);
            }
            return Unit.f31176a;
        }
        kotlin.q.b(obj);
        String str = p1Var.f13034a.f12809a.f12875a;
        G.i.f2339a.getClass();
        if (G.i.f2341c) {
            Log.i("CXCP", "PruningCamera2DeviceManager#processRequestClose(" + ((Object) C0575p.c(str)) + ')');
        }
        LinkedHashSet linkedHashSet = this.f12914f;
        C1356b c1356b = p1Var.f13034a;
        if (linkedHashSet.contains(c1356b)) {
            linkedHashSet.remove(c1356b);
        }
        ArrayList arrayList = this.f12915g;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (Intrinsics.a(((b) obj2).f12919b, c1356b)) {
                arrayList2.add(obj2);
            }
        }
        k1Var.f12966a = p1Var;
        k1Var.f12969d = 1;
        if (e(arrayList2) == coroutineSingletons) {
            return coroutineSingletons;
        }
        p1Var.f13034a.c();
        k1Var.f12966a = null;
        k1Var.f12969d = 2;
        if (p1Var.f13034a.b(k1Var) == coroutineSingletons) {
            return coroutineSingletons;
        }
        return Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:? A[LOOP:0: B:27:0x0078->B:37:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(q1 q1Var, p077ed.c cVar) {
        l1 l1Var;
        q1 q1Var2;
        Iterator it;
        C1356b c1356b;
        if (cVar instanceof l1) {
            l1Var = (l1) cVar;
            int i10 = l1Var.f12981e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                l1Var.f12981e = i10 - Integer.MIN_VALUE;
            } else {
                l1Var = new l1(this, cVar);
            }
        } else {
            l1Var = new l1(this, cVar);
        }
        Object obj = l1Var.f12979c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = l1Var.f12981e;
        LinkedHashSet linkedHashSet = this.f12914f;
        if (i11 != 0) {
            if (i11 == 1) {
                q1Var = l1Var.f12977a;
                kotlin.q.b(obj);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = l1Var.f12978b;
                q1Var2 = l1Var.f12977a;
                kotlin.q.b(obj);
            }
            while (it.hasNext()) {
                c1356b = (C1356b) it.next();
                l1Var.f12977a = q1Var2;
                l1Var.f12978b = it;
                l1Var.f12981e = 2;
                if (c1356b.b(l1Var) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            linkedHashSet.clear();
            C3304t c3304t = q1Var2.f13042a;
            Unit unit = Unit.f31176a;
            c3304t.W(unit);
            return unit;
        }
        kotlin.q.b(obj);
        G.i.f2339a.getClass();
        if (G.i.f2341c) {
            Log.i("CXCP", "PruningCamera2DeviceManager#processRequestCloseAll()");
        }
        ArrayList arrayList = this.f12915g;
        l1Var.f12977a = q1Var;
        l1Var.f12981e = 1;
        if (e(arrayList) == coroutineSingletons) {
            return coroutineSingletons;
        }
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            ((C1356b) it2.next()).c();
        }
        q1Var2 = q1Var;
        it = linkedHashSet.iterator();
        while (it.hasNext()) {
            c1356b = (C1356b) it.next();
            l1Var.f12977a = q1Var2;
            l1Var.f12978b = it;
            l1Var.f12981e = 2;
            if (c1356b.b(l1Var) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        linkedHashSet.clear();
        C3304t c3304t2 = q1Var2.f13042a;
        Unit unit2 = Unit.f31176a;
        c3304t2.W(unit2);
        return unit2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(r1 r1Var, p077ed.c cVar) {
        m1 m1Var;
        r1 r1Var2;
        String str;
        Object next;
        r1 r1Var3;
        String str2;
        if (cVar instanceof m1) {
            m1Var = (m1) cVar;
            int i10 = m1Var.f12998e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                m1Var.f12998e = i10 - Integer.MIN_VALUE;
            } else {
                m1Var = new m1(this, cVar);
            }
        } else {
            m1Var = new m1(this, cVar);
        }
        Object obj = m1Var.f12996c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = m1Var.f12998e;
        if (i11 != 0) {
            if (i11 == 1) {
                str = m1Var.f12995b;
                r1Var2 = m1Var.f12994a;
                kotlin.q.b(obj);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r1Var3 = m1Var.f12994a;
                kotlin.q.b(obj);
            }
            r1Var2 = r1Var3;
            C3304t c3304t = r1Var2.f13050b;
            Unit unit = Unit.f31176a;
            c3304t.W(unit);
            return unit;
        }
        kotlin.q.b(obj);
        String str3 = r1Var.f13049a;
        G.i.f2339a.getClass();
        if (G.i.f2341c) {
            Log.i("CXCP", "PruningCamera2DeviceManager#processRequestCloseById(" + ((Object) C0575p.c(r1Var.f13049a)) + ')');
        }
        ArrayList arrayList = this.f12915g;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            String str4 = ((b) obj2).f12918a.f13053a.f12552a;
            int i12 = C0575p.f1441b;
            if (Intrinsics.a(str4, str3)) {
                arrayList2.add(obj2);
            }
        }
        m1Var.f12994a = r1Var;
        m1Var.f12995b = str3;
        m1Var.f12998e = 1;
        if (e(arrayList2) == coroutineSingletons) {
            return coroutineSingletons;
        }
        r1Var2 = r1Var;
        str = str3;
        LinkedHashSet linkedHashSet = this.f12914f;
        Iterator it = linkedHashSet.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            str2 = ((C1356b) next).f12809a.f12875a;
            int i13 = C0575p.f1441b;
        } while (!Intrinsics.a(str2, str));
        C1356b c1356b = (C1356b) next;
        if (c1356b != null) {
            linkedHashSet.remove(c1356b);
            c1356b.c();
            m1Var.f12994a = r1Var2;
            m1Var.f12995b = null;
            m1Var.f12998e = 2;
            if (c1356b.b(m1Var) == coroutineSingletons) {
                return coroutineSingletons;
            }
            r1Var3 = r1Var2;
            r1Var2 = r1Var3;
        }
        C3304t c3304t2 = r1Var2.f13050b;
        Unit unit2 = Unit.f31176a;
        c3304t2.W(unit2);
        return unit2;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0258  */
    /* JADX WARN: Code duplicated, block: B:106:0x027a  */
    /* JADX WARN: Code duplicated, block: B:108:0x0289 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:109:0x028a  */
    /* JADX WARN: Code duplicated, block: B:112:0x029e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:115:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:117:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:119:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:121:0x02bd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:124:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:127:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:132:0x0186 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x026b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x0276 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:? A[LOOP:0: B:90:0x0235->B:137:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:? A[LOOP:1: B:98:0x0252->B:138:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x016d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:? A[LOOP:2: B:53:0x0152->B:142:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0144 A[LOOP:3: B:49:0x013e->B:51:0x0144, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x0158  */
    /* JADX WARN: Code duplicated, block: B:66:0x01a1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:70:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:72:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:74:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:75:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:80:0x020b  */
    /* JADX WARN: Code duplicated, block: B:82:0x020f  */
    /* JADX WARN: Code duplicated, block: B:84:0x021f  */
    /* JADX WARN: Code duplicated, block: B:86:0x0227  */
    /* JADX WARN: Code duplicated, block: B:89:0x0231  */
    /* JADX WARN: Code duplicated, block: B:92:0x023b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0247  */
    /* JADX WARN: Code duplicated, block: B:97:0x024e  */
    /* JADX WARN: Instruction removed from duplicated block: B:74:0x01bb, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:77:0x01ec, please report this as an issue */
    public final Object j(s1 s1Var, p077ed.c cVar) {
        n1 n1Var;
        String str;
        ArrayList arrayList;
        s1 s1Var2;
        List list;
        Iterator it;
        Iterator it2;
        String cameraId;
        C1402v0 c1402v0;
        G1 virtualCameraState;
        Object objK;
        Object obj;
        String str2;
        s1 s1Var3;
        C1356b c1356b;
        c cVar2;
        C1356b c1356b2;
        G.C c10;
        G1 g10;
        List<C0575p> list2;
        Iterator<T> it3;
        String str3;
        ArrayList arrayList2;
        Iterator it4;
        G1 g11;
        c.a aVar;
        Set setL0;
        if (cVar instanceof n1) {
            n1Var = (n1) cVar;
            int i10 = n1Var.f13010f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                n1Var.f13010f = i10 - Integer.MIN_VALUE;
            } else {
                n1Var = new n1(this, cVar);
            }
        } else {
            n1Var = new n1(this, cVar);
        }
        Object obj2 = n1Var.f13008d;
        Object obj3 = CoroutineSingletons.COROUTINE_SUSPENDED;
        switch (n1Var.f13010f) {
            case 0:
                kotlin.q.b(obj2);
                str = s1Var.f13053a.f12552a;
                G.i.f2339a.getClass();
                if (G.i.f2341c) {
                    Log.i("CXCP", "PruningCamera2DeviceManager#processRequestOpen(" + ((Object) C0575p.c(str)) + ')');
                }
                if (s1Var.f13054b.isEmpty()) {
                    LinkedHashSet linkedHashSet = this.f12914f;
                    arrayList = new ArrayList();
                    for (Object obj4 : linkedHashSet) {
                        String str4 = ((C1356b) obj4).f12809a.f12875a;
                        int i11 = C0575p.f1441b;
                        if (!Intrinsics.a(str4, str)) {
                            arrayList.add(obj4);
                        }
                    }
                } else {
                    Set setL1 = CollectionsKt.l0(CollectionsKt.W(C0575p.a(s1Var.f13053a.f12552a), s1Var.f13054b));
                    LinkedHashSet linkedHashSet2 = this.f12914f;
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj5 : linkedHashSet2) {
                        if (!Intrinsics.a(((C1356b) obj5).f12810b, setL1)) {
                            arrayList3.add(obj5);
                        }
                    }
                    arrayList = arrayList3;
                }
                if (arrayList.isEmpty()) {
                    s1Var2 = s1Var;
                } else {
                    this.f12914f.removeAll(arrayList);
                    ArrayList arrayList4 = this.f12915g;
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj6 : arrayList4) {
                        if (arrayList.contains(((b) obj6).f12919b)) {
                            arrayList5.add(obj6);
                        }
                    }
                    n1Var.f13005a = s1Var;
                    n1Var.f13006b = str;
                    n1Var.f13007c = arrayList;
                    n1Var.f13010f = 1;
                    if (e(arrayList5) == obj3) {
                        return obj3;
                    }
                    ArrayList arrayList6 = arrayList;
                    s1Var2 = s1Var;
                    list = arrayList6;
                    it = list.iterator();
                    while (it.hasNext()) {
                        ((C1356b) it.next()).c();
                    }
                    it2 = list.iterator();
                    while (it2.hasNext()) {
                        c1356b = (C1356b) it2.next();
                        n1Var.f13005a = s1Var2;
                        n1Var.f13006b = str;
                        n1Var.f13007c = it2;
                        n1Var.f13010f = 2;
                        if (c1356b.b(n1Var) == obj3) {
                            return obj3;
                        }
                    }
                }
                cameraId = str;
                c1402v0 = this.f12911c;
                virtualCameraState = s1Var2.f13053a;
                c1402v0.getClass();
                Intrinsics.checkNotNullParameter(cameraId, "cameraId");
                Intrinsics.checkNotNullParameter(virtualCameraState, "virtualCameraState");
                synchronized (c1402v0.f13075a) {
                    c1402v0.f13076b.put(C0575p.a(cameraId), virtualCameraState);
                    Unit unit = Unit.f31176a;
                }
                n1Var.f13005a = s1Var2;
                n1Var.f13006b = cameraId;
                n1Var.f13007c = null;
                n1Var.f13010f = 3;
                objK = k(cameraId, s1Var2, n1Var);
                if (objK == obj3) {
                    return obj3;
                }
                obj = objK;
                str2 = cameraId;
                s1Var3 = s1Var2;
                cVar2 = (c) obj;
                if (cVar2 instanceof c.a) {
                    aVar = (c.a) cVar2;
                    if (aVar.f12921a != null) {
                        G.i.f2339a.getClass();
                        if (G.i.f2343e) {
                            Log.e("CXCP", "Failed to retrieve active camera for " + ((Object) C0575p.c(str2)) + ". Last camera error was " + ((Object) C0573n.c(aVar.f12921a.f1440a)));
                        }
                    } else {
                        G.i.f2339a.getClass();
                        if (G.i.f2342d) {
                            Log.w("CXCP", "Failed to retrieve active camera for " + ((Object) C0575p.c(str2)) + ". Camera might have been closed during opening.");
                        }
                    }
                    return Unit.f31176a;
                }
                if (cVar2 instanceof c.b) {
                    throw new IllegalStateException("Check failed.");
                }
                c.b bVar = (c.b) cVar2;
                c1356b2 = bVar.f12922a;
                c10 = bVar.f12923b;
                if (!s1Var3.f13054b.isEmpty()) {
                    list2 = s1Var3.f13054b;
                    if ((list2 instanceof Collection) || !list2.isEmpty()) {
                        it3 = list2.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                str3 = ((C0575p) it3.next()).f1442a;
                                arrayList2 = this.f12915g;
                                if (arrayList2 != null || !arrayList2.isEmpty()) {
                                    it4 = arrayList2.iterator();
                                    while (true) {
                                        if (it4.hasNext()) {
                                            if (Intrinsics.a(((b) it4.next()).f12919b.f12809a.f12875a, str3)) {
                                            }
                                        }
                                    }
                                }
                                this.f12915g.add(new b(s1Var3, c1356b2, c10));
                            }
                        }
                    }
                    if (!s1Var3.f13056d) {
                        throw new IllegalStateException("Check failed.");
                    }
                    g11 = s1Var3.f13053a;
                    n1Var.f13005a = s1Var3;
                    n1Var.f13006b = null;
                    n1Var.f13010f = 4;
                    if (c1356b2.d(g11, c10) == obj3) {
                        return obj3;
                    }
                    n1Var = n1Var;
                    setL0 = CollectionsKt.l0(s1Var3.f13054b);
                    n1Var.f13005a = null;
                    n1Var.f13010f = 5;
                    if (d(setL0, n1Var) == obj3) {
                        return obj3;
                    }
                    return Unit.f31176a;
                }
                if (!s1Var3.f13056d) {
                    g10 = s1Var3.f13053a;
                    n1Var.f13005a = null;
                    n1Var.f13006b = null;
                    n1Var.f13010f = 6;
                    if (c1356b2.d(g10, c10) == obj3) {
                        return obj3;
                    }
                    return Unit.f31176a;
                }
                c10.release();
                return Unit.f31176a;
            case 1:
                list = (List) n1Var.f13007c;
                str = n1Var.f13006b;
                s1Var2 = n1Var.f13005a;
                kotlin.q.b(obj2);
                it = list.iterator();
                while (it.hasNext()) {
                    ((C1356b) it.next()).c();
                }
                it2 = list.iterator();
                while (it2.hasNext()) {
                    c1356b = (C1356b) it2.next();
                    n1Var.f13005a = s1Var2;
                    n1Var.f13006b = str;
                    n1Var.f13007c = it2;
                    n1Var.f13010f = 2;
                    if (c1356b.b(n1Var) == obj3) {
                        return obj3;
                    }
                }
                cameraId = str;
                c1402v0 = this.f12911c;
                virtualCameraState = s1Var2.f13053a;
                c1402v0.getClass();
                Intrinsics.checkNotNullParameter(cameraId, "cameraId");
                Intrinsics.checkNotNullParameter(virtualCameraState, "virtualCameraState");
                synchronized (c1402v0.f13075a) {
                    c1402v0.f13076b.put(C0575p.a(cameraId), virtualCameraState);
                    Unit unit2 = Unit.f31176a;
                    n1Var.f13005a = s1Var2;
                    n1Var.f13006b = cameraId;
                    n1Var.f13007c = null;
                    n1Var.f13010f = 3;
                    objK = k(cameraId, s1Var2, n1Var);
                    if (objK == obj3) {
                        return obj3;
                    }
                    obj = objK;
                    str2 = cameraId;
                    s1Var3 = s1Var2;
                    cVar2 = (c) obj;
                    if (cVar2 instanceof c.a) {
                        aVar = (c.a) cVar2;
                        if (aVar.f12921a != null) {
                            G.i.f2339a.getClass();
                            if (G.i.f2343e) {
                                Log.e("CXCP", "Failed to retrieve active camera for " + ((Object) C0575p.c(str2)) + ". Last camera error was " + ((Object) C0573n.c(aVar.f12921a.f1440a)));
                            }
                        } else {
                            G.i.f2339a.getClass();
                            if (G.i.f2342d) {
                                Log.w("CXCP", "Failed to retrieve active camera for " + ((Object) C0575p.c(str2)) + ". Camera might have been closed during opening.");
                            }
                        }
                        return Unit.f31176a;
                    }
                    if (cVar2 instanceof c.b) {
                        throw new IllegalStateException("Check failed.");
                    }
                    c.b bVar2 = (c.b) cVar2;
                    c1356b2 = bVar2.f12922a;
                    c10 = bVar2.f12923b;
                    if (!s1Var3.f13054b.isEmpty()) {
                        list2 = s1Var3.f13054b;
                        if (list2 instanceof Collection) {
                            it3 = list2.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    str3 = ((C0575p) it3.next()).f1442a;
                                    arrayList2 = this.f12915g;
                                    if (arrayList2 != null) {
                                        it4 = arrayList2.iterator();
                                        while (true) {
                                            if (it4.hasNext()) {
                                                if (Intrinsics.a(((b) it4.next()).f12919b.f12809a.f12875a, str3)) {
                                                }
                                            }
                                        }
                                    } else {
                                        it4 = arrayList2.iterator();
                                        while (true) {
                                            if (it4.hasNext()) {
                                                if (Intrinsics.a(((b) it4.next()).f12919b.f12809a.f12875a, str3)) {
                                                }
                                            }
                                        }
                                    }
                                    this.f12915g.add(new b(s1Var3, c1356b2, c10));
                                }
                            }
                        } else {
                            it3 = list2.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    str3 = ((C0575p) it3.next()).f1442a;
                                    arrayList2 = this.f12915g;
                                    if (arrayList2 != null) {
                                        it4 = arrayList2.iterator();
                                        while (true) {
                                            if (it4.hasNext()) {
                                                if (Intrinsics.a(((b) it4.next()).f12919b.f12809a.f12875a, str3)) {
                                                }
                                            }
                                        }
                                    } else {
                                        it4 = arrayList2.iterator();
                                        while (true) {
                                            if (it4.hasNext()) {
                                                if (Intrinsics.a(((b) it4.next()).f12919b.f12809a.f12875a, str3)) {
                                                }
                                            }
                                        }
                                    }
                                    this.f12915g.add(new b(s1Var3, c1356b2, c10));
                                }
                            }
                        }
                        if (!s1Var3.f13056d) {
                            throw new IllegalStateException("Check failed.");
                        }
                        g11 = s1Var3.f13053a;
                        n1Var.f13005a = s1Var3;
                        n1Var.f13006b = null;
                        n1Var.f13010f = 4;
                        if (c1356b2.d(g11, c10) == obj3) {
                            return obj3;
                        }
                        n1Var = n1Var;
                        setL0 = CollectionsKt.l0(s1Var3.f13054b);
                        n1Var.f13005a = null;
                        n1Var.f13010f = 5;
                        if (d(setL0, n1Var) == obj3) {
                            return obj3;
                        }
                        return Unit.f31176a;
                    }
                    if (!s1Var3.f13056d) {
                        g10 = s1Var3.f13053a;
                        n1Var.f13005a = null;
                        n1Var.f13006b = null;
                        n1Var.f13010f = 6;
                        if (c1356b2.d(g10, c10) == obj3) {
                            return obj3;
                        }
                        return Unit.f31176a;
                    }
                    c10.release();
                    return Unit.f31176a;
                }
            case 2:
                it2 = (Iterator) n1Var.f13007c;
                str = n1Var.f13006b;
                s1Var2 = n1Var.f13005a;
                kotlin.q.b(obj2);
                while (it2.hasNext()) {
                    c1356b = (C1356b) it2.next();
                    n1Var.f13005a = s1Var2;
                    n1Var.f13006b = str;
                    n1Var.f13007c = it2;
                    n1Var.f13010f = 2;
                    if (c1356b.b(n1Var) == obj3) {
                        return obj3;
                    }
                }
                cameraId = str;
                c1402v0 = this.f12911c;
                virtualCameraState = s1Var2.f13053a;
                c1402v0.getClass();
                Intrinsics.checkNotNullParameter(cameraId, "cameraId");
                Intrinsics.checkNotNullParameter(virtualCameraState, "virtualCameraState");
                synchronized (c1402v0.f13075a) {
                    c1402v0.f13076b.put(C0575p.a(cameraId), virtualCameraState);
                    Unit unit3 = Unit.f31176a;
                    n1Var.f13005a = s1Var2;
                    n1Var.f13006b = cameraId;
                    n1Var.f13007c = null;
                    n1Var.f13010f = 3;
                    objK = k(cameraId, s1Var2, n1Var);
                    if (objK == obj3) {
                        return obj3;
                    }
                    obj = objK;
                    str2 = cameraId;
                    s1Var3 = s1Var2;
                    cVar2 = (c) obj;
                    if (cVar2 instanceof c.a) {
                        aVar = (c.a) cVar2;
                        if (aVar.f12921a != null) {
                            G.i.f2339a.getClass();
                            if (G.i.f2343e) {
                                Log.e("CXCP", "Failed to retrieve active camera for " + ((Object) C0575p.c(str2)) + ". Last camera error was " + ((Object) C0573n.c(aVar.f12921a.f1440a)));
                            }
                        } else {
                            G.i.f2339a.getClass();
                            if (G.i.f2342d) {
                                Log.w("CXCP", "Failed to retrieve active camera for " + ((Object) C0575p.c(str2)) + ". Camera might have been closed during opening.");
                            }
                        }
                        return Unit.f31176a;
                    }
                    if (cVar2 instanceof c.b) {
                        throw new IllegalStateException("Check failed.");
                    }
                    c.b bVar3 = (c.b) cVar2;
                    c1356b2 = bVar3.f12922a;
                    c10 = bVar3.f12923b;
                    if (!s1Var3.f13054b.isEmpty()) {
                        list2 = s1Var3.f13054b;
                        if (list2 instanceof Collection) {
                            it3 = list2.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    str3 = ((C0575p) it3.next()).f1442a;
                                    arrayList2 = this.f12915g;
                                    if (arrayList2 != null) {
                                        it4 = arrayList2.iterator();
                                        while (true) {
                                            if (it4.hasNext()) {
                                                if (Intrinsics.a(((b) it4.next()).f12919b.f12809a.f12875a, str3)) {
                                                }
                                            }
                                        }
                                    } else {
                                        it4 = arrayList2.iterator();
                                        while (true) {
                                            if (it4.hasNext()) {
                                                if (Intrinsics.a(((b) it4.next()).f12919b.f12809a.f12875a, str3)) {
                                                }
                                            }
                                        }
                                    }
                                    this.f12915g.add(new b(s1Var3, c1356b2, c10));
                                }
                            }
                        } else {
                            it3 = list2.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    str3 = ((C0575p) it3.next()).f1442a;
                                    arrayList2 = this.f12915g;
                                    if (arrayList2 != null) {
                                        it4 = arrayList2.iterator();
                                        while (true) {
                                            if (it4.hasNext()) {
                                                if (Intrinsics.a(((b) it4.next()).f12919b.f12809a.f12875a, str3)) {
                                                }
                                            }
                                        }
                                    } else {
                                        it4 = arrayList2.iterator();
                                        while (true) {
                                            if (it4.hasNext()) {
                                                if (Intrinsics.a(((b) it4.next()).f12919b.f12809a.f12875a, str3)) {
                                                }
                                            }
                                        }
                                    }
                                    this.f12915g.add(new b(s1Var3, c1356b2, c10));
                                }
                            }
                        }
                        if (!s1Var3.f13056d) {
                            throw new IllegalStateException("Check failed.");
                        }
                        g11 = s1Var3.f13053a;
                        n1Var.f13005a = s1Var3;
                        n1Var.f13006b = null;
                        n1Var.f13010f = 4;
                        if (c1356b2.d(g11, c10) == obj3) {
                            return obj3;
                        }
                        n1Var = n1Var;
                        setL0 = CollectionsKt.l0(s1Var3.f13054b);
                        n1Var.f13005a = null;
                        n1Var.f13010f = 5;
                        if (d(setL0, n1Var) == obj3) {
                            return obj3;
                        }
                        return Unit.f31176a;
                    }
                    if (!s1Var3.f13056d) {
                        g10 = s1Var3.f13053a;
                        n1Var.f13005a = null;
                        n1Var.f13006b = null;
                        n1Var.f13010f = 6;
                        if (c1356b2.d(g10, c10) == obj3) {
                            return obj3;
                        }
                        return Unit.f31176a;
                    }
                    c10.release();
                    return Unit.f31176a;
                }
            case 3:
                String str5 = n1Var.f13006b;
                s1 s1Var4 = n1Var.f13005a;
                kotlin.q.b(obj2);
                str2 = str5;
                s1Var3 = s1Var4;
                obj = obj2;
                cVar2 = (c) obj;
                if (cVar2 instanceof c.a) {
                    aVar = (c.a) cVar2;
                    if (aVar.f12921a != null) {
                        G.i.f2339a.getClass();
                        if (G.i.f2343e) {
                            Log.e("CXCP", "Failed to retrieve active camera for " + ((Object) C0575p.c(str2)) + ". Last camera error was " + ((Object) C0573n.c(aVar.f12921a.f1440a)));
                        }
                    } else {
                        G.i.f2339a.getClass();
                        if (G.i.f2342d) {
                            Log.w("CXCP", "Failed to retrieve active camera for " + ((Object) C0575p.c(str2)) + ". Camera might have been closed during opening.");
                        }
                    }
                    return Unit.f31176a;
                }
                if (cVar2 instanceof c.b) {
                    throw new IllegalStateException("Check failed.");
                }
                c.b bVar4 = (c.b) cVar2;
                c1356b2 = bVar4.f12922a;
                c10 = bVar4.f12923b;
                if (!s1Var3.f13054b.isEmpty()) {
                    list2 = s1Var3.f13054b;
                    if (list2 instanceof Collection) {
                        it3 = list2.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                str3 = ((C0575p) it3.next()).f1442a;
                                arrayList2 = this.f12915g;
                                if (arrayList2 != null) {
                                    it4 = arrayList2.iterator();
                                    while (true) {
                                        if (it4.hasNext()) {
                                            if (Intrinsics.a(((b) it4.next()).f12919b.f12809a.f12875a, str3)) {
                                            }
                                        }
                                    }
                                } else {
                                    it4 = arrayList2.iterator();
                                    while (true) {
                                        if (it4.hasNext()) {
                                            if (Intrinsics.a(((b) it4.next()).f12919b.f12809a.f12875a, str3)) {
                                            }
                                        }
                                    }
                                }
                                this.f12915g.add(new b(s1Var3, c1356b2, c10));
                            }
                        }
                    } else {
                        it3 = list2.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                str3 = ((C0575p) it3.next()).f1442a;
                                arrayList2 = this.f12915g;
                                if (arrayList2 != null) {
                                    it4 = arrayList2.iterator();
                                    while (true) {
                                        if (it4.hasNext()) {
                                            if (Intrinsics.a(((b) it4.next()).f12919b.f12809a.f12875a, str3)) {
                                            }
                                        }
                                    }
                                } else {
                                    it4 = arrayList2.iterator();
                                    while (true) {
                                        if (it4.hasNext()) {
                                            if (Intrinsics.a(((b) it4.next()).f12919b.f12809a.f12875a, str3)) {
                                            }
                                        }
                                    }
                                }
                                this.f12915g.add(new b(s1Var3, c1356b2, c10));
                            }
                        }
                    }
                    if (!s1Var3.f13056d) {
                        throw new IllegalStateException("Check failed.");
                    }
                    g11 = s1Var3.f13053a;
                    n1Var.f13005a = s1Var3;
                    n1Var.f13006b = null;
                    n1Var.f13010f = 4;
                    if (c1356b2.d(g11, c10) == obj3) {
                        return obj3;
                    }
                    n1Var = n1Var;
                    setL0 = CollectionsKt.l0(s1Var3.f13054b);
                    n1Var.f13005a = null;
                    n1Var.f13010f = 5;
                    if (d(setL0, n1Var) == obj3) {
                        return obj3;
                    }
                    return Unit.f31176a;
                }
                if (!s1Var3.f13056d) {
                    g10 = s1Var3.f13053a;
                    n1Var.f13005a = null;
                    n1Var.f13006b = null;
                    n1Var.f13010f = 6;
                    if (c1356b2.d(g10, c10) == obj3) {
                        return obj3;
                    }
                    return Unit.f31176a;
                }
                c10.release();
                return Unit.f31176a;
            case 4:
                s1Var3 = n1Var.f13005a;
                kotlin.q.b(obj2);
                setL0 = CollectionsKt.l0(s1Var3.f13054b);
                n1Var.f13005a = null;
                n1Var.f13010f = 5;
                if (d(setL0, n1Var) == obj3) {
                    return obj3;
                }
                return Unit.f31176a;
            case 5:
                kotlin.q.b(obj2);
                return Unit.f31176a;
            case 6:
                kotlin.q.b(obj2);
                return Unit.f31176a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0079  */
    /* JADX WARN: Code duplicated, block: B:26:0x008c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x0155  */
    /* JADX WARN: Code duplicated, block: B:60:0x0159  */
    /* JADX WARN: Code duplicated, block: B:63:0x0072 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:? A[LOOP:0: B:17:0x0059->B:65:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x008a -> B:27:0x008d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object k(java.lang.String r15, androidx.camera.camera2.pipe.compat.s1 r16, p077ed.c r17) {
        /*
            Method dump skipped, instruction units count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.pipe.compat.h1.k(java.lang.String, androidx.camera.camera2.pipe.compat.s1, ed.c):java.lang.Object");
    }
}
