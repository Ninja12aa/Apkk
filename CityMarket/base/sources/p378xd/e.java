package p378xd;

import Td.i;
import java.util.LinkedHashSet;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.b;
import p394yd.InterfaceC3364b;

/* JADX INFO: compiled from: CompanionObjectMappingUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class e {
    public static final boolean a(@NotNull d dVar, @NotNull InterfaceC3364b classDescriptor) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        if (i.l(classDescriptor)) {
            dVar.getClass();
            LinkedHashSet linkedHashSet = d.f37419b;
            b bVarF = Wd.e.f(classDescriptor);
            if (CollectionsKt.B(linkedHashSet, bVarF != null ? bVarF.e() : null)) {
                return true;
            }
        }
        return false;
    }
}
