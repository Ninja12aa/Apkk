package com.stripe.android.ui.core.elements;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* compiled from: TextFieldController.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "", "fieldState", "Lcom/stripe/android/ui/core/elements/TextFieldState;", "hasFocus"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.stripe.android.ui.core.elements.TextFieldController$visibleError$1", f = "TextFieldController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
final class TextFieldController$visibleError$1 extends SuspendLambda implements Function3<TextFieldState, Boolean, Continuation<? super Boolean>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    public TextFieldController$visibleError$1(Continuation<? super TextFieldController$visibleError$1> continuation) {
        super(3, continuation);
    }

    public final Object invoke(TextFieldState textFieldState, boolean z, Continuation<? super Boolean> continuation) {
        TextFieldController$visibleError$1 textFieldController$visibleError$1 = new TextFieldController$visibleError$1(continuation);
        textFieldController$visibleError$1.L$0 = textFieldState;
        textFieldController$visibleError$1.Z$0 = z;
        return textFieldController$visibleError$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(TextFieldState textFieldState, Boolean bool, Continuation<? super Boolean> continuation) {
        return invoke(textFieldState, bool.booleanValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return Boxing.boxBoolean(((TextFieldState) this.L$0).shouldShowError(this.Z$0));
    }
}
