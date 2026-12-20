package E;

import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: E.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraControls.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0087@\u0018\u00002\u00020\u0001:\u0001\u0002\u0088\u0001\u0003\u0092\u0001\u00020\u0004¨\u0006\u0005"}, d2 = {"LE/a;", "", "a", "value", "", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0560a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final C0017a f1387b = new C0017a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f1388c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final List<C0560a> f1389d = p174kotlin.collections.p.g(new C0560a(0), new C0560a(1), new C0560a(2), new C0560a(3), new C0560a(4), new C0560a(5), new C0560a(6));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1390a;

    /* JADX INFO: renamed from: E.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CameraControls.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LE/a$a;", "", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C0017a {
        private C0017a() {
        }

        public /* synthetic */ C0017a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public static C0560a a(int i10) {
            Object next;
            Iterator<T> it = C0560a.f1389d.iterator();
            while (it.hasNext()) {
                next = it.next();
                if (((C0560a) next).f1390a == i10) {
                    return (C0560a) next;
                }
            }
            next = null;
            return (C0560a) next;
        }
    }

    private /* synthetic */ C0560a(int i10) {
        this.f1390a = i10;
    }

    public static final /* synthetic */ C0560a a(int i10) {
        return new C0560a(i10);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0560a) {
            return this.f1390a == ((C0560a) obj).f1390a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f1390a);
    }

    public final String toString() {
        return androidx.camera.camera2.pipe.internal.j.o(new StringBuilder("AeMode(value="), this.f1390a, ')');
    }
}
