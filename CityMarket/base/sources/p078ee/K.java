package p078ee;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.storage.n;
import p409zd.c;

/* JADX INFO: compiled from: DeserializedAnnotations.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class K extends C2689a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K(@NotNull n storageManager, @NotNull Function0<? extends List<? extends c>> compute) {
        super(storageManager, compute);
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(compute, "compute");
    }

    @Override // p078ee.C2689a, p409zd.g
    public final boolean isEmpty() {
        return false;
    }
}
