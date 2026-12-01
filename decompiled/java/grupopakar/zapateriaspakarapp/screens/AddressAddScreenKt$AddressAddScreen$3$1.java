package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.grupopakar.zapateriaspakarapp.dto.GeneralCPDTO;
import com.grupopakar.zapateriaspakarapp.dto.UserAddressDTO;
import com.grupopakar.zapateriaspakarapp.viewmodel.UserState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AddressAddScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.AddressAddScreenKt$AddressAddScreen$3$1", f = "AddressAddScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class AddressAddScreenKt$AddressAddScreen$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<List<String>> $colonias$delegate;
    final /* synthetic */ MutableState<String> $cp$delegate;
    final /* synthetic */ MutableState<GeneralCPDTO> $cpGeneralSelecte$delegate;
    final /* synthetic */ UserAddressDTO $direccion;
    final /* synthetic */ State<UserState> $state$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AddressAddScreenKt$AddressAddScreen$3$1(UserAddressDTO userAddressDTO, State<UserState> state, MutableState<List<String>> mutableState, MutableState<GeneralCPDTO> mutableState2, MutableState<String> mutableState3, Continuation<? super AddressAddScreenKt$AddressAddScreen$3$1> continuation) {
        super(2, continuation);
        this.$direccion = userAddressDTO;
        this.$state$delegate = state;
        this.$colonias$delegate = mutableState;
        this.$cpGeneralSelecte$delegate = mutableState2;
        this.$cp$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AddressAddScreenKt$AddressAddScreen$3$1(this.$direccion, this.$state$delegate, this.$colonias$delegate, this.$cpGeneralSelecte$delegate, this.$cp$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AddressAddScreenKt$AddressAddScreen$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UserState AddressAddScreen$lambda$2;
        String str;
        UserState AddressAddScreen$lambda$22;
        UserState AddressAddScreen$lambda$23;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AddressAddScreen$lambda$2 = AddressAddScreenKt.AddressAddScreen$lambda$2(this.$state$delegate);
            if (AddressAddScreen$lambda$2.getColony() != null) {
                MutableState<List<String>> mutableState = this.$colonias$delegate;
                AddressAddScreen$lambda$22 = AddressAddScreenKt.AddressAddScreen$lambda$2(this.$state$delegate);
                List<GeneralCPDTO> colony = AddressAddScreen$lambda$22.getColony();
                Intrinsics.checkNotNull(colony);
                List<GeneralCPDTO> list = colony;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((GeneralCPDTO) it.next()).getColonia());
                }
                mutableState.setValue(arrayList);
                MutableState<GeneralCPDTO> mutableState2 = this.$cpGeneralSelecte$delegate;
                AddressAddScreen$lambda$23 = AddressAddScreenKt.AddressAddScreen$lambda$2(this.$state$delegate);
                List<GeneralCPDTO> colony2 = AddressAddScreen$lambda$23.getColony();
                Intrinsics.checkNotNull(colony2);
                mutableState2.setValue((GeneralCPDTO) CollectionsKt.first((List) colony2));
            } else {
                MutableState<String> mutableState3 = this.$cp$delegate;
                UserAddressDTO userAddressDTO = this.$direccion;
                if (userAddressDTO == null || (str = userAddressDTO.getCodigoPostal()) == null) {
                    str = "";
                }
                mutableState3.setValue(str);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
