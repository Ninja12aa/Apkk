package com.grupopakar.zapateriaspakarapp.screens;

import android.content.Context;
import androidx.camera.video.AudioStats;
import androidx.compose.runtime.State;
import com.grupopakar.zapateriaspakarapp.SharedConfiguration_androidKt;
import com.grupopakar.zapateriaspakarapp.models.UserModel;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.viewmodel.ListProductViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* compiled from: AccountScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$AccountScreen$5$1", f = "AccountScreen.kt", i = {}, l = {161, 172, 173, 174, 175, 176}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class AccountScreenKt$AccountScreen$5$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ DataStoreManager $dataUser;
    final /* synthetic */ ListProductViewModel $listProductViewModel;
    final /* synthetic */ Function0<Unit> $navigateHome;
    final /* synthetic */ State<String> $tokenFirebase$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AccountScreenKt$AccountScreen$5$1(ListProductViewModel listProductViewModel, DataStoreManager dataStoreManager, Context context, Function0<Unit> function0, State<String> state, Continuation<? super AccountScreenKt$AccountScreen$5$1> continuation) {
        super(2, continuation);
        this.$listProductViewModel = listProductViewModel;
        this.$dataUser = dataStoreManager;
        this.$context = context;
        this.$navigateHome = function0;
        this.$tokenFirebase$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AccountScreenKt$AccountScreen$5$1(this.$listProductViewModel, this.$dataUser, this.$context, this.$navigateHome, this.$tokenFirebase$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AccountScreenKt$AccountScreen$5$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00e7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00d8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a7 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String AccountScreen$lambda$10;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                ListProductViewModel listProductViewModel = this.$listProductViewModel;
                String idUser = UserModel.INSTANCE.getIdUser();
                AccountScreen$lambda$10 = AccountScreenKt.AccountScreen$lambda$10(this.$tokenFirebase$delegate);
                listProductViewModel.deleteTokenNotification(idUser, AccountScreen$lambda$10);
                this.label = 1;
                if (DataStoreManager.setDataStore$default(this.$dataUser, null, "", "", "", "", "", "", Boxing.boxInt(0), Boxing.boxBoolean(false), "", null, null, null, null, null, null, null, null, null, null, null, null, null, null, this, 16776193, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.label = 2;
                if (this.$dataUser.setDataBag(Boxing.boxInt(0), Boxing.boxDouble(AudioStats.AUDIO_AMPLITUDE_NONE), Strings.accion_clear, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.label = 3;
                if (this.$dataUser.cleanSendStore(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.label = 4;
                if (this.$dataUser.clearPhone(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.label = 5;
                if (SharedConfiguration_androidKt.subscripeTopicFirebase(this.$dataUser, this.$context, "", this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.label = 6;
                if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.$navigateHome.invoke();
                return Unit.INSTANCE;
            case 1:
                ResultKt.throwOnFailure(obj);
                this.label = 2;
                if (this.$dataUser.setDataBag(Boxing.boxInt(0), Boxing.boxDouble(AudioStats.AUDIO_AMPLITUDE_NONE), Strings.accion_clear, this) == coroutine_suspended) {
                }
                this.label = 3;
                if (this.$dataUser.cleanSendStore(this) == coroutine_suspended) {
                }
                this.label = 4;
                if (this.$dataUser.clearPhone(this) == coroutine_suspended) {
                }
                this.label = 5;
                if (SharedConfiguration_androidKt.subscripeTopicFirebase(this.$dataUser, this.$context, "", this) == coroutine_suspended) {
                }
                this.label = 6;
                if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                }
                this.$navigateHome.invoke();
                return Unit.INSTANCE;
            case 2:
                ResultKt.throwOnFailure(obj);
                this.label = 3;
                if (this.$dataUser.cleanSendStore(this) == coroutine_suspended) {
                }
                this.label = 4;
                if (this.$dataUser.clearPhone(this) == coroutine_suspended) {
                }
                this.label = 5;
                if (SharedConfiguration_androidKt.subscripeTopicFirebase(this.$dataUser, this.$context, "", this) == coroutine_suspended) {
                }
                this.label = 6;
                if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                }
                this.$navigateHome.invoke();
                return Unit.INSTANCE;
            case 3:
                ResultKt.throwOnFailure(obj);
                this.label = 4;
                if (this.$dataUser.clearPhone(this) == coroutine_suspended) {
                }
                this.label = 5;
                if (SharedConfiguration_androidKt.subscripeTopicFirebase(this.$dataUser, this.$context, "", this) == coroutine_suspended) {
                }
                this.label = 6;
                if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                }
                this.$navigateHome.invoke();
                return Unit.INSTANCE;
            case 4:
                ResultKt.throwOnFailure(obj);
                this.label = 5;
                if (SharedConfiguration_androidKt.subscripeTopicFirebase(this.$dataUser, this.$context, "", this) == coroutine_suspended) {
                }
                this.label = 6;
                if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                }
                this.$navigateHome.invoke();
                return Unit.INSTANCE;
            case 5:
                ResultKt.throwOnFailure(obj);
                this.label = 6;
                if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                }
                this.$navigateHome.invoke();
                return Unit.INSTANCE;
            case 6:
                ResultKt.throwOnFailure(obj);
                this.$navigateHome.invoke();
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
