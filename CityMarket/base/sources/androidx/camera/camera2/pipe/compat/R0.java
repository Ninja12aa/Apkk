package androidx.camera.camera2.pipe.compat;

import android.view.Surface;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CaptureSessionFactory.kt */
/* JADX INFO: loaded from: classes.dex */
public interface R0 {

    /* JADX INFO: compiled from: CaptureSessionFactory.kt */
    public interface a {

        /* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.R0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CaptureSessionFactory.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/camera2/pipe/compat/R0$a$a;", "Landroidx/camera/camera2/pipe/compat/R0$a;", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0168a implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            public static final C0168a f12722a = new C0168a();

            private C0168a() {
            }
        }

        /* JADX INFO: compiled from: CaptureSessionFactory.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/camera/camera2/pipe/compat/R0$a$b;", "Landroidx/camera/camera2/pipe/compat/R0$a;", "", "LE/Q;", "Landroidx/camera/camera2/pipe/compat/f1;", "deferred", "LE/H;", "Landroid/view/Surface;", "outputSurfaceMap", "<init>", "(Ljava/util/Map;Ljava/util/Map;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class b implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            public final Map<E.Q, InterfaceC1370f1> f12723a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @NotNull
            public final Map<E.H, Surface> f12724b;

            /* JADX WARN: Multi-variable type inference failed */
            public b(@NotNull Map<E.Q, ? extends InterfaceC1370f1> deferred, @NotNull Map<E.H, ? extends Surface> outputSurfaceMap) {
                Intrinsics.checkNotNullParameter(deferred, "deferred");
                Intrinsics.checkNotNullParameter(outputSurfaceMap, "outputSurfaceMap");
                this.f12723a = deferred;
                this.f12724b = outputSurfaceMap;
            }

            public final boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return Intrinsics.a(this.f12723a, bVar.f12723a) && Intrinsics.a(this.f12724b, bVar.f12724b);
            }

            public final int hashCode() {
                return this.f12724b.hashCode() + (this.f12723a.hashCode() * 31);
            }

            @NotNull
            public final String toString() {
                return "Success(deferred=" + this.f12723a + ", outputSurfaceMap=" + this.f12724b + ')';
            }
        }
    }

    @NotNull
    a a(@NotNull E0 e10, @NotNull Map<E.Q, ? extends Surface> map, @NotNull CaptureSessionState captureSessionState);
}
