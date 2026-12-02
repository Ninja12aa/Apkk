package U3;

import java.io.Serializable;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a implements GenericArrayType, Serializable {

    /* renamed from: H, reason: collision with root package name */
    public final Type f4433H;

    public a(Type type) {
        Objects.requireNonNull(type);
        this.f4433H = d.a(type);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof GenericArrayType) && d.d(this, (GenericArrayType) obj)) {
            return true;
        }
        return false;
    }

    @Override // java.lang.reflect.GenericArrayType
    public final Type getGenericComponentType() {
        return this.f4433H;
    }

    public final int hashCode() {
        return this.f4433H.hashCode();
    }

    public final String toString() {
        return d.j(this.f4433H) + "[]";
    }
}
