package E;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: CameraControls.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0087@\u0018\u00002\u00020\u0001:\u0001\u0002\u0088\u0001\u0003\u0092\u0001\u00020\u0004¨\u0006\u0005"}, d2 = {"LE/v;", "", "a", "value", "", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f1453b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f1454c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final List<v> f1455d = p174kotlin.collections.p.g(new v(0), new v(1), new v(2));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1456a;

    /* JADX INFO: compiled from: CameraControls.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LE/v$a;", "", "<init>", "()V", "", "LE/v;", "values", "Ljava/util/List;", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private /* synthetic */ v(int i10) {
        this.f1456a = i10;
    }

    public static final /* synthetic */ v a(int i10) {
        return new v(i10);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v) {
            return this.f1456a == ((v) obj).f1456a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f1456a);
    }

    public final String toString() {
        return androidx.camera.camera2.pipe.internal.j.o(new StringBuilder("FlashMode(value="), this.f1456a, ')');
    }
}
