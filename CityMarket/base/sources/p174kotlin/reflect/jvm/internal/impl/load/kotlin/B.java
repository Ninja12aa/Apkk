package p174kotlin.reflect.jvm.internal.impl.load.kotlin;

import Wd.e;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.builtins.jvm.c;
import p174kotlin.reflect.jvm.internal.impl.name.b;
import p394yd.InterfaceC3364b;

/* JADX INFO: compiled from: methodSignatureBuildingUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class B {
    @NotNull
    public static final String a(@NotNull F f10, @NotNull InterfaceC3364b classDescriptor, @NotNull String jvmDescriptor) {
        String strA;
        Intrinsics.checkNotNullParameter(f10, "<this>");
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        Intrinsics.checkNotNullParameter(jvmDescriptor, "jvmDescriptor");
        Intrinsics.checkNotNullParameter(classDescriptor, "<this>");
        c cVar = c.f31518a;
        p174kotlin.reflect.jvm.internal.impl.name.c cVarG = e.g(classDescriptor);
        cVar.getClass();
        b bVarE = c.e(cVarG.f32390a);
        if (bVarE != null) {
            strA = Xd.c.f(bVarE);
            Intrinsics.checkNotNullExpressionValue(strA, "internalNameByClassId(...)");
        } else {
            strA = l.a(classDescriptor, H.f31719a);
        }
        f10.getClass();
        return F.h(strA, jvmDescriptor);
    }
}
