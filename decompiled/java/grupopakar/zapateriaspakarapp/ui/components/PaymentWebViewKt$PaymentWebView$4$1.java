package com.grupopakar.zapateriaspakarapp.ui.components;

import com.multiplatform.webview.web.WebViewState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PaymentWebView.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.ui.components.PaymentWebViewKt$PaymentWebView$4$1", f = "PaymentWebView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class PaymentWebViewKt$PaymentWebView$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $onClose;
    final /* synthetic */ Function0<Unit> $onPaymentCart;
    final /* synthetic */ Function0<Unit> $onPaymentFailure;
    final /* synthetic */ Function0<Unit> $onPaymentSuccess;
    final /* synthetic */ Function1<String, Unit> $urlChange;
    final /* synthetic */ WebViewState $webViewState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    PaymentWebViewKt$PaymentWebView$4$1(WebViewState webViewState, Function1<? super String, Unit> function1, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Function0<Unit> function04, Continuation<? super PaymentWebViewKt$PaymentWebView$4$1> continuation) {
        super(2, continuation);
        this.$webViewState = webViewState;
        this.$urlChange = function1;
        this.$onPaymentSuccess = function0;
        this.$onPaymentCart = function02;
        this.$onPaymentFailure = function03;
        this.$onClose = function04;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaymentWebViewKt$PaymentWebView$4$1(this.$webViewState, this.$urlChange, this.$onPaymentSuccess, this.$onPaymentCart, this.$onPaymentFailure, this.$onClose, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PaymentWebViewKt$PaymentWebView$4$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
        this.$urlChange.invoke(lastLoadedUrl);
        String str = lastLoadedUrl;
        if (StringsKt.contains$default((CharSequence) str, (CharSequence) "myapp://payment/success", false, 2, (Object) null)) {
            this.$onPaymentSuccess.invoke();
        } else if (StringsKt.contains$default((CharSequence) str, (CharSequence) "https://www.grupopakar.com/?estatus=true", false, 2, (Object) null)) {
            this.$onPaymentSuccess.invoke();
        } else if (StringsKt.contains$default((CharSequence) str, (CharSequence) "myapp://payment/cart", false, 2, (Object) null)) {
            this.$onPaymentCart.invoke();
        } else if (StringsKt.contains$default((CharSequence) str, (CharSequence) "failure", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str, (CharSequence) "cancel", false, 2, (Object) null)) {
            this.$onPaymentFailure.invoke();
            this.$onClose.invoke();
        }
        return Unit.INSTANCE;
    }
}
