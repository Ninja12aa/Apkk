package com.grupopakar.zapateriaspakarapp;

import androidx.compose.material3.SnackbarData;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.runtime.MutableState;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.SnackbarMessage;
import java.util.concurrent.CancellationException;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: App.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.AppKt$App$3$1", f = "App.kt", i = {0}, l = {142}, m = "invokeSuspend", n = {"$this$LaunchedEffect"}, s = {"L$0"})
/* loaded from: classes3.dex */
final class AppKt$App$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<SnackbarMessage> $currentSnackbar;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    final /* synthetic */ SnackbarHostState $snackbarHostState;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppKt$App$3$1(NavigationViewModel navigationViewModel, MutableState<SnackbarMessage> mutableState, SnackbarHostState snackbarHostState, Continuation<? super AppKt$App$3$1> continuation) {
        super(2, continuation);
        this.$navigationViewModel = navigationViewModel;
        this.$currentSnackbar = mutableState;
        this.$snackbarHostState = snackbarHostState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AppKt$App$3$1 appKt$App$3$1 = new AppKt$App$3$1(this.$navigationViewModel, this.$currentSnackbar, this.$snackbarHostState, continuation);
        appKt$App$3$1.L$0 = obj;
        return appKt$App$3$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AppKt$App$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* compiled from: App.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.grupopakar.zapateriaspakarapp.AppKt$App$3$1$1, reason: invalid class name */
    static final class AnonymousClass1<T> implements FlowCollector {
        final /* synthetic */ CoroutineScope $$this$LaunchedEffect;
        final /* synthetic */ MutableState<SnackbarMessage> $currentSnackbar;
        final /* synthetic */ SnackbarHostState $snackbarHostState;

        AnonymousClass1(MutableState<SnackbarMessage> mutableState, CoroutineScope coroutineScope, SnackbarHostState snackbarHostState) {
            this.$currentSnackbar = mutableState;
            this.$$this$LaunchedEffect = coroutineScope;
            this.$snackbarHostState = snackbarHostState;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0073  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x003b  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(SnackbarMessage snackbarMessage, Continuation<? super Unit> continuation) {
            AppKt$App$3$1$1$emit$1 appKt$App$3$1$1$emit$1;
            int i;
            Job launch$default;
            Job job;
            SnackbarData currentSnackbarData;
            if (continuation instanceof AppKt$App$3$1$1$emit$1) {
                appKt$App$3$1$1$emit$1 = (AppKt$App$3$1$1$emit$1) continuation;
                if ((appKt$App$3$1$1$emit$1.label & Integer.MIN_VALUE) != 0) {
                    appKt$App$3$1$1$emit$1.label -= Integer.MIN_VALUE;
                    Object obj = appKt$App$3$1$1$emit$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = appKt$App$3$1$1$emit$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        this.$currentSnackbar.setValue(snackbarMessage);
                        launch$default = BuildersKt__Builders_commonKt.launch$default(this.$$this$LaunchedEffect, null, null, new AppKt$App$3$1$1$snackbarJob$1(this.$snackbarHostState, snackbarMessage, null), 3, null);
                        appKt$App$3$1$1$emit$1.L$0 = SpillingKt.nullOutSpilledVariable(snackbarMessage);
                        appKt$App$3$1$1$emit$1.L$1 = launch$default;
                        appKt$App$3$1$1$emit$1.label = 1;
                        if (DelayKt.delay(4000L, appKt$App$3$1$1$emit$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        job = launch$default;
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        job = (Job) appKt$App$3$1$1$emit$1.L$1;
                        ResultKt.throwOnFailure(obj);
                    }
                    currentSnackbarData = this.$snackbarHostState.getCurrentSnackbarData();
                    if (currentSnackbarData != null) {
                        currentSnackbarData.dismiss();
                    }
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    this.$currentSnackbar.setValue(null);
                    return Unit.INSTANCE;
                }
            }
            appKt$App$3$1$1$emit$1 = new AppKt$App$3$1$1$emit$1(this, continuation);
            Object obj2 = appKt$App$3$1$1$emit$1.result;
            Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            i = appKt$App$3$1$1$emit$1.label;
            if (i != 0) {
            }
            currentSnackbarData = this.$snackbarHostState.getCurrentSnackbarData();
            if (currentSnackbarData != null) {
            }
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            this.$currentSnackbar.setValue(null);
            return Unit.INSTANCE;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return emit((SnackbarMessage) obj, (Continuation<? super Unit>) continuation);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.label = 1;
            if (this.$navigationViewModel.getSnackbarMessage().collect(new AnonymousClass1(this.$currentSnackbar, coroutineScope, this.$snackbarHostState), this) == coroutine_suspended) {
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
