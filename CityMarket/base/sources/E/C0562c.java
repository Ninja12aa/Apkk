package E;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: E.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraControls.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0087@\u0018\u00002\u00020\u0001:\u0001\u0002\u0088\u0001\u0003\u0092\u0001\u00020\u0004¨\u0006\u0005"}, d2 = {"LE/c;", "", "a", "value", "", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0562c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f1395b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final List<C0562c> f1396c = p174kotlin.collections.p.g(new C0562c(0), new C0562c(1), new C0562c(6), new C0562c(5), new C0562c(2), new C0562c(3), new C0562c(8), new C0562c(7));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1397a;

    /* JADX INFO: renamed from: E.c$a */
    /* JADX INFO: compiled from: CameraControls.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LE/c$a;", "", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private /* synthetic */ C0562c(int i10) {
        this.f1397a = i10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0562c) {
            return this.f1397a == ((C0562c) obj).f1397a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f1397a);
    }

    public final String toString() {
        return androidx.camera.camera2.pipe.internal.j.o(new StringBuilder("AwbMode(value="), this.f1397a, ')');
    }
}
