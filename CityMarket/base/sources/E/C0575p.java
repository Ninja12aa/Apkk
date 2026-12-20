package E;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.StringsKt;

/* JADX INFO: renamed from: E.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraDevices.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087@\u0018\u00002\u00020\u0001:\u0001\u0002\u0088\u0001\u0003\u0092\u0001\u00020\u0004¨\u0006\u0005"}, d2 = {"LE/p;", "", "a", "value", "", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0575p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f1441b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f1442a;

    /* JADX INFO: renamed from: E.p$a */
    /* JADX INFO: compiled from: CameraDevices.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LE/p$a;", "", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    private /* synthetic */ C0575p(String str) {
        this.f1442a = str;
    }

    public static final /* synthetic */ C0575p a(String str) {
        return new C0575p(str);
    }

    @NotNull
    public static void b(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (StringsKt.G(value)) {
            throw new IllegalArgumentException("CameraId cannot be null or blank!");
        }
    }

    @NotNull
    public static String c(String str) {
        return B.l.k("CameraId-", str);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0575p) {
            return Intrinsics.a(this.f1442a, ((C0575p) obj).f1442a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1442a.hashCode();
    }

    @NotNull
    public final String toString() {
        return c(this.f1442a);
    }
}
