package androidx.camera.camera2.pipe;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: CameraGraph.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0087@\u0018\u00002\u00020\u0001:\u0001\u0002\u0088\u0001\u0003\u0092\u0001\u00020\u0004¨\u0006\u0005"}, d2 = {"Landroidx/camera/camera2/pipe/a;", "", "a", "value", "", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final C0164a f12478b = new C0164a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f12479c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f12480d = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12481a;

    /* JADX INFO: renamed from: androidx.camera.camera2.pipe.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CameraGraph.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/camera2/pipe/a$a;", "", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C0164a {
        private C0164a() {
        }

        public /* synthetic */ C0164a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private /* synthetic */ a(int i10) {
        this.f12481a = i10;
    }

    public static final /* synthetic */ a a(int i10) {
        return new a(i10);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.f12481a == ((a) obj).f12481a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f12481a);
    }

    public final String toString() {
        return androidx.camera.camera2.pipe.internal.j.o(new StringBuilder("AudioRestrictionMode(value="), this.f12481a, ')');
    }
}
