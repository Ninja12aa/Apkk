package V3;

import S3.E;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: V3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0625c implements E {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f4599H;

    /* renamed from: L, reason: collision with root package name */
    public final io.sentry.internal.debugmeta.b f4600L;

    public /* synthetic */ C0625c(io.sentry.internal.debugmeta.b bVar, int i6) {
        this.f4599H = i6;
        this.f4600L = bVar;
    }

    public static S3.D a(io.sentry.internal.debugmeta.b bVar, S3.l lVar, Z3.a aVar, T3.a aVar2) {
        S3.D d6;
        Object n6 = bVar.A(new Z3.a(aVar2.value())).n();
        boolean nullSafe = aVar2.nullSafe();
        if (n6 instanceof S3.D) {
            d6 = (S3.D) n6;
        } else if (n6 instanceof E) {
            d6 = ((E) n6).create(lVar, aVar);
        } else if (n6 instanceof r1.b) {
            x xVar = new x((r1.b) n6, lVar, aVar, null, nullSafe);
            nullSafe = false;
            d6 = xVar;
        } else {
            throw new IllegalArgumentException("Invalid attempt to bind an instance of " + n6.getClass().getName() + " as a @JsonAdapter for " + U3.d.j(aVar.f5348b) + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
        }
        if (d6 != null && nullSafe) {
            return new S3.j(d6, 2);
        }
        return d6;
    }

    @Override // S3.E
    public final S3.D create(S3.l lVar, Z3.a aVar) {
        Type[] typeArr;
        S3.D d6;
        int i6 = this.f4599H;
        Type type = Object.class;
        io.sentry.internal.debugmeta.b bVar = this.f4600L;
        switch (i6) {
            case 0:
                Type type2 = aVar.f5348b;
                Class cls = aVar.f5347a;
                if (!Collection.class.isAssignableFrom(cls)) {
                    return null;
                }
                if (type2 instanceof WildcardType) {
                    type2 = ((WildcardType) type2).getUpperBounds()[0];
                }
                U3.d.b(Collection.class.isAssignableFrom(cls));
                Type i7 = U3.d.i(type2, cls, U3.d.f(type2, cls, Collection.class), new HashMap());
                if (i7 instanceof ParameterizedType) {
                    type = ((ParameterizedType) i7).getActualTypeArguments()[0];
                }
                return new C0624b(lVar, type, lVar.c(new Z3.a(type)), bVar.A(aVar));
            case 1:
                T3.a aVar2 = (T3.a) aVar.f5347a.getAnnotation(T3.a.class);
                if (aVar2 == null) {
                    return null;
                }
                return a(bVar, lVar, aVar, aVar2);
            default:
                Type type3 = aVar.f5348b;
                Class cls2 = aVar.f5347a;
                if (!Map.class.isAssignableFrom(cls2)) {
                    return null;
                }
                if (type3 == Properties.class) {
                    typeArr = new Type[]{String.class, String.class};
                } else {
                    if (type3 instanceof WildcardType) {
                        type3 = ((WildcardType) type3).getUpperBounds()[0];
                    }
                    U3.d.b(Map.class.isAssignableFrom(cls2));
                    Type i8 = U3.d.i(type3, cls2, U3.d.f(type3, cls2, Map.class), new HashMap());
                    if (i8 instanceof ParameterizedType) {
                        typeArr = ((ParameterizedType) i8).getActualTypeArguments();
                    } else {
                        typeArr = new Type[]{type, type};
                    }
                }
                Type type4 = typeArr[0];
                if (type4 != Boolean.TYPE && type4 != Boolean.class) {
                    d6 = lVar.c(new Z3.a(type4));
                } else {
                    d6 = D.f4571c;
                }
                S3.D c6 = lVar.c(new Z3.a(typeArr[1]));
                U3.p A6 = bVar.A(aVar);
                Type[] typeArr2 = typeArr;
                return new k(this, lVar, typeArr2[0], d6, typeArr2[1], c6, A6);
        }
    }
}
