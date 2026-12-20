package androidx.camera.camera2.impl;

import A.C0520e;
import A.C0521f;
import E.C0560a;
import E.InterfaceC0571l;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import android.util.Log;
import androidx.camera.camera2.pipe.CameraGraph;
import androidx.camera.core.impl.Config;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.SynchronizedLazyImpl;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.C3304t;

/* JADX INFO: compiled from: UseCaseCameraRequestControl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0011\u0012BO\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Landroidx/camera/camera2/impl/W0;", "Landroidx/camera/camera2/impl/UseCaseCameraRequestControl;", "LYc/a;", "Landroidx/camera/camera2/impl/r;", "capturePipelineProvider", "Landroidx/camera/camera2/impl/b1;", "useCaseCameraStateProvider", "LB/y;", "useCaseGraphContext", "Landroidx/camera/camera2/impl/k1;", "useCaseSurfaceManagerProvider", "Landroidx/camera/camera2/impl/m1;", "threads", "Landroidx/camera/core/B;", "cameraXConfig", "<init>", "(LYc/a;LYc/a;LB/y;LYc/a;Landroidx/camera/camera2/impl/m1;Landroidx/camera/core/B;)V", "b", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class W0 implements UseCaseCameraRequestControl {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public static final a f11927l = new a(null);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public static final C3304t f11928m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public static final C3304t f11929n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Yc.a<r> f11930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Yc.a<b1> f11931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final B.y f11932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Yc.a<k1> f11933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final m1 f11934e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final androidx.camera.core.B f11935f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f11936g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f11937h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f11938i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f11939j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f11940k;

    /* JADX INFO: compiled from: UseCaseCameraRequestControl.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Landroidx/camera/camera2/impl/W0$a;", "", "<init>", "()V", "Lte/s;", "LE/O;", "submitFailedResult", "Lte/s;", "", "canceledResult", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: UseCaseCameraRequestControl.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/camera/camera2/impl/W0$b;", "", "Landroidx/camera/camera2/impl/a$a;", "options", "", "", "tags", "", "Landroidx/camera/camera2/pipe/t$a;", "listeners", "LE/N;", "template", "<init>", "(Landroidx/camera/camera2/impl/a$a;Ljava/util/Map;Ljava/util/Set;LE/N;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final C1302a.C0161a f11941a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final Map<String, Object> f11942b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final Set<androidx.camera.camera2.pipe.t.a> f11943c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public E.N f11944d;

        private b(C1302a.C0161a options, Map<String, Object> tags, Set<androidx.camera.camera2.pipe.t.a> listeners, E.N n10) {
            Intrinsics.checkNotNullParameter(options, "options");
            Intrinsics.checkNotNullParameter(tags, "tags");
            Intrinsics.checkNotNullParameter(listeners, "listeners");
            this.f11941a = options;
            this.f11942b = tags;
            this.f11943c = listeners;
            this.f11944d = n10;
        }

        public /* synthetic */ b(C1302a.C0161a c0161a, Map map, Set set, E.N n10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? new C1302a.C0161a() : c0161a, (i10 & 2) != 0 ? new LinkedHashMap() : map, (i10 & 4) != 0 ? new LinkedHashSet() : set, (i10 & 8) != 0 ? null : n10, null);
        }

        public /* synthetic */ b(C1302a.C0161a c0161a, Map map, Set set, E.N n10, DefaultConstructorMarker defaultConstructorMarker) {
            this(c0161a, map, set, n10);
        }

        public static b a(b bVar, C1302a.C0161a options, LinkedHashMap tags, LinkedHashSet listeners) {
            E.N n10 = bVar.f11944d;
            Intrinsics.checkNotNullParameter(options, "options");
            Intrinsics.checkNotNullParameter(tags, "tags");
            Intrinsics.checkNotNullParameter(listeners, "listeners");
            return new b(options, tags, listeners, n10, null);
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.a(this.f11941a, bVar.f11941a) && Intrinsics.a(this.f11942b, bVar.f11942b) && Intrinsics.a(this.f11943c, bVar.f11943c) && Intrinsics.a(this.f11944d, bVar.f11944d);
        }

        public final int hashCode() {
            int iHashCode = (this.f11943c.hashCode() + E.z.c(this.f11942b, this.f11941a.hashCode() * 31, 31)) * 31;
            E.N n10 = this.f11944d;
            return iHashCode + (n10 == null ? 0 : Integer.hashCode(n10.f1348a));
        }

        @NotNull
        public final String toString() {
            return "InfoBundle(options=" + this.f11941a + ", tags=" + this.f11942b + ", listeners=" + this.f11943c + ", template=" + this.f11944d + ')';
        }
    }

    /* JADX INFO: compiled from: UseCaseCameraRequestControl.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/M;", "LE/O;", "<anonymous>", "()Lte/M;"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.impl.UseCaseCameraRequestControlImpl$cancelFocusAndMeteringAsync$1$1", f = "UseCaseCameraRequestControl.kt", l = {749, 497, 497, 761}, m = "invokeSuspend", v = 1)
    public static final class c extends p077ed.i implements Function1<p045cd.b<? super p316te.M<? extends E.O>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public AutoCloseable f11945a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f11946b;

        public c(p045cd.b<? super c> bVar) {
            super(1, bVar);
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(p045cd.b<?> bVar) {
            return W0.this.new c(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super p316te.M<? extends E.O>> bVar) {
            return ((c) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        /* JADX WARN: Code duplicated, block: B:55:0x00b6 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:58:0x00c5 A[RETURN] */
        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) throws Exception {
            p316te.M m10;
            Object objX0;
            AutoCloseable autoCloseable;
            Object objX1;
            AutoCloseable autoCloseable2;
            AutoCloseable autoCloseable3;
            Throwable th;
            AutoCloseable autoCloseable4;
            CameraGraph.e eVar;
            Boolean bool;
            Object objS0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f11946b;
            W0 w10 = W0.this;
            try {
                try {
                    try {
                        try {
                            if (i10 == 0) {
                                kotlin.q.b(obj);
                                String str = C1306c.f12063a;
                                if (androidx.camera.core.h0.e(3, "CXCP")) {
                                    Log.d(C1306c.f12063a, "UseCaseCameraRequestControlImpl#cancelFocusAndMeteringAsync");
                                }
                                CameraGraph cameraGraphA = w10.f11932c.a();
                                this.f11946b = 1;
                                objX1 = cameraGraphA.X0(this);
                                if (objX1 == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                if (i10 != 1) {
                                    if (i10 == 2) {
                                        autoCloseable4 = this.f11945a;
                                        try {
                                            kotlin.q.b(obj);
                                            objS0 = obj;
                                            m10 = (p316te.M) objS0;
                                            p172kd.a.a(autoCloseable4, null);
                                            this.f11945a = null;
                                            this.f11946b = 3;
                                            if (m10.E(this) == coroutineSingletons) {
                                                return coroutineSingletons;
                                            }
                                            CameraGraph cameraGraphA2 = w10.f11932c.a();
                                            this.f11946b = 4;
                                            objX0 = cameraGraphA2.X0(this);
                                            if (objX0 == coroutineSingletons) {
                                                return coroutineSingletons;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            try {
                                                throw th;
                                            } catch (Throwable th3) {
                                                p172kd.a.a(autoCloseable4, th);
                                                throw th3;
                                            }
                                        }
                                    } else if (i10 == 3) {
                                        kotlin.q.b(obj);
                                        CameraGraph cameraGraphA3 = w10.f11932c.a();
                                        this.f11946b = 4;
                                        objX0 = cameraGraphA3.X0(this);
                                        if (objX0 == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                    } else {
                                        if (i10 != 4) {
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        kotlin.q.b(obj);
                                        objX0 = obj;
                                    }
                                    autoCloseable = (AutoCloseable) objX0;
                                    try {
                                        CameraGraph.b.f12460a.getClass();
                                        MeteringRectangle[] meteringRectangleArr = CameraGraph.b.f12461b;
                                        p316te.M mA = InterfaceC0571l.a((CameraGraph.e) autoCloseable, null, null, null, p174kotlin.collections.l.b(meteringRectangleArr), p174kotlin.collections.l.b(meteringRectangleArr), p174kotlin.collections.l.b(meteringRectangleArr), 7);
                                        p172kd.a.a(autoCloseable, null);
                                        return mA;
                                    } catch (Throwable th4) {
                                        try {
                                            throw th4;
                                        } catch (Throwable th5) {
                                            p172kd.a.a(autoCloseable, th4);
                                            throw th5;
                                        }
                                    }
                                }
                                kotlin.q.b(obj);
                                objX1 = obj;
                            }
                            objS0 = CameraGraph.e.S0(eVar, bool, bool, 0L, this, 56);
                            if (objS0 == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            autoCloseable4 = autoCloseable3;
                            m10 = (p316te.M) objS0;
                            p172kd.a.a(autoCloseable4, null);
                            this.f11945a = null;
                            this.f11946b = 3;
                            if (m10.E(this) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            CameraGraph cameraGraphA4 = w10.f11932c.a();
                            this.f11946b = 4;
                            objX0 = cameraGraphA4.X0(this);
                            if (objX0 == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            autoCloseable = (AutoCloseable) objX0;
                            CameraGraph.b.f12460a.getClass();
                            MeteringRectangle[] meteringRectangleArr2 = CameraGraph.b.f12461b;
                            p316te.M mA2 = InterfaceC0571l.a((CameraGraph.e) autoCloseable, null, null, null, p174kotlin.collections.l.b(meteringRectangleArr2), p174kotlin.collections.l.b(meteringRectangleArr2), p174kotlin.collections.l.b(meteringRectangleArr2), 7);
                            p172kd.a.a(autoCloseable, null);
                            return mA2;
                        } catch (Throwable th6) {
                            th = th6;
                            th = th;
                            autoCloseable4 = autoCloseable3;
                            throw th;
                        }
                        eVar = (CameraGraph.e) autoCloseable2;
                        bool = Boolean.TRUE;
                        this.f11945a = autoCloseable2;
                        this.f11946b = 2;
                        autoCloseable3 = autoCloseable2;
                    } catch (Throwable th7) {
                        th = th7;
                        autoCloseable3 = autoCloseable2;
                    }
                    autoCloseable2 = (AutoCloseable) objX1;
                } catch (CancellationException e10) {
                    String str2 = C1306c.f12063a;
                    if (androidx.camera.core.h0.e(3, "CXCP")) {
                        Log.d(C1306c.f12063a, "Cannot acquire the CameraGraph.Session", e10);
                    }
                    return W0.f11928m;
                }
            } catch (CancellationException e11) {
                String str3 = C1306c.f12063a;
                if (androidx.camera.core.h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "Cannot acquire the CameraGraph.Session", e11);
                }
                m10 = W0.f11928m;
            }
        }
    }

    /* JADX INFO: compiled from: UseCaseCameraRequestControl.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "Lte/M;", "Ljava/lang/Void;", "<anonymous>", "()Ljava/util/List;"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.impl.UseCaseCameraRequestControlImpl$issueSingleCaptureAsync$1$1", f = "UseCaseCameraRequestControl.kt", l = {530}, m = "invokeSuspend", v = 1)
    public static final class d extends p077ed.i implements Function1<p045cd.b<? super List<? extends p316te.M<? extends Void>>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f11948a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ List<androidx.camera.core.impl.i> f11950c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f11951d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f11952e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ int f11953f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(List<androidx.camera.core.impl.i> list, int i10, int i11, int i12, p045cd.b<? super d> bVar) {
            super(1, bVar);
            this.f11950c = list;
            this.f11951d = i10;
            this.f11952e = i11;
            this.f11953f = i12;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(p045cd.b<?> bVar) {
            return W0.this.new d(this.f11950c, this.f11951d, this.f11952e, this.f11953f, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super List<? extends p316te.M<? extends Void>>> bVar) {
            return ((d) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f11948a;
            if (i10 == 0) {
                kotlin.q.b(obj);
                String str = C1306c.f12063a;
                if (androidx.camera.core.h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "UseCaseCameraRequestControlImpl#issueSingleCaptureAsync");
                }
                a aVar = W0.f11927l;
                W0 w10 = W0.this;
                w10.getClass();
                List<androidx.camera.core.impl.i> list = this.f11950c;
                loop0: for (androidx.camera.core.impl.i iVar : list) {
                    if (!Collections.unmodifiableList(iVar.f13735a).isEmpty()) {
                        List listUnmodifiableList = Collections.unmodifiableList(iVar.f13735a);
                        Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "getSurfaces(...)");
                        Iterator it = listUnmodifiableList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (((Map) w10.f11932c.f311f.getValue()).get((O.K) it.next()) == null) {
                                }
                            }
                        }
                    }
                    W0.o(list.size(), "Capture request failed due to invalid surface");
                }
                b bVarP = W0.p(w10.f11940k);
                String str2 = C1306c.f12063a;
                if (androidx.camera.core.h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "UseCaseCameraRequestControl: Submitting still captures to capture pipeline");
                }
                r rVar = (r) w10.f11937h.getValue();
                E.N n10 = bVarP.f11944d;
                Intrinsics.c(n10);
                C1302a c1302aA = bVarP.f11941a.a();
                this.f11948a = 1;
                obj = rVar.a(this.f11950c, n10.f1348a, c1302aA, this.f11951d, this.f11952e, this.f11953f, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.q.b(obj);
            }
            return (List) obj;
        }
    }

    /* JADX INFO: compiled from: UseCaseCameraRequestControl.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/M;", "", "<anonymous>", "()Lte/M;"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.impl.UseCaseCameraRequestControlImpl$removeParametersAsync$1$1", f = "UseCaseCameraRequestControl.kt", l = {394}, m = "invokeSuspend", v = 1)
    public static final class e extends p077ed.i implements Function1<p045cd.b<? super p316te.M<? extends Unit>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f11954a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ UseCaseCameraRequestControl.Type f11956c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ List<CaptureRequest.Key<?>> f11957d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(UseCaseCameraRequestControl.Type type, List<? extends CaptureRequest.Key<?>> list, p045cd.b<? super e> bVar) {
            super(1, bVar);
            this.f11956c = type;
            this.f11957d = list;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(p045cd.b<?> bVar) {
            return W0.this.new e(this.f11956c, this.f11957d, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super p316te.M<? extends Unit>> bVar) {
            return ((e) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f11954a;
            if (i10 == 0) {
                kotlin.q.b(obj);
                String str = C1306c.f12063a;
                boolean zE = androidx.camera.core.h0.e(3, "CXCP");
                List<CaptureRequest.Key<?>> keys = this.f11957d;
                UseCaseCameraRequestControl.Type type = this.f11956c;
                if (zE) {
                    Log.d(C1306c.f12063a, "UseCaseCameraRequestControlImpl#removeParametersAsync: [" + type + "] keys = " + keys);
                }
                W0 w10 = W0.this;
                LinkedHashMap linkedHashMap = w10.f11940k;
                Object bVar = linkedHashMap.get(type);
                if (bVar == null) {
                    bVar = new b(null, null, null, null, 15, null);
                    linkedHashMap.put(type, bVar);
                }
                b bVar2 = (b) bVar;
                LinkedHashMap linkedHashMap2 = w10.f11940k;
                C1302a.C0161a c0161a = new C1302a.C0161a();
                c0161a.d(bVar2.f11941a.f12034a);
                Intrinsics.checkNotNullParameter(keys, "keys");
                Iterator<T> it = keys.iterator();
                while (it.hasNext()) {
                    c0161a.f12034a.Z(C1304b.a((CaptureRequest.Key) it.next()));
                }
                linkedHashMap2.put(type, b.a(bVar2, c0161a, p174kotlin.collections.I.q(bVar2.f11942b), CollectionsKt.k0(bVar2.f11943c)));
                b bVarP = W0.p(w10.f11940k);
                this.f11954a = 1;
                obj = w10.r(bVarP, null, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.q.b(obj);
            }
            return obj;
        }
    }

    /* JADX INFO: compiled from: UseCaseCameraRequestControl.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/M;", "", "<anonymous>", "()Lte/M;"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.impl.UseCaseCameraRequestControlImpl$setParametersAsync$1$1", f = "UseCaseCameraRequestControl.kt", l = {351}, m = "invokeSuspend", v = 1)
    public static final class f extends p077ed.i implements Function1<p045cd.b<? super p316te.M<? extends Unit>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f11958a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ UseCaseCameraRequestControl.Type f11960c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Map<CaptureRequest.Key<?>, Object> f11961d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Config.OptionPriority f11962e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(UseCaseCameraRequestControl.Type type, Map<CaptureRequest.Key<?>, ? extends Object> map, Config.OptionPriority optionPriority, p045cd.b<? super f> bVar) {
            super(1, bVar);
            this.f11960c = type;
            this.f11961d = map;
            this.f11962e = optionPriority;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(p045cd.b<?> bVar) {
            return W0.this.new f(this.f11960c, this.f11961d, this.f11962e, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super p316te.M<? extends Unit>> bVar) {
            return ((f) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f11958a;
            if (i10 == 0) {
                kotlin.q.b(obj);
                this.f11958a = 1;
                obj = W0.n(W0.this, this.f11960c, this.f11961d, this.f11962e, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.q.b(obj);
            }
            return obj;
        }
    }

    /* JADX INFO: compiled from: UseCaseCameraRequestControl.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/M;", "LE/O;", "<anonymous>", "()Lte/M;"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.impl.UseCaseCameraRequestControlImpl$setTorchOffAsync$1$1", f = "UseCaseCameraRequestControl.kt", l = {749}, m = "invokeSuspend", v = 1)
    public static final class g extends p077ed.i implements Function1<p045cd.b<? super p316te.M<? extends E.O>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f11963a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f11964b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f11966d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(int i10, p045cd.b<? super g> bVar) {
            super(1, bVar);
            this.f11966d = i10;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(p045cd.b<?> bVar) {
            return W0.this.new g(this.f11966d, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super p316te.M<? extends E.O>> bVar) {
            return ((g) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) throws Exception {
            int i10;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = this.f11964b;
            try {
                if (i11 == 0) {
                    kotlin.q.b(obj);
                    String str = C1306c.f12063a;
                    if (androidx.camera.core.h0.e(3, "CXCP")) {
                        Log.d(C1306c.f12063a, "UseCaseCameraRequestControlImpl#setTorchOffAsync");
                    }
                    W0 w10 = W0.this;
                    int i12 = this.f11966d;
                    CameraGraph cameraGraphA = w10.f11932c.a();
                    this.f11963a = i12;
                    this.f11964b = 1;
                    obj = cameraGraphA.X0(this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    i10 = i12;
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i10 = this.f11963a;
                    kotlin.q.b(obj);
                }
                AutoCloseable autoCloseable = (AutoCloseable) obj;
                try {
                    C3304t c3304tE = ((CameraGraph.e) autoCloseable).e(C0560a.a(i10));
                    p172kd.a.a(autoCloseable, null);
                    return c3304tE;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        p172kd.a.a(autoCloseable, th);
                        throw th2;
                    }
                }
            } catch (CancellationException e10) {
                String str2 = C1306c.f12063a;
                if (androidx.camera.core.h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "Cannot acquire the CameraGraph.Session", e10);
                }
                return W0.f11928m;
            }
        }
    }

    /* JADX INFO: compiled from: UseCaseCameraRequestControl.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/M;", "LE/O;", "<anonymous>", "()Lte/M;"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.impl.UseCaseCameraRequestControlImpl$setTorchOnAsync$1$1", f = "UseCaseCameraRequestControl.kt", l = {749}, m = "invokeSuspend", v = 1)
    public static final class h extends p077ed.i implements Function1<p045cd.b<? super p316te.M<? extends E.O>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f11967a;

        public h(p045cd.b<? super h> bVar) {
            super(1, bVar);
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(p045cd.b<?> bVar) {
            return W0.this.new h(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super p316te.M<? extends E.O>> bVar) {
            return ((h) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) throws Exception {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f11967a;
            try {
                if (i10 == 0) {
                    kotlin.q.b(obj);
                    String str = C1306c.f12063a;
                    if (androidx.camera.core.h0.e(3, "CXCP")) {
                        Log.d(C1306c.f12063a, "UseCaseCameraRequestControlImpl#setTorchOnAsync");
                    }
                    CameraGraph cameraGraphA = W0.this.f11932c.a();
                    this.f11967a = 1;
                    obj = cameraGraphA.X0(this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.q.b(obj);
                }
                AutoCloseable autoCloseable = (AutoCloseable) obj;
                try {
                    C3304t c3304tC = ((CameraGraph.e) autoCloseable).c();
                    p172kd.a.a(autoCloseable, null);
                    return c3304tC;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        p172kd.a.a(autoCloseable, th);
                        throw th2;
                    }
                }
            } catch (CancellationException e10) {
                String str2 = C1306c.f12063a;
                if (androidx.camera.core.h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "Cannot acquire the CameraGraph.Session", e10);
                }
                return W0.f11928m;
            }
        }
    }

    /* JADX INFO: compiled from: UseCaseCameraRequestControl.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/M;", "LE/O;", "<anonymous>", "()Lte/M;"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.impl.UseCaseCameraRequestControlImpl$startFocusAndMeteringAsync$1$1", f = "UseCaseCameraRequestControl.kt", l = {749, 475}, m = "invokeSuspend", v = 1)
    public static final class i extends p077ed.i implements Function1<p045cd.b<? super p316te.M<? extends E.O>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f11969a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List f11970b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public List f11971c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public E.G f11972d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public E.G f11973e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public E.G f11974f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public C0560a f11975g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f11976h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f11977i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ List<MeteringRectangle> f11979k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final /* synthetic */ List<MeteringRectangle> f11980l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final /* synthetic */ List<MeteringRectangle> f11981m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final /* synthetic */ E.G f11982n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final /* synthetic */ E.G f11983o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final /* synthetic */ E.G f11984p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final /* synthetic */ C0560a f11985q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final /* synthetic */ long f11986r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(List<MeteringRectangle> list, List<MeteringRectangle> list2, List<MeteringRectangle> list3, E.G g10, E.G g11, E.G g12, C0560a c0560a, long j10, p045cd.b<? super i> bVar) {
            super(1, bVar);
            this.f11979k = list;
            this.f11980l = list2;
            this.f11981m = list3;
            this.f11982n = g10;
            this.f11983o = g11;
            this.f11984p = g12;
            this.f11985q = c0560a;
            this.f11986r = j10;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(p045cd.b<?> bVar) {
            return W0.this.new i(this.f11979k, this.f11980l, this.f11981m, this.f11982n, this.f11983o, this.f11984p, this.f11985q, this.f11986r, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super p316te.M<? extends E.O>> bVar) {
            return ((i) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        /* JADX WARN: Code duplicated, block: B:52:0x0109  */
        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) throws Exception {
            String str;
            List<MeteringRectangle> list;
            List<MeteringRectangle> list2;
            E.G g10;
            C0560a c0560a;
            long j10;
            Object objX0;
            List<MeteringRectangle> list3;
            E.G g11;
            E.G g12;
            AutoCloseable autoCloseable;
            AutoCloseable autoCloseable2;
            Throwable th;
            AutoCloseable autoCloseable3;
            CameraGraph.e eVar;
            List<MeteringRectangle> list4;
            List<MeteringRectangle> list5;
            Object objC1;
            AutoCloseable autoCloseable4;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f11977i;
            try {
                try {
                    try {
                        try {
                            if (i10 == 0) {
                                kotlin.q.b(obj);
                                String str2 = C1306c.f12063a;
                                if (androidx.camera.core.h0.e(3, "CXCP")) {
                                    Log.d(C1306c.f12063a, "UseCaseCameraRequestControlImpl#startFocusAndMeteringAsync");
                                }
                                W0 w10 = W0.this;
                                list = this.f11979k;
                                List<MeteringRectangle> list6 = this.f11980l;
                                list2 = this.f11981m;
                                E.G g13 = this.f11982n;
                                g10 = this.f11983o;
                                E.G g14 = this.f11984p;
                                c0560a = this.f11985q;
                                j10 = this.f11986r;
                                CameraGraph cameraGraphA = w10.f11932c.a();
                                this.f11969a = list;
                                this.f11970b = list6;
                                this.f11971c = list2;
                                this.f11972d = g13;
                                this.f11973e = g10;
                                this.f11974f = g14;
                                this.f11975g = c0560a;
                                this.f11976h = j10;
                                this.f11977i = 1;
                                objX0 = cameraGraphA.X0(this);
                                if (objX0 == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                                list3 = list6;
                                g11 = g13;
                                g12 = g14;
                            } else {
                                if (i10 != 1) {
                                    if (i10 != 2) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    autoCloseable3 = (AutoCloseable) this.f11969a;
                                    try {
                                        kotlin.q.b(obj);
                                        autoCloseable4 = autoCloseable3;
                                        str = "CXCP";
                                        objC1 = obj;
                                        try {
                                            p316te.M m10 = (p316te.M) objC1;
                                            p172kd.a.a(autoCloseable4, null);
                                            return m10;
                                        } catch (Throwable th2) {
                                            autoCloseable3 = autoCloseable4;
                                            th = th2;
                                            try {
                                                throw th;
                                            } catch (Throwable th3) {
                                                p172kd.a.a(autoCloseable3, th);
                                                throw th3;
                                            }
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        str = "CXCP";
                                        throw th;
                                    }
                                }
                                long j11 = this.f11976h;
                                C0560a c0560a2 = this.f11975g;
                                E.G g15 = this.f11974f;
                                E.G g16 = this.f11973e;
                                E.G g17 = this.f11972d;
                                List<MeteringRectangle> list7 = this.f11971c;
                                List<MeteringRectangle> list8 = this.f11970b;
                                List<MeteringRectangle> list9 = (List) this.f11969a;
                                kotlin.q.b(obj);
                                j10 = j11;
                                list3 = list8;
                                list = list9;
                                c0560a = c0560a2;
                                objX0 = obj;
                                g12 = g15;
                                g11 = g17;
                                g10 = g16;
                                list2 = list7;
                            }
                            objC1 = eVar.c1((6719 & 8) != 0 ? null : list4, (6719 & 16) != 0 ? null : list3, (6719 & 32) != 0 ? null : list5, g11, g10, g12, (6719 & 512) != 0 ? null : c0560a, (6719 & 1024) != 0 ? null : null, null, 60, j10, j10, this);
                            if (objC1 == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            autoCloseable4 = autoCloseable2;
                            p316te.M m11 = (p316te.M) objC1;
                            p172kd.a.a(autoCloseable4, null);
                            return m11;
                        } catch (Throwable th5) {
                            th = th5;
                            th = th;
                            autoCloseable3 = autoCloseable2;
                            throw th;
                        }
                        eVar = (CameraGraph.e) autoCloseable;
                        this.f11969a = autoCloseable;
                        this.f11970b = null;
                        this.f11971c = null;
                        this.f11972d = null;
                        this.f11973e = null;
                        this.f11974f = null;
                        this.f11975g = null;
                        this.f11977i = 2;
                        list4 = list;
                        list5 = list2;
                        autoCloseable2 = autoCloseable;
                        str = "CXCP";
                    } catch (Throwable th6) {
                        th = th6;
                        autoCloseable2 = autoCloseable;
                        str = "CXCP";
                    }
                    autoCloseable = (AutoCloseable) objX0;
                } catch (CancellationException e10) {
                    e = e10;
                    str = "CXCP";
                    String str3 = C1306c.f12063a;
                    if (androidx.camera.core.h0.e(3, str)) {
                        Log.d(C1306c.f12063a, "Cannot acquire the CameraGraph.Session", e);
                    }
                    return W0.f11928m;
                }
            } catch (CancellationException e11) {
                e = e11;
                String str4 = C1306c.f12063a;
                if (androidx.camera.core.h0.e(3, str)) {
                    Log.d(C1306c.f12063a, "Cannot acquire the CameraGraph.Session", e);
                }
                return W0.f11928m;
            }
        }
    }

    /* JADX INFO: compiled from: UseCaseCameraRequestControl.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.impl.UseCaseCameraRequestControlImpl$submitParameters$1", f = "UseCaseCameraRequestControl.kt", l = {365, 365}, m = "invokeSuspend", v = 1)
    public static final class j extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f11987a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ UseCaseCameraRequestControl.Type f11989c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Map<CaptureRequest.Key<?>, Object> f11990d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Config.OptionPriority f11991e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(UseCaseCameraRequestControl.Type type, Map<CaptureRequest.Key<?>, ? extends Object> map, Config.OptionPriority optionPriority, p045cd.b<? super j> bVar) {
            super(2, bVar);
            this.f11989c = type;
            this.f11990d = map;
            this.f11991e = optionPriority;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return W0.this.new j(this.f11989c, this.f11990d, this.f11991e, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
            return ((j) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f11987a;
            if (i10 != 0) {
                if (i10 == 1) {
                    kotlin.q.b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.q.b(obj);
                }
                return Unit.f31176a;
            }
            kotlin.q.b(obj);
            this.f11987a = 1;
            obj = W0.n(W0.this, this.f11989c, this.f11990d, this.f11991e, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            this.f11987a = 2;
            if (((p316te.M) obj).E(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: UseCaseCameraRequestControl.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/M;", "LE/O;", "<anonymous>", "()Lte/M;"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.impl.UseCaseCameraRequestControlImpl$update3aRegions$1$1", f = "UseCaseCameraRequestControl.kt", l = {749}, m = "invokeSuspend", v = 1)
    public static final class k extends p077ed.i implements Function1<p045cd.b<? super p316te.M<? extends E.O>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public List f11992a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List f11993b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public List f11994c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f11995d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ List<MeteringRectangle> f11997f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ List<MeteringRectangle> f11998g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ List<MeteringRectangle> f11999h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(List<MeteringRectangle> list, List<MeteringRectangle> list2, List<MeteringRectangle> list3, p045cd.b<? super k> bVar) {
            super(1, bVar);
            this.f11997f = list;
            this.f11998g = list2;
            this.f11999h = list3;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(p045cd.b<?> bVar) {
            return W0.this.new k(this.f11997f, this.f11998g, this.f11999h, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super p316te.M<? extends E.O>> bVar) {
            return ((k) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) throws Exception {
            List<MeteringRectangle> listB;
            List<MeteringRectangle> listB2;
            List<MeteringRectangle> listB3;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f11995d;
            try {
                if (i10 == 0) {
                    kotlin.q.b(obj);
                    String str = C1306c.f12063a;
                    if (androidx.camera.core.h0.e(3, "CXCP")) {
                        Log.d(C1306c.f12063a, "UseCaseCameraRequestControlImpl#update3aRegions");
                    }
                    W0 w10 = W0.this;
                    List<MeteringRectangle> list = this.f11997f;
                    List<MeteringRectangle> list2 = this.f11998g;
                    List<MeteringRectangle> list3 = this.f11999h;
                    CameraGraph cameraGraphA = w10.f11932c.a();
                    this.f11992a = list;
                    this.f11993b = list2;
                    this.f11994c = list3;
                    this.f11995d = 1;
                    obj = cameraGraphA.X0(this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    listB = list;
                    listB2 = list2;
                    listB3 = list3;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    listB3 = this.f11994c;
                    listB2 = this.f11993b;
                    listB = this.f11992a;
                    kotlin.q.b(obj);
                }
                AutoCloseable autoCloseable = (AutoCloseable) obj;
                try {
                    CameraGraph.e eVar = (CameraGraph.e) autoCloseable;
                    if (listB == null) {
                        CameraGraph.b.f12460a.getClass();
                        listB = p174kotlin.collections.l.b(CameraGraph.b.f12461b);
                    }
                    List<MeteringRectangle> list4 = listB;
                    if (listB2 == null) {
                        CameraGraph.b.f12460a.getClass();
                        listB2 = p174kotlin.collections.l.b(CameraGraph.b.f12461b);
                    }
                    List<MeteringRectangle> list5 = listB2;
                    if (listB3 == null) {
                        CameraGraph.b.f12460a.getClass();
                        listB3 = p174kotlin.collections.l.b(CameraGraph.b.f12461b);
                    }
                    p316te.M mA = InterfaceC0571l.a(eVar, null, null, null, list4, list5, listB3, 7);
                    p172kd.a.a(autoCloseable, null);
                    return mA;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        p172kd.a.a(autoCloseable, th);
                        throw th2;
                    }
                }
            } catch (CancellationException e10) {
                String str2 = C1306c.f12063a;
                if (androidx.camera.core.h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "Cannot acquire the CameraGraph.Session", e10);
                }
                return W0.f11928m;
            }
        }
    }

    /* JADX INFO: compiled from: UseCaseCameraRequestControl.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/M;", "", "<anonymous>", "()Lte/M;"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.impl.UseCaseCameraRequestControlImpl$updateCamera2ConfigAsync$1$1", f = "UseCaseCameraRequestControl.kt", l = {441}, m = "invokeSuspend", v = 1)
    public static final class l extends p077ed.i implements Function1<p045cd.b<? super p316te.M<? extends Unit>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12000a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Config f12002c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Map<String, Object> f12003d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(Config config, Map<String, ? extends Object> map, p045cd.b<? super l> bVar) {
            super(1, bVar);
            this.f12002c = config;
            this.f12003d = map;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(p045cd.b<?> bVar) {
            return W0.this.new l(this.f12002c, this.f12003d, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super p316te.M<? extends Unit>> bVar) {
            return ((l) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f12000a;
            if (i10 == 0) {
                kotlin.q.b(obj);
                String str = C1306c.f12063a;
                if (androidx.camera.core.h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "UseCaseCameraRequestControlImpl#updateCamera2ConfigAsync");
                }
                W0 w10 = W0.this;
                LinkedHashMap linkedHashMap = w10.f11940k;
                UseCaseCameraRequestControl.Type type = UseCaseCameraRequestControl.Type.CAMERA2_CAMERA_CONTROL;
                W0.f11927l.getClass();
                C1302a.C0161a c0161a = new C1302a.C0161a();
                c0161a.d(this.f12002c);
                linkedHashMap.put(type, new b(c0161a, p174kotlin.collections.I.q(this.f12003d), null, null, 12, null));
                b bVarP = W0.p(w10.f11940k);
                this.f12000a = 1;
                obj = w10.r(bVarP, null, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.q.b(obj);
            }
            return obj;
        }
    }

    static {
        E.O.a.f1351b.getClass();
        f11928m = C3279g.a(new E.O(E.O.a.f1355f, null, 2, null));
        C3304t c3304tB = C3279g.b();
        c3304tB.b(null);
        f11929n = c3304tB;
    }

    public W0(@NotNull Yc.a<r> capturePipelineProvider, @NotNull Yc.a<b1> useCaseCameraStateProvider, @NotNull B.y useCaseGraphContext, @NotNull Yc.a<k1> useCaseSurfaceManagerProvider, @NotNull m1 threads, @Nullable androidx.camera.core.B b10) {
        Intrinsics.checkNotNullParameter(capturePipelineProvider, "capturePipelineProvider");
        Intrinsics.checkNotNullParameter(useCaseCameraStateProvider, "useCaseCameraStateProvider");
        Intrinsics.checkNotNullParameter(useCaseGraphContext, "useCaseGraphContext");
        Intrinsics.checkNotNullParameter(useCaseSurfaceManagerProvider, "useCaseSurfaceManagerProvider");
        Intrinsics.checkNotNullParameter(threads, "threads");
        this.f11930a = capturePipelineProvider;
        this.f11931b = useCaseCameraStateProvider;
        this.f11932c = useCaseGraphContext;
        this.f11933d = useCaseSurfaceManagerProvider;
        this.f11934e = threads;
        this.f11935f = b10;
        String str = C1306c.f12063a;
        if (androidx.camera.core.h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "Configured " + this);
        }
        this.f11937h = kotlin.m.b(new C0521f(this, 8));
        this.f11938i = kotlin.m.b(new Ie.V(this, 6));
        this.f11939j = kotlin.m.b(new C0520e(this, 11));
        this.f11940k = new LinkedHashMap();
    }

    public /* synthetic */ W0(Yc.a aVar, Yc.a aVar2, B.y yVar, Yc.a aVar3, m1 m1Var, androidx.camera.core.B b10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, aVar2, yVar, aVar3, m1Var, (i10 & 32) != 0 ? null : b10);
    }

    public static final Object n(W0 w10, UseCaseCameraRequestControl.Type type, Map values, Config.OptionPriority priority, p077ed.i iVar) {
        w10.getClass();
        String str = C1306c.f12063a;
        if (androidx.camera.core.h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "UseCaseCameraRequestControlImpl#setParametersAsync: [" + type + "] values = " + values + ", optionPriority = " + priority);
        }
        LinkedHashMap linkedHashMap = w10.f11940k;
        Object bVar = linkedHashMap.get(type);
        if (bVar == null) {
            bVar = new b(null, null, null, null, 15, null);
            linkedHashMap.put(type, bVar);
        }
        b bVar2 = (b) bVar;
        C1302a.C0161a c0161a = new C1302a.C0161a();
        c0161a.d(bVar2.f11941a.f12034a);
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(priority, "priority");
        for (Map.Entry entry : values.entrySet()) {
            CaptureRequest.Key key = (CaptureRequest.Key) entry.getKey();
            c0161a.f12034a.Y(C1304b.a(key), priority, entry.getValue());
        }
        linkedHashMap.put(type, b.a(bVar2, c0161a, p174kotlin.collections.I.q(bVar2.f11942b), CollectionsKt.k0(bVar2.f11943c)));
        return w10.r(p(linkedHashMap), null, iVar);
    }

    public static ArrayList o(int i10, String str) {
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            C3304t c3304tB = C3279g.b();
            c3304tB.S(new androidx.camera.core.V(2, str, null));
            arrayList.add(c3304tB);
        }
        return arrayList;
    }

    public static b p(LinkedHashMap linkedHashMap) {
        C1302a.C0161a c0161a = null;
        b bVar = new b(c0161a, null, null, E.N.a(1), 7, null);
        Iterator<UseCaseCameraRequestControl.Type> it = UseCaseCameraRequestControl.Type.getEntries().iterator();
        while (it.hasNext()) {
            b bVar2 = (b) linkedHashMap.get(it.next());
            if (bVar2 != null) {
                bVar.f11941a.d(bVar2.f11941a.f12034a);
                bVar.f11942b.putAll(bVar2.f11942b);
                bVar.f11943c.addAll(bVar2.f11943c);
                E.N n10 = bVar2.f11944d;
                if (n10 != null) {
                    bVar.f11944d = E.N.a(n10.f1348a);
                }
            }
        }
        return bVar;
    }

    @Override // androidx.camera.camera2.impl.UseCaseCameraRequestControl
    @NotNull
    public final p316te.M<E.O> a() {
        C3304t c3304tQ = this.f11936g ? null : q(new h(null));
        return c3304tQ == null ? f11928m : c3304tQ;
    }

    @Override // androidx.camera.camera2.impl.UseCaseCameraRequestControl
    @NotNull
    public final p316te.M<E.O> b(@Nullable List<MeteringRectangle> list, @Nullable List<MeteringRectangle> list2, @Nullable List<MeteringRectangle> list3) {
        C3304t c3304tQ = !this.f11936g ? q(new k(list, list2, list3, null)) : null;
        return c3304tQ == null ? f11928m : c3304tQ;
    }

    @Override // androidx.camera.camera2.impl.UseCaseCameraRequestControl
    @NotNull
    public final p316te.M c(@NotNull Collection runningUseCases, boolean z10) {
        Intrinsics.checkNotNullParameter(runningUseCases, "runningUseCases");
        C3304t c3304tQ = this.f11936g ? null : q(new a1(runningUseCases, z10, this, null));
        return c3304tQ == null ? f11929n : c3304tQ;
    }

    @Override // androidx.camera.camera2.impl.UseCaseCameraRequestControl
    public final void close() {
        this.f11936g = true;
        String str = C1306c.f12063a;
        if (androidx.camera.core.h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "UseCaseCameraRequestControl: closed");
        }
        b1 b1Var = (b1) this.f11939j.getValue();
        synchronized (b1Var.f12045c) {
            try {
                if (b1Var.f12049g) {
                    b1Var.f12049g = false;
                    C3304t c3304t = b1Var.f12046d;
                    if (c3304t != null) {
                        c3304t.S(new CancellationException("UseCaseCameraState closed"));
                    }
                    b1Var.f12046d = null;
                }
                while (!b1Var.f12048f.isEmpty()) {
                    b1Var.f12048f.removeFirst().f12062b.S(new CancellationException("UseCaseCameraState closed"));
                    b1Var.f12059q.a();
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.camera2.impl.UseCaseCameraRequestControl
    @NotNull
    public final p316te.M<Unit> d(@NotNull Map<CaptureRequest.Key<?>, ? extends Object> values, @NotNull UseCaseCameraRequestControl.Type type, @NotNull Config.OptionPriority optionPriority) {
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(optionPriority, "optionPriority");
        C3304t c3304tQ = !this.f11936g ? q(new f(type, values, optionPriority, null)) : null;
        return c3304tQ == null ? f11929n : c3304tQ;
    }

    @Override // androidx.camera.camera2.impl.UseCaseCameraRequestControl
    @NotNull
    public final p316te.M<Unit> e(@NotNull List<? extends CaptureRequest.Key<?>> keys, @NotNull UseCaseCameraRequestControl.Type type) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        Intrinsics.checkNotNullParameter(type, "type");
        C3304t c3304tQ = this.f11936g ? null : q(new e(type, keys, null));
        return c3304tQ == null ? f11929n : c3304tQ;
    }

    @Override // androidx.camera.camera2.impl.UseCaseCameraRequestControl
    @NotNull
    public final p316te.M<E.O> f(int i10) {
        C3304t c3304tQ = this.f11936g ? null : q(new g(i10, null));
        return c3304tQ == null ? f11928m : c3304tQ;
    }

    @Override // androidx.camera.camera2.impl.UseCaseCameraRequestControl
    @NotNull
    public final p316te.M<E.O> g(@Nullable List<MeteringRectangle> list, @Nullable List<MeteringRectangle> list2, @Nullable List<MeteringRectangle> list3, @Nullable E.G g10, @Nullable E.G g11, @Nullable E.G g12, @Nullable C0560a c0560a, long j10) {
        C3304t c3304tQ = !this.f11936g ? q(new i(list, list2, list3, g10, g11, g12, c0560a, j10, null)) : null;
        return c3304tQ == null ? f11928m : c3304tQ;
    }

    @Override // androidx.camera.camera2.impl.UseCaseCameraRequestControl
    @NotNull
    public final List<p316te.M<Void>> h(@NotNull List<androidx.camera.core.impl.i> captureSequence, int i10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(captureSequence, "captureSequence");
        ArrayList arrayList = null;
        if (!this.f11936g) {
            int size = captureSequence.size();
            d dVar = new d(captureSequence, i10, i11, i12, null);
            m1 m1Var = this.f11934e;
            Intrinsics.checkNotNullParameter(m1Var, "<this>");
            CoroutineStart coroutineStart = Intrinsics.a(m1Var.f12273d.get(), Boolean.TRUE) ? CoroutineStart.UNDISPATCHED : CoroutineStart.DEFAULT;
            ArrayList arrayList2 = new ArrayList(size);
            for (int i13 = 0; i13 < size; i13++) {
                arrayList2.add(C3279g.b());
            }
            C3279g.e(m1Var.f12275f, null, coroutineStart, new Y0(dVar, arrayList2, null), 1);
            arrayList = arrayList2;
        }
        return arrayList == null ? o(captureSequence.size(), "Capture request is cancelled on closed CameraGraph") : arrayList;
    }

    @Override // androidx.camera.camera2.impl.UseCaseCameraRequestControl
    @NotNull
    public final p316te.M<Unit> j(@NotNull Map<CaptureRequest.Key<?>, ? extends Object> values, @NotNull UseCaseCameraRequestControl.Type type, @NotNull Config.OptionPriority optionPriority) {
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(optionPriority, "optionPriority");
        if (this.f11936g) {
            return f11929n;
        }
        if (Intrinsics.a(this.f11934e.f12273d.get(), Boolean.TRUE)) {
            return C3279g.d(this.f11934e.f12275f, null, CoroutineStart.UNDISPATCHED, new j(type, values, optionPriority, null), 1);
        }
        throw new IllegalStateException(("Thread check failed: This method must be called from the UseCaseThreads sequential scope. Current thread: " + Thread.currentThread().getName()).toString());
    }

    @Override // androidx.camera.camera2.impl.UseCaseCameraRequestControl
    @NotNull
    public final p316te.M<E.O> k() {
        C3304t c3304tQ = this.f11936g ? null : q(new c(null));
        return c3304tQ == null ? f11928m : c3304tQ;
    }

    @Override // androidx.camera.camera2.impl.UseCaseCameraRequestControl
    @NotNull
    public final p316te.M<Unit> l(@NotNull Config config, @NotNull Map<String, ? extends Object> tags) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(tags, "tags");
        C3304t c3304tQ = this.f11936g ? null : q(new l(config, tags, null));
        return c3304tQ == null ? f11929n : c3304tQ;
    }

    @Override // androidx.camera.camera2.impl.UseCaseCameraRequestControl
    @Nullable
    public final Object m(@NotNull p077ed.i iVar) {
        k1 k1Var = (k1) this.f11938i.getValue();
        k1Var.getClass();
        return k1.e(k1Var, iVar);
    }

    public final C3304t q(Function1 function1) {
        m1 m1Var = this.f11934e;
        Intrinsics.checkNotNullParameter(m1Var, "<this>");
        CoroutineStart coroutineStart = Intrinsics.a(m1Var.f12273d.get(), Boolean.TRUE) ? CoroutineStart.UNDISPATCHED : CoroutineStart.DEFAULT;
        C3304t c3304tB = C3279g.b();
        C3279g.e(m1Var.f12275f, null, coroutineStart, new X0(function1, c3304tB, null), 1);
        return c3304tB;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:38:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object r(b bVar, Set set, p077ed.c cVar) {
        Z0 z10;
        p316te.M m10;
        int i10;
        if (cVar instanceof Z0) {
            z10 = (Z0) cVar;
            int i11 = z10.f12026c;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                z10.f12026c = i11 - Integer.MIN_VALUE;
            } else {
                z10 = new Z0(this, cVar);
            }
        } else {
            z10 = new Z0(this, cVar);
        }
        Z0 z11 = z10;
        Object objC = z11.f12024a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = z11.f12026c;
        if (i12 == 0) {
            kotlin.q.b(objC);
            m10 = null;
            if (!this.f11936g) {
                androidx.camera.core.B b10 = this.f11935f;
                if (b10 != null) {
                    androidx.camera.core.impl.d dVar = D.d.f1120a;
                    Intrinsics.checkNotNullParameter(b10, "<this>");
                    D.c cVar2 = (D.c) b10.f13428P.e(D.d.f1120a, null);
                    if (cVar2 != null) {
                        D.d.a(cVar2, p174kotlin.collections.I.o(C1304b.b(bVar.f11941a.a())));
                    }
                }
                r rVar = (r) this.f11937h.getValue();
                E.N n10 = bVar.f11944d;
                Intrinsics.c(n10);
                if (n10.f1348a != -1) {
                    E.N n11 = bVar.f11944d;
                    Intrinsics.c(n11);
                    i10 = n11.f1348a;
                } else {
                    i10 = 1;
                }
                rVar.c(i10);
                b1 b1Var = (b1) this.f11939j.getValue();
                LinkedHashMap linkedHashMapB = C1304b.b(bVar.f11941a.a());
                androidx.camera.camera2.pipe.q.a<O.q0> aVar = O0.f11862a;
                O.b0 b0VarA = O.b0.a();
                for (Map.Entry<String, Object> entry : bVar.f11942b.entrySet()) {
                    b0VarA.f5405a.put(entry.getKey(), entry.getValue());
                }
                Intrinsics.checkNotNullExpressionValue(b0VarA, "also(...)");
                Map mapD = p174kotlin.collections.H.d(new Pair(aVar, b0VarA));
                E.N n12 = bVar.f11944d;
                Set<androidx.camera.camera2.pipe.t.a> set2 = bVar.f11943c;
                z11.f12026c = 1;
                objC = b1Var.c(linkedHashMapB, mapD, set, n12, set2, z11);
                if (objC == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            if (m10 == null) {
                return f11929n;
            }
            return m10;
        }
        if (i12 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.q.b(objC);
        m10 = (p316te.M) objC;
        if (m10 == null) {
            return f11929n;
        }
        return m10;
    }
}
