package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.runtime.MutableState;
import com.grupopakar.zapateriaspakarapp.dto.GeneralCPDTO;
import com.grupopakar.zapateriaspakarapp.dto.UserAddressDTO;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AddressAddScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.AddressAddScreenKt$AddressAddScreen$4$1", f = "AddressAddScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class AddressAddScreenKt$AddressAddScreen$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<GeneralCPDTO> $cpGeneralSelecte$delegate;
    final /* synthetic */ UserAddressDTO $direccion;
    final /* synthetic */ MutableState<String> $estado$delegate;
    final /* synthetic */ MutableState<Boolean> $initialLoadDone$delegate;
    final /* synthetic */ MutableState<String> $municipio$delegate;
    final /* synthetic */ MutableState<String> $selectedColonia$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AddressAddScreenKt$AddressAddScreen$4$1(UserAddressDTO userAddressDTO, MutableState<GeneralCPDTO> mutableState, MutableState<Boolean> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<String> mutableState5, Continuation<? super AddressAddScreenKt$AddressAddScreen$4$1> continuation) {
        super(2, continuation);
        this.$direccion = userAddressDTO;
        this.$cpGeneralSelecte$delegate = mutableState;
        this.$initialLoadDone$delegate = mutableState2;
        this.$selectedColonia$delegate = mutableState3;
        this.$municipio$delegate = mutableState4;
        this.$estado$delegate = mutableState5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AddressAddScreenKt$AddressAddScreen$4$1(this.$direccion, this.$cpGeneralSelecte$delegate, this.$initialLoadDone$delegate, this.$selectedColonia$delegate, this.$municipio$delegate, this.$estado$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AddressAddScreenKt$AddressAddScreen$4$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GeneralCPDTO AddressAddScreen$lambda$50;
        boolean AddressAddScreen$lambda$59;
        GeneralCPDTO AddressAddScreen$lambda$502;
        GeneralCPDTO AddressAddScreen$lambda$503;
        GeneralCPDTO AddressAddScreen$lambda$504;
        UserAddressDTO userAddressDTO;
        String colonia;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AddressAddScreen$lambda$50 = AddressAddScreenKt.AddressAddScreen$lambda$50(this.$cpGeneralSelecte$delegate);
            if (AddressAddScreen$lambda$50 != null) {
                AddressAddScreen$lambda$59 = AddressAddScreenKt.AddressAddScreen$lambda$59(this.$initialLoadDone$delegate);
                if (AddressAddScreen$lambda$59 || (userAddressDTO = this.$direccion) == null || (colonia = userAddressDTO.getColonia()) == null || colonia.length() <= 0) {
                    MutableState<String> mutableState = this.$selectedColonia$delegate;
                    AddressAddScreen$lambda$502 = AddressAddScreenKt.AddressAddScreen$lambda$50(this.$cpGeneralSelecte$delegate);
                    Intrinsics.checkNotNull(AddressAddScreen$lambda$502);
                    mutableState.setValue(AddressAddScreen$lambda$502.getColonia());
                    MutableState<String> mutableState2 = this.$municipio$delegate;
                    AddressAddScreen$lambda$503 = AddressAddScreenKt.AddressAddScreen$lambda$50(this.$cpGeneralSelecte$delegate);
                    Intrinsics.checkNotNull(AddressAddScreen$lambda$503);
                    mutableState2.setValue(AddressAddScreen$lambda$503.getMunicipio());
                    MutableState<String> mutableState3 = this.$estado$delegate;
                    AddressAddScreen$lambda$504 = AddressAddScreenKt.AddressAddScreen$lambda$50(this.$cpGeneralSelecte$delegate);
                    Intrinsics.checkNotNull(AddressAddScreen$lambda$504);
                    mutableState3.setValue(AddressAddScreen$lambda$504.getEstado());
                } else {
                    this.$selectedColonia$delegate.setValue(this.$direccion.getColonia());
                    this.$municipio$delegate.setValue(this.$direccion.getMunicipio());
                    this.$estado$delegate.setValue(this.$direccion.getEstado());
                    AddressAddScreenKt.AddressAddScreen$lambda$60(this.$initialLoadDone$delegate, true);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
