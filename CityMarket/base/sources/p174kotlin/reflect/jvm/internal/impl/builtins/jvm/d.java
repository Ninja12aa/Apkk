package p174kotlin.reflect.jvm.internal.impl.builtins.jvm;

import Td.i;
import Wd.e;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.b;
import p174kotlin.reflect.jvm.internal.impl.name.c;
import p378xd.j;
import p394yd.InterfaceC3364b;

/* JADX INFO: compiled from: JavaToKotlinClassMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final d f31536a = new d();

    private d() {
    }

    @NotNull
    public static InterfaceC3364b a(@NotNull InterfaceC3364b readOnly) {
        Intrinsics.checkNotNullParameter(readOnly, "readOnly");
        p174kotlin.reflect.jvm.internal.impl.name.d dVarG = i.g(readOnly);
        c.f31518a.getClass();
        c cVar = c.f31529l.get(dVarG);
        if (cVar != null) {
            InterfaceC3364b interfaceC3364bJ = e.e(readOnly).j(cVar);
            Intrinsics.checkNotNullExpressionValue(interfaceC3364bJ, "getBuiltInClassByFqName(...)");
            return interfaceC3364bJ;
        }
        throw new IllegalArgumentException("Given class " + readOnly + " is not a read-only collection");
    }

    public static boolean b(@NotNull InterfaceC3364b mutable) {
        Intrinsics.checkNotNullParameter(mutable, "mutable");
        c cVar = c.f31518a;
        p174kotlin.reflect.jvm.internal.impl.name.d dVarG = i.g(mutable);
        cVar.getClass();
        return c.f31528k.containsKey(dVarG);
    }

    public static InterfaceC3364b c(d dVar, c fqName, j builtIns) {
        dVar.getClass();
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        c.f31518a.getClass();
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        b bVar = c.f31526i.get(fqName.f32390a);
        if (bVar != null) {
            return builtIns.j(bVar.a());
        }
        return null;
    }
}
