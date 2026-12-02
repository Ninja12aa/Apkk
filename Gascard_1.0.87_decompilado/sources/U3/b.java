package U3;

import java.io.Serializable;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b implements ParameterizedType, Serializable {

    /* renamed from: H, reason: collision with root package name */
    public final Type f4434H;

    /* renamed from: L, reason: collision with root package name */
    public final Type f4435L;

    /* renamed from: M, reason: collision with root package name */
    public final Type[] f4436M;

    public b(Type type, Type type2, Type... typeArr) {
        Type a6;
        boolean z3;
        Objects.requireNonNull(type2);
        if (type2 instanceof Class) {
            Class cls = (Class) type2;
            boolean z4 = true;
            if (!Modifier.isStatic(cls.getModifiers()) && cls.getEnclosingClass() != null) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (type == null && !z3) {
                z4 = false;
            }
            d.b(z4);
        }
        if (type == null) {
            a6 = null;
        } else {
            a6 = d.a(type);
        }
        this.f4434H = a6;
        this.f4435L = d.a(type2);
        Type[] typeArr2 = (Type[]) typeArr.clone();
        this.f4436M = typeArr2;
        int length = typeArr2.length;
        for (int i6 = 0; i6 < length; i6++) {
            Objects.requireNonNull(this.f4436M[i6]);
            d.c(this.f4436M[i6]);
            Type[] typeArr3 = this.f4436M;
            typeArr3[i6] = d.a(typeArr3[i6]);
        }
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof ParameterizedType) && d.d(this, (ParameterizedType) obj)) {
            return true;
        }
        return false;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type[] getActualTypeArguments() {
        return (Type[]) this.f4436M.clone();
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getOwnerType() {
        return this.f4434H;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getRawType() {
        return this.f4435L;
    }

    public final int hashCode() {
        int i6;
        int hashCode = Arrays.hashCode(this.f4436M) ^ this.f4435L.hashCode();
        Type type = this.f4434H;
        if (type != null) {
            i6 = type.hashCode();
        } else {
            i6 = 0;
        }
        return hashCode ^ i6;
    }

    public final String toString() {
        Type[] typeArr = this.f4436M;
        int length = typeArr.length;
        Type type = this.f4435L;
        if (length == 0) {
            return d.j(type);
        }
        StringBuilder sb = new StringBuilder((length + 1) * 30);
        sb.append(d.j(type));
        sb.append("<");
        sb.append(d.j(typeArr[0]));
        for (int i6 = 1; i6 < length; i6++) {
            sb.append(", ");
            sb.append(d.j(typeArr[i6]));
        }
        sb.append(">");
        return sb.toString();
    }
}
