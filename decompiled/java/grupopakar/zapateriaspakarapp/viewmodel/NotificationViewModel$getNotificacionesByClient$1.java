package com.grupopakar.zapateriaspakarapp.viewmodel;

import com.grupopakar.zapateriaspakarapp.dto.ClienteNotificacionesDTO;
import com.grupopakar.zapateriaspakarapp.enums.SnackbarType;
import com.grupopakar.zapateriaspakarapp.repository.NotificationRepository;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import java.util.Collection;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: NotificationViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.viewmodel.NotificationViewModel$getNotificacionesByClient$1", f = "NotificationViewModel.kt", i = {}, l = {26, 28}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class NotificationViewModel$getNotificacionesByClient$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $idCliente;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    final /* synthetic */ boolean $reset;
    int label;
    final /* synthetic */ NotificationViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NotificationViewModel$getNotificacionesByClient$1(boolean z, NotificationViewModel notificationViewModel, String str, NavigationViewModel navigationViewModel, Continuation<? super NotificationViewModel$getNotificacionesByClient$1> continuation) {
        super(2, continuation);
        this.$reset = z;
        this.this$0 = notificationViewModel;
        this.$idCliente = str;
        this.$navigationViewModel = navigationViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NotificationViewModel$getNotificacionesByClient$1(this.$reset, this.this$0, this.$idCliente, this.$navigationViewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((NotificationViewModel$getNotificacionesByClient$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00f0 A[Catch: Exception -> 0x0013, TRY_LEAVE, TryCatch #0 {Exception -> 0x0013, blocks: (B:6:0x000e, B:7:0x0095, B:9:0x00a0, B:11:0x00c5, B:12:0x00c9, B:16:0x00f0, B:20:0x006f), top: B:2:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00a0 A[Catch: Exception -> 0x0013, TryCatch #0 {Exception -> 0x0013, blocks: (B:6:0x000e, B:7:0x0095, B:9:0x00a0, B:11:0x00c5, B:12:0x00c9, B:16:0x00f0, B:20:0x006f), top: B:2:0x0008 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        MutableStateFlow mutableStateFlow3;
        Object showProgressBar;
        MutableStateFlow mutableStateFlow4;
        MutableStateFlow mutableStateFlow5;
        NotificationRepository notificationRepository;
        MutableStateFlow mutableStateFlow6;
        List list;
        MutableStateFlow mutableStateFlow7;
        MutableStateFlow mutableStateFlow8;
        MutableStateFlow mutableStateFlow9;
        MutableStateFlow mutableStateFlow10;
        MutableStateFlow mutableStateFlow11;
        MutableStateFlow mutableStateFlow12;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Exception e) {
            this.$navigationViewModel.showMessage(String.valueOf(e.getMessage()), SnackbarType.ERROR);
            mutableStateFlow = this.this$0._state;
            mutableStateFlow2 = this.this$0._state;
            mutableStateFlow.setValue(NotificationState.copy$default((NotificationState) mutableStateFlow2.getValue(), null, false, 0, false, 13, null));
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$reset) {
                mutableStateFlow4 = this.this$0._state;
                mutableStateFlow5 = this.this$0._state;
                mutableStateFlow4.setValue(NotificationState.copy$default((NotificationState) mutableStateFlow5.getValue(), CollectionsKt.emptyList(), false, 1, false, 2, null));
            }
            mutableStateFlow3 = this.this$0._state;
            if (((NotificationState) mutableStateFlow3.getValue()).getNoMoreResults()) {
                return Unit.INSTANCE;
            }
            this.label = 1;
            showProgressBar = this.this$0.showProgressBar(this);
            if (showProgressBar == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                list = (List) obj;
                if (list.isEmpty()) {
                    mutableStateFlow9 = this.this$0._state;
                    mutableStateFlow10 = this.this$0._state;
                    NotificationState notificationState = (NotificationState) mutableStateFlow10.getValue();
                    mutableStateFlow11 = this.this$0._state;
                    List<ClienteNotificacionesDTO> notificaciones = ((NotificationState) mutableStateFlow11.getValue()).getNotificaciones();
                    if (notificaciones == null) {
                        notificaciones = CollectionsKt.emptyList();
                    }
                    List plus = CollectionsKt.plus((Collection) notificaciones, (Iterable) list);
                    mutableStateFlow12 = this.this$0._state;
                    mutableStateFlow9.setValue(NotificationState.copy$default(notificationState, plus, false, ((NotificationState) mutableStateFlow12.getValue()).getCount() + 1, false, 8, null));
                } else {
                    mutableStateFlow7 = this.this$0._state;
                    mutableStateFlow8 = this.this$0._state;
                    mutableStateFlow7.setValue(NotificationState.copy$default((NotificationState) mutableStateFlow8.getValue(), null, false, 0, true, 5, null));
                    this.$navigationViewModel.showMessage(Strings.lb_no_mas_result, SnackbarType.WARNING);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        notificationRepository = this.this$0.access;
        String str = this.$idCliente;
        mutableStateFlow6 = this.this$0._state;
        this.label = 2;
        obj = notificationRepository.getListNotificationByUser(str, ((NotificationState) mutableStateFlow6.getValue()).getCount(), 20, this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        list = (List) obj;
        if (list.isEmpty()) {
        }
        return Unit.INSTANCE;
    }
}
