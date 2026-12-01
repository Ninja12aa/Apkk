package com.grupopakar.zapateriaspakarapp.viewmodel;

import com.grupopakar.zapateriaspakarapp.enums.SnackbarType;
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
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.viewmodel.UserViewModel$setColorFavorite$1", f = "UserViewModel.kt", i = {1}, l = {415, 418}, m = "invokeSuspend", n = {"success"}, s = {"L$0"})
/* loaded from: classes3.dex */
final class UserViewModel$setColorFavorite$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $color;
    final /* synthetic */ DataStoreManager $dataStoreManager;
    final /* synthetic */ String $idUser;
    final /* synthetic */ String $initial;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    final /* synthetic */ boolean $showMessage;
    Object L$0;
    int label;
    final /* synthetic */ UserViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserViewModel$setColorFavorite$1(String str, String str2, NavigationViewModel navigationViewModel, UserViewModel userViewModel, String str3, DataStoreManager dataStoreManager, boolean z, Continuation<? super UserViewModel$setColorFavorite$1> continuation) {
        super(2, continuation);
        this.$initial = str;
        this.$color = str2;
        this.$navigationViewModel = navigationViewModel;
        this.this$0 = userViewModel;
        this.$idUser = str3;
        this.$dataStoreManager = dataStoreManager;
        this.$showMessage = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UserViewModel$setColorFavorite$1(this.$initial, this.$color, this.$navigationViewModel, this.this$0, this.$idUser, this.$dataStoreManager, this.$showMessage, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UserViewModel$setColorFavorite$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00b6 A[Catch: Exception -> 0x0028, TRY_LEAVE, TryCatch #0 {Exception -> 0x0028, blocks: (B:7:0x0015, B:8:0x00b2, B:10:0x00b6, B:17:0x0022, B:19:0x0066, B:30:0x0050), top: B:2:0x000b }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        UserRepository userRepository;
        Object colorFavorite;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Exception e) {
            this.$navigationViewModel.showMessageDialog(String.valueOf(e.getMessage()), SnackbarType.ERROR);
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$initial.length() > 0 && this.$initial.length() == 1) {
                if (this.$color.length() > 0) {
                    NavigationViewModel.showProgressBarDialog$default(this.$navigationViewModel, false, 1, null);
                    userRepository = this.this$0.access;
                    this.label = 1;
                    colorFavorite = userRepository.setColorFavorite(this.$idUser, this.$color, this);
                    if (colorFavorite == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    this.$navigationViewModel.showMessageDialog(Strings.mensaje_no_seleccionado_color, SnackbarType.WARNING);
                }
            } else {
                this.$navigationViewModel.showMessageDialog(Strings.mensaje_inicial_vacia, SnackbarType.WARNING);
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) this.L$0;
            ResultKt.throwOnFailure(obj);
            if (this.$showMessage) {
                this.$navigationViewModel.showProgressBarDialog(false);
                this.$navigationViewModel.showMessage(str, SnackbarType.SUCCESS);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        colorFavorite = obj;
        String str2 = (String) colorFavorite;
        this.$navigationViewModel.showProgressBarDialog(false);
        this.$navigationViewModel.hideDialog();
        this.L$0 = str2;
        this.label = 2;
        if (DataStoreManager.setDataStore$default(this.$dataStoreManager, null, null, null, null, this.$initial, this.$color, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, this, 16777167, null) == coroutine_suspended) {
            return coroutine_suspended;
        }
        str = str2;
        if (this.$showMessage) {
        }
        return Unit.INSTANCE;
    }
}
