package E;

import p174kotlin.Metadata;

/* JADX INFO: renamed from: E.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Requests.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\b\u0087@\u0018\u00002\u00020\u0001\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0004"}, d2 = {"LE/t;", "", "value", "", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0578t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f1452a;

    public static String a(long j10) {
        return "CameraTimestamp(value=" + j10 + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0578t) {
            return this.f1452a == ((C0578t) obj).f1452a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f1452a);
    }

    public final String toString() {
        return a(this.f1452a);
    }
}
