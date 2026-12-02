package V3;

import S3.E;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.Date;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: V3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0623a implements E {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f4594H;

    public /* synthetic */ C0623a(int i6) {
        this.f4594H = i6;
    }

    @Override // S3.E
    public final S3.D create(S3.l lVar, Z3.a aVar) {
        Type componentType;
        switch (this.f4594H) {
            case 0:
                Type type = aVar.f5348b;
                boolean z3 = type instanceof GenericArrayType;
                if (!z3 && (!(type instanceof Class) || !((Class) type).isArray())) {
                    return null;
                }
                if (z3) {
                    componentType = ((GenericArrayType) type).getGenericComponentType();
                } else {
                    componentType = ((Class) type).getComponentType();
                }
                return new C0624b(lVar, lVar.c(new Z3.a(componentType)), U3.d.g(componentType));
            case 1:
                if (aVar.f5347a == Date.class) {
                    return new C0626d();
                }
                return null;
            case 2:
                Class cls = aVar.f5347a;
                if (Enum.class.isAssignableFrom(cls) && cls != Enum.class) {
                    if (!cls.isEnum()) {
                        cls = cls.getSuperclass();
                    }
                    return new k(cls);
                }
                return null;
            case 3:
                if (aVar.f5347a == java.sql.Date.class) {
                    return new Y3.a(0);
                }
                return null;
            case 4:
                if (aVar.f5347a == Time.class) {
                    return new Y3.a(1);
                }
                return null;
            default:
                if (aVar.f5347a == Timestamp.class) {
                    return new Y3.a(lVar.c(new Z3.a(Date.class)));
                }
                return null;
        }
    }
}
