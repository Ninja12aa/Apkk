package p174kotlin.reflect.jvm.internal.impl.load.java;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.b;
import p174kotlin.reflect.jvm.internal.impl.name.c;
import p174kotlin.text.n;
import p189le.a;

/* JADX INFO: compiled from: JvmAbi.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final E f31589a = new E();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final c f31590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final b f31591c;

    static {
        c cVar = new c("kotlin.jvm.JvmField");
        f31590b = cVar;
        b.f32384d.getClass();
        b.a.b(cVar);
        b.a.b(new c("kotlin.reflect.jvm.internal.ReflectionFactoryImpl"));
        f31591c = b.a.a("kotlin/jvm/internal/RepeatableContainer", false);
    }

    private E() {
    }

    @NotNull
    public static final String a(@NotNull String propertyName) {
        Intrinsics.checkNotNullParameter(propertyName, "propertyName");
        if (c(propertyName)) {
            return propertyName;
        }
        return "get" + a.a(propertyName);
    }

    @NotNull
    public static final String b(@NotNull String propertyName) {
        String strA;
        Intrinsics.checkNotNullParameter(propertyName, "propertyName");
        StringBuilder sb2 = new StringBuilder("set");
        if (c(propertyName)) {
            strA = propertyName.substring(2);
            Intrinsics.checkNotNullExpressionValue(strA, "substring(...)");
        } else {
            strA = a.a(propertyName);
        }
        sb2.append(strA);
        return sb2.toString();
    }

    public static final boolean c(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (!n.q(name, "is", false) || name.length() == 2) {
            return false;
        }
        char cCharAt = name.charAt(2);
        return Intrinsics.f(97, cCharAt) > 0 || Intrinsics.f(cCharAt, 122) > 0;
    }
}
