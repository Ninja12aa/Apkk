package q7;

import java.util.Objects;

/* renamed from: q7.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1173a {

    /* renamed from: a, reason: collision with root package name */
    public Boolean f15634a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1173a.class != obj.getClass()) {
            return false;
        }
        return this.f15634a.equals(((C1173a) obj).f15634a);
    }

    public final int hashCode() {
        return Objects.hash(this.f15634a);
    }
}
