package A;

import androidx.camera.camera2.pipe.CameraGraph;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: A.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: InactiveSurfaceCloser.kt */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0529n {

    /* JADX INFO: renamed from: A.n$a */
    /* JADX INFO: compiled from: InactiveSurfaceCloser.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"LA/n$a;", "", "<init>", "()V", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final C0005a f50a = new C0005a(null);

        /* JADX INFO: renamed from: A.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: InactiveSurfaceCloser.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA/n$a$a;", "", "<init>", "()V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0005a {
            private C0005a() {
            }

            public /* synthetic */ C0005a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }
    }

    void a();

    void b(int i10, @NotNull O.K k10, @NotNull CameraGraph cameraGraph);

    void c(@NotNull O.K k10);
}
