package E;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: Frames.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\b\u0087@\u0018\u00002\u00020\u0001\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0004"}, d2 = {"LE/A;", "", "value", "", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f1318a;

    private /* synthetic */ A(long j10) {
        this.f1318a = j10;
    }

    public static final /* synthetic */ A a(long j10) {
        return new A(j10);
    }

    @NotNull
    public static String b(long j10) {
        return z.j(j10, "Frame-");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof A) {
            return this.f1318a == ((A) obj).f1318a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f1318a);
    }

    @NotNull
    public final String toString() {
        return b(this.f1318a);
    }
}
