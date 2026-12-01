package com.grupopakar.zapateriaspakarapp.viewmodel;

import com.grupopakar.zapateriaspakarapp.dto.MessageDTO;
import com.grupopakar.zapateriaspakarapp.dto.ProductDTO;
import com.grupopakar.zapateriaspakarapp.enums.SnackbarType;
import com.grupopakar.zapateriaspakarapp.repository.UserRepository;
import java.util.ArrayList;
import java.util.List;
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
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: UserViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.viewmodel.UserViewModel$delFavorite$1", f = "UserViewModel.kt", i = {}, l = {228}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class UserViewModel$delFavorite$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $idUser;
    final /* synthetic */ String $key;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    int label;
    final /* synthetic */ UserViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserViewModel$delFavorite$1(UserViewModel userViewModel, String str, String str2, NavigationViewModel navigationViewModel, Continuation<? super UserViewModel$delFavorite$1> continuation) {
        super(2, continuation);
        this.this$0 = userViewModel;
        this.$key = str;
        this.$idUser = str2;
        this.$navigationViewModel = navigationViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UserViewModel$delFavorite$1(this.this$0, this.$key, this.$idUser, this.$navigationViewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UserViewModel$delFavorite$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UserRepository userRepository;
        Object delFavorite;
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        MutableStateFlow mutableStateFlow3;
        ArrayList arrayList;
        UserState copy;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                userRepository = this.this$0.access;
                this.label = 1;
                delFavorite = userRepository.delFavorite(this.$key, this.$idUser, this);
                if (delFavorite == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                delFavorite = obj;
            }
            this.$navigationViewModel.showMessage(((MessageDTO) delFavorite).getMensaje(), SnackbarType.SUCCESS);
            mutableStateFlow = this.this$0._state;
            mutableStateFlow2 = this.this$0._state;
            UserState userState = (UserState) mutableStateFlow2.getValue();
            mutableStateFlow3 = this.this$0._state;
            List<ProductDTO> favorites = ((UserState) mutableStateFlow3.getValue()).getFavorites();
            if (favorites != null) {
                String str = this.$key;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : favorites) {
                    if (!Intrinsics.areEqual(((ProductDTO) obj2).getLlave(), str)) {
                        arrayList2.add(obj2);
                    }
                }
                arrayList = arrayList2;
            } else {
                arrayList = null;
            }
            copy = userState.copy((r38 & 1) != 0 ? userState.loyaltyStatus : null, (r38 & 2) != 0 ? userState.userGeneral : null, (r38 & 4) != 0 ? userState.userAddresses : null, (r38 & 8) != 0 ? userState.validateMember : null, (r38 & 16) != 0 ? userState.favorites : arrayList, (r38 & 32) != 0 ? userState.successRevocery : null, (r38 & 64) != 0 ? userState.responseChat : null, (r38 & 128) != 0 ? userState.success : null, (r38 & 256) != 0 ? userState.successDeleteUser : null, (r38 & 512) != 0 ? userState.successChangePass : null, (r38 & 1024) != 0 ? userState.successColorAdd : null, (r38 & 2048) != 0 ? userState.errorScreen : null, (r38 & 4096) != 0 ? userState.progressBar : false, (r38 & 8192) != 0 ? userState.historyPoints : null, (r38 & 16384) != 0 ? userState.successRegisterLoyalty : null, (r38 & 32768) != 0 ? userState.colony : null, (r38 & 65536) != 0 ? userState.countHistory : 0, (r38 & 131072) != 0 ? userState.noMoreResults : false, (r38 & 262144) != 0 ? userState.basesPromo : null, (r38 & 524288) != 0 ? userState.showBases : false);
            mutableStateFlow.setValue(copy);
        } catch (Exception e) {
            this.$navigationViewModel.showMessage(String.valueOf(e.getMessage()), SnackbarType.ERROR);
        }
        return Unit.INSTANCE;
    }
}
