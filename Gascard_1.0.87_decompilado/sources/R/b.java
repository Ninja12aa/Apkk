package R;

import android.graphics.Rect;
import android.util.Size;
import java.util.UUID;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final UUID f3883a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3884b;

    /* renamed from: c, reason: collision with root package name */
    public final int f3885c;

    /* renamed from: d, reason: collision with root package name */
    public final Rect f3886d;

    /* renamed from: e, reason: collision with root package name */
    public final Size f3887e;

    /* renamed from: f, reason: collision with root package name */
    public final int f3888f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f3889g;

    public b(UUID uuid, int i6, int i7, Rect rect, Size size, int i8, boolean z3) {
        if (uuid != null) {
            this.f3883a = uuid;
            this.f3884b = i6;
            this.f3885c = i7;
            if (rect != null) {
                this.f3886d = rect;
                if (size != null) {
                    this.f3887e = size;
                    this.f3888f = i8;
                    this.f3889g = z3;
                    return;
                }
                throw new NullPointerException("Null getSize");
            }
            throw new NullPointerException("Null getCropRect");
        }
        throw new NullPointerException("Null getUuid");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f3883a.equals(bVar.f3883a) && this.f3884b == bVar.f3884b && this.f3885c == bVar.f3885c && this.f3886d.equals(bVar.f3886d) && this.f3887e.equals(bVar.f3887e) && this.f3888f == bVar.f3888f && this.f3889g == bVar.f3889g) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int hashCode = (((((((((((this.f3883a.hashCode() ^ 1000003) * 1000003) ^ this.f3884b) * 1000003) ^ this.f3885c) * 1000003) ^ this.f3886d.hashCode()) * 1000003) ^ this.f3887e.hashCode()) * 1000003) ^ this.f3888f) * 1000003;
        if (this.f3889g) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        return ((hashCode ^ i6) * 1000003) ^ 1237;
    }

    public final String toString() {
        return "OutConfig{getUuid=" + this.f3883a + ", getTargets=" + this.f3884b + ", getFormat=" + this.f3885c + ", getCropRect=" + this.f3886d + ", getSize=" + this.f3887e + ", getRotationDegrees=" + this.f3888f + ", isMirroring=" + this.f3889g + ", shouldRespectInputCropRect=false}";
    }
}
