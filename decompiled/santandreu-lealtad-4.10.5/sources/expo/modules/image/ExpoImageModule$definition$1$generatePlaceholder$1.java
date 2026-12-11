package expo.modules.image;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: ExpoImageModule.kt */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "expo.modules.image.ExpoImageModule", f = "ExpoImageModule.kt", i = {0}, l = {203, 206}, m = "definition$lambda$32$generatePlaceholder", n = {"encoder"}, s = {"L$0"})
/* loaded from: classes4.dex */
final class ExpoImageModule$definition$1$generatePlaceholder$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    ExpoImageModule$definition$1$generatePlaceholder$1(Continuation<? super ExpoImageModule$definition$1$generatePlaceholder$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object definition$lambda$32$generatePlaceholder;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        definition$lambda$32$generatePlaceholder = ExpoImageModule.definition$lambda$32$generatePlaceholder(null, null, null, this);
        return definition$lambda$32$generatePlaceholder;
    }
}
