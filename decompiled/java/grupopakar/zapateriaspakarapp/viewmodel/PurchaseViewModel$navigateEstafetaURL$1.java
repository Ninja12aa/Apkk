package com.grupopakar.zapateriaspakarapp.viewmodel;

import androidx.compose.ui.platform.ClipboardManager;
import androidx.compose.ui.text.AnnotatedString;
import com.grupopakar.zapateriaspakarapp.enums.SnackbarType;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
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

/* compiled from: PurchaseViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.viewmodel.PurchaseViewModel$navigateEstafetaURL$1", f = "PurchaseViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class PurchaseViewModel$navigateEstafetaURL$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ClipboardManager $clipboardManager;
    final /* synthetic */ String $guia;
    final /* synthetic */ Function1<String, Unit> $navigateWebView;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    PurchaseViewModel$navigateEstafetaURL$1(NavigationViewModel navigationViewModel, ClipboardManager clipboardManager, String str, Function1<? super String, Unit> function1, Continuation<? super PurchaseViewModel$navigateEstafetaURL$1> continuation) {
        super(2, continuation);
        this.$navigationViewModel = navigationViewModel;
        this.$clipboardManager = clipboardManager;
        this.$guia = str;
        this.$navigateWebView = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PurchaseViewModel$navigateEstafetaURL$1(this.$navigationViewModel, this.$clipboardManager, this.$guia, this.$navigateWebView, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PurchaseViewModel$navigateEstafetaURL$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.$navigationViewModel.showMessage(Strings.accion_codigo_rastreo_copiado, SnackbarType.SUCCESS);
        this.$clipboardManager.setText(new AnnotatedString(this.$guia, null, 2, null));
        this.$navigateWebView.invoke(Strings.accion_url_estafeta_rastreo);
        return Unit.INSTANCE;
    }
}
