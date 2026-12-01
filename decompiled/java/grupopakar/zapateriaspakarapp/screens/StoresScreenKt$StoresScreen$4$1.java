package com.grupopakar.zapateriaspakarapp.screens;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.grupopakar.zapateriaspakarapp.SharedConfiguration_androidKt;
import com.grupopakar.zapateriaspakarapp.dto.StoreDTO;
import com.grupopakar.zapateriaspakarapp.models.UserModel;
import com.grupopakar.zapateriaspakarapp.utils.Util;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.StoresState;
import com.grupopakar.zapateriaspakarapp.viewmodel.StoresViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: StoresScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.StoresScreenKt$StoresScreen$4$1", f = "StoresScreen.kt", i = {}, l = {84}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class StoresScreenKt$StoresScreen$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<List<StoreDTO>> $allStores$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Double> $lat$delegate;
    final /* synthetic */ MutableState<Double> $lon$delegate;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    final /* synthetic */ MutableState<List<StoreDTO>> $sortedStores$delegate;
    final /* synthetic */ State<StoresState> $state$delegate;
    final /* synthetic */ StoresViewModel $storesViewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StoresScreenKt$StoresScreen$4$1(StoresViewModel storesViewModel, NavigationViewModel navigationViewModel, Context context, State<StoresState> state, MutableState<List<StoreDTO>> mutableState, MutableState<Double> mutableState2, MutableState<Double> mutableState3, MutableState<List<StoreDTO>> mutableState4, Continuation<? super StoresScreenKt$StoresScreen$4$1> continuation) {
        super(2, continuation);
        this.$storesViewModel = storesViewModel;
        this.$navigationViewModel = navigationViewModel;
        this.$context = context;
        this.$state$delegate = state;
        this.$allStores$delegate = mutableState;
        this.$lat$delegate = mutableState2;
        this.$lon$delegate = mutableState3;
        this.$sortedStores$delegate = mutableState4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StoresScreenKt$StoresScreen$4$1(this.$storesViewModel, this.$navigationViewModel, this.$context, this.$state$delegate, this.$allStores$delegate, this.$lat$delegate, this.$lon$delegate, this.$sortedStores$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StoresScreenKt$StoresScreen$4$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        StoresState StoresScreen$lambda$6;
        StoresState StoresScreen$lambda$62;
        List StoresScreen$lambda$16;
        StoresState StoresScreen$lambda$63;
        double StoresScreen$lambda$19;
        double StoresScreen$lambda$22;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StoresScreen$lambda$6 = StoresScreenKt.StoresScreen$lambda$6(this.$state$delegate);
            if (StoresScreen$lambda$6.getStores() == null) {
                this.$storesViewModel.getStores(this.$navigationViewModel);
            } else {
                MutableState<List<StoreDTO>> mutableState = this.$allStores$delegate;
                StoresScreen$lambda$62 = StoresScreenKt.StoresScreen$lambda$6(this.$state$delegate);
                List<StoreDTO> stores = StoresScreen$lambda$62.getStores();
                Intrinsics.checkNotNull(stores);
                mutableState.setValue(stores);
                if (UserModel.INSTANCE.getCp().length() > 0) {
                    this.label = 1;
                    obj = SharedConfiguration_androidKt.getCoordinateCP(UserModel.INSTANCE.getCp(), this.$context, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    MutableState<List<StoreDTO>> mutableState2 = this.$sortedStores$delegate;
                    StoresScreen$lambda$16 = StoresScreenKt.StoresScreen$lambda$16(this.$allStores$delegate);
                    mutableState2.setValue(StoresScreen$lambda$16);
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Pair pair = (Pair) obj;
        if (pair != null) {
            StoresScreenKt.StoresScreen$lambda$20(this.$lat$delegate, ((Number) pair.getFirst()).doubleValue());
            StoresScreenKt.StoresScreen$lambda$23(this.$lon$delegate, ((Number) pair.getSecond()).doubleValue());
        } else {
            StoresScreenKt.StoresScreen$lambda$20(this.$lat$delegate, 19.4326d);
            StoresScreenKt.StoresScreen$lambda$23(this.$lon$delegate, -99.1332d);
        }
        MutableState<List<StoreDTO>> mutableState3 = this.$sortedStores$delegate;
        Util util = Util.INSTANCE;
        StoresScreen$lambda$63 = StoresScreenKt.StoresScreen$lambda$6(this.$state$delegate);
        List<StoreDTO> stores2 = StoresScreen$lambda$63.getStores();
        Intrinsics.checkNotNull(stores2);
        StoresScreen$lambda$19 = StoresScreenKt.StoresScreen$lambda$19(this.$lat$delegate);
        StoresScreen$lambda$22 = StoresScreenKt.StoresScreen$lambda$22(this.$lon$delegate);
        mutableState3.setValue(util.sortByDistance(stores2, StoresScreen$lambda$19, StoresScreen$lambda$22));
        return Unit.INSTANCE;
    }
}
