package A;

import androidx.camera.camera2.pipe.CameraGraph;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: A.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: InactiveSurfaceCloser.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"LA/o;", "LA/n;", "<init>", "()V", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0530o implements InterfaceC0529n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Object f51a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ArrayList f52b = new ArrayList();

    /* JADX INFO: renamed from: A.o$a */
    /* JADX INFO: compiled from: InactiveSurfaceCloser.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"LA/o$a;", "", "LE/Q;", "streamId", "LO/K;", "deferrableSurface", "Landroidx/camera/camera2/pipe/CameraGraph;", "graph", "<init>", "(ILO/K;Landroidx/camera/camera2/pipe/CameraGraph;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f53a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final O.K f54b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final CameraGraph f55c;

        private a(int i10, O.K deferrableSurface, CameraGraph graph) {
            Intrinsics.checkNotNullParameter(deferrableSurface, "deferrableSurface");
            Intrinsics.checkNotNullParameter(graph, "graph");
            this.f53a = i10;
            this.f54b = deferrableSurface;
            this.f55c = graph;
        }

        public /* synthetic */ a(int i10, O.K k10, CameraGraph cameraGraph, DefaultConstructorMarker defaultConstructorMarker) {
            this(i10, k10, cameraGraph);
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f53a == aVar.f53a && Intrinsics.a(this.f54b, aVar.f54b) && Intrinsics.a(this.f55c, aVar.f55c);
        }

        public final int hashCode() {
            return this.f55c.hashCode() + ((this.f54b.hashCode() + (Integer.hashCode(this.f53a) * 31)) * 31);
        }

        @NotNull
        public final String toString() {
            return "ConfiguredOutput(streamId=" + ((Object) E.Q.b(this.f53a)) + ", deferrableSurface=" + this.f54b + ", graph=" + this.f55c + ')';
        }
    }

    @Override // A.InterfaceC0529n
    public final void a() {
        synchronized (this.f51a) {
            try {
                for (a aVar : this.f52b) {
                    aVar.f55c.v0(aVar.f53a, null);
                    aVar.f54b.a();
                }
                this.f52b.clear();
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // A.InterfaceC0529n
    public final void b(int i10, @NotNull O.K deferrableSurface, @NotNull CameraGraph graph) {
        Intrinsics.checkNotNullParameter(deferrableSurface, "deferrableSurface");
        Intrinsics.checkNotNullParameter(graph, "graph");
        synchronized (this.f51a) {
            this.f52b.add(new a(i10, deferrableSurface, graph, null));
        }
    }

    @Override // A.InterfaceC0529n
    public final void c(@NotNull O.K deferrableSurface) {
        Intrinsics.checkNotNullParameter(deferrableSurface, "deferrableSurface");
        synchronized (this.f51a) {
            for (a aVar : this.f52b) {
                aVar.getClass();
                Intrinsics.checkNotNullParameter(deferrableSurface, "deferrableSurface");
                if (Intrinsics.a(aVar.f54b, deferrableSurface)) {
                    deferrableSurface.a();
                }
            }
            Unit unit = Unit.f31176a;
        }
    }
}
