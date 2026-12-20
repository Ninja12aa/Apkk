package p394yd;

import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.c;

/* JADX INFO: compiled from: PackageFragmentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class H {
    public static final void a(@NotNull D d10, @NotNull c fqName, @NotNull ArrayList packageFragments) {
        Intrinsics.checkNotNullParameter(d10, "<this>");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(packageFragments, "packageFragments");
        if (d10 instanceof I) {
            ((I) d10).b(fqName, packageFragments);
        } else {
            packageFragments.addAll(d10.a(fqName));
        }
    }

    public static final boolean b(@NotNull D d10, @NotNull c fqName) {
        Intrinsics.checkNotNullParameter(d10, "<this>");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return d10 instanceof I ? ((I) d10).c(fqName) : c(d10, fqName).isEmpty();
    }

    @NotNull
    public static final ArrayList c(@NotNull D d10, @NotNull c fqName) {
        Intrinsics.checkNotNullParameter(d10, "<this>");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        ArrayList arrayList = new ArrayList();
        a(d10, fqName, arrayList);
        return arrayList;
    }
}
