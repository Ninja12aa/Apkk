package androidx.camera.camera2.compat.quirk;

import A.C0520e;
import O.i0;
import androidx.camera.camera2.pipe.g;
import kotlin.SynchronizedLazyImpl;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p380y.p;

/* JADX INFO: compiled from: CameraQuirks.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\bB\u001b\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Landroidx/camera/camera2/compat/quirk/a;", "", "Landroidx/camera/camera2/pipe/g;", "cameraMetadata", "Ly/p;", "streamConfigurationMapCompat", "<init>", "(Landroidx/camera/camera2/pipe/g;Ly/p;)V", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f11687d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final g f11688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p f11689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f11690c;

    /* JADX INFO: renamed from: androidx.camera.camera2.compat.quirk.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CameraQuirks.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/camera/camera2/compat/quirk/a$a;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C0159a {
        private C0159a() {
        }

        public /* synthetic */ C0159a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new C0159a(null);
    }

    public a(@Nullable g gVar, @NotNull p streamConfigurationMapCompat) {
        Intrinsics.checkNotNullParameter(streamConfigurationMapCompat, "streamConfigurationMapCompat");
        this.f11688a = gVar;
        this.f11689b = streamConfigurationMapCompat;
        this.f11690c = m.b(new C0520e(this, 19));
    }

    @NotNull
    public final i0 a() {
        return (i0) this.f11690c.getValue();
    }
}
