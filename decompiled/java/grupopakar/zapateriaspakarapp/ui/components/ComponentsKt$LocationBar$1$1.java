package com.grupopakar.zapateriaspakarapp.ui.components;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: Components.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$LocationBar$1$1", f = "Components.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class ComponentsKt$LocationBar$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $addressVisibility$delegate;
    final /* synthetic */ State<String> $cpSaved$delegate;
    final /* synthetic */ State<String> $idStoreSaved$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ComponentsKt$LocationBar$1$1(State<String> state, State<String> state2, MutableState<String> mutableState, Continuation<? super ComponentsKt$LocationBar$1$1> continuation) {
        super(2, continuation);
        this.$idStoreSaved$delegate = state;
        this.$cpSaved$delegate = state2;
        this.$addressVisibility$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ComponentsKt$LocationBar$1$1(this.$idStoreSaved$delegate, this.$cpSaved$delegate, this.$addressVisibility$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ComponentsKt$LocationBar$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String LocationBar$lambda$39;
        String LocationBar$lambda$40;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        MutableState<String> mutableState = this.$addressVisibility$delegate;
        LocationBar$lambda$39 = ComponentsKt.LocationBar$lambda$39(this.$idStoreSaved$delegate);
        String str = LocationBar$lambda$39;
        State<String> state = this.$cpSaved$delegate;
        if (str.length() == 0) {
            LocationBar$lambda$40 = ComponentsKt.LocationBar$lambda$40(state);
            String str2 = LocationBar$lambda$40;
            if (str2.length() == 0) {
                str2 = Strings.lb_ingresa_cp;
            }
            str = str2;
        }
        mutableState.setValue(str);
        return Unit.INSTANCE;
    }
}
