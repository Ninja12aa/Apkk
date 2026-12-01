package com.grupopakar.zapateriaspakarapp.viewmodel;

import com.grupopakar.zapateriaspakarapp.dto.MessageDTO;
import com.grupopakar.zapateriaspakarapp.enums.SnackbarType;
import com.grupopakar.zapateriaspakarapp.models.UserModel;
import com.grupopakar.zapateriaspakarapp.repository.UserRepository;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: UserViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.viewmodel.UserViewModel$saveCP$1", f = "UserViewModel.kt", i = {1}, l = {539, 542}, m = "invokeSuspend", n = {"success"}, s = {"L$0"})
/* loaded from: classes3.dex */
final class UserViewModel$saveCP$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $cp;
    final /* synthetic */ DataStoreManager $dataStoreManager;
    final /* synthetic */ String $idUser;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    Object L$0;
    int label;
    final /* synthetic */ UserViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserViewModel$saveCP$1(String str, NavigationViewModel navigationViewModel, UserViewModel userViewModel, String str2, DataStoreManager dataStoreManager, Continuation<? super UserViewModel$saveCP$1> continuation) {
        super(2, continuation);
        this.$cp = str;
        this.$navigationViewModel = navigationViewModel;
        this.this$0 = userViewModel;
        this.$idUser = str2;
        this.$dataStoreManager = dataStoreManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UserViewModel$saveCP$1(this.$cp, this.$navigationViewModel, this.this$0, this.$idUser, this.$dataStoreManager, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UserViewModel$saveCP$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UserRepository userRepository;
        Object saveCP;
        MessageDTO messageDTO;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Exception e) {
            this.$navigationViewModel.showProgressBarDialog(false);
            this.$navigationViewModel.showMessage(String.valueOf(e.getMessage()), SnackbarType.ERROR);
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$cp.length() > 0) {
                if (this.$cp.length() == 5) {
                    NavigationViewModel.showProgressBarDialog$default(this.$navigationViewModel, false, 1, null);
                    userRepository = this.this$0.access;
                    this.label = 1;
                    saveCP = userRepository.saveCP(this.$idUser, this.$cp, this);
                    if (saveCP == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    this.$navigationViewModel.showMessageDialog(Strings.mensaje_cp_lengh, SnackbarType.WARNING);
                }
            } else {
                this.$navigationViewModel.showMessageDialog(Strings.mensaje_valida_datos, SnackbarType.WARNING);
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            messageDTO = (MessageDTO) this.L$0;
            ResultKt.throwOnFailure(obj);
            UserModel.setUser$default(UserModel.INSTANCE, null, null, null, null, 0, null, null, null, this.$cp, null, null, 1791, null);
            this.$navigationViewModel.showMessage(messageDTO.getMensaje(), SnackbarType.SUCCESS);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        saveCP = obj;
        MessageDTO messageDTO2 = (MessageDTO) saveCP;
        this.$navigationViewModel.showProgressBarDialog(false);
        this.$navigationViewModel.hideDialog();
        this.L$0 = messageDTO2;
        this.label = 2;
        if (DataStoreManager.setDataStore$default(this.$dataStoreManager, null, null, null, null, null, null, null, null, null, this.$cp, null, null, null, null, null, null, null, null, null, null, null, null, null, null, this, 16776703, null) == coroutine_suspended) {
            return coroutine_suspended;
        }
        messageDTO = messageDTO2;
        UserModel.setUser$default(UserModel.INSTANCE, null, null, null, null, 0, null, null, null, this.$cp, null, null, 1791, null);
        this.$navigationViewModel.showMessage(messageDTO.getMensaje(), SnackbarType.SUCCESS);
        return Unit.INSTANCE;
    }
}
