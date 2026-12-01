package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.viewmodel.LisProductState;
import com.grupopakar.zapateriaspakarapp.viewmodel.ListProductViewModel;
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
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.ListProductsScreenKt$ListProductsScreen$2$1", f = "ListProductsScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class ListProductsScreenKt$ListProductsScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $idColeccion;
    final /* synthetic */ ListProductViewModel $listProducViewModel;
    final /* synthetic */ String $ruta;
    final /* synthetic */ State<LisProductState> $state$delegate;
    final /* synthetic */ MutableState<String> $user$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ListProductsScreenKt$ListProductsScreen$2$1(int i, ListProductViewModel listProductViewModel, String str, State<LisProductState> state, MutableState<String> mutableState, Continuation<? super ListProductsScreenKt$ListProductsScreen$2$1> continuation) {
        super(2, continuation);
        this.$idColeccion = i;
        this.$listProducViewModel = listProductViewModel;
        this.$ruta = str;
        this.$state$delegate = state;
        this.$user$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ListProductsScreenKt$ListProductsScreen$2$1(this.$idColeccion, this.$listProducViewModel, this.$ruta, this.$state$delegate, this.$user$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ListProductsScreenKt$ListProductsScreen$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LisProductState ListProductsScreen$lambda$2;
        String ListProductsScreen$lambda$5;
        LisProductState ListProductsScreen$lambda$22;
        String ListProductsScreen$lambda$52;
        LisProductState ListProductsScreen$lambda$23;
        String ListProductsScreen$lambda$53;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$idColeccion > 0) {
            ListProductsScreen$lambda$23 = ListProductsScreenKt.ListProductsScreen$lambda$2(this.$state$delegate);
            if (ListProductsScreen$lambda$23.getProducts() == null) {
                ListProductViewModel listProductViewModel = this.$listProducViewModel;
                ListProductsScreen$lambda$53 = ListProductsScreenKt.ListProductsScreen$lambda$5(this.$user$delegate);
                listProductViewModel.getProducts(ListProductsScreen$lambda$53, this.$idColeccion);
            }
        } else if (Intrinsics.areEqual(this.$ruta, Strings.titulo_inspirado_ti) || Intrinsics.areEqual(this.$ruta, Strings.lb_mis_pref)) {
            ListProductsScreen$lambda$2 = ListProductsScreenKt.ListProductsScreen$lambda$2(this.$state$delegate);
            if (ListProductsScreen$lambda$2.getProductsPreferences() == null) {
                ListProductViewModel listProductViewModel2 = this.$listProducViewModel;
                ListProductsScreen$lambda$5 = ListProductsScreenKt.ListProductsScreen$lambda$5(this.$user$delegate);
                listProductViewModel2.getProductsPreferences(ListProductsScreen$lambda$5, 100);
            }
        } else {
            ListProductsScreen$lambda$22 = ListProductsScreenKt.ListProductsScreen$lambda$2(this.$state$delegate);
            if (ListProductsScreen$lambda$22.getProductsTop() == null) {
                ListProductViewModel listProductViewModel3 = this.$listProducViewModel;
                ListProductsScreen$lambda$52 = ListProductsScreenKt.ListProductsScreen$lambda$5(this.$user$delegate);
                listProductViewModel3.getProductsTop(ListProductsScreen$lambda$52);
            }
        }
        return Unit.INSTANCE;
    }
}
