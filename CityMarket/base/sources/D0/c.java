package D0;

import androidx.annotation.NonNull;
import java.util.Objects;

/* JADX INFO: compiled from: Pair.java */
/* JADX INFO: loaded from: classes.dex */
public class c<F, S> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f1127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S f1128b;

    public c(F f10, S s10) {
        this.f1127a = f10;
        this.f1128b = s10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Objects.equals(cVar.f1127a, this.f1127a) && Objects.equals(cVar.f1128b, this.f1128b);
    }

    public final int hashCode() {
        F f10 = this.f1127a;
        int iHashCode = f10 == null ? 0 : f10.hashCode();
        S s10 = this.f1128b;
        return iHashCode ^ (s10 != null ? s10.hashCode() : 0);
    }

    @NonNull
    public final String toString() {
        return "Pair{" + this.f1127a + " " + this.f1128b + "}";
    }
}
