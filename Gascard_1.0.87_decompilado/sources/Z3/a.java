package Z3;

import U3.d;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final Class f5347a;

    /* renamed from: b, reason: collision with root package name */
    public final Type f5348b;

    /* renamed from: c, reason: collision with root package name */
    public final int f5349c;

    public a() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) genericSuperclass;
            if (parameterizedType.getRawType() == a.class) {
                Type a6 = d.a(parameterizedType.getActualTypeArguments()[0]);
                this.f5348b = a6;
                this.f5347a = d.g(a6);
                this.f5349c = a6.hashCode();
                return;
            }
        } else if (genericSuperclass == a.class) {
            throw new IllegalStateException("TypeToken must be created with a type argument: new TypeToken<...>() {}; When using code shrinkers (ProGuard, R8, ...) make sure that generic signatures are preserved.");
        }
        throw new IllegalStateException("Must only create direct subclasses of TypeToken");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            if (d.d(this.f5348b, ((a) obj).f5348b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.f5349c;
    }

    public final String toString() {
        return d.j(this.f5348b);
    }

    public a(Type type) {
        Objects.requireNonNull(type);
        Type a6 = d.a(type);
        this.f5348b = a6;
        this.f5347a = d.g(a6);
        this.f5349c = a6.hashCode();
    }
}
