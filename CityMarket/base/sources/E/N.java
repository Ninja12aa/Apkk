package E;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: Requests.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0087@\u0018\u00002\u00020\u0001\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0004"}, d2 = {"LE/N;", "", "value", "", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1348a;

    private /* synthetic */ N(int i10) {
        this.f1348a = i10;
    }

    public static final /* synthetic */ N a(int i10) {
        return new N(i10);
    }

    @NotNull
    public static final String b(int i10) {
        switch (i10) {
            case 1:
                return "TEMPLATE_PREVIEW";
            case 2:
                return "TEMPLATE_STILL_CAPTURE";
            case 3:
                return "TEMPLATE_RECORD";
            case 4:
                return "TEMPLATE_VIDEO_SNAPSHOT";
            case 5:
                return "TEMPLATE_ZERO_SHUTTER_LAG";
            case 6:
                return "TEMPLATE_MANUAL";
            default:
                return Dc.a.k(i10, "UNKNOWN-");
        }
    }

    public static String c(int i10) {
        return "RequestTemplate(value=" + i10 + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof N) {
            return this.f1348a == ((N) obj).f1348a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f1348a);
    }

    public final String toString() {
        return c(this.f1348a);
    }
}
