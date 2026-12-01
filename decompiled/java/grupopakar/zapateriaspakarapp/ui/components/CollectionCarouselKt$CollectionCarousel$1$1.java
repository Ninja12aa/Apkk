package com.grupopakar.zapateriaspakarapp.ui.components;

import androidx.compose.foundation.pager.PagerState;
import androidx.core.view.MotionEventCompat;
import com.grupopakar.zapateriaspakarapp.dto.CollectionDTO;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CollectionCarousel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.ui.components.CollectionCarouselKt$CollectionCarousel$1$1", f = "CollectionCarousel.kt", i = {1}, l = {40, MotionEventCompat.AXIS_GENERIC_11}, m = "invokeSuspend", n = {"nextPage"}, s = {"I$0"})
/* loaded from: classes3.dex */
final class CollectionCarouselKt$CollectionCarousel$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<CollectionDTO> $colecciones;
    final /* synthetic */ PagerState $pagerState;
    int I$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CollectionCarouselKt$CollectionCarousel$1$1(PagerState pagerState, List<CollectionDTO> list, Continuation<? super CollectionCarouselKt$CollectionCarousel$1$1> continuation) {
        super(2, continuation);
        this.$pagerState = pagerState;
        this.$colecciones = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CollectionCarouselKt$CollectionCarousel$1$1(this.$pagerState, this.$colecciones, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CollectionCarouselKt$CollectionCarousel$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004e A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x004c -> B:11:0x001e). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1b
            if (r1 == r3) goto L17
            if (r1 != r2) goto Lf
            goto L1b
        Lf:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L17:
            kotlin.ResultKt.throwOnFailure(r12)
            goto L2c
        L1b:
            kotlin.ResultKt.throwOnFailure(r12)
        L1e:
            r12 = r11
            kotlin.coroutines.Continuation r12 = (kotlin.coroutines.Continuation) r12
            r11.label = r3
            r4 = 3000(0xbb8, double:1.482E-320)
            java.lang.Object r12 = kotlinx.coroutines.DelayKt.delay(r4, r12)
            if (r12 != r0) goto L2c
            return r0
        L2c:
            androidx.compose.foundation.pager.PagerState r12 = r11.$pagerState
            int r12 = r12.getCurrentPage()
            int r12 = r12 + r3
            java.util.List<com.grupopakar.zapateriaspakarapp.dto.CollectionDTO> r1 = r11.$colecciones
            int r1 = r1.size()
            int r5 = r12 % r1
            androidx.compose.foundation.pager.PagerState r4 = r11.$pagerState
            r8 = r11
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            r11.I$0 = r5
            r11.label = r2
            r6 = 0
            r7 = 0
            r9 = 6
            r10 = 0
            java.lang.Object r12 = androidx.compose.foundation.pager.PagerState.animateScrollToPage$default(r4, r5, r6, r7, r8, r9, r10)
            if (r12 != r0) goto L1e
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.grupopakar.zapateriaspakarapp.ui.components.CollectionCarouselKt$CollectionCarousel$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
