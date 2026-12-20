package p107gc;

import com.usdk_nimbusds.jose.Requirement;
import java.io.Serializable;
import net.jcip.annotations.Immutable;

/* JADX INFO: renamed from: gc.y4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
@Immutable
public final class C2848y4 implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C2848y4 f28535b = new C2848y4("EC", Requirement.RECOMMENDED);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C2848y4 f28536c = new C2848y4("RSA", Requirement.REQUIRED);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C2848y4 f28537d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C2848y4 f28538e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28539a;

    static {
        Requirement requirement = Requirement.OPTIONAL;
        f28537d = new C2848y4("oct", requirement);
        f28538e = new C2848y4("OKP", requirement);
    }

    public C2848y4(String str, Requirement requirement) {
        if (str == null) {
            throw new IllegalArgumentException("The key type value must not be null");
        }
        this.f28539a = str;
    }

    public static C2848y4 a(String str) {
        C2848y4 c2848y4 = f28535b;
        if (str.equals(c2848y4.f28539a)) {
            return c2848y4;
        }
        C2848y4 c2848y5 = f28536c;
        if (str.equals(c2848y5.f28539a)) {
            return c2848y5;
        }
        C2848y4 c2848y6 = f28537d;
        if (str.equals(c2848y6.f28539a)) {
            return c2848y6;
        }
        C2848y4 c2848y7 = f28538e;
        return str.equals(c2848y7.f28539a) ? c2848y7 : new C2848y4(str, null);
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof C2848y4)) {
            if (this.f28539a.equals(obj.toString())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f28539a.hashCode();
    }

    public final String toString() {
        return this.f28539a;
    }
}
