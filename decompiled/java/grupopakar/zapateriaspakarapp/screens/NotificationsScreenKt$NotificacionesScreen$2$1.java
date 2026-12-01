package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.NotificationState;
import com.grupopakar.zapateriaspakarapp.viewmodel.NotificationViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: NotificationsScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.NotificationsScreenKt$NotificacionesScreen$2$1", f = "NotificationsScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class NotificationsScreenKt$NotificacionesScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    final /* synthetic */ NotificationViewModel $notificationViewModel;
    final /* synthetic */ State<NotificationState> $state$delegate;
    final /* synthetic */ MutableState<String> $user$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NotificationsScreenKt$NotificacionesScreen$2$1(NotificationViewModel notificationViewModel, NavigationViewModel navigationViewModel, State<NotificationState> state, MutableState<String> mutableState, Continuation<? super NotificationsScreenKt$NotificacionesScreen$2$1> continuation) {
        super(2, continuation);
        this.$notificationViewModel = notificationViewModel;
        this.$navigationViewModel = navigationViewModel;
        this.$state$delegate = state;
        this.$user$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NotificationsScreenKt$NotificacionesScreen$2$1(this.$notificationViewModel, this.$navigationViewModel, this.$state$delegate, this.$user$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((NotificationsScreenKt$NotificacionesScreen$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        NotificationState NotificacionesScreen$lambda$2;
        String NotificacionesScreen$lambda$5;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            NotificacionesScreen$lambda$2 = NotificationsScreenKt.NotificacionesScreen$lambda$2(this.$state$delegate);
            if (NotificacionesScreen$lambda$2.getNotificaciones() == null) {
                NotificationViewModel notificationViewModel = this.$notificationViewModel;
                NavigationViewModel navigationViewModel = this.$navigationViewModel;
                NotificacionesScreen$lambda$5 = NotificationsScreenKt.NotificacionesScreen$lambda$5(this.$user$delegate);
                notificationViewModel.getNotificacionesByClient(navigationViewModel, NotificacionesScreen$lambda$5, false);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
