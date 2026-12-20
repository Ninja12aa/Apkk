package Zd;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MemberScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class n {
    @Nullable
    public static final HashSet a(@NotNull Iterable iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        HashSet hashSet = new HashSet();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Set<p174kotlin.reflect.jvm.internal.impl.name.f> setE = ((l) it.next()).e();
            if (setE == null) {
                return null;
            }
            p174kotlin.collections.u.q(setE, hashSet);
        }
        return hashSet;
    }
}
