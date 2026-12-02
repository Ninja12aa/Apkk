package r5;

import kotlin.jvm.internal.ClassBasedDeclarationContainer;
import kotlin.reflect.KClass;
import s5.h;
import s5.q;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class a {
    public static final Class a(KClass kClass) {
        h.f(kClass, "<this>");
        Class b7 = ((ClassBasedDeclarationContainer) kClass).b();
        h.d(b7, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return b7;
    }

    public static final Class b(KClass kClass) {
        h.f(kClass, "<this>");
        Class b7 = ((ClassBasedDeclarationContainer) kClass).b();
        if (!b7.isPrimitive()) {
            h.d(b7, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
            return b7;
        }
        String name = b7.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (name.equals("double")) {
                    b7 = Double.class;
                    break;
                }
                break;
            case 104431:
                if (name.equals("int")) {
                    b7 = Integer.class;
                    break;
                }
                break;
            case 3039496:
                if (name.equals("byte")) {
                    b7 = Byte.class;
                    break;
                }
                break;
            case 3052374:
                if (name.equals("char")) {
                    b7 = Character.class;
                    break;
                }
                break;
            case 3327612:
                if (name.equals("long")) {
                    b7 = Long.class;
                    break;
                }
                break;
            case 3625364:
                if (name.equals("void")) {
                    b7 = Void.class;
                    break;
                }
                break;
            case 64711720:
                if (name.equals("boolean")) {
                    b7 = Boolean.class;
                    break;
                }
                break;
            case 97526364:
                if (name.equals("float")) {
                    b7 = Float.class;
                    break;
                }
                break;
            case 109413500:
                if (name.equals("short")) {
                    b7 = Short.class;
                    break;
                }
                break;
        }
        h.d(b7, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
        return b7;
    }

    public static final KClass c(Class cls) {
        h.f(cls, "<this>");
        return q.a(cls);
    }
}
