package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.runtime.MutableState;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.UserViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AddressAddScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.AddressAddScreenKt$AddressAddScreen$2$1", f = "AddressAddScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class AddressAddScreenKt$AddressAddScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $cp$delegate;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    final /* synthetic */ UserViewModel $userViewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AddressAddScreenKt$AddressAddScreen$2$1(UserViewModel userViewModel, NavigationViewModel navigationViewModel, MutableState<String> mutableState, Continuation<? super AddressAddScreenKt$AddressAddScreen$2$1> continuation) {
        super(2, continuation);
        this.$userViewModel = userViewModel;
        this.$navigationViewModel = navigationViewModel;
        this.$cp$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AddressAddScreenKt$AddressAddScreen$2$1(this.$userViewModel, this.$navigationViewModel, this.$cp$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AddressAddScreenKt$AddressAddScreen$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String AddressAddScreen$lambda$10;
        String AddressAddScreen$lambda$102;
        String AddressAddScreen$lambda$103;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AddressAddScreen$lambda$10 = AddressAddScreenKt.AddressAddScreen$lambda$10(this.$cp$delegate);
            if (AddressAddScreen$lambda$10.length() > 0) {
                AddressAddScreen$lambda$102 = AddressAddScreenKt.AddressAddScreen$lambda$10(this.$cp$delegate);
                if (AddressAddScreen$lambda$102.length() > 4) {
                    UserViewModel userViewModel = this.$userViewModel;
                    NavigationViewModel navigationViewModel = this.$navigationViewModel;
                    AddressAddScreen$lambda$103 = AddressAddScreenKt.AddressAddScreen$lambda$10(this.$cp$delegate);
                    userViewModel.getColony(navigationViewModel, AddressAddScreen$lambda$103);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
