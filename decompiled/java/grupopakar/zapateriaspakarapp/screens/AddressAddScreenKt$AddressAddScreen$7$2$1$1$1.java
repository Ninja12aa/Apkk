package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.runtime.MutableState;
import androidx.navigation.NavController;
import com.grupopakar.zapateriaspakarapp.dto.UserAddressDTO;
import com.grupopakar.zapateriaspakarapp.models.UserModel;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AddressAddScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.AddressAddScreenKt$AddressAddScreen$7$2$1$1$1", f = "AddressAddScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class AddressAddScreenKt$AddressAddScreen$7$2$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $alias$delegate;
    final /* synthetic */ MutableState<String> $calle$delegate;
    final /* synthetic */ MutableState<String> $calle1$delegate;
    final /* synthetic */ MutableState<String> $calle2$delegate;
    final /* synthetic */ MutableState<String> $cp$delegate;
    final /* synthetic */ UserAddressDTO $direccion;
    final /* synthetic */ MutableState<String> $estado$delegate;
    final /* synthetic */ MutableState<String> $municipio$delegate;
    final /* synthetic */ MutableState<String> $nE$delegate;
    final /* synthetic */ MutableState<String> $nI$delegate;
    final /* synthetic */ NavController $navController;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    final /* synthetic */ MutableState<String> $nombre$delegate;
    final /* synthetic */ MutableState<String> $referencia$delegate;
    final /* synthetic */ MutableState<String> $selectedColonia$delegate;
    final /* synthetic */ MutableState<String> $selectedTipoCalle$delegate;
    final /* synthetic */ MutableState<Boolean> $sn$delegate;
    final /* synthetic */ MutableState<String> $telefono$delegate;
    final /* synthetic */ MutableState<String> $tipoDomicilio$delegate;
    final /* synthetic */ UserViewModel $userViewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AddressAddScreenKt$AddressAddScreen$7$2$1$1$1(UserAddressDTO userAddressDTO, UserViewModel userViewModel, NavigationViewModel navigationViewModel, NavController navController, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<String> mutableState5, MutableState<String> mutableState6, MutableState<String> mutableState7, MutableState<String> mutableState8, MutableState<Boolean> mutableState9, MutableState<String> mutableState10, MutableState<String> mutableState11, MutableState<String> mutableState12, MutableState<String> mutableState13, MutableState<String> mutableState14, MutableState<String> mutableState15, MutableState<String> mutableState16, Continuation<? super AddressAddScreenKt$AddressAddScreen$7$2$1$1$1> continuation) {
        super(2, continuation);
        this.$direccion = userAddressDTO;
        this.$userViewModel = userViewModel;
        this.$navigationViewModel = navigationViewModel;
        this.$navController = navController;
        this.$alias$delegate = mutableState;
        this.$nombre$delegate = mutableState2;
        this.$telefono$delegate = mutableState3;
        this.$cp$delegate = mutableState4;
        this.$selectedColonia$delegate = mutableState5;
        this.$calle$delegate = mutableState6;
        this.$nE$delegate = mutableState7;
        this.$nI$delegate = mutableState8;
        this.$sn$delegate = mutableState9;
        this.$municipio$delegate = mutableState10;
        this.$estado$delegate = mutableState11;
        this.$referencia$delegate = mutableState12;
        this.$tipoDomicilio$delegate = mutableState13;
        this.$calle1$delegate = mutableState14;
        this.$calle2$delegate = mutableState15;
        this.$selectedTipoCalle$delegate = mutableState16;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AddressAddScreenKt$AddressAddScreen$7$2$1$1$1(this.$direccion, this.$userViewModel, this.$navigationViewModel, this.$navController, this.$alias$delegate, this.$nombre$delegate, this.$telefono$delegate, this.$cp$delegate, this.$selectedColonia$delegate, this.$calle$delegate, this.$nE$delegate, this.$nI$delegate, this.$sn$delegate, this.$municipio$delegate, this.$estado$delegate, this.$referencia$delegate, this.$tipoDomicilio$delegate, this.$calle1$delegate, this.$calle2$delegate, this.$selectedTipoCalle$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AddressAddScreenKt$AddressAddScreen$7$2$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String AddressAddScreen$lambda$38;
        String AddressAddScreen$lambda$4;
        String AddressAddScreen$lambda$7;
        String str;
        String AddressAddScreen$lambda$10;
        String AddressAddScreen$lambda$44;
        String AddressAddScreen$lambda$13;
        String AddressAddScreen$lambda$19;
        String AddressAddScreen$lambda$16;
        boolean AddressAddScreen$lambda$41;
        String AddressAddScreen$lambda$29;
        String AddressAddScreen$lambda$32;
        String AddressAddScreen$lambda$35;
        String AddressAddScreen$lambda$56;
        String AddressAddScreen$lambda$562;
        String AddressAddScreen$lambda$563;
        String AddressAddScreen$lambda$23;
        String AddressAddScreen$lambda$26;
        String AddressAddScreen$lambda$53;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        UserAddressDTO userAddressDTO = this.$direccion;
        Integer idDireccion = userAddressDTO != null ? userAddressDTO.getIdDireccion() : null;
        String idUser = UserModel.INSTANCE.getIdUser();
        AddressAddScreen$lambda$38 = AddressAddScreenKt.AddressAddScreen$lambda$38(this.$alias$delegate);
        AddressAddScreen$lambda$4 = AddressAddScreenKt.AddressAddScreen$lambda$4(this.$nombre$delegate);
        AddressAddScreen$lambda$7 = AddressAddScreenKt.AddressAddScreen$lambda$7(this.$telefono$delegate);
        String obj2 = StringsKt.trim((CharSequence) AddressAddScreen$lambda$7).toString();
        UserAddressDTO userAddressDTO2 = this.$direccion;
        if (userAddressDTO2 == null || (str = userAddressDTO2.getFechaCreacion()) == null) {
            str = "";
        }
        String str2 = str;
        AddressAddScreen$lambda$10 = AddressAddScreenKt.AddressAddScreen$lambda$10(this.$cp$delegate);
        AddressAddScreen$lambda$44 = AddressAddScreenKt.AddressAddScreen$lambda$44(this.$selectedColonia$delegate);
        AddressAddScreen$lambda$13 = AddressAddScreenKt.AddressAddScreen$lambda$13(this.$calle$delegate);
        AddressAddScreen$lambda$19 = AddressAddScreenKt.AddressAddScreen$lambda$19(this.$nE$delegate);
        AddressAddScreen$lambda$16 = AddressAddScreenKt.AddressAddScreen$lambda$16(this.$nI$delegate);
        AddressAddScreen$lambda$41 = AddressAddScreenKt.AddressAddScreen$lambda$41(this.$sn$delegate);
        AddressAddScreen$lambda$29 = AddressAddScreenKt.AddressAddScreen$lambda$29(this.$municipio$delegate);
        AddressAddScreen$lambda$32 = AddressAddScreenKt.AddressAddScreen$lambda$32(this.$estado$delegate);
        AddressAddScreen$lambda$35 = AddressAddScreenKt.AddressAddScreen$lambda$35(this.$referencia$delegate);
        AddressAddScreen$lambda$56 = AddressAddScreenKt.AddressAddScreen$lambda$56(this.$tipoDomicilio$delegate);
        boolean areEqual = Intrinsics.areEqual(AddressAddScreen$lambda$56, Strings.lb_casa);
        AddressAddScreen$lambda$562 = AddressAddScreenKt.AddressAddScreen$lambda$56(this.$tipoDomicilio$delegate);
        boolean areEqual2 = Intrinsics.areEqual(AddressAddScreen$lambda$562, Strings.lb_trabajo);
        AddressAddScreen$lambda$563 = AddressAddScreenKt.AddressAddScreen$lambda$56(this.$tipoDomicilio$delegate);
        boolean areEqual3 = Intrinsics.areEqual(AddressAddScreen$lambda$563, Strings.lb_otro);
        AddressAddScreen$lambda$23 = AddressAddScreenKt.AddressAddScreen$lambda$23(this.$calle1$delegate);
        AddressAddScreen$lambda$26 = AddressAddScreenKt.AddressAddScreen$lambda$26(this.$calle2$delegate);
        AddressAddScreen$lambda$53 = AddressAddScreenKt.AddressAddScreen$lambda$53(this.$selectedTipoCalle$delegate);
        this.$userViewModel.addAddress(this.$navigationViewModel, this.$navController, new UserAddressDTO(idDireccion, idUser, AddressAddScreen$lambda$38, AddressAddScreen$lambda$4, obj2, str2, AddressAddScreen$lambda$10, AddressAddScreen$lambda$44, AddressAddScreen$lambda$13, AddressAddScreen$lambda$19, AddressAddScreen$lambda$16, AddressAddScreen$lambda$41, AddressAddScreen$lambda$29, AddressAddScreen$lambda$32, AddressAddScreen$lambda$35, false, areEqual, areEqual2, false, areEqual3, AddressAddScreen$lambda$23 + "/" + AddressAddScreen$lambda$26, AddressAddScreen$lambda$53, 262144, (DefaultConstructorMarker) null));
        return Unit.INSTANCE;
    }
}
