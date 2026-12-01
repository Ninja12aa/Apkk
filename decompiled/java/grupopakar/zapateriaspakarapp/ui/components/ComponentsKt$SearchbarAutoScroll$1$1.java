package com.grupopakar.zapateriaspakarapp.ui.components;

import androidx.compose.runtime.MutableState;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: Components.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$SearchbarAutoScroll$1$1", f = "Components.kt", i = {}, l = {1176}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class ComponentsKt$SearchbarAutoScroll$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Integer> $index$delegate;
    final /* synthetic */ long $intervalMillis;
    final /* synthetic */ List<String> $texts;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ComponentsKt$SearchbarAutoScroll$1$1(long j, List<String> list, MutableState<Integer> mutableState, Continuation<? super ComponentsKt$SearchbarAutoScroll$1$1> continuation) {
        super(2, continuation);
        this.$intervalMillis = j;
        this.$texts = list;
        this.$index$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ComponentsKt$SearchbarAutoScroll$1$1(this.$intervalMillis, this.$texts, this.$index$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ComponentsKt$SearchbarAutoScroll$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:7:0x0025 -> B:5:0x0028). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.ResultKt.throwOnFailure(r6)
            goto L28
        Lf:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L17:
            kotlin.ResultKt.throwOnFailure(r6)
        L1a:
            long r3 = r5.$intervalMillis
            r6 = r5
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r5.label = r2
            java.lang.Object r6 = kotlinx.coroutines.DelayKt.delay(r3, r6)
            if (r6 != r0) goto L28
            return r0
        L28:
            androidx.compose.runtime.MutableState<java.lang.Integer> r6 = r5.$index$delegate
            int r1 = com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt.access$SearchbarAutoScroll$lambda$176(r6)
            int r1 = r1 + r2
            java.util.List<java.lang.String> r3 = r5.$texts
            int r3 = r3.size()
            int r1 = r1 % r3
            com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt.access$SearchbarAutoScroll$lambda$177(r6, r1)
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$SearchbarAutoScroll$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
