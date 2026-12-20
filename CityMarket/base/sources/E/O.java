package E;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraControls.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\bB\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"LE/O;", "", "LE/O$a;", "status", "LE/y;", "frameMetadata", "<init>", "(ILE/y;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final y f1350b;

    /* JADX INFO: compiled from: CameraControls.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0087@\u0018\u00002\u00020\u0001:\u0001\u0002\u0088\u0001\u0003\u0092\u0001\u00020\u0004¨\u0006\u0005"}, d2 = {"LE/O$a;", "", "a", "value", "", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final C0016a f1351b = new C0016a(null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f1352c = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f1353d = 2;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f1354e = 3;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f1355f = 4;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1356a;

        /* JADX INFO: renamed from: E.O$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CameraControls.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LE/O$a$a;", "", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0016a {
            private C0016a() {
            }

            public /* synthetic */ C0016a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public static String a(int i10) {
            return "Status(value=" + i10 + ')';
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                return this.f1356a == ((a) obj).f1356a;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f1356a);
        }

        public final String toString() {
            return a(this.f1356a);
        }
    }

    private O(int i10, y yVar) {
        this.f1349a = i10;
        this.f1350b = yVar;
    }

    public /* synthetic */ O(int i10, y yVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i11 & 2) != 0 ? null : yVar, null);
    }

    public /* synthetic */ O(int i10, y yVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, yVar);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O)) {
            return false;
        }
        O o10 = (O) obj;
        int i10 = o10.f1349a;
        a.C0016a c0016a = a.f1351b;
        return this.f1349a == i10 && Intrinsics.a(this.f1350b, o10.f1350b);
    }

    public final int hashCode() {
        a.C0016a c0016a = a.f1351b;
        int iHashCode = Integer.hashCode(this.f1349a) * 31;
        y yVar = this.f1350b;
        return iHashCode + (yVar == null ? 0 : yVar.hashCode());
    }

    @NotNull
    public final String toString() {
        return "Result3A(status=" + ((Object) a.a(this.f1349a)) + ", frameMetadata=" + this.f1350b + ')';
    }
}
