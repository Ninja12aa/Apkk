package w;

import android.hardware.camera2.params.OutputConfiguration;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final OutputConfiguration f13864a;

    /* renamed from: b, reason: collision with root package name */
    public String f13865b;

    /* renamed from: c, reason: collision with root package name */
    public long f13866c = 1;

    public k(OutputConfiguration outputConfiguration) {
        this.f13864a = outputConfiguration;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (!Objects.equals(this.f13864a, kVar.f13864a) || this.f13866c != kVar.f13866c || !Objects.equals(this.f13865b, kVar.f13865b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.f13864a.hashCode() ^ 31;
        int i6 = (hashCode2 << 5) - hashCode2;
        String str = this.f13865b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i7 = hashCode ^ i6;
        return Long.hashCode(this.f13866c) ^ ((i7 << 5) - i7);
    }
}
