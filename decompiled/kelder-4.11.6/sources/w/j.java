package w;

import android.hardware.camera2.params.OutputConfiguration;
import java.util.Objects;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final OutputConfiguration f12267a;

    /* renamed from: b, reason: collision with root package name */
    public String f12268b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f12269c;

    /* renamed from: d, reason: collision with root package name */
    public long f12270d = 1;

    public j(OutputConfiguration outputConfiguration) {
        this.f12267a = outputConfiguration;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f12267a.equals(jVar.f12267a) && this.f12269c == jVar.f12269c && this.f12270d == jVar.f12270d && Objects.equals(this.f12268b, jVar.f12268b);
    }

    public final int hashCode() {
        int hashCode = this.f12267a.hashCode() ^ 31;
        int i5 = (this.f12269c ? 1 : 0) ^ ((hashCode << 5) - hashCode);
        int i6 = (i5 << 5) - i5;
        String str = this.f12268b;
        int hashCode2 = (str == null ? 0 : str.hashCode()) ^ i6;
        return Long.hashCode(this.f12270d) ^ ((hashCode2 << 5) - hashCode2);
    }
}
