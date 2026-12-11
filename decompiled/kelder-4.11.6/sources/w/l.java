package w;

import android.hardware.camera2.params.OutputConfiguration;
import java.util.Objects;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final OutputConfiguration f12272a;

    /* renamed from: b, reason: collision with root package name */
    public String f12273b;

    /* renamed from: c, reason: collision with root package name */
    public long f12274c = 1;

    public l(OutputConfiguration outputConfiguration) {
        this.f12272a = outputConfiguration;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Objects.equals(this.f12272a, lVar.f12272a) && this.f12274c == lVar.f12274c && Objects.equals(this.f12273b, lVar.f12273b);
    }

    public final int hashCode() {
        int hashCode = this.f12272a.hashCode() ^ 31;
        int i5 = (hashCode << 5) - hashCode;
        String str = this.f12273b;
        int hashCode2 = (str == null ? 0 : str.hashCode()) ^ i5;
        return Long.hashCode(this.f12274c) ^ ((hashCode2 << 5) - hashCode2);
    }
}
