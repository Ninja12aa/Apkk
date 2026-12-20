package E;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Frame.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0087@\u0018\u00002\u00020\u0001:\u0001\u0002\u0088\u0001\u0003\u0092\u0001\u00020\u0004¨\u0006\u0005"}, d2 = {"LE/I;", "", "a", "value", "", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class I {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f1339b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f1340c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f1341d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f1342e = 10;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f1343f = 11;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f1344g = 12;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1345h = 13;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1346a;

    /* JADX INFO: compiled from: Frame.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LE/I$a;", "", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private /* synthetic */ I(int i10) {
        this.f1346a = i10;
    }

    public static final /* synthetic */ I a(int i10) {
        return new I(i10);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof I) {
            return this.f1346a == ((I) obj).f1346a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f1346a);
    }

    @NotNull
    public final String toString() {
        int i10 = this.f1346a;
        if (i10 == 0) {
            return "PENDING";
        }
        if (i10 == 1) {
            return "AVAILABLE";
        }
        if (i10 == 2) {
            return "UNAVAILABLE";
        }
        switch (i10) {
            case 10:
                return "ERROR_OUTPUT_FAILED";
            case 11:
                return "ERROR_OUTPUT_ABORTED";
            case 12:
                return "ERROR_OUTPUT_MISSING";
            case 13:
                return "ERROR_OUTPUT_DROPPED";
            default:
                return "OutputStatus(value=" + i10 + ')';
        }
    }
}
