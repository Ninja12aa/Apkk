package p157je;

import Ud.b;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;
import p174kotlin.reflect.jvm.internal.impl.types.p0;
import p174kotlin.reflect.jvm.internal.impl.types.r0;
import p174kotlin.reflect.jvm.internal.impl.types.w0;
import p174kotlin.reflect.jvm.internal.impl.types.y0;

/* JADX INFO: compiled from: CapturedTypeApproximation.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends r0 {
    @Override // p174kotlin.reflect.jvm.internal.impl.types.r0
    public final w0 h(p0 key) {
        Intrinsics.checkNotNullParameter(key, "key");
        b bVar = key instanceof b ? (b) key : null;
        if (bVar == null) {
            return null;
        }
        return bVar.u().c() ? new y0(Variance.OUT_VARIANCE, bVar.u().getType()) : bVar.u();
    }
}
