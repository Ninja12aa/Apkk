package androidx.camera.core.featuregroup.impl;

import O.K;
import R.g;
import R.j;
import android.util.Size;
import android.view.Surface;
import com.google.common.util.concurrent.ListenableFuture;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeatureCombinationQuery.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/camera/core/featuregroup/impl/b;", "LO/K;", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b extends K {
    public b(Size size, int i10) {
        super(size, i10);
    }

    @Override // O.K
    public final ListenableFuture<Surface> f() {
        g.a aVar = g.f6424a;
        j.c cVar = j.c.f6431b;
        Intrinsics.checkNotNullExpressionValue(cVar, "immediateFuture(...)");
        return cVar;
    }
}
