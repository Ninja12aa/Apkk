package Ed;

import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReflectJavaField.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class A extends C implements Md.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Field f1742a;

    public A(@NotNull Field member) {
        Intrinsics.checkNotNullParameter(member, "member");
        this.f1742a = member;
    }

    @Override // Md.n
    public final boolean A() {
        return this.f1742a.isEnumConstant();
    }

    @Override // Ed.C
    public final Member J() {
        return this.f1742a;
    }

    @Override // Md.n
    public final Md.w getType() {
        H.a aVar = H.f1749a;
        Type genericType = this.f1742a.getGenericType();
        Intrinsics.checkNotNullExpressionValue(genericType, "getGenericType(...)");
        aVar.getClass();
        return H.a.a(genericType);
    }
}
