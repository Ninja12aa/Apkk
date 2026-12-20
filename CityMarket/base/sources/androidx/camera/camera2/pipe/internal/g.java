package androidx.camera.camera2.pipe.internal;

import E.C0575p;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p363we.G;
import p363we.H;

/* JADX INFO: compiled from: CameraStatusMonitor.kt */
/* JADX INFO: loaded from: classes.dex */
public interface g extends AutoCloseable {

    /* JADX INFO: compiled from: CameraStatusMonitor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\b"}, d2 = {"Landroidx/camera/camera2/pipe/internal/g$a;", "", "<init>", "()V", "d", "b", "a", "c", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class a {

        /* JADX INFO: renamed from: androidx.camera.camera2.pipe.internal.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CameraStatusMonitor.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/camera/camera2/pipe/internal/g$a$a;", "Landroidx/camera/camera2/pipe/internal/g$a;", "LE/p;", "cameraId", "<init>", "(Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0173a extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            public final String f13210a;

            private C0173a(String cameraId) {
                Intrinsics.checkNotNullParameter(cameraId, "cameraId");
                this.f13210a = cameraId;
            }

            public /* synthetic */ C0173a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(str);
            }

            @NotNull
            public final String toString() {
                return "CameraAvailable(camera=" + ((Object) C0575p.c(this.f13210a)) + ')';
            }
        }

        /* JADX INFO: compiled from: CameraStatusMonitor.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/camera2/pipe/internal/g$a$b;", "Landroidx/camera/camera2/pipe/internal/g$a;", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class b extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            public static final b f13211a = new b();

            private b() {
            }

            @NotNull
            public final String toString() {
                return "CameraPrioritiesChanged";
            }
        }

        /* JADX INFO: compiled from: CameraStatusMonitor.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/camera/camera2/pipe/internal/g$a$c;", "Landroidx/camera/camera2/pipe/internal/g$a;", "LE/p;", "cameraId", "<init>", "(Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class c extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            public final String f13212a;

            private c(String cameraId) {
                Intrinsics.checkNotNullParameter(cameraId, "cameraId");
                this.f13212a = cameraId;
            }

            public /* synthetic */ c(String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(str);
            }

            @NotNull
            public final String toString() {
                return "CameraUnavailable(camera=" + ((Object) C0575p.c(this.f13212a)) + ')';
            }
        }

        /* JADX INFO: compiled from: CameraStatusMonitor.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/camera2/pipe/internal/g$a$d;", "Landroidx/camera/camera2/pipe/internal/g$a;", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class d extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            public static final d f13213a = new d();

            private d() {
            }

            @NotNull
            public final String toString() {
                return "UnknownCameraStatus";
            }
        }
    }

    @NotNull
    G d0();

    @NotNull
    H w0();
}
