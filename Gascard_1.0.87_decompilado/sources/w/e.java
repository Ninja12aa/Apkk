package w;

import android.hardware.camera2.params.InputConfiguration;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final InputConfiguration f13856a;

    public e(Object obj) {
        this.f13856a = (InputConfiguration) obj;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        return Objects.equals(this.f13856a, ((e) obj).f13856a);
    }

    public final int hashCode() {
        return this.f13856a.hashCode();
    }

    public final String toString() {
        return this.f13856a.toString();
    }
}
