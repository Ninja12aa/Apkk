package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.grupopakar.zapateriaspakarapp.dto.ProductDTO;
import com.grupopakar.zapateriaspakarapp.viewmodel.LisProductState;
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

/* compiled from: ListProductsScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.ListProductsScreenKt$ListProductsScreen$3$1", f = "ListProductsScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class ListProductsScreenKt$ListProductsScreen$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<List<ProductDTO>> $products$delegate;
    final /* synthetic */ MutableState<Integer> $qty$delegate;
    final /* synthetic */ State<LisProductState> $state$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ListProductsScreenKt$ListProductsScreen$3$1(State<LisProductState> state, MutableState<List<ProductDTO>> mutableState, MutableState<Integer> mutableState2, Continuation<? super ListProductsScreenKt$ListProductsScreen$3$1> continuation) {
        super(2, continuation);
        this.$state$delegate = state;
        this.$products$delegate = mutableState;
        this.$qty$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ListProductsScreenKt$ListProductsScreen$3$1(this.$state$delegate, this.$products$delegate, this.$qty$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ListProductsScreenKt$ListProductsScreen$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LisProductState ListProductsScreen$lambda$2;
        LisProductState ListProductsScreen$lambda$22;
        LisProductState ListProductsScreen$lambda$23;
        LisProductState ListProductsScreen$lambda$24;
        List ListProductsScreen$lambda$7;
        LisProductState ListProductsScreen$lambda$25;
        List ListProductsScreen$lambda$72;
        LisProductState ListProductsScreen$lambda$26;
        List ListProductsScreen$lambda$73;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ListProductsScreen$lambda$2 = ListProductsScreenKt.ListProductsScreen$lambda$2(this.$state$delegate);
            if (ListProductsScreen$lambda$2.getProducts() == null) {
                ListProductsScreen$lambda$22 = ListProductsScreenKt.ListProductsScreen$lambda$2(this.$state$delegate);
                if (ListProductsScreen$lambda$22.getProductsPreferences() == null) {
                    ListProductsScreen$lambda$23 = ListProductsScreenKt.ListProductsScreen$lambda$2(this.$state$delegate);
                    if (ListProductsScreen$lambda$23.getProductsTop() != null) {
                        MutableState<List<ProductDTO>> mutableState = this.$products$delegate;
                        ListProductsScreen$lambda$24 = ListProductsScreenKt.ListProductsScreen$lambda$2(this.$state$delegate);
                        List<ProductDTO> productsTop = ListProductsScreen$lambda$24.getProductsTop();
                        Intrinsics.checkNotNull(productsTop);
                        mutableState.setValue(productsTop);
                        MutableState<Integer> mutableState2 = this.$qty$delegate;
                        ListProductsScreen$lambda$7 = ListProductsScreenKt.ListProductsScreen$lambda$7(this.$products$delegate);
                        Intrinsics.checkNotNull(ListProductsScreen$lambda$7);
                        ListProductsScreenKt.ListProductsScreen$lambda$11(mutableState2, ListProductsScreen$lambda$7.size());
                    }
                } else {
                    MutableState<List<ProductDTO>> mutableState3 = this.$products$delegate;
                    ListProductsScreen$lambda$25 = ListProductsScreenKt.ListProductsScreen$lambda$2(this.$state$delegate);
                    List<ProductDTO> productsPreferences = ListProductsScreen$lambda$25.getProductsPreferences();
                    Intrinsics.checkNotNull(productsPreferences);
                    mutableState3.setValue(productsPreferences);
                    MutableState<Integer> mutableState4 = this.$qty$delegate;
                    ListProductsScreen$lambda$72 = ListProductsScreenKt.ListProductsScreen$lambda$7(this.$products$delegate);
                    Intrinsics.checkNotNull(ListProductsScreen$lambda$72);
                    ListProductsScreenKt.ListProductsScreen$lambda$11(mutableState4, ListProductsScreen$lambda$72.size());
                }
            } else {
                MutableState<List<ProductDTO>> mutableState5 = this.$products$delegate;
                ListProductsScreen$lambda$26 = ListProductsScreenKt.ListProductsScreen$lambda$2(this.$state$delegate);
                List<ProductDTO> products = ListProductsScreen$lambda$26.getProducts();
                Intrinsics.checkNotNull(products);
                mutableState5.setValue(products);
                MutableState<Integer> mutableState6 = this.$qty$delegate;
                ListProductsScreen$lambda$73 = ListProductsScreenKt.ListProductsScreen$lambda$7(this.$products$delegate);
                Intrinsics.checkNotNull(ListProductsScreen$lambda$73);
                ListProductsScreenKt.ListProductsScreen$lambda$11(mutableState6, ListProductsScreen$lambda$73.size());
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
