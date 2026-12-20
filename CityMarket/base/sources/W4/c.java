package W4;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: compiled from: AutoValue_BatchedLogRequest.java */
/* JADX INFO: loaded from: classes.dex */
public final class c extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<o> f8853a;

    public c(List<o> list) {
        if (list == null) {
            throw new NullPointerException("Null logRequests");
        }
        this.f8853a = list;
    }

    @Override // W4.j
    @NonNull
    public final List<o> a() {
        return this.f8853a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j) {
            return this.f8853a.equals(((j) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return this.f8853a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "BatchedLogRequest{logRequests=" + this.f8853a + "}";
    }
}
