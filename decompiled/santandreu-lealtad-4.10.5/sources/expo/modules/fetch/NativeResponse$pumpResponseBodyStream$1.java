package expo.modules.fetch;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: NativeResponse.kt */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "expo.modules.fetch.NativeResponse", f = "NativeResponse.kt", i = {0}, l = {197}, m = "pumpResponseBodyStream", n = {"stream"}, s = {"L$0"})
/* loaded from: classes4.dex */
final class NativeResponse$pumpResponseBodyStream$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ NativeResponse this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NativeResponse$pumpResponseBodyStream$1(NativeResponse nativeResponse, Continuation<? super NativeResponse$pumpResponseBodyStream$1> continuation) {
        super(continuation);
        this.this$0 = nativeResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object pumpResponseBodyStream;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        pumpResponseBodyStream = this.this$0.pumpResponseBodyStream(null, this);
        return pumpResponseBodyStream;
    }
}
