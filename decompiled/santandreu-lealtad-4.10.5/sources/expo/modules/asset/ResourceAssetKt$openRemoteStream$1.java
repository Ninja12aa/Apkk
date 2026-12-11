package expo.modules.asset;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: ResourceAsset.kt */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "expo.modules.asset.ResourceAssetKt", f = "ResourceAsset.kt", i = {0, 0}, l = {84}, m = "openRemoteStream", n = {"$this$await$iv", "okHttpClient$iv"}, s = {"L$0", "L$1"})
/* loaded from: classes4.dex */
final class ResourceAssetKt$openRemoteStream$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    ResourceAssetKt$openRemoteStream$1(Continuation<? super ResourceAssetKt$openRemoteStream$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return ResourceAssetKt.openRemoteStream(null, this);
    }
}
