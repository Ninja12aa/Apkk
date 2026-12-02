package w;

import android.hardware.camera2.params.OutputConfiguration;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final OutputConfiguration f13859a;

    /* renamed from: b, reason: collision with root package name */
    public String f13860b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f13861c;

    /* renamed from: d, reason: collision with root package name */
    public long f13862d = 1;

    public i(OutputConfiguration outputConfiguration) {
        this.f13859a = outputConfiguration;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (this.f13859a.equals(iVar.f13859a) && this.f13861c == iVar.f13861c && this.f13862d == iVar.f13862d && Objects.equals(this.f13860b, iVar.f13860b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.f13859a.hashCode() ^ 31;
        int i6 = (this.f13861c ? 1 : 0) ^ ((hashCode2 << 5) - hashCode2);
        int i7 = (i6 << 5) - i6;
        String str = this.f13860b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i8 = hashCode ^ i7;
        return Long.hashCode(this.f13862d) ^ ((i8 << 5) - i8);
    }
}
