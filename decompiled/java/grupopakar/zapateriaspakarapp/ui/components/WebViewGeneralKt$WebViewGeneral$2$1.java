package com.grupopakar.zapateriaspakarapp.ui.components;

import com.grupopakar.zapateriaspakarapp.models.UserModel;
import com.multiplatform.webview.web.WebViewState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: WebViewGeneral.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.ui.components.WebViewGeneralKt$WebViewGeneral$2$1", f = "WebViewGeneral.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class WebViewGeneralKt$WebViewGeneral$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<String, Unit> $urlChange;
    final /* synthetic */ WebViewState $webViewState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    WebViewGeneralKt$WebViewGeneral$2$1(WebViewState webViewState, Function1<? super String, Unit> function1, Continuation<? super WebViewGeneralKt$WebViewGeneral$2$1> continuation) {
        super(2, continuation);
        this.$webViewState = webViewState;
        this.$urlChange = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WebViewGeneralKt$WebViewGeneral$2$1(this.$webViewState, this.$urlChange, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WebViewGeneralKt$WebViewGeneral$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        String lastLoadedUrl = this.$webViewState.getLastLoadedUrl();
        if (lastLoadedUrl == null) {
            lastLoadedUrl = "";
        }
        String str = lastLoadedUrl;
        this.$urlChange.invoke(str);
        UserModel.setUser$default(UserModel.INSTANCE, null, null, null, null, 0, null, null, null, null, str, null, 1535, null);
        return Unit.INSTANCE;
    }
}
