package expo.modules.asset;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: AssetModule.kt */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "expo.modules.asset.AssetModule", f = "AssetModule.kt", i = {0}, l = {72}, m = "toInputStream", n = {"uriString"}, s = {"L$0"})
/* loaded from: classes4.dex */
final class AssetModule$toInputStream$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AssetModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AssetModule$toInputStream$1(AssetModule assetModule, Continuation<? super AssetModule$toInputStream$1> continuation) {
        super(continuation);
        this.this$0 = assetModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object inputStream;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        inputStream = this.this$0.toInputStream(null, this);
        return inputStream;
    }
}
