package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.grupopakar.zapateriaspakarapp.dto.CollectionDTO;
import com.grupopakar.zapateriaspakarapp.viewmodel.CollectionState;
import com.grupopakar.zapateriaspakarapp.viewmodel.CollectionViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.LisProductState;
import com.grupopakar.zapateriaspakarapp.viewmodel.ListProductViewModel;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: HomeScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$HomeScreen$7$1", f = "HomeScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class HomeScreenKt$HomeScreen$7$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CollectionViewModel $collectionViewModel;
    final /* synthetic */ ListProductViewModel $listProductViewModel;
    final /* synthetic */ State<CollectionState> $state$delegate;
    final /* synthetic */ State<LisProductState> $stateList$delegate;
    final /* synthetic */ MutableState<String> $user$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HomeScreenKt$HomeScreen$7$1(CollectionViewModel collectionViewModel, ListProductViewModel listProductViewModel, State<CollectionState> state, State<LisProductState> state2, MutableState<String> mutableState, Continuation<? super HomeScreenKt$HomeScreen$7$1> continuation) {
        super(2, continuation);
        this.$collectionViewModel = collectionViewModel;
        this.$listProductViewModel = listProductViewModel;
        this.$state$delegate = state;
        this.$stateList$delegate = state2;
        this.$user$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HomeScreenKt$HomeScreen$7$1(this.$collectionViewModel, this.$listProductViewModel, this.$state$delegate, this.$stateList$delegate, this.$user$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HomeScreenKt$HomeScreen$7$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CollectionState HomeScreen$lambda$7;
        CollectionState HomeScreen$lambda$72;
        Object obj2;
        LisProductState HomeScreen$lambda$8;
        LisProductState HomeScreen$lambda$82;
        String HomeScreen$lambda$10;
        String HomeScreen$lambda$102;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            HomeScreen$lambda$7 = HomeScreenKt.HomeScreen$lambda$7(this.$state$delegate);
            if (!HomeScreen$lambda$7.getCollections().isEmpty()) {
                HomeScreen$lambda$72 = HomeScreenKt.HomeScreen$lambda$7(this.$state$delegate);
                Iterator<T> it = HomeScreen$lambda$72.getCollections().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it.next();
                    CollectionDTO collectionDTO = (CollectionDTO) obj2;
                    if (collectionDTO.getAccion() == 10 && Intrinsics.areEqual(collectionDTO.getEstatus(), "Activo")) {
                        break;
                    }
                }
                CollectionDTO collectionDTO2 = (CollectionDTO) obj2;
                Integer boxInt = collectionDTO2 != null ? Boxing.boxInt(collectionDTO2.getIdColeccion()) : null;
                if (boxInt != null) {
                    this.$collectionViewModel.getMarcas(boxInt.intValue());
                }
            } else {
                this.$collectionViewModel.getCollections();
            }
            HomeScreen$lambda$8 = HomeScreenKt.HomeScreen$lambda$8(this.$stateList$delegate);
            if (HomeScreen$lambda$8.getProductsPreferences() == null) {
                ListProductViewModel listProductViewModel = this.$listProductViewModel;
                HomeScreen$lambda$102 = HomeScreenKt.HomeScreen$lambda$10(this.$user$delegate);
                listProductViewModel.getProductsPreferences(HomeScreen$lambda$102, 5);
            }
            HomeScreen$lambda$82 = HomeScreenKt.HomeScreen$lambda$8(this.$stateList$delegate);
            if (HomeScreen$lambda$82.getProductsTop() == null) {
                ListProductViewModel listProductViewModel2 = this.$listProductViewModel;
                HomeScreen$lambda$10 = HomeScreenKt.HomeScreen$lambda$10(this.$user$delegate);
                listProductViewModel2.getProductsTop(HomeScreen$lambda$10);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
