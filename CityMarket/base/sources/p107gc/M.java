package p107gc;

import com.usdk_nimbusds.jose.Requirement;
import java.io.Serializable;
import net.jcip.annotations.Immutable;

/* JADX INFO: loaded from: classes3.dex */
@Immutable
public class M implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final M f27866b = new M("none", Requirement.REQUIRED);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27867a;

    public M(String str) {
        this(str, null);
    }

    public M(String str, Requirement requirement) {
        if (str == null) {
            throw new IllegalArgumentException("The algorithm name must not be null");
        }
        this.f27867a = str;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof M)) {
            if (this.f27867a.equals(obj.toString())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f27867a.hashCode();
    }

    public final String toString() {
        return this.f27867a;
    }
}
