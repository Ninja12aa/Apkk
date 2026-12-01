package com.grupopakar.zapateriaspakarapp.ui.components;

import androidx.compose.runtime.MutableState;
import androidx.core.view.MotionEventCompat;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.SnackbarMessage;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: DialogApp.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.ui.components.DialogAppKt$DialogApp$1$1", f = "DialogApp.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_11}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class DialogAppKt$DialogApp$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<SnackbarMessage> $dialogMessage$delegate;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DialogAppKt$DialogApp$1$1(NavigationViewModel navigationViewModel, MutableState<SnackbarMessage> mutableState, Continuation<? super DialogAppKt$DialogApp$1$1> continuation) {
        super(2, continuation);
        this.$navigationViewModel = navigationViewModel;
        this.$dialogMessage$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DialogAppKt$DialogApp$1$1(this.$navigationViewModel, this.$dialogMessage$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DialogAppKt$DialogApp$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* compiled from: DialogApp.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.grupopakar.zapateriaspakarapp.ui.components.DialogAppKt$DialogApp$1$1$1, reason: invalid class name */
    static final class AnonymousClass1<T> implements FlowCollector {
        final /* synthetic */ MutableState<SnackbarMessage> $dialogMessage$delegate;

        AnonymousClass1(MutableState<SnackbarMessage> mutableState) {
            this.$dialogMessage$delegate = mutableState;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(SnackbarMessage snackbarMessage, Continuation<? super Unit> continuation) {
            DialogAppKt$DialogApp$1$1$1$emit$1 dialogAppKt$DialogApp$1$1$1$emit$1;
            int i;
            if (continuation instanceof DialogAppKt$DialogApp$1$1$1$emit$1) {
                dialogAppKt$DialogApp$1$1$1$emit$1 = (DialogAppKt$DialogApp$1$1$1$emit$1) continuation;
                if ((dialogAppKt$DialogApp$1$1$1$emit$1.label & Integer.MIN_VALUE) != 0) {
                    dialogAppKt$DialogApp$1$1$1$emit$1.label -= Integer.MIN_VALUE;
                    Object obj = dialogAppKt$DialogApp$1$1$1$emit$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = dialogAppKt$DialogApp$1$1$1$emit$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        this.$dialogMessage$delegate.setValue(snackbarMessage);
                        dialogAppKt$DialogApp$1$1$1$emit$1.L$0 = SpillingKt.nullOutSpilledVariable(snackbarMessage);
                        dialogAppKt$DialogApp$1$1$1$emit$1.label = 1;
                        if (DelayKt.delay(3000L, dialogAppKt$DialogApp$1$1$1$emit$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    this.$dialogMessage$delegate.setValue(null);
                    return Unit.INSTANCE;
                }
            }
            dialogAppKt$DialogApp$1$1$1$emit$1 = new DialogAppKt$DialogApp$1$1$1$emit$1(this, continuation);
            Object obj2 = dialogAppKt$DialogApp$1$1$1$emit$1.result;
            Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            i = dialogAppKt$DialogApp$1$1$1$emit$1.label;
            if (i != 0) {
            }
            this.$dialogMessage$delegate.setValue(null);
            return Unit.INSTANCE;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return emit((SnackbarMessage) obj, (Continuation<? super Unit>) continuation);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (this.$navigationViewModel.getSnackbarMessageDialog().collect(new AnonymousClass1(this.$dialogMessage$delegate), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }
}
