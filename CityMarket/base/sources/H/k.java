package H;

import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GraphLoop.kt */
/* JADX INFO: loaded from: classes.dex */
public interface k {

    /* JADX INFO: compiled from: GraphLoop.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LH/k$a;", "LH/k;", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f2588a = new a();

        private a() {
        }
    }

    /* JADX INFO: compiled from: GraphLoop.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LH/k$b;", "LH/k;", "", "Landroidx/camera/camera2/pipe/t;", "requests", "<init>", "(Ljava/util/List;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final List<androidx.camera.camera2.pipe.t> f2589a;

        public b(@NotNull List<androidx.camera.camera2.pipe.t> requests) {
            Intrinsics.checkNotNullParameter(requests, "requests");
            this.f2589a = requests;
        }
    }

    /* JADX INFO: compiled from: GraphLoop.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LH/k$c;", "LH/k;", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final c f2590a = new c();

        private c() {
        }
    }

    /* JADX INFO: compiled from: GraphLoop.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LH/k$d;", "LH/k;", "", "Landroidx/camera/camera2/pipe/t$a;", "listeners", "<init>", "(Ljava/util/List;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final List<androidx.camera.camera2.pipe.t.a> f2591a;

        /* JADX WARN: Multi-variable type inference failed */
        public d(@NotNull List<? extends androidx.camera.camera2.pipe.t.a> listeners) {
            Intrinsics.checkNotNullParameter(listeners, "listeners");
            this.f2591a = listeners;
        }
    }

    /* JADX INFO: compiled from: GraphLoop.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u00002\u00020\u0001B/\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0002\b\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0002\b\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LH/k$e;", "LH/k;", "", "", "graphParameters", "graph3AParameters", "<init>", "(Ljava/util/Map;Ljava/util/Map;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e implements k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final Map<?, Object> f2592a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final Map<?, Object> f2593b;

        public e(@NotNull Map<?, ? extends Object> graphParameters, @NotNull Map<?, ? extends Object> graph3AParameters) {
            Intrinsics.checkNotNullParameter(graphParameters, "graphParameters");
            Intrinsics.checkNotNullParameter(graph3AParameters, "graph3AParameters");
            this.f2592a = graphParameters;
            this.f2593b = graph3AParameters;
        }
    }

    /* JADX INFO: compiled from: GraphLoop.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LH/k$f;", "LH/k;", "Landroidx/camera/camera2/pipe/t;", "request", "<init>", "(Landroidx/camera/camera2/pipe/t;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f implements k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final androidx.camera.camera2.pipe.t f2594a;

        public f(@NotNull androidx.camera.camera2.pipe.t request) {
            Intrinsics.checkNotNullParameter(request, "request");
            this.f2594a = request;
        }
    }

    /* JADX INFO: compiled from: GraphLoop.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LH/k$g;", "LH/k;", "LH/q;", "old", "new", "<init>", "(LH/q;LH/q;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class g implements k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final q f2595a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final q f2596b;

        public g(@Nullable q qVar, @Nullable q qVar2) {
            this.f2595a = qVar;
            this.f2596b = qVar2;
        }
    }

    /* JADX INFO: compiled from: GraphLoop.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LH/k$h;", "LH/k;", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class h implements k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final h f2597a = new h();

        private h() {
        }
    }

    /* JADX INFO: compiled from: GraphLoop.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LH/k$i;", "LH/k;", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class i implements k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final i f2598a = new i();

        private i() {
        }
    }

    /* JADX INFO: compiled from: GraphLoop.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0002\b\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LH/k$j;", "LH/k;", "", "", "triggerParameters", "<init>", "(Ljava/util/Map;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class j implements k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final Map<?, Object> f2599a;

        public j(@NotNull Map<?, ? extends Object> triggerParameters) {
            Intrinsics.checkNotNullParameter(triggerParameters, "triggerParameters");
            this.f2599a = triggerParameters;
        }
    }
}
