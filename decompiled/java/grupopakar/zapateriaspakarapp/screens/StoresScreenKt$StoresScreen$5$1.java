package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.runtime.MutableState;
import com.grupopakar.zapateriaspakarapp.dto.StoreDTO;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: StoresScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.StoresScreenKt$StoresScreen$5$1", f = "StoresScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class StoresScreenKt$StoresScreen$5$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<List<StoreDTO>> $allStores$delegate;
    final /* synthetic */ MutableState<String> $query$delegate;
    final /* synthetic */ MutableState<List<StoreDTO>> $sortedStores$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StoresScreenKt$StoresScreen$5$1(MutableState<String> mutableState, MutableState<List<StoreDTO>> mutableState2, MutableState<List<StoreDTO>> mutableState3, Continuation<? super StoresScreenKt$StoresScreen$5$1> continuation) {
        super(2, continuation);
        this.$query$delegate = mutableState;
        this.$allStores$delegate = mutableState2;
        this.$sortedStores$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StoresScreenKt$StoresScreen$5$1(this.$query$delegate, this.$allStores$delegate, this.$sortedStores$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StoresScreenKt$StoresScreen$5$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String StoresScreen$lambda$9;
        List StoresScreen$lambda$16;
        String StoresScreen$lambda$92;
        String StoresScreen$lambda$93;
        String StoresScreen$lambda$94;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            StoresScreen$lambda$9 = StoresScreenKt.StoresScreen$lambda$9(this.$query$delegate);
            if (StoresScreen$lambda$9.length() > 0) {
                MutableState<List<StoreDTO>> mutableState = this.$sortedStores$delegate;
                StoresScreen$lambda$16 = StoresScreenKt.StoresScreen$lambda$16(this.$allStores$delegate);
                MutableState<String> mutableState2 = this.$query$delegate;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : StoresScreen$lambda$16) {
                    StoreDTO storeDTO = (StoreDTO) obj2;
                    String nombreEstado = storeDTO.getNombreEstado();
                    StoresScreen$lambda$92 = StoresScreenKt.StoresScreen$lambda$9(mutableState2);
                    if (!StringsKt.contains((CharSequence) nombreEstado, (CharSequence) StoresScreen$lambda$92, true)) {
                        String nombrePublico = storeDTO.getNombrePublico();
                        StoresScreen$lambda$93 = StoresScreenKt.StoresScreen$lambda$9(mutableState2);
                        if (!StringsKt.contains((CharSequence) nombrePublico, (CharSequence) StoresScreen$lambda$93, true)) {
                            String direccion = storeDTO.getDireccion();
                            StoresScreen$lambda$94 = StoresScreenKt.StoresScreen$lambda$9(mutableState2);
                            if (StringsKt.contains((CharSequence) direccion, (CharSequence) StoresScreen$lambda$94, true)) {
                            }
                        }
                    }
                    arrayList.add(obj2);
                }
                mutableState.setValue(arrayList);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
