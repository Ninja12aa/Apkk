package com.grupopakar.zapateriaspakarapp.viewmodel;

import com.grupopakar.zapateriaspakarapp.enums.SnackbarType;
import com.grupopakar.zapateriaspakarapp.repository.UserRepository;
import com.grupopakar.zapateriaspakarapp.utils.Util;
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
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.viewmodel.UserViewModel$changeUserPass$1", f = "UserViewModel.kt", i = {}, l = {73}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class UserViewModel$changeUserPass$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $idUser;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    final /* synthetic */ String $passConfirm;
    final /* synthetic */ String $passNew;
    final /* synthetic */ String $passOld;
    int label;
    final /* synthetic */ UserViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserViewModel$changeUserPass$1(String str, String str2, String str3, NavigationViewModel navigationViewModel, UserViewModel userViewModel, String str4, Continuation<? super UserViewModel$changeUserPass$1> continuation) {
        super(2, continuation);
        this.$passOld = str;
        this.$passNew = str2;
        this.$passConfirm = str3;
        this.$navigationViewModel = navigationViewModel;
        this.this$0 = userViewModel;
        this.$idUser = str4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UserViewModel$changeUserPass$1(this.$passOld, this.$passNew, this.$passConfirm, this.$navigationViewModel, this.this$0, this.$idUser, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UserViewModel$changeUserPass$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UserRepository userRepository;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Exception e) {
            this.$navigationViewModel.showProgressBarDialog(false);
            this.$navigationViewModel.showMessageDialog(String.valueOf(e.getMessage()), SnackbarType.ERROR);
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (Util.INSTANCE.validateChangePass(this.$passOld, this.$passNew, this.$passConfirm).getFirst().booleanValue()) {
                NavigationViewModel.showProgressBarDialog$default(this.$navigationViewModel, false, 1, null);
                userRepository = this.this$0.access;
                this.label = 1;
                obj = userRepository.changeUserPass(this.$passOld, this.$passNew, this.$idUser, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                this.$navigationViewModel.showMessageDialog(Util.INSTANCE.validateChangePass(this.$passOld, this.$passNew, this.$passConfirm).getSecond(), SnackbarType.WARNING);
                return Unit.INSTANCE;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.$navigationViewModel.showProgressBarDialog(false);
        this.$navigationViewModel.hideDialog();
        this.$navigationViewModel.showMessage((String) obj, SnackbarType.SUCCESS);
        return Unit.INSTANCE;
    }
}
