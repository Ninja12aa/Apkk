package p364x;

import E.B;
import E.C0573n;
import O.Y;
import android.os.Looper;
import android.util.Log;
import androidx.camera.camera2.impl.C1306c;
import androidx.camera.camera2.pipe.CameraGraph;
import androidx.camera.core.C1418e;
import androidx.camera.core.C1419f;
import androidx.camera.core.CameraState;
import androidx.camera.core.h0;
import androidx.camera.core.impl.CameraInternal;
import androidx.lifecycle.z;
import com.google.firebase.crashlytics.internal.common.RunnableC2457z;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraStateAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lx/l;", "", "<init>", "()V", "a", "b", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class l {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static final b f37240i = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Object f37241a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Y<CameraInternal.State> f37242b = new Y<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final z<CameraState> f37243c = new z<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public CameraGraph f37244d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public CameraInternal.State f37245e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public CameraState.a f37246f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f37247g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f37248h;

    /* JADX INFO: compiled from: CameraStateAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lx/l$a;", "", "Landroidx/camera/core/impl/CameraInternal$State;", "state", "Landroidx/camera/core/CameraState$a;", "error", "<init>", "(Landroidx/camera/core/impl/CameraInternal$State;Landroidx/camera/core/CameraState$a;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final CameraInternal.State f37249a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final CameraState.a f37250b;

        public a(@NotNull CameraInternal.State state, @Nullable CameraState.a aVar) {
            Intrinsics.checkNotNullParameter(state, "state");
            this.f37249a = state;
            this.f37250b = aVar;
        }

        public /* synthetic */ a(CameraInternal.State state, CameraState.a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(state, (i10 & 2) != 0 ? null : aVar);
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f37249a == aVar.f37249a && Intrinsics.a(this.f37250b, aVar.f37250b);
        }

        public final int hashCode() {
            int iHashCode = this.f37249a.hashCode() * 31;
            CameraState.a aVar = this.f37250b;
            return iHashCode + (aVar == null ? 0 : aVar.hashCode());
        }

        @NotNull
        public final String toString() {
            return "CombinedCameraState(state=" + this.f37249a + ", error=" + this.f37250b + ')';
        }
    }

    /* JADX INFO: compiled from: CameraStateAdapter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lx/l$b;", "", "<init>", "()V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: compiled from: CameraStateAdapter.kt */
        public static final /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f37251a;

            static {
                int[] iArr = new int[CameraInternal.State.values().length];
                try {
                    iArr[CameraInternal.State.CLOSED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[CameraInternal.State.OPENING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[CameraInternal.State.OPEN.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[CameraInternal.State.CLOSING.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[CameraInternal.State.PENDING_OPEN.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f37251a = iArr;
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static boolean a(int i10) {
            C0573n.f1426b.getClass();
            return C0573n.b(i10, C0573n.f1432h) || C0573n.b(i10, C0573n.f1427c) || C0573n.b(i10, C0573n.f1428d) || C0573n.b(i10, C0573n.f1430f);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0018  */
        @NotNull
        public static C1419f b(int i10) {
            C0573n.f1426b.getClass();
            int i11 = 6;
            if (!C0573n.b(i10, 0)) {
                if (C0573n.b(i10, C0573n.f1427c)) {
                    i11 = 2;
                } else if (C0573n.b(i10, C0573n.f1428d)) {
                    i11 = 1;
                } else if (C0573n.b(i10, C0573n.f1429e)) {
                    i11 = 5;
                } else if (C0573n.b(i10, C0573n.f1430f)) {
                    i11 = 3;
                } else if (!C0573n.b(i10, C0573n.f1431g)) {
                    if (C0573n.b(i10, C0573n.f1432h)) {
                        i11 = 2;
                    } else if (!C0573n.b(i10, C0573n.f1433i) && !C0573n.b(i10, C0573n.f1434j)) {
                        if (C0573n.b(i10, C0573n.f1435k)) {
                            i11 = 4;
                        } else if (C0573n.b(i10, C0573n.f1436l)) {
                            i11 = 7;
                        } else if (!C0573n.b(i10, C0573n.f1437m) && !C0573n.b(i10, C0573n.f1438n) && !C0573n.b(i10, C0573n.f1439o)) {
                            throw new IllegalArgumentException("Unexpected CameraError: " + ((Object) C0573n.c(i10)));
                        }
                    }
                }
            }
            C1419f c1419f = new C1419f(i11, null);
            Intrinsics.checkNotNullExpressionValue(c1419f, "create(...)");
            return c1419f;
        }
    }

    /* JADX INFO: compiled from: CameraStateAdapter.kt */
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f37252a;

        static {
            int[] iArr = new int[CameraInternal.State.values().length];
            try {
                iArr[CameraInternal.State.CLOSED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CameraInternal.State.OPENING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CameraInternal.State.OPEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CameraInternal.State.CLOSING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CameraInternal.State.PENDING_OPEN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f37252a = iArr;
        }
    }

    public l() {
        CameraInternal.State state = CameraInternal.State.CLOSED;
        this.f37245e = state;
        this.f37248h = new LinkedHashMap();
        c(state, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [androidx.camera.core.CameraState$a, kotlin.jvm.internal.DefaultConstructorMarker] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    public final void a(CameraGraph cameraGraph, B graphState) {
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        a aVar5;
        a aVar6;
        a aVar7;
        a aVar8;
        a aVar9;
        if (!cameraGraph.equals(this.f37244d)) {
            String str = C1306c.f12063a;
            if (h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "Ignored stale transition " + graphState + " for " + cameraGraph);
                return;
            }
            return;
        }
        CameraInternal.State currentState = this.f37245e;
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        Intrinsics.checkNotNullParameter(graphState, "graphState");
        int i10 = c.f37252a[currentState.ordinal()];
        int i11 = 2;
        a aVar10 = 0;
        aVar10 = 0;
        aVar10 = 0;
        aVar10 = 0;
        aVar10 = 0;
        aVar10 = 0;
        if (i10 != 1) {
            b bVar = f37240i;
            if (i10 == 2) {
                if (Intrinsics.a(graphState, B.b.f1322b)) {
                    aVar = new a(CameraInternal.State.OPEN, aVar10, i11, aVar10);
                } else if (graphState instanceof B.a) {
                    B.a aVar11 = (B.a) graphState;
                    boolean z10 = aVar11.f1321c;
                    int i12 = aVar11.f1320b;
                    if (z10) {
                        CameraInternal.State state = CameraInternal.State.OPENING;
                        bVar.getClass();
                        aVar4 = new a(state, b.b(i12));
                    } else {
                        bVar.getClass();
                        if (b.a(i12)) {
                            aVar3 = new a(CameraInternal.State.PENDING_OPEN, b.b(i12));
                        } else {
                            aVar2 = new a(CameraInternal.State.CLOSING, b.b(i12));
                        }
                    }
                } else if (Intrinsics.a(graphState, B.e.f1325b)) {
                    aVar = new a(CameraInternal.State.CLOSING, aVar10, i11, aVar10);
                } else if (Intrinsics.a(graphState, B.d.f1324b)) {
                    aVar = new a(CameraInternal.State.CLOSED, aVar10, i11, aVar10);
                }
                aVar10 = aVar;
            } else if (i10 == 3) {
                if (Intrinsics.a(graphState, B.e.f1325b)) {
                    aVar = new a(CameraInternal.State.CLOSING, aVar10, i11, aVar10);
                } else if (Intrinsics.a(graphState, B.d.f1324b)) {
                    aVar = new a(CameraInternal.State.CLOSED, aVar10, i11, aVar10);
                } else if (graphState instanceof B.a) {
                    B.a aVar12 = (B.a) graphState;
                    int i13 = aVar12.f1320b;
                    bVar.getClass();
                    boolean zA = b.a(i13);
                    int i14 = aVar12.f1320b;
                    if (zA) {
                        aVar6 = new a(CameraInternal.State.PENDING_OPEN, b.b(i14));
                    } else {
                        aVar5 = new a(CameraInternal.State.CLOSED, b.b(i14));
                    }
                }
                aVar10 = aVar;
            } else if (i10 == 4) {
                if (Intrinsics.a(graphState, B.d.f1324b)) {
                    aVar = new a(CameraInternal.State.CLOSED, aVar10, i11, aVar10);
                } else if (Intrinsics.a(graphState, B.c.f1323b)) {
                    aVar = new a(CameraInternal.State.OPENING, aVar10, i11, aVar10);
                } else if (graphState instanceof B.a) {
                    CameraInternal.State state2 = CameraInternal.State.CLOSING;
                    int i15 = ((B.a) graphState).f1320b;
                    bVar.getClass();
                    aVar7 = new a(state2, b.b(i15));
                }
                aVar10 = aVar;
            } else if (i10 == 5) {
                if (Intrinsics.a(graphState, B.c.f1323b)) {
                    aVar = new a(CameraInternal.State.OPENING, aVar10, i11, aVar10);
                } else if (Intrinsics.a(graphState, B.b.f1322b)) {
                    aVar = new a(CameraInternal.State.OPEN, aVar10, i11, aVar10);
                } else if (graphState instanceof B.a) {
                    B.a aVar13 = (B.a) graphState;
                    int i16 = aVar13.f1320b;
                    bVar.getClass();
                    boolean zA2 = b.a(i16);
                    int i17 = aVar13.f1320b;
                    if (zA2) {
                        aVar9 = new a(CameraInternal.State.PENDING_OPEN, b.b(i17));
                    } else {
                        aVar8 = new a(CameraInternal.State.CLOSED, b.b(i17));
                    }
                }
                aVar10 = aVar;
            }
        } else {
            if (Intrinsics.a(graphState, B.c.f1323b)) {
                aVar = new a(CameraInternal.State.OPENING, aVar10, i11, aVar10);
            } else if (Intrinsics.a(graphState, B.b.f1322b)) {
                aVar = new a(CameraInternal.State.OPEN, aVar10, i11, aVar10);
            }
            aVar10 = aVar;
        }
        if (aVar10 == 0) {
            aVar10 = aVar2;
            aVar10 = aVar3;
            aVar10 = aVar4;
            aVar10 = aVar5;
            aVar10 = aVar6;
            aVar10 = aVar7;
            String str2 = C1306c.f12063a;
            if (!h0.e(5, "CXCP")) {
                aVar10 = aVar8;
                aVar10 = aVar9;
                return;
            }
            aVar10 = aVar8;
            aVar10 = aVar9;
            Log.w(C1306c.f12063a, "Impermissible state transition: current camera internal state: " + this.f37245e + ", received graph state: " + graphState);
            return;
        }
        aVar10 = aVar2;
        aVar10 = aVar3;
        aVar10 = aVar4;
        aVar10 = aVar5;
        aVar10 = aVar6;
        aVar10 = aVar7;
        this.f37245e = aVar10.f37249a;
        this.f37246f = aVar10.f37250b;
        String str3 = C1306c.f12063a;
        if (h0.e(3, "CXCP")) {
            aVar10 = aVar8;
            aVar10 = aVar9;
            Log.d(C1306c.f12063a, "Updated current camera internal state to " + aVar10);
        }
        aVar10 = aVar8;
        aVar10 = aVar9;
        c(this.f37245e, this.f37246f);
    }

    public final void b(@NotNull CameraGraph cameraGraph, @NotNull B graphState) {
        Intrinsics.checkNotNullParameter(cameraGraph, "cameraGraph");
        Intrinsics.checkNotNullParameter(graphState, "graphState");
        synchronized (this.f37241a) {
            if (this.f37247g) {
                String str = C1306c.f12063a;
                if (h0.e(5, "CXCP")) {
                    Log.w(C1306c.f12063a, "Ignoring graph state update " + graphState + " on removed camera.");
                }
                return;
            }
            String str2 = C1306c.f12063a;
            if (h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, cameraGraph + " state updated to " + graphState);
            }
            a(cameraGraph, graphState);
            Unit unit = Unit.f31176a;
        }
    }

    public final void c(CameraInternal.State state, CameraState.a aVar) {
        CameraState.Type type;
        List<Map.Entry> listI0;
        this.f37242b.f5315a.l(Y.a.a(state));
        f37240i.getClass();
        Intrinsics.checkNotNullParameter(state, "<this>");
        int i10 = b.a.f37251a[state.ordinal()];
        if (i10 == 1) {
            type = CameraState.Type.CLOSED;
        } else if (i10 == 2) {
            type = CameraState.Type.OPENING;
        } else if (i10 == 3) {
            type = CameraState.Type.OPEN;
        } else if (i10 == 4) {
            type = CameraState.Type.CLOSING;
        } else {
            if (i10 != 5) {
                throw new IllegalArgumentException("Unexpected CameraInternal state: " + state);
            }
            type = CameraState.Type.PENDING_OPEN;
        }
        C1418e cameraState = new C1418e(type, aVar);
        Intrinsics.checkNotNullExpressionValue(cameraState, "create(...)");
        z<CameraState> zVar = this.f37243c;
        Intrinsics.checkNotNullParameter(zVar, "<this>");
        Intrinsics.checkNotNullParameter(cameraState, "cameraState");
        if (Intrinsics.a(Looper.myLooper(), Looper.getMainLooper())) {
            zVar.k(cameraState);
        } else {
            zVar.l(cameraState);
        }
        synchronized (this.f37241a) {
            listI0 = CollectionsKt.i0(this.f37248h.entrySet());
        }
        for (Map.Entry entry : listI0) {
            ((Executor) entry.getValue()).execute(new RunnableC2457z(15, (D0.a) entry.getKey(), cameraState));
        }
    }
}
