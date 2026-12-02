package w;

import android.hardware.camera2.params.OutputConfiguration;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final OutputConfiguration f13867a;

    /* renamed from: b, reason: collision with root package name */
    public long f13868b = 1;

    public m(OutputConfiguration outputConfiguration) {
        this.f13867a = outputConfiguration;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (!Objects.equals(this.f13867a, mVar.f13867a) || this.f13868b != mVar.f13868b) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode = this.f13867a.hashCode() ^ 31;
        return Long.hashCode(this.f13868b) ^ ((hashCode << 5) - hashCode);
    }
}
