package com.grupopakar.zapateriaspakarapp.viewmodel;

import androidx.core.location.LocationRequestCompat;
import com.google.mlkit.common.MlKitException;
import com.grupopakar.zapateriaspakarapp.dto.UserGeneralDTO;
import com.grupopakar.zapateriaspakarapp.enums.SnackbarType;
import com.grupopakar.zapateriaspakarapp.repository.UserRepository;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.utils.Util;
import io.ktor.sse.ServerSentEventKt;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: UserViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.viewmodel.UserViewModel$addUserGeneral$1", f = "UserViewModel.kt", i = {1, 1}, l = {MlKitException.NOT_ENOUGH_SPACE, LocationRequestCompat.QUALITY_LOW_POWER}, m = "invokeSuspend", n = {"success", "nombre"}, s = {"L$0", "L$1"})
/* loaded from: classes3.dex */
final class UserViewModel$addUserGeneral$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ DataStoreManager $dataStoreManager;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    final /* synthetic */ UserGeneralDTO $userGeneralDTO;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ UserViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserViewModel$addUserGeneral$1(UserGeneralDTO userGeneralDTO, NavigationViewModel navigationViewModel, UserViewModel userViewModel, DataStoreManager dataStoreManager, Continuation<? super UserViewModel$addUserGeneral$1> continuation) {
        super(2, continuation);
        this.$userGeneralDTO = userGeneralDTO;
        this.$navigationViewModel = navigationViewModel;
        this.this$0 = userViewModel;
        this.$dataStoreManager = dataStoreManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UserViewModel$addUserGeneral$1(this.$userGeneralDTO, this.$navigationViewModel, this.this$0, this.$dataStoreManager, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UserViewModel$addUserGeneral$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UserRepository userRepository;
        Object addUserGeneral;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Exception e) {
            this.$navigationViewModel.showProgressBarDialog(false);
            this.$navigationViewModel.showMessageDialog(String.valueOf(e.getMessage()), SnackbarType.ERROR);
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (Util.INSTANCE.validarCampos(this.$userGeneralDTO).getFirst().booleanValue()) {
                NavigationViewModel.showProgressBarDialog$default(this.$navigationViewModel, false, 1, null);
                userRepository = this.this$0.access;
                this.label = 1;
                addUserGeneral = userRepository.addUserGeneral(this.$userGeneralDTO, this);
                if (addUserGeneral == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                this.$navigationViewModel.showMessageDialog(Util.INSTANCE.validarCampos(this.$userGeneralDTO).getSecond(), SnackbarType.WARNING);
                return Unit.INSTANCE;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str2 = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                str = str2;
                this.$navigationViewModel.hideDialog();
                this.$navigationViewModel.showMessage(StringsKt.replace$default(str, str, Strings.mensaje_datos_actualizados, false, 4, (Object) null), SnackbarType.SUCCESS);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            addUserGeneral = obj;
        }
        String str3 = (String) addUserGeneral;
        this.$navigationViewModel.showProgressBarDialog(false);
        String str4 = this.$userGeneralDTO.getNombre() + ServerSentEventKt.SPACE + this.$userGeneralDTO.getApellido();
        String codigoPostal = this.$userGeneralDTO.getCodigoPostal();
        String upperCase = str4.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        this.L$0 = str3;
        this.L$1 = SpillingKt.nullOutSpilledVariable(str4);
        this.label = 2;
        if (DataStoreManager.setDataStore$default(this.$dataStoreManager, null, null, upperCase, null, null, null, null, null, null, codigoPostal, null, null, null, null, null, null, null, null, null, null, null, null, null, null, this, 16776699, null) == coroutine_suspended) {
            return coroutine_suspended;
        }
        str = str3;
        this.$navigationViewModel.hideDialog();
        this.$navigationViewModel.showMessage(StringsKt.replace$default(str, str, Strings.mensaje_datos_actualizados, false, 4, (Object) null), SnackbarType.SUCCESS);
        return Unit.INSTANCE;
    }
}
