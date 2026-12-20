package androidx.camera.camera2.pipe.media;

import android.hardware.camera2.params.MultiResolutionStreamInfo;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Function1 {
    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MultiResolutionStreamInfo it = (MultiResolutionStreamInfo) obj;
        e.a aVar = e.f13326k;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getPhysicalCameraId() + ":w" + it.getWidth() + 'h' + it.getHeight();
    }
}
