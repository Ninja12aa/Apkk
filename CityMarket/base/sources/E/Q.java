package E;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: Streams.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0087@\u0018\u00002\u00020\u0001\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0004"}, d2 = {"LE/Q;", "", "value", "", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1385a;

    private /* synthetic */ Q(int i10) {
        this.f1385a = i10;
    }

    public static final /* synthetic */ Q a(int i10) {
        return new Q(i10);
    }

    @NotNull
    public static String b(int i10) {
        return Dc.a.k(i10, "Stream-");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Q) {
            return this.f1385a == ((Q) obj).f1385a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f1385a);
    }

    @NotNull
    public final String toString() {
        return b(this.f1385a);
    }
}
