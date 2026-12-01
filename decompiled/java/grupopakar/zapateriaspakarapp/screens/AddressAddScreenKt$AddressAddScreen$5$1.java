package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.runtime.MutableState;
import com.grupopakar.zapateriaspakarapp.dto.UserAddressDTO;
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
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.AddressAddScreenKt$AddressAddScreen$5$1", f = "AddressAddScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class AddressAddScreenKt$AddressAddScreen$5$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ UserAddressDTO $direccion;
    final /* synthetic */ MutableState<String> $nI$delegate;
    final /* synthetic */ MutableState<Boolean> $sn$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AddressAddScreenKt$AddressAddScreen$5$1(UserAddressDTO userAddressDTO, MutableState<Boolean> mutableState, MutableState<String> mutableState2, Continuation<? super AddressAddScreenKt$AddressAddScreen$5$1> continuation) {
        super(2, continuation);
        this.$direccion = userAddressDTO;
        this.$sn$delegate = mutableState;
        this.$nI$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AddressAddScreenKt$AddressAddScreen$5$1(this.$direccion, this.$sn$delegate, this.$nI$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AddressAddScreenKt$AddressAddScreen$5$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean AddressAddScreen$lambda$41;
        String str;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        MutableState<String> mutableState = this.$nI$delegate;
        AddressAddScreen$lambda$41 = AddressAddScreenKt.AddressAddScreen$lambda$41(this.$sn$delegate);
        if (AddressAddScreen$lambda$41) {
            str = "SN";
        } else {
            UserAddressDTO userAddressDTO = this.$direccion;
            if (userAddressDTO == null || (str = userAddressDTO.getNumInt()) == null) {
                str = "";
            }
        }
        mutableState.setValue(str);
        return Unit.INSTANCE;
    }
}
