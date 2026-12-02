package androidx.compose.material;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.runtime.MutableState;
import com.nimbusds.jose.shaded.ow2asm.Opcodes;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: Collect.kt */
@Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes.dex */
public final class SwipeableState$animateTo$$inlined$collect$1<T> implements FlowCollector<Map<Float, ? extends T>> {
    final /* synthetic */ AnimationSpec $anim$inlined;
    final /* synthetic */ Object $targetValue$inlined;
    final /* synthetic */ SwipeableState this$0;

    /* compiled from: Collect.kt */
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material.SwipeableState$animateTo$$inlined$collect$1", f = "Swipeable.kt", i = {0, 0}, l = {Opcodes.F2L}, m = "emit", n = {"this", "anchors"}, s = {"L$0", "L$1"})
    /* renamed from: androidx.compose.material.SwipeableState$animateTo$$inlined$collect$1$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SwipeableState$animateTo$$inlined$collect$1.this.emit(null, this);
        }
    }

    public SwipeableState$animateTo$$inlined$collect$1(Object obj, SwipeableState swipeableState, AnimationSpec animationSpec) {
        this.$targetValue$inlined = obj;
        this.this$0 = swipeableState;
        this.$anim$inlined = animationSpec;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object emit(Map<Float, ? extends T> map, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        int i;
        Map<Float, ? extends T> map2;
        SwipeableState$animateTo$$inlined$collect$1<T> swipeableState$animateTo$$inlined$collect$1;
        Float offset;
        Object animateInternalToOffset;
        MutableState mutableState;
        Object firstOrNull;
        MutableState mutableState2;
        Object firstOrNull2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
                Object obj = anonymousClass1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = anonymousClass1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    map2 = map;
                    try {
                        offset = SwipeableKt.getOffset(map2, this.$targetValue$inlined);
                        if (offset == null) {
                            throw new IllegalArgumentException("The target value must have an associated anchor.".toString());
                        }
                        SwipeableState swipeableState = this.this$0;
                        float floatValue = offset.floatValue();
                        AnimationSpec animationSpec = this.$anim$inlined;
                        anonymousClass1.L$0 = this;
                        anonymousClass1.L$1 = map2;
                        anonymousClass1.label = 1;
                        animateInternalToOffset = swipeableState.animateInternalToOffset(floatValue, animationSpec, anonymousClass1);
                        if (animateInternalToOffset == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        swipeableState$animateTo$$inlined$collect$1 = this;
                    } catch (Throwable th) {
                        th = th;
                        swipeableState$animateTo$$inlined$collect$1 = this;
                        mutableState = swipeableState$animateTo$$inlined$collect$1.this$0.absoluteOffset;
                        float floatValue2 = ((Number) mutableState.getValue()).floatValue();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        while (r7.hasNext()) {
                        }
                        firstOrNull = CollectionsKt.firstOrNull(linkedHashMap.values());
                        if (firstOrNull == null) {
                        }
                        swipeableState$animateTo$$inlined$collect$1.this$0.setCurrentValue(firstOrNull);
                        throw th;
                    }
                } else if (i == 1) {
                    map2 = (Map) anonymousClass1.L$1;
                    swipeableState$animateTo$$inlined$collect$1 = (SwipeableState$animateTo$$inlined$collect$1) anonymousClass1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (Throwable th2) {
                        th = th2;
                        mutableState = swipeableState$animateTo$$inlined$collect$1.this$0.absoluteOffset;
                        float floatValue22 = ((Number) mutableState.getValue()).floatValue();
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        for (Map.Entry<Float, ? extends T> entry : map2.entrySet()) {
                            if (Math.abs(entry.getKey().floatValue() - floatValue22) < 0.5f) {
                                linkedHashMap2.put(entry.getKey(), entry.getValue());
                            }
                        }
                        firstOrNull = CollectionsKt.firstOrNull(linkedHashMap2.values());
                        if (firstOrNull == null) {
                            firstOrNull = swipeableState$animateTo$$inlined$collect$1.this$0.getCurrentValue();
                        }
                        swipeableState$animateTo$$inlined$collect$1.this$0.setCurrentValue(firstOrNull);
                        throw th;
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutableState2 = swipeableState$animateTo$$inlined$collect$1.this$0.absoluteOffset;
                float floatValue3 = ((Number) mutableState2.getValue()).floatValue();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                for (Map.Entry<Float, ? extends T> entry2 : map2.entrySet()) {
                    if (Math.abs(entry2.getKey().floatValue() - floatValue3) < 0.5f) {
                        linkedHashMap3.put(entry2.getKey(), entry2.getValue());
                    }
                }
                firstOrNull2 = CollectionsKt.firstOrNull(linkedHashMap3.values());
                if (firstOrNull2 == null) {
                    firstOrNull2 = swipeableState$animateTo$$inlined$collect$1.this$0.getCurrentValue();
                }
                swipeableState$animateTo$$inlined$collect$1.this$0.setCurrentValue(firstOrNull2);
                return Unit.INSTANCE;
            }
        }
        anonymousClass1 = new AnonymousClass1(continuation);
        Object obj2 = anonymousClass1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = anonymousClass1.label;
        if (i != 0) {
        }
        mutableState2 = swipeableState$animateTo$$inlined$collect$1.this$0.absoluteOffset;
        float floatValue32 = ((Number) mutableState2.getValue()).floatValue();
        LinkedHashMap linkedHashMap32 = new LinkedHashMap();
        while (r7.hasNext()) {
        }
        firstOrNull2 = CollectionsKt.firstOrNull(linkedHashMap32.values());
        if (firstOrNull2 == null) {
        }
        swipeableState$animateTo$$inlined$collect$1.this$0.setCurrentValue(firstOrNull2);
        return Unit.INSTANCE;
    }
}
