package e0;

import android.content.res.Resources;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final Resources f7286a;

    /* renamed from: b, reason: collision with root package name */
    public final Resources.Theme f7287b;

    public i(Resources resources, Resources.Theme theme) {
        this.f7286a = resources;
        this.f7287b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i.class == obj.getClass()) {
            i iVar = (i) obj;
            if (this.f7286a.equals(iVar.f7286a) && Objects.equals(this.f7287b, iVar.f7287b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f7286a, this.f7287b);
    }
}
