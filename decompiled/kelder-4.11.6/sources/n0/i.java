package n0;

import android.content.res.Resources;
import java.util.Objects;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final Resources f11262a;

    /* renamed from: b, reason: collision with root package name */
    public final Resources.Theme f11263b;

    public i(Resources resources, Resources.Theme theme) {
        this.f11262a = resources;
        this.f11263b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i.class == obj.getClass()) {
            i iVar = (i) obj;
            if (this.f11262a.equals(iVar.f11262a) && Objects.equals(this.f11263b, iVar.f11263b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f11262a, this.f11263b);
    }
}
