package D;

import androidx.camera.camera2.impl.C1303a0;
import androidx.camera.camera2.impl.R0;
import androidx.camera.camera2.impl.UseCaseCameraRequestControl;
import androidx.camera.camera2.impl.m1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Camera2CameraControl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\nB!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"LD/a;", "Landroidx/camera/camera2/impl/R0;", "Ly/e;", "compat", "Landroidx/camera/camera2/impl/m1;", "threads", "Landroidx/camera/camera2/impl/a0;", "requestListener", "<init>", "(Ly/e;Landroidx/camera/camera2/impl/m1;Landroidx/camera/camera2/impl/a0;)V", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a implements R0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final C0013a f1111e = new C0013a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p380y.e f1112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final m1 f1113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final C1303a0 f1114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public UseCaseCameraRequestControl f1115d;

    /* JADX INFO: renamed from: D.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Camera2CameraControl.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LD/a$a;", "", "<init>", "()V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C0013a {
        private C0013a() {
        }

        public /* synthetic */ C0013a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private a(p380y.e eVar, m1 m1Var, C1303a0 c1303a0) {
        this.f1112a = eVar;
        this.f1113b = m1Var;
        this.f1114c = c1303a0;
    }

    public /* synthetic */ a(p380y.e eVar, m1 m1Var, C1303a0 c1303a0, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, m1Var, c1303a0);
    }

    @Override // androidx.camera.camera2.impl.R0
    public final void a(@Nullable UseCaseCameraRequestControl useCaseCameraRequestControl) {
        this.f1115d = useCaseCameraRequestControl;
        if (useCaseCameraRequestControl != null) {
            C1303a0 c1303a0 = this.f1114c;
            p380y.e eVar = this.f1112a;
            c1303a0.c(eVar);
            c1303a0.a(eVar, this.f1113b.f12274e);
            eVar.b(useCaseCameraRequestControl, false);
        }
    }

    @Override // androidx.camera.camera2.impl.R0
    public final void c() {
        p380y.e eVar = this.f1112a;
        eVar.n();
        this.f1114c.c(eVar);
    }
}
