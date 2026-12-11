package O;

import android.graphics.Rect;
import android.util.Size;
import java.util.UUID;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final UUID f2771a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2772b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2773c;

    /* renamed from: d, reason: collision with root package name */
    public final Rect f2774d;

    /* renamed from: e, reason: collision with root package name */
    public final Size f2775e;

    /* renamed from: f, reason: collision with root package name */
    public final int f2776f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f2777g;

    public b(UUID uuid, int i5, int i6, Rect rect, Size size, int i7, boolean z2) {
        if (uuid == null) {
            throw new NullPointerException("Null getUuid");
        }
        this.f2771a = uuid;
        this.f2772b = i5;
        this.f2773c = i6;
        if (rect == null) {
            throw new NullPointerException("Null getCropRect");
        }
        this.f2774d = rect;
        if (size == null) {
            throw new NullPointerException("Null getSize");
        }
        this.f2775e = size;
        this.f2776f = i7;
        this.f2777g = z2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f2771a.equals(bVar.f2771a) && this.f2772b == bVar.f2772b && this.f2773c == bVar.f2773c && this.f2774d.equals(bVar.f2774d) && this.f2775e.equals(bVar.f2775e) && this.f2776f == bVar.f2776f && this.f2777g == bVar.f2777g;
    }

    public final int hashCode() {
        return ((((((((((((((this.f2771a.hashCode() ^ 1000003) * 1000003) ^ this.f2772b) * 1000003) ^ this.f2773c) * 1000003) ^ this.f2774d.hashCode()) * 1000003) ^ this.f2775e.hashCode()) * 1000003) ^ this.f2776f) * 1000003) ^ (this.f2777g ? 1231 : 1237)) * 1000003) ^ 1237;
    }

    public final String toString() {
        return "OutConfig{getUuid=" + this.f2771a + ", getTargets=" + this.f2772b + ", getFormat=" + this.f2773c + ", getCropRect=" + this.f2774d + ", getSize=" + this.f2775e + ", getRotationDegrees=" + this.f2776f + ", isMirroring=" + this.f2777g + ", shouldRespectInputCropRect=false}";
    }
}
