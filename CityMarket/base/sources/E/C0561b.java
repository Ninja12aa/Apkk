package E;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: E.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraControls.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0087@\u0018\u00002\u00020\u0001:\u0001\u0002\u0088\u0001\u0003\u0092\u0001\u00020\u0004¨\u0006\u0005"}, d2 = {"LE/b;", "", "a", "value", "", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0561b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f1391b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f1392c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final List<C0561b> f1393d = p174kotlin.collections.p.g(new C0561b(0), new C0561b(1), new C0561b(2), new C0561b(3), new C0561b(4), new C0561b(5));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1394a;

    /* JADX INFO: renamed from: E.b$a */
    /* JADX INFO: compiled from: CameraControls.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LE/b$a;", "", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private /* synthetic */ C0561b(int i10) {
        this.f1394a = i10;
    }

    public static final /* synthetic */ C0561b a(int i10) {
        return new C0561b(i10);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0561b) {
            return this.f1394a == ((C0561b) obj).f1394a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f1394a);
    }

    public final String toString() {
        return androidx.camera.camera2.pipe.internal.j.o(new StringBuilder("AfMode(value="), this.f1394a, ')');
    }
}
