package p046ce;

import Bd.K;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.c;
import p174kotlin.reflect.jvm.internal.impl.storage.n;
import p394yd.InterfaceC3385x;

/* JADX INFO: renamed from: ce.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DeserializedPackageFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1518q extends K {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1518q(@NotNull c fqName, @NotNull n storageManager, @NotNull InterfaceC3385x module) {
        super(module, fqName);
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(module, "module");
    }

    @NotNull
    public abstract L G0();
}
