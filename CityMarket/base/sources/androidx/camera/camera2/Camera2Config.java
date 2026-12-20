package androidx.camera.camera2;

import androidx.camera.core.B;
import androidx.camera.core.impl.d;
import androidx.camera.core.impl.q;
import androidx.camera.core.impl.r;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p349w.b;
import p364x.C3353h;

/* JADX INFO: compiled from: Camera2Config.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Landroidx/camera/camera2/Camera2Config;", "", "<init>", "()V", "DefaultProvider", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Camera2Config {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f11541a = new a(null);

    /* JADX INFO: compiled from: Camera2Config.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/camera/camera2/Camera2Config$DefaultProvider;", "Landroidx/camera/core/B$b;", "<init>", "()V", "Landroidx/camera/core/B;", "getCameraXConfig", "()Landroidx/camera/core/B;", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultProvider implements B.b {
        @Override // androidx.camera.core.B.b
        @NotNull
        public B getCameraXConfig() {
            Camera2Config.f11541a.getClass();
            return a.a();
        }
    }

    /* JADX INFO: compiled from: Camera2Config.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/camera2/Camera2Config$a;", "", "<init>", "()V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public static B a() {
            C3353h c3353h = new C3353h(null, null, null);
            B.a aVar = new B.a();
            d dVar = B.f13417Q;
            q qVar = aVar.f13429a;
            qVar.s(dVar, c3353h);
            qVar.s(B.f13418R, new p349w.a());
            qVar.s(B.f13419S, new b());
            qVar.s(B.f13427a0, Boolean.TRUE);
            B b10 = new B(r.V(qVar));
            Intrinsics.checkNotNullExpressionValue(b10, "build(...)");
            return b10;
        }
    }

    private Camera2Config() {
    }
}
