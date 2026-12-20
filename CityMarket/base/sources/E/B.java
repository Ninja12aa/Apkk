package E;

import io.flutter.plugins.firebase.analytics.Constants;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraGraph.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b'\u0018\u00002\u00020\u0001:\u0005\u0006\u0007\b\t\nB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u000b"}, d2 = {"LE/B;", "", "", Constants.NAME, "<init>", "(Ljava/lang/String;)V", "c", "b", "e", "d", "a", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f1319a;

    /* JADX INFO: compiled from: CameraGraph.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LE/B$a;", "LE/B;", "LE/n;", "cameraError", "", "willAttemptRetry", "<init>", "(IZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends B {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f1320b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f1321c;

        private a(int i10, boolean z10) {
            super("GRAPH_ERROR");
            this.f1320b = i10;
            this.f1321c = z10;
        }

        public /* synthetic */ a(int i10, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
            this(i10, z10);
        }

        @Override // E.B
        @NotNull
        /* JADX INFO: renamed from: toString */
        public final String getF1319a() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f1319a);
            sb2.append("(cameraError=");
            sb2.append((Object) C0573n.c(this.f1320b));
            sb2.append(", willAttemptRetry=");
            return p183l7.i.j(sb2, this.f1321c, ')');
        }
    }

    /* JADX INFO: compiled from: CameraGraph.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LE/B$b;", "LE/B;", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends B {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final b f1322b = new b();

        private b() {
            super("GRAPH_STARTED");
        }
    }

    /* JADX INFO: compiled from: CameraGraph.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LE/B$c;", "LE/B;", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends B {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final c f1323b = new c();

        private c() {
            super("GRAPH_STARTING");
        }
    }

    /* JADX INFO: compiled from: CameraGraph.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LE/B$d;", "LE/B;", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d extends B {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final d f1324b = new d();

        private d() {
            super("GRAPH_STOPPED");
        }
    }

    /* JADX INFO: compiled from: CameraGraph.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LE/B$e;", "LE/B;", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e extends B {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final e f1325b = new e();

        private e() {
            super("GRAPH_STOPPING");
        }
    }

    public B(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f1319a = name;
    }

    @NotNull
    /* JADX INFO: renamed from: toString, reason: from getter */
    public String getF1319a() {
        return this.f1319a;
    }
}
