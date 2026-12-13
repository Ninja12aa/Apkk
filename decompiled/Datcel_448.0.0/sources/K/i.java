package K;

import android.content.res.Resources;
import java.util.Objects;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final Resources f4010a;

    /* renamed from: b, reason: collision with root package name */
    public final Resources.Theme f4011b;

    public i(Resources resources, Resources.Theme theme) {
        this.f4010a = resources;
        this.f4011b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i.class == obj.getClass()) {
            i iVar = (i) obj;
            if (this.f4010a.equals(iVar.f4010a) && Objects.equals(this.f4011b, iVar.f4011b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f4010a, this.f4011b);
    }
}
