package p145j2;

import android.content.Context;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013ad.b;
import p174kotlin.collections.C2979o;
import p174kotlin.jvm.internal.Intrinsics;
import p333v.n;

/* JADX INFO: compiled from: CustomTabsIntentHelper.kt */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    @Nullable
    public static final String a(@NotNull Context context, boolean z10, @Nullable f fVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        b bVarB = C2979o.b();
        e.f30527a.getClass();
        bVarB.addAll(e.f30528b);
        Set<String> set = fVar.f30529a;
        if (set != null) {
            bVarB.addAll(set);
        }
        return n.a(context, C2979o.a(bVarB), z10);
    }
}
