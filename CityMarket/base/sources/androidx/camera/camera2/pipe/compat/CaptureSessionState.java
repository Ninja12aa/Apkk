package androidx.camera.camera2.pipe.compat;

import E.C0573n;
import E.C0575p;
import E.C0577s;
import G.C0628f;
import android.os.Trace;
import android.util.Log;
import android.view.Surface;
import androidx.camera.camera2.pipe.CameraGraph;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;

/* JADX INFO: compiled from: CaptureSessionState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u0003\u001a\u001b\u001cBa\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Landroidx/camera/camera2/pipe/compat/CaptureSessionState;", "Landroidx/camera/camera2/pipe/compat/C0$a;", "LH/l;", "graphListener", "Landroidx/camera/camera2/pipe/compat/R0;", "captureSessionFactory", "Landroidx/camera/camera2/pipe/compat/f0;", "captureSequenceProcessorFactory", "LE/s;", "cameraSurfaceManager", "LG/z;", "timeSource", "Landroidx/camera/camera2/pipe/CameraGraph$c;", "cameraGraphFlags", "Landroidx/camera/camera2/pipe/compat/W0;", "concurrentSessionSequencer", "Landroidx/camera/camera2/pipe/v;", "streamGraph", "LE/S;", "strictMode", "LG/y;", "threads", "Lte/G;", "scope", "<init>", "(LH/l;Landroidx/camera/camera2/pipe/compat/R0;Landroidx/camera/camera2/pipe/compat/f0;LE/s;LG/z;Landroidx/camera/camera2/pipe/CameraGraph$c;Landroidx/camera/camera2/pipe/compat/W0;Landroidx/camera/camera2/pipe/v;LE/S;LG/y;Lte/G;)V", "State", "b", "a", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CaptureSessionState implements C0.a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final /* synthetic */ int f12501A = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final H.l f12502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final R0 f12503b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final InterfaceC1369f0 f12504c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final C0577s f12505d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final G.z f12506e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final CameraGraph.c f12507f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.v f12508g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final G.y f12509h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final p316te.G f12510i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f12511j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final Object f12512k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final p300se.e<Boolean> f12513l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Map<E.Q, Surface> f12514m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Map<E.H, Surface> f12515n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public G.A f12516o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public final SessionSequencer f12517p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public E0 f12518q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public b f12519r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public Map<E.Q, ? extends InterfaceC1370f1> f12520s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    public LinkedHashMap f12521t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    public State f12522u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NotNull
    public final CountDownLatch f12523v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f12524w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NotNull
    public final CountDownLatch f12525x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    public Object f12526y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f12527z;

    /* JADX INFO: compiled from: CaptureSessionState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Landroidx/camera/camera2/pipe/compat/CaptureSessionState$State;", "", "<init>", "(Ljava/lang/String;I)V", "PENDING", "CREATING", "CREATED", "CLOSING", "CLOSED", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum State {
        PENDING,
        CREATING,
        CREATED,
        CLOSING,
        CLOSED;

        private static final /* synthetic */ p092fd.a $ENTRIES = p092fd.b.a(values());

        @NotNull
        public static p092fd.a<State> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: CaptureSessionState.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Landroidx/camera/camera2/pipe/compat/CaptureSessionState$a;", "", "<init>", "()V", "", "CAPTURE_SESSION_TIMEOUT_MS", "J", "ABORT_CAPTURES_TIMEOUT_MS", "CLOSE_SESSION_TIMEOUT_MS", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: CaptureSessionState.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/camera/camera2/pipe/compat/CaptureSessionState$b;", "", "Landroidx/camera/camera2/pipe/compat/C0;", "session", "LH/q;", "processor", "Landroidx/camera/camera2/pipe/compat/d0;", "captureSequenceProcessor", "<init>", "(Landroidx/camera/camera2/pipe/compat/C0;LH/q;Landroidx/camera/camera2/pipe/compat/d0;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final C0 f12528a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final H.q f12529b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final C1363d0 f12530c;

        public b(@NotNull C0 session, @NotNull H.q processor, @Nullable C1363d0 c1363d0) {
            Intrinsics.checkNotNullParameter(session, "session");
            Intrinsics.checkNotNullParameter(processor, "processor");
            this.f12528a = session;
            this.f12529b = processor;
            this.f12530c = c1363d0;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.a(this.f12528a, bVar.f12528a) && Intrinsics.a(this.f12529b, bVar.f12529b) && Intrinsics.a(this.f12530c, bVar.f12530c);
        }

        public final int hashCode() {
            int iHashCode = (this.f12529b.hashCode() + (this.f12528a.hashCode() * 31)) * 31;
            C1363d0 c1363d0 = this.f12530c;
            return iHashCode + (c1363d0 == null ? 0 : c1363d0.hashCode());
        }

        @NotNull
        public final String toString() {
            return "ConfiguredCameraCaptureSession(session=" + this.f12528a + ", processor=" + this.f12529b + ", captureSequenceProcessor=" + this.f12530c + ')';
        }
    }

    /* JADX INFO: compiled from: CaptureSessionState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.pipe.compat.CaptureSessionState$configureSurfaceMap$1$1", f = "CaptureSessionState.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class c extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {
        public c(p045cd.b<? super c> bVar) {
            super(2, bVar);
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return CaptureSessionState.this.new c(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
            return ((c) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.q.b(obj);
            int i10 = CaptureSessionState.f12501A;
            CaptureSessionState.this.p(true);
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: CaptureSessionState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.pipe.compat.CaptureSessionState$configureSurfaceMap$1$2", f = "CaptureSessionState.kt", l = {156}, m = "invokeSuspend", v = 1)
    public static final class d extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12532a;

        public d(p045cd.b<? super d> bVar) {
            super(2, bVar);
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return CaptureSessionState.this.new d(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
            return ((d) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f12532a;
            if (i10 == 0) {
                kotlin.q.b(obj);
                this.f12532a = 1;
                if (CaptureSessionState.l(CaptureSessionState.this, this) == coroutineSingletons) {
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

    /* JADX INFO: compiled from: CaptureSessionState.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @p077ed.e(c = "androidx.camera.camera2.pipe.compat.CaptureSessionState$disconnect$12", f = "CaptureSessionState.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class e extends p077ed.i implements Function1<p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ b f12535b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(b bVar, p045cd.b<? super e> bVar2) {
            super(1, bVar2);
            this.f12535b = bVar;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(p045cd.b<?> bVar) {
            return CaptureSessionState.this.new e(this.f12535b, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super Unit> bVar) {
            return ((e) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.q.b(obj);
            C0628f c0628f = C0628f.f2334a;
            StringBuilder sb2 = new StringBuilder();
            CaptureSessionState captureSessionState = CaptureSessionState.this;
            sb2.append(captureSessionState);
            sb2.append(" CameraCaptureSessionWrapper#close");
            String string = sb2.toString();
            b bVar = this.f12535b;
            try {
                Trace.beginSection(string);
                G.i.f2339a.getClass();
                if (G.i.f2340b) {
                    Log.d("CXCP", "Closing capture session for " + captureSessionState);
                }
                bVar.f12528a.close();
                Unit unit = Unit.f31176a;
                return Unit.f31176a;
            } finally {
                Trace.endSection();
            }
        }
    }

    /* JADX INFO: compiled from: CaptureSessionState.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @p077ed.e(c = "androidx.camera.camera2.pipe.compat.CaptureSessionState$disconnect$3", f = "CaptureSessionState.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class f extends p077ed.i implements Function1<p045cd.b<? super Unit>, Object> {
        public f(p045cd.b<? super f> bVar) {
            super(1, bVar);
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(p045cd.b<?> bVar) {
            return CaptureSessionState.this.new f(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super Unit> bVar) {
            return ((f) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) throws InterruptedException {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.q.b(obj);
            CaptureSessionState.this.f12525x.await();
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: CaptureSessionState.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @p077ed.e(c = "androidx.camera.camera2.pipe.compat.CaptureSessionState$disconnect$9", f = "CaptureSessionState.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class g extends p077ed.i implements Function1<p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ H.q f12538b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(H.q qVar, p045cd.b<? super g> bVar) {
            super(1, bVar);
            this.f12538b = qVar;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(p045cd.b<?> bVar) {
            return CaptureSessionState.this.new g(this.f12538b, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super Unit> bVar) {
            return ((g) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            H.q qVar = this.f12538b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.q.b(obj);
            C0628f c0628f = C0628f.f2334a;
            StringBuilder sb2 = new StringBuilder();
            CaptureSessionState captureSessionState = CaptureSessionState.this;
            sb2.append(captureSessionState);
            sb2.append(" stopRepeating");
            try {
                Trace.beginSection(sb2.toString());
                qVar.f2651a.stopRepeating();
                Unit unit = Unit.f31176a;
                Trace.endSection();
                try {
                    Trace.beginSection(captureSessionState + " abortCaptures");
                    qVar.a();
                    return Unit.f31176a;
                } finally {
                    Trace.endSection();
                }
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: CaptureSessionState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.pipe.compat.CaptureSessionState$finalizeSession$1", f = "CaptureSessionState.kt", l = {475}, m = "invokeSuspend", v = 1)
    public static final class h extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12539a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f12540b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f12541c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ CaptureSessionState f12542d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(long j10, CaptureSessionState captureSessionState, p045cd.b<? super h> bVar) {
            super(2, bVar);
            this.f12541c = j10;
            this.f12542d = captureSessionState;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            h hVar = new h(this.f12541c, this.f12542d, bVar);
            hVar.f12540b = obj;
            return hVar;
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
            return ((h) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) throws Exception {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f12539a;
            if (i10 == 0) {
                kotlin.q.b(obj);
                p316te.G g10 = (p316te.G) this.f12540b;
                G.i.f2339a.getClass();
                boolean z10 = G.i.f2340b;
                long j10 = this.f12541c;
                if (z10) {
                    StringBuilder sb2 = new StringBuilder("Finalizing ");
                    sb2.append(g10);
                    sb2.append(" in ");
                    sb2.append(j10);
                    p246p8.a.l(" ms", "CXCP", sb2);
                }
                this.f12539a = 1;
                if (p316te.P.a(j10, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.q.b(obj);
            }
            this.f12542d.q(0L);
            return Unit.f31176a;
        }
    }

    static {
        new a(null);
    }

    public CaptureSessionState(@NotNull H.l graphListener, @NotNull R0 captureSessionFactory, @NotNull InterfaceC1369f0 captureSequenceProcessorFactory, @NotNull C0577s cameraSurfaceManager, @NotNull G.z timeSource, @NotNull CameraGraph.c cameraGraphFlags, @Nullable W0 w10, @NotNull androidx.camera.camera2.pipe.v streamGraph, @NotNull E.S strictMode, @NotNull G.y threads, @NotNull p316te.G scope) {
        Intrinsics.checkNotNullParameter(graphListener, "graphListener");
        Intrinsics.checkNotNullParameter(captureSessionFactory, "captureSessionFactory");
        Intrinsics.checkNotNullParameter(captureSequenceProcessorFactory, "captureSequenceProcessorFactory");
        Intrinsics.checkNotNullParameter(cameraSurfaceManager, "cameraSurfaceManager");
        Intrinsics.checkNotNullParameter(timeSource, "timeSource");
        Intrinsics.checkNotNullParameter(cameraGraphFlags, "cameraGraphFlags");
        Intrinsics.checkNotNullParameter(streamGraph, "streamGraph");
        Intrinsics.checkNotNullParameter(strictMode, "strictMode");
        Intrinsics.checkNotNullParameter(threads, "threads");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f12502a = graphListener;
        this.f12503b = captureSessionFactory;
        this.f12504c = captureSequenceProcessorFactory;
        this.f12505d = cameraSurfaceManager;
        this.f12506e = timeSource;
        this.f12507f = cameraGraphFlags;
        this.f12508g = streamGraph;
        this.f12509h = threads;
        this.f12510i = scope;
        this.f12511j = V0.f12752a.b();
        this.f12512k = new Object();
        this.f12513l = p300se.b.d(Boolean.FALSE);
        this.f12514m = Collections.synchronizedMap(new HashMap());
        this.f12515n = Collections.synchronizedMap(new HashMap());
        this.f12517p = w10 != null ? new SessionSequencer(w10) : null;
        this.f12522u = State.PENDING;
        this.f12523v = new CountDownLatch(1);
        this.f12525x = new CountDownLatch(1);
        this.f12527z = new LinkedHashMap();
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0148 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x01e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x01ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:52:0x0100  */
    /* JADX WARN: Code duplicated, block: B:57:0x0125  */
    /* JADX WARN: Code duplicated, block: B:59:0x0129  */
    /* JADX WARN: Code duplicated, block: B:61:0x0145  */
    /* JADX WARN: Code duplicated, block: B:70:0x0158 A[Catch: all -> 0x01b4, TryCatch #0 {all -> 0x01b4, blocks: (B:63:0x0148, B:65:0x014e, B:68:0x0154, B:70:0x0158, B:73:0x017e, B:76:0x01b7, B:78:0x01bd, B:79:0x01ca, B:81:0x01d0, B:83:0x01e0, B:86:0x01ef, B:88:0x01f9, B:89:0x01fb, B:92:0x0204, B:93:0x021b, B:95:0x021e, B:96:0x023e), top: B:109:0x0148 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x017c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x017e A[Catch: all -> 0x01b4, TryCatch #0 {all -> 0x01b4, blocks: (B:63:0x0148, B:65:0x014e, B:68:0x0154, B:70:0x0158, B:73:0x017e, B:76:0x01b7, B:78:0x01bd, B:79:0x01ca, B:81:0x01d0, B:83:0x01e0, B:86:0x01ef, B:88:0x01f9, B:89:0x01fb, B:92:0x0204, B:93:0x021b, B:95:0x021e, B:96:0x023e), top: B:109:0x0148 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01bd A[Catch: all -> 0x01b4, TryCatch #0 {all -> 0x01b4, blocks: (B:63:0x0148, B:65:0x014e, B:68:0x0154, B:70:0x0158, B:73:0x017e, B:76:0x01b7, B:78:0x01bd, B:79:0x01ca, B:81:0x01d0, B:83:0x01e0, B:86:0x01ef, B:88:0x01f9, B:89:0x01fb, B:92:0x0204, B:93:0x021b, B:95:0x021e, B:96:0x023e), top: B:109:0x0148 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Code duplicated, block: B:81:0x01d0 A[Catch: all -> 0x01b4, TryCatch #0 {all -> 0x01b4, blocks: (B:63:0x0148, B:65:0x014e, B:68:0x0154, B:70:0x0158, B:73:0x017e, B:76:0x01b7, B:78:0x01bd, B:79:0x01ca, B:81:0x01d0, B:83:0x01e0, B:86:0x01ef, B:88:0x01f9, B:89:0x01fb, B:92:0x0204, B:93:0x021b, B:95:0x021e, B:96:0x023e), top: B:109:0x0148 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:92:0x0204 A[Catch: all -> 0x01b4, TRY_ENTER, TryCatch #0 {all -> 0x01b4, blocks: (B:63:0x0148, B:65:0x014e, B:68:0x0154, B:70:0x0158, B:73:0x017e, B:76:0x01b7, B:78:0x01bd, B:79:0x01ca, B:81:0x01d0, B:83:0x01e0, B:86:0x01ef, B:88:0x01f9, B:89:0x01fb, B:92:0x0204, B:93:0x021b, B:95:0x021e, B:96:0x023e), top: B:109:0x0148 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x021e A[Catch: all -> 0x01b4, TryCatch #0 {all -> 0x01b4, blocks: (B:63:0x0148, B:65:0x014e, B:68:0x0154, B:70:0x0158, B:73:0x017e, B:76:0x01b7, B:78:0x01bd, B:79:0x01ca, B:81:0x01d0, B:83:0x01e0, B:86:0x01ef, B:88:0x01f9, B:89:0x01fb, B:92:0x0204, B:93:0x021b, B:95:0x021e, B:96:0x023e), top: B:109:0x0148 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:59:0x0129, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:73:0x017e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:92:0x0204, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:95:0x021e, please report this as an issue */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r8v1, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v2, types: [T, androidx.camera.camera2.pipe.compat.E0] */
    public static final Object l(CaptureSessionState captureSessionState, p077ed.c cVar) {
        U0 u10;
        p174kotlin.jvm.internal.I i10;
        p174kotlin.jvm.internal.I i11;
        Unit unit;
        p174kotlin.jvm.internal.I i12;
        p174kotlin.jvm.internal.I i13;
        boolean z10;
        E0 e10;
        String strB;
        R0.a aVarA;
        State state;
        Map<E.Q, InterfaceC1370f1> map;
        ?? r11;
        LinkedHashMap linkedHashMap;
        E0 e11;
        String strB2;
        String strC;
        captureSessionState.getClass();
        if (cVar instanceof U0) {
            u10 = (U0) cVar;
            int i14 = u10.f12749e;
            if ((i14 & Integer.MIN_VALUE) != 0) {
                u10.f12749e = i14 - Integer.MIN_VALUE;
            } else {
                u10 = new U0(captureSessionState, cVar);
            }
        } else {
            u10 = new U0(captureSessionState, cVar);
        }
        Object obj = u10.f12747c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i15 = u10.f12749e;
        try {
            if (i15 == 0) {
                kotlin.q.b(obj);
                i10 = new p174kotlin.jvm.internal.I();
                i11 = new p174kotlin.jvm.internal.I();
                synchronized (captureSessionState.f12512k) {
                    if (captureSessionState.f12522u != State.PENDING) {
                        unit = Unit.f31176a;
                    } else {
                        i10.f31220a = captureSessionState.f12526y;
                        ?? r10 = captureSessionState.f12518q;
                        i11.f31220a = r10;
                        if (i10.f31220a != 0 && r10 != 0) {
                            captureSessionState.f12522u = State.CREATING;
                            captureSessionState.f12524w = true;
                            int i16 = G.B.f2310a;
                            captureSessionState.f12516o = G.A.a(captureSessionState.f12506e.a());
                            Unit unit2 = Unit.f31176a;
                            SessionSequencer sessionSequencer = captureSessionState.f12517p;
                            if (sessionSequencer != null) {
                                G.i.f2339a.getClass();
                                if (G.i.f2340b) {
                                    Log.d("CXCP", "Awaiting session lock");
                                }
                                u10.f12745a = i10;
                                u10.f12746b = i11;
                                u10.f12749e = 1;
                                if (sessionSequencer.a(u10) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                                i12 = i10;
                                i13 = i11;
                            }
                            G.i.f2339a.getClass();
                            z10 = G.i.f2341c;
                            if (z10) {
                                StringBuilder sb2 = new StringBuilder("Creating CameraCaptureSession from ");
                                e11 = (E0) i11.f31220a;
                                if (e11 != null) {
                                    strB2 = e11.getF12853c();
                                } else {
                                    strB2 = null;
                                }
                                if (strB2 == null) {
                                    strC = "null";
                                } else {
                                    strC = C0575p.c(strB2);
                                }
                                sb2.append((Object) strC);
                                sb2.append(" using ");
                                sb2.append(captureSessionState);
                                sb2.append(" with ");
                                sb2.append(i10.f31220a);
                                Log.i("CXCP", sb2.toString());
                            }
                            C0628f c0628f = C0628f.f2334a;
                            StringBuilder sb3 = new StringBuilder("CameraDevice-");
                            e10 = (E0) i11.f31220a;
                            if (e10 != null) {
                                strB = e10.getF12853c();
                            } else {
                                strB = null;
                            }
                            Trace.beginSection(p246p8.a.h(strB, "#createCaptureSession", sb3));
                            R0 r12 = captureSessionState.f12503b;
                            T t10 = i11.f31220a;
                            Intrinsics.c(t10);
                            T t11 = i10.f31220a;
                            Intrinsics.c(t11);
                            aVarA = r12.a((E0) t10, (Map) t11, captureSessionState);
                            Trace.endSection();
                            if (!(aVarA instanceof R0.a.b)) {
                                if (G.i.f2343e) {
                                    Log.e("CXCP", "Failed to create capture session for " + captureSessionState + '!');
                                }
                                return Unit.f31176a;
                            }
                            synchronized (captureSessionState.f12512k) {
                                try {
                                    state = captureSessionState.f12522u;
                                    if (state != State.CLOSING && state != State.CLOSED) {
                                        if (state == State.CREATING) {
                                            throw new IllegalStateException(("Unexpected state: " + captureSessionState.f12522u).toString());
                                        }
                                        captureSessionState.f12522u = State.CREATED;
                                        Map<E.Q, Surface> map2 = captureSessionState.f12514m;
                                        T t12 = i10.f31220a;
                                        Intrinsics.c(t12);
                                        map2.putAll((Map) t12);
                                        captureSessionState.f12515n.putAll(((R0.a.b) aVarA).f12724b);
                                        map = ((R0.a.b) aVarA).f12723a;
                                        if (!map.isEmpty()) {
                                            if (z10) {
                                                Log.i("CXCP", "Created " + captureSessionState + " with " + CollectionsKt.i0(((Map) i10.f31220a).keySet()) + ". Waiting to finalize " + CollectionsKt.i0(map.keySet()));
                                            }
                                            captureSessionState.f12520s = map;
                                            r11 = captureSessionState.f12526y;
                                            if (r11 != 0) {
                                                linkedHashMap = new LinkedHashMap();
                                                for (Map.Entry entry : r11.entrySet()) {
                                                    if (map.containsKey(entry.getKey())) {
                                                        linkedHashMap.put(entry.getKey(), entry.getValue());
                                                    }
                                                }
                                            } else {
                                                linkedHashMap = null;
                                            }
                                            if (linkedHashMap != null && linkedHashMap.size() == map.size()) {
                                                captureSessionState.f12521t = linkedHashMap;
                                            }
                                        }
                                        Unit unit3 = Unit.f31176a;
                                        captureSessionState.m(null);
                                        return Unit.f31176a;
                                    }
                                    if (z10) {
                                        Log.i("CXCP", "Warning: " + captureSessionState + " was " + captureSessionState.f12522u + " while configuration was in progress.");
                                    }
                                    return Unit.f31176a;
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                        unit = Unit.f31176a;
                    }
                    return unit;
                }
            }
            if (i15 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i13 = u10.f12746b;
            i12 = u10.f12745a;
            kotlin.q.b(obj);
            Trace.beginSection(p246p8.a.h(strB, "#createCaptureSession", sb3));
            R0 r13 = captureSessionState.f12503b;
            T t13 = i11.f31220a;
            Intrinsics.c(t13);
            T t14 = i10.f31220a;
            Intrinsics.c(t14);
            aVarA = r13.a((E0) t13, (Map) t14, captureSessionState);
            Trace.endSection();
            if (!(aVarA instanceof R0.a.b)) {
                if (G.i.f2343e) {
                    Log.e("CXCP", "Failed to create capture session for " + captureSessionState + '!');
                }
                return Unit.f31176a;
            }
            synchronized (captureSessionState.f12512k) {
                state = captureSessionState.f12522u;
                if (state != State.CLOSING) {
                    if (state == State.CREATING) {
                        throw new IllegalStateException(("Unexpected state: " + captureSessionState.f12522u).toString());
                    }
                    captureSessionState.f12522u = State.CREATED;
                    Map<E.Q, Surface> map3 = captureSessionState.f12514m;
                    T t15 = i10.f31220a;
                    Intrinsics.c(t15);
                    map3.putAll((Map) t15);
                    captureSessionState.f12515n.putAll(((R0.a.b) aVarA).f12724b);
                    map = ((R0.a.b) aVarA).f12723a;
                    if (!map.isEmpty()) {
                        if (z10) {
                            Log.i("CXCP", "Created " + captureSessionState + " with " + CollectionsKt.i0(((Map) i10.f31220a).keySet()) + ". Waiting to finalize " + CollectionsKt.i0(map.keySet()));
                        }
                        captureSessionState.f12520s = map;
                        r11 = captureSessionState.f12526y;
                        if (r11 != 0) {
                            linkedHashMap = new LinkedHashMap();
                            while (r11.hasNext()) {
                                if (map.containsKey(entry.getKey())) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                            }
                        } else {
                            linkedHashMap = null;
                        }
                        if (linkedHashMap != null) {
                            captureSessionState.f12521t = linkedHashMap;
                        }
                    }
                    Unit unit4 = Unit.f31176a;
                    captureSessionState.m(null);
                    return Unit.f31176a;
                }
                if (z10) {
                    Log.i("CXCP", "Warning: " + captureSessionState + " was " + captureSessionState.f12522u + " while configuration was in progress.");
                }
                return Unit.f31176a;
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
        i10 = i12;
        i11 = i13;
        G.i.f2339a.getClass();
        z10 = G.i.f2341c;
        if (z10) {
            StringBuilder sb4 = new StringBuilder("Creating CameraCaptureSession from ");
            e11 = (E0) i11.f31220a;
            if (e11 != null) {
                strB2 = e11.getF12853c();
            } else {
                strB2 = null;
            }
            if (strB2 == null) {
                strC = "null";
            } else {
                strC = C0575p.c(strB2);
            }
            sb4.append((Object) strC);
            sb4.append(" using ");
            sb4.append(captureSessionState);
            sb4.append(" with ");
            sb4.append(i10.f31220a);
            Log.i("CXCP", sb4.toString());
        }
        C0628f c0628f2 = C0628f.f2334a;
        StringBuilder sb5 = new StringBuilder("CameraDevice-");
        e10 = (E0) i11.f31220a;
        if (e10 != null) {
            strB = e10.getF12853c();
        } else {
            strB = null;
        }
    }

    @Override // androidx.camera.camera2.pipe.compat.A1
    public final void a() throws Exception {
        if (this.f12513l.a(Boolean.FALSE, Boolean.TRUE)) {
            G.i.f2339a.getClass();
            if (G.i.f2340b) {
                Log.d("CXCP", this + " session finalizing");
            }
            C0628f c0628f = C0628f.f2334a;
            Trace.beginSection(this + "#onSessionFinalized");
            r();
            q(0L);
            Trace.endSection();
        }
    }

    @Override // androidx.camera.camera2.pipe.compat.A1
    public final void c() {
        G.i.f2339a.getClass();
        if (G.i.f2340b) {
            Log.d("CXCP", this + " session disconnecting");
        }
        C0628f c0628f = C0628f.f2334a;
        Trace.beginSection(this + "#onSessionDisconnected");
        o();
        try {
            Trace.beginSection(this + "#onSessionDisconnected Await");
            this.f12523v.await();
            Unit unit = Unit.f31176a;
            Trace.endSection();
        } finally {
            Trace.endSection();
        }
    }

    @Override // androidx.camera.camera2.pipe.compat.C0.a
    public final void d(@NotNull C0 session) {
        Intrinsics.checkNotNullParameter(session, "session");
        G.i.f2339a.getClass();
        if (G.i.f2340b) {
            Log.d("CXCP", this + " Active");
        }
    }

    @Override // androidx.camera.camera2.pipe.compat.C0.a
    public final void e(@NotNull C0 session) {
        Intrinsics.checkNotNullParameter(session, "session");
        G.i.f2339a.getClass();
        if (G.i.f2340b) {
            Log.d("CXCP", this + " CaptureQueueEmpty");
        }
    }

    @Override // androidx.camera.camera2.pipe.compat.C0.a
    public final void g(@NotNull C0 session) {
        Intrinsics.checkNotNullParameter(session, "session");
        G.i.f2339a.getClass();
        if (G.i.f2340b) {
            Log.d("CXCP", this + " Ready");
        }
    }

    @Override // androidx.camera.camera2.pipe.compat.C0.a
    public final void h(@NotNull C0 session) throws Exception {
        Intrinsics.checkNotNullParameter(session, "session");
        G.i.f2339a.getClass();
        if (G.i.f2342d) {
            Log.w("CXCP", this + " Configuration Failed");
        }
        C0628f c0628f = C0628f.f2334a;
        Trace.beginSection(this + "#onConfigureFailed");
        C0573n.f1426b.getClass();
        this.f12502a.c(new E.B.a(C0573n.f1435k, false, null));
        r();
        this.f12525x.countDown();
        SessionSequencer sessionSequencer = this.f12517p;
        if (sessionSequencer != null) {
            sessionSequencer.b();
        }
        Trace.endSection();
    }

    @Override // androidx.camera.camera2.pipe.compat.C0.a
    public final void i(@NotNull C0 session) {
        Intrinsics.checkNotNullParameter(session, "session");
        G.i.f2339a.getClass();
        if (G.i.f2340b) {
            Log.d("CXCP", this + " Configured");
        }
        C0628f c0628f = C0628f.f2334a;
        Trace.beginSection(this + "#configure");
        m(session);
        this.f12525x.countDown();
        SessionSequencer sessionSequencer = this.f12517p;
        if (sessionSequencer != null) {
            sessionSequencer.b();
        }
        Trace.endSection();
    }

    @Override // androidx.camera.camera2.pipe.compat.C0.a
    public final void k(@NotNull C0 session) throws Exception {
        Intrinsics.checkNotNullParameter(session, "session");
        G.i.f2339a.getClass();
        if (G.i.f2340b) {
            Log.d("CXCP", this + " Closed");
        }
        C0628f c0628f = C0628f.f2334a;
        Trace.beginSection(this + "#onClosed");
        r();
        this.f12525x.countDown();
        SessionSequencer sessionSequencer = this.f12517p;
        if (sessionSequencer != null) {
            sessionSequencer.b();
        }
        Trace.endSection();
    }

    public final void m(C0 c10) {
        synchronized (this.f12512k) {
            try {
                b bVar = this.f12519r;
                DefaultConstructorMarker defaultConstructorMarker = null;
                if (bVar == null && c10 != null) {
                    InterfaceC1369f0 interfaceC1369f0 = this.f12504c;
                    Map<E.Q, Surface> activeStreamSurfaceMap = this.f12514m;
                    Intrinsics.checkNotNullExpressionValue(activeStreamSurfaceMap, "activeStreamSurfaceMap");
                    Map<E.H, Surface> activeOutputSurfaceMap = this.f12515n;
                    Intrinsics.checkNotNullExpressionValue(activeOutputSurfaceMap, "activeOutputSurfaceMap");
                    C1363d0 captureSequenceProcessor = ((B1) interfaceC1369f0).a(c10, activeStreamSurfaceMap, activeOutputSurfaceMap);
                    H.q.f2650f.getClass();
                    Intrinsics.checkNotNullParameter(captureSequenceProcessor, "captureSequenceProcessor");
                    b bVar2 = new b(c10, new H.q(captureSequenceProcessor, defaultConstructorMarker), captureSequenceProcessor);
                    this.f12519r = bVar2;
                    bVar = bVar2;
                }
                if (this.f12522u == State.CREATED && bVar != null) {
                    boolean z10 = (this.f12520s == null || this.f12521t == null) ? false : true;
                    Unit unit = Unit.f31176a;
                    if (z10) {
                        p(false);
                    }
                    synchronized (this.f12512k) {
                        try {
                            G.i.f2339a.getClass();
                            if (G.i.f2341c) {
                                int i10 = G.B.f2310a;
                                long jA = this.f12506e.a();
                                G.A a10 = this.f12516o;
                                Intrinsics.c(a10);
                                long j10 = jA - a10.f2309a;
                                int i11 = G.g.f2336b;
                                StringBuilder sb2 = new StringBuilder("Configured ");
                                sb2.append(this);
                                sb2.append(" in ");
                                String str = String.format(null, "%.3f ms", Arrays.copyOf(new Object[]{Double.valueOf(j10 / 1000000.0d)}, 1));
                                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                                sb2.append(str);
                                Log.i("CXCP", sb2.toString());
                            }
                            this.f12502a.e(bVar.f12529b);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [androidx.camera.camera2.pipe.compat.CaptureSessionState] */
    public final void n(@NotNull Map<E.Q, ? extends Surface> surfaces) {
        ?? F8;
        Intrinsics.checkNotNullParameter(surfaces, "surfaces");
        synchronized (this.f12512k) {
            try {
                State state = this.f12522u;
                if (state != State.CLOSING && state != State.CLOSED) {
                    Object obj = this.f12526y;
                    if (obj == null) {
                        F8 = obj;
                        F8 = p174kotlin.collections.I.f();
                    }
                    F8 = obj;
                    s(F8, surfaces);
                    this.f12526y = surfaces;
                    Map<E.Q, ? extends InterfaceC1370f1> map = this.f12520s;
                    if (map != null && this.f12521t == null) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry<E.Q, ? extends Surface> entry : surfaces.entrySet()) {
                            if (map.containsKey(entry.getKey())) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                        if (linkedHashMap.size() == map.size()) {
                            this.f12521t = linkedHashMap;
                            C3279g.e(this.f12510i, null, null, new c(null), 3);
                        }
                    }
                    C3279g.e(this.f12510i, null, null, new d(null), 3);
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o() {
        synchronized (this.f12512k) {
            try {
                State state = this.f12522u;
                State state2 = State.CLOSING;
                if (state != state2 && state != State.CLOSED) {
                    this.f12522u = state2;
                    b bVar = this.f12519r;
                    boolean z10 = false;
                    if (bVar != null) {
                        this.f12519r = null;
                    } else {
                        if (this.f12507f.f12467f && this.f12524w) {
                            z10 = true;
                        }
                        bVar = null;
                    }
                    Unit unit = Unit.f31176a;
                    SessionSequencer sessionSequencer = this.f12517p;
                    if (sessionSequencer != null) {
                        sessionSequencer.b();
                    }
                    if (z10) {
                        G.i.f2339a.getClass();
                        if (G.i.f2340b) {
                            Log.d("CXCP", "Waiting for CameraCaptureSession configuration");
                        }
                        if (((Unit) this.f12509h.b(3000L, new f(null))) == null && G.i.f2343e) {
                            Log.e("CXCP", "Waiting for CameraCaptureSession configuration timed out");
                        }
                        synchronized (this.f12512k) {
                            bVar = this.f12519r;
                            this.f12519r = null;
                        }
                    }
                    C0628f c0628f = C0628f.f2334a;
                    Trace.beginSection(this.f12502a + "#onGraphStopping");
                    this.f12502a.b();
                    Trace.endSection();
                    if (bVar != null) {
                        H.q qVar = bVar.f12529b;
                        G.i.f2339a.getClass();
                        if (G.i.f2340b) {
                            Log.d("CXCP", this + " Shutdown");
                        }
                        Trace.beginSection(this + "#shutdown");
                        if (this.f12507f.f12463b && ((Unit) this.f12509h.b(2000L, new g(qVar, null))) == null && G.i.f2343e) {
                            Log.e("CXCP", "Failed to abort captures in 2000ms");
                        }
                        Trace.beginSection(this + "#disconnect");
                        C1363d0 c1363d0 = bVar.f12530c;
                        if (c1363d0 != null) {
                            c1363d0.b();
                        }
                        Trace.endSection();
                        if (this.f12507f.f12467f && ((Unit) this.f12509h.b(3000L, new e(bVar, null))) == null && G.i.f2343e) {
                            Log.e("CXCP", "Failed to close the capture session in 3000ms");
                        }
                        Trace.beginSection(this.f12502a + "#onGraphStopped");
                        this.f12502a.a();
                        Trace.endSection();
                        Trace.endSection();
                    } else {
                        Trace.beginSection(this.f12502a + "#onGraphStopped");
                        this.f12502a.a();
                        Trace.endSection();
                    }
                    this.f12523v.countDown();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void p(boolean z10) {
        b bVar;
        Map<E.Q, ? extends InterfaceC1370f1> map;
        LinkedHashMap linkedHashMap;
        boolean z11;
        synchronized (this.f12512k) {
            bVar = this.f12519r;
            map = this.f12520s;
            linkedHashMap = this.f12521t;
            Unit unit = Unit.f31176a;
        }
        if (bVar == null || map == null || linkedHashMap == null) {
            return;
        }
        C0628f c0628f = C0628f.f2334a;
        Trace.beginSection(this + "#finalizeOutputConfigurations");
        int i10 = G.B.f2310a;
        long jA = this.f12506e.a();
        for (Map.Entry<E.Q, ? extends InterfaceC1370f1> entry : map.entrySet()) {
            int i11 = entry.getKey().f1385a;
            InterfaceC1370f1 value = entry.getValue();
            Object obj = linkedHashMap.get(E.Q.a(i11));
            if (obj == null) {
                throw new IllegalStateException("Required value was null.");
            }
            value.n((Surface) obj);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<Map.Entry<E.Q, ? extends InterfaceC1370f1>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            linkedHashSet.add(it.next().getValue());
        }
        bVar.f12528a.D0(CollectionsKt.i0(linkedHashSet));
        synchronized (this.f12512k) {
            try {
                if (this.f12522u == State.CREATED) {
                    this.f12514m.putAll(linkedHashMap);
                    Iterator it2 = linkedHashMap.entrySet().iterator();
                    while (true) {
                        z11 = true;
                        if (!it2.hasNext()) {
                            G.i.f2339a.getClass();
                            if (!G.i.f2341c) {
                                break;
                            }
                            int i12 = G.B.f2310a;
                            long jA2 = this.f12506e.a() - jA;
                            int i13 = G.g.f2336b;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Finalized ");
                            ArrayList arrayList = new ArrayList(map.size());
                            Iterator<Map.Entry<E.Q, ? extends InterfaceC1370f1>> it3 = map.entrySet().iterator();
                            while (it3.hasNext()) {
                                arrayList.add(E.Q.a(it3.next().getKey().f1385a));
                            }
                            sb2.append(arrayList);
                            sb2.append(" for ");
                            sb2.append(this);
                            sb2.append(" in ");
                            int i14 = G.B.f2310a;
                            String str = String.format(null, "%.3f ms", Arrays.copyOf(new Object[]{Double.valueOf(jA2 / 1000000.0d)}, 1));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                            sb2.append(str);
                            Log.i("CXCP", sb2.toString());
                            break;
                        }
                        Map.Entry entry2 = (Map.Entry) it2.next();
                        int i15 = ((E.Q) entry2.getKey()).f1385a;
                        Surface surface = (Surface) entry2.getValue();
                        androidx.camera.camera2.pipe.k kVarA = this.f12508g.a(i15);
                        if (kVarA == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        if (kVarA.f13290b.size() != 1) {
                            throw new IllegalStateException("Cannot finalize a multi-output stream!");
                        }
                        Map<E.H, Surface> activeOutputSurfaceMap = this.f12515n;
                        Intrinsics.checkNotNullExpressionValue(activeOutputSurfaceMap, "activeOutputSurfaceMap");
                        activeOutputSurfaceMap.put(E.H.a(((androidx.camera.camera2.pipe.s) CollectionsKt.Z(kVarA.f13290b)).getF2714a()), surface);
                    }
                } else {
                    z11 = false;
                }
                Unit unit2 = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z11 && z10) {
            this.f12502a.f(bVar.f12529b);
        }
        C0628f c0628f2 = C0628f.f2334a;
        Trace.endSection();
    }

    public final void q(long j10) throws Exception {
        List listI0;
        if (j10 != 0) {
            C3279g.e(this.f12510i, null, null, new h(j10, this, null), 3);
            return;
        }
        G.i.f2339a.getClass();
        if (G.i.f2340b) {
            Log.d("CXCP", "Finalizing " + this);
        }
        synchronized (this.f12512k) {
            listI0 = CollectionsKt.i0(this.f12527z.values());
            this.f12527z.clear();
        }
        Iterator it = listI0.iterator();
        while (it.hasNext()) {
            ((AutoCloseable) it.next()).close();
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002b A[PHI: r4
      0x002b: PHI (r4v2 long) = (r4v0 long), (r4v0 long), (r4v3 long), (r4v0 long) binds: [B:7:0x0012, B:15:0x0029, B:22:0x0036, B:10:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    public final void r() throws Exception {
        boolean z10;
        long j10;
        o();
        synchronized (this.f12512k) {
            try {
                State state = this.f12522u;
                State state2 = State.CLOSED;
                z10 = false;
                j10 = 0;
                if (state != state2) {
                    if (this.f12518q == null || !this.f12524w) {
                        z10 = true;
                    } else {
                        int i10 = this.f12507f.f12466e;
                        CameraGraph.c.a.f12470b.getClass();
                        if (i10 == CameraGraph.c.a.f12471c) {
                            z10 = true;
                        } else {
                            if (i10 == CameraGraph.c.a.f12472d) {
                                j10 = 2000;
                                z10 = true;
                            }
                        }
                    }
                }
                this.f12518q = null;
                this.f12522u = state2;
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            q(j10);
        }
    }

    public final void s(Map<E.Q, ? extends Surface> map, Map<E.Q, ? extends Surface> map2) throws Exception {
        Surface surface;
        AutoCloseable autoCloseable;
        Set setL0 = CollectionsKt.l0(map.values());
        Set setL1 = CollectionsKt.l0(map2.values());
        Iterator it = p174kotlin.collections.O.e(setL0, setL1).iterator();
        do {
            boolean zHasNext = it.hasNext();
            LinkedHashMap linkedHashMap = this.f12527z;
            if (!zHasNext) {
                for (Surface surface2 : p174kotlin.collections.O.e(setL1, setL0)) {
                    linkedHashMap.put(surface2, this.f12505d.a(surface2));
                }
                return;
            }
            surface = (Surface) it.next();
            autoCloseable = (AutoCloseable) linkedHashMap.remove(surface);
            if (autoCloseable != null) {
                autoCloseable.close();
            } else {
                autoCloseable = null;
            }
        } while (autoCloseable != null);
        throw new IllegalStateException(("Surface " + surface + " doesn't have a matching surface token!").toString());
    }

    @NotNull
    public final String toString() {
        return "CaptureSessionState-" + this.f12511j;
    }
}
