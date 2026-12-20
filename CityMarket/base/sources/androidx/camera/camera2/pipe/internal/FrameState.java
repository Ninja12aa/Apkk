package androidx.camera.camera2.pipe.internal;

import E.I;
import E.L;
import E.Q;
import E.x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p316te.C3279g;
import p316te.C3304t;

/* JADX INFO: compiled from: FrameState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001:\u0005\r\u000e\u000f\u0010\u0011B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u0012"}, d2 = {"Landroidx/camera/camera2/pipe/internal/FrameState;", "", "LE/L;", "requestMetadata", "LE/A;", "frameNumber", "LE/t;", "frameTimestamp", "", "Landroidx/camera/camera2/pipe/k;", "imageStreams", "<init>", "(LE/L;JJLjava/util/Set;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "State", "c", "b", "d", "a", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FrameState {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public static final a f13171j = new a(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public static final p300se.d f13172k = p300se.b.c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final L f13173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f13174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f13175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f13176d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final b f13177e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final p013ad.b f13178f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final p300se.e<State> f13179g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final p300se.c f13180h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final CopyOnWriteArrayList<r> f13181i;

    /* JADX INFO: compiled from: FrameState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Landroidx/camera/camera2/pipe/internal/FrameState$State;", "", "<init>", "(Ljava/lang/String;I)V", "STARTED", "FRAME_INFO_COMPLETE", "STREAM_RESULTS_COMPLETE", "COMPLETE", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum State {
        STARTED,
        FRAME_INFO_COMPLETE,
        STREAM_RESULTS_COMPLETE,
        COMPLETE;

        private static final /* synthetic */ p092fd.a $ENTRIES = p092fd.b.a(values());

        @NotNull
        public static p092fd.a<State> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: FrameState.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/camera/camera2/pipe/internal/FrameState$a;", "", "<init>", "()V", "Lse/d;", "frameIds", "Lse/d;", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: FrameState.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/camera/camera2/pipe/internal/FrameState$b;", "Landroidx/camera/camera2/pipe/internal/FrameState$c;", "LE/x;", "Landroidx/camera/camera2/pipe/internal/s$a;", "<init>", "(Landroidx/camera/camera2/pipe/internal/FrameState;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class b extends c<x> implements s.a<x> {
        public b() {
        }

        @Override // androidx.camera.camera2.pipe.internal.s.a
        public final void a(@NotNull Object obj) {
            State state;
            State state2;
            this.f13184b.W(u.a(obj));
            FrameState frameState = FrameState.this;
            p300se.e<State> eVar = frameState.f13179g;
            do {
                state = eVar.value;
                State state3 = state;
                int i10 = e.f13189a[state3.ordinal()];
                if (i10 == 1) {
                    state2 = State.FRAME_INFO_COMPLETE;
                } else {
                    if (i10 != 3) {
                        throw new IllegalStateException("Unexpected frame state for " + frameState + "! State is " + state3 + ' ');
                    }
                    state2 = State.COMPLETE;
                }
            } while (!eVar.a(state, state2));
            Iterator<r> it = frameState.f13181i.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                it.next().a(frameState.f13174b, frameState.f13175c);
            }
            if (state2 == State.COMPLETE) {
                frameState.a();
            }
        }

        @Override // androidx.camera.camera2.pipe.internal.FrameState.c
        public final void c() {
        }
    }

    /* JADX INFO: compiled from: FrameState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b \u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/camera/camera2/pipe/internal/FrameState$c;", "", "T", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final p300se.c f13183a = p300se.b.b(1);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final C3304t f13184b = C3279g.b();

        public final void b() {
            if (this.f13183a.a() == 0) {
                int i10 = u.f13286b;
                I.f1339b.getClass();
                this.f13184b.W(u.a(I.a(I.f1341d)));
                c();
            }
        }

        public abstract void c();
    }

    /* JADX INFO: compiled from: FrameState.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00040\u0003B\u001f\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/camera/camera2/pipe/internal/FrameState$d;", "Landroidx/camera/camera2/pipe/internal/FrameState$c;", "Landroidx/camera/camera2/pipe/media/s;", "Landroidx/camera/camera2/pipe/internal/s$a;", "Landroidx/camera/camera2/pipe/media/r;", "LE/Q;", "streamId", "LE/H;", "outputId", "Lse/c;", "remainingOutputResults", "<init>", "(Landroidx/camera/camera2/pipe/internal/FrameState;IILse/c;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class d extends c<androidx.camera.camera2.pipe.media.s> implements s.a<androidx.camera.camera2.pipe.media.r> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f13185c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f13186d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public final p300se.c f13187e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ FrameState f13188f;

        private d(FrameState frameState, int i10, int i11, p300se.c remainingOutputResults) {
            Intrinsics.checkNotNullParameter(remainingOutputResults, "remainingOutputResults");
            this.f13188f = frameState;
            this.f13185c = i10;
            this.f13186d = i11;
            this.f13187e = remainingOutputResults;
        }

        public /* synthetic */ d(FrameState frameState, int i10, int i11, p300se.c cVar, DefaultConstructorMarker defaultConstructorMarker) {
            this(frameState, i10, i11, cVar);
        }

        @Override // androidx.camera.camera2.pipe.internal.s.a
        public final void a(@NotNull Object obj) {
            int i10;
            State state;
            State state2;
            androidx.camera.camera2.pipe.media.s.a.C0175a c0175aJ0;
            androidx.camera.camera2.pipe.media.r image = (androidx.camera.camera2.pipe.media.r) (u.b(obj) ? obj : null);
            if (image != null) {
                androidx.camera.camera2.pipe.media.s.f13343V2.getClass();
                Intrinsics.checkNotNullParameter(image, "image");
                if (image instanceof androidx.camera.camera2.pipe.media.s) {
                    c0175aJ0 = ((androidx.camera.camera2.pipe.media.s) image).j0();
                } else {
                    androidx.camera.camera2.pipe.media.s sVar = (androidx.camera.camera2.pipe.media.s) image.l(J.f31221a.b(androidx.camera.camera2.pipe.media.s.class));
                    c0175aJ0 = sVar != null ? sVar.j0() : new androidx.camera.camera2.pipe.media.s.a.C0175a(image, new androidx.camera.camera2.pipe.media.t(image, androidx.camera.camera2.pipe.media.f.f13337a));
                }
                if (!this.f13184b.W(u.a(c0175aJ0))) {
                    c0175aJ0.close();
                }
            } else {
                C3304t c3304t = this.f13184b;
                if (u.b(obj)) {
                    I.f1339b.getClass();
                    i10 = I.f1340c;
                } else if (obj == null) {
                    I.f1339b.getClass();
                    i10 = I.f1341d;
                } else {
                    i10 = ((I) obj).f1346a;
                }
                c3304t.W(u.a(I.a(i10)));
            }
            if (this.f13187e.a() == 0) {
                Iterator<r> it = this.f13188f.f13181i.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    it.next().f13258a.getClass();
                }
                FrameState frameState = this.f13188f;
                if (frameState.f13180h.a() != 0) {
                    return;
                }
                p300se.e<State> eVar = frameState.f13179g;
                do {
                    state = eVar.value;
                    State state3 = state;
                    int i11 = e.f13189a[state3.ordinal()];
                    if (i11 == 1) {
                        state2 = State.STREAM_RESULTS_COMPLETE;
                    } else {
                        if (i11 != 2) {
                            throw new IllegalStateException("Unexpected frame state for " + frameState + "! State is " + state3 + ' ');
                        }
                        state2 = State.COMPLETE;
                    }
                } while (!eVar.a(state, state2));
                Iterator<r> it2 = frameState.f13181i.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    it2.next().b(frameState.f13174b, frameState.f13175c);
                }
                if (state2 == State.COMPLETE) {
                    frameState.a();
                }
            }
        }

        @Override // androidx.camera.camera2.pipe.internal.FrameState.c
        public final void c() throws Exception {
            int i10 = u.f13286b;
            C3304t c3304t = this.f13184b;
            Object obj = null;
            if (c3304t.B0() && !c3304t.isCancelled()) {
                Object obj2 = ((u) c3304t.J()).f13287a;
                if (u.b(obj2)) {
                    obj = obj2;
                }
            }
            androidx.camera.camera2.pipe.media.s sVar = (androidx.camera.camera2.pipe.media.s) obj;
            if (sVar != null) {
                sVar.close();
            }
        }
    }

    /* JADX INFO: compiled from: FrameState.kt */
    public static final /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13189a;

        static {
            int[] iArr = new int[State.values().length];
            try {
                iArr[State.STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[State.FRAME_INFO_COMPLETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[State.STREAM_RESULTS_COMPLETE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[State.COMPLETE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f13189a = iArr;
        }
    }

    private FrameState(L requestMetadata, long j10, long j11, Set<androidx.camera.camera2.pipe.k> imageStreams) {
        Object next;
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        Intrinsics.checkNotNullParameter(imageStreams, "imageStreams");
        this.f13173a = requestMetadata;
        this.f13174b = j10;
        this.f13175c = j11;
        f13171j.getClass();
        this.f13176d = f13172k.b();
        this.f13177e = new b();
        p013ad.b bVarB = C2979o.b();
        Iterator<Q> it = requestMetadata.f().keySet().iterator();
        while (it.hasNext()) {
            int i10 = it.next().f1385a;
            Iterator<T> it2 = imageStreams.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (((androidx.camera.camera2.pipe.k) next).f13289a != i10);
            androidx.camera.camera2.pipe.k kVar = (androidx.camera.camera2.pipe.k) next;
            if (kVar != null) {
                List<androidx.camera.camera2.pipe.s> list = kVar.f13290b;
                p300se.c cVarB = p300se.b.b(list.size());
                int size = list.size();
                for (int i11 = 0; i11 < size; i11++) {
                    bVarB.add(new d(this, i10, list.get(i11).getF2714a(), cVarB, null));
                }
            }
        }
        p013ad.b bVarA = C2979o.a(bVarB);
        this.f13178f = bVarA;
        this.f13179g = p300se.b.d(State.STARTED);
        ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(bVarA, 10));
        Iterator<E> it3 = bVarA.iterator();
        while (it3.hasNext()) {
            arrayList.add(Q.a(((d) it3.next()).f13185c));
        }
        this.f13180h = p300se.b.b(CollectionsKt.C(arrayList).size());
        this.f13181i = new CopyOnWriteArrayList<>();
    }

    public /* synthetic */ FrameState(L l9, long j10, long j11, Set set, DefaultConstructorMarker defaultConstructorMarker) {
        this(l9, j10, j11, set);
    }

    public final void a() {
        Iterator<r> it = this.f13181i.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            r next = it.next();
            long j10 = this.f13174b;
            long j11 = this.f13175c;
            next.b(j10, j11);
            next.a(j10, j11);
            if (next.f13262e.a()) {
                next.f13258a.d();
            }
        }
    }

    @NotNull
    public final String toString() {
        return "Frame-" + ((Object) ("FrameId(value=" + this.f13176d + ')')) + '(' + this.f13174b + '@' + this.f13175c + ')';
    }
}
