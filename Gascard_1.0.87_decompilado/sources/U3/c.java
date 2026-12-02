package U3;

import java.io.Serializable;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c implements WildcardType, Serializable {

    /* renamed from: H, reason: collision with root package name */
    public final Type f4437H;

    /* renamed from: L, reason: collision with root package name */
    public final Type f4438L;

    public c(Type[] typeArr, Type[] typeArr2) {
        boolean z3;
        boolean z4;
        if (typeArr2.length <= 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        d.b(z3);
        if (typeArr.length == 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        d.b(z4);
        if (typeArr2.length == 1) {
            Objects.requireNonNull(typeArr2[0]);
            d.c(typeArr2[0]);
            d.b(typeArr[0] == Object.class);
            this.f4438L = d.a(typeArr2[0]);
            this.f4437H = Object.class;
            return;
        }
        Objects.requireNonNull(typeArr[0]);
        d.c(typeArr[0]);
        this.f4438L = null;
        this.f4437H = d.a(typeArr[0]);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof WildcardType) && d.d(this, (WildcardType) obj)) {
            return true;
        }
        return false;
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getLowerBounds() {
        Type type = this.f4438L;
        if (type != null) {
            return new Type[]{type};
        }
        return d.f4439a;
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getUpperBounds() {
        return new Type[]{this.f4437H};
    }

    public final int hashCode() {
        int i6;
        Type type = this.f4438L;
        if (type != null) {
            i6 = type.hashCode() + 31;
        } else {
            i6 = 1;
        }
        return i6 ^ (this.f4437H.hashCode() + 31);
    }

    public final String toString() {
        Type type = this.f4438L;
        if (type != null) {
            return "? super " + d.j(type);
        }
        Type type2 = this.f4437H;
        if (type2 == Object.class) {
            return "?";
        }
        return "? extends " + d.j(type2);
    }
}
