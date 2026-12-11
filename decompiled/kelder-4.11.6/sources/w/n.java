package w;

import android.hardware.camera2.params.OutputConfiguration;
import java.util.Objects;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final OutputConfiguration f12275a;

    /* renamed from: b, reason: collision with root package name */
    public long f12276b = 1;

    public n(OutputConfiguration outputConfiguration) {
        this.f12275a = outputConfiguration;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Objects.equals(this.f12275a, nVar.f12275a) && this.f12276b == nVar.f12276b;
    }

    public final int hashCode() {
        int hashCode = this.f12275a.hashCode() ^ 31;
        return Long.hashCode(this.f12276b) ^ ((hashCode << 5) - hashCode);
    }
}
