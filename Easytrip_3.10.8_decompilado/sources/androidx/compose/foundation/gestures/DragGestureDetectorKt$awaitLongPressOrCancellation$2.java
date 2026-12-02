package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DragGestureDetector.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$2", f = "DragGestureDetector.kt", i = {}, l = {757}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes.dex */
public final class DragGestureDetectorKt$awaitLongPressOrCancellation$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.ObjectRef<PointerInputChange> $currentDown;
    final /* synthetic */ Ref.ObjectRef<PointerInputChange> $longPress;
    final /* synthetic */ PointerInputScope $this_awaitLongPressOrCancellation;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DragGestureDetectorKt$awaitLongPressOrCancellation$2(PointerInputScope pointerInputScope, Ref.ObjectRef<PointerInputChange> objectRef, Ref.ObjectRef<PointerInputChange> objectRef2, Continuation<? super DragGestureDetectorKt$awaitLongPressOrCancellation$2> continuation) {
        super(2, continuation);
        this.$this_awaitLongPressOrCancellation = pointerInputScope;
        this.$currentDown = objectRef;
        this.$longPress = objectRef2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DragGestureDetectorKt$awaitLongPressOrCancellation$2(this.$this_awaitLongPressOrCancellation, this.$currentDown, this.$longPress, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DragGestureDetectorKt$awaitLongPressOrCancellation$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DragGestureDetector.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$2$1", f = "DragGestureDetector.kt", i = {0, 0, 1, 1, 1}, l = {760, 777}, m = "invokeSuspend", n = {"$this$awaitPointerEventScope", "finished", "$this$awaitPointerEventScope", "event", "finished"}, s = {"L$0", "I$0", "L$0", "L$1", "I$0"})
    /* renamed from: androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$2$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<PointerInputChange> $currentDown;
        final /* synthetic */ Ref.ObjectRef<PointerInputChange> $longPress;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Ref.ObjectRef<PointerInputChange> objectRef, Ref.ObjectRef<PointerInputChange> objectRef2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$currentDown = objectRef;
            this.$longPress = objectRef2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$currentDown, this.$longPress, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:43:0x00a3, code lost:
        
            r2 = r6;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:15:0x00ea  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0041  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0062  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x007f  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x00b7 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00b8  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x0073 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:52:0x0156  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x0120  */
        /* JADX WARN: Removed duplicated region for block: B:68:0x00da A[EDGE_INSN: B:68:0x00da->B:13:0x00da BREAK  A[LOOP:0: B:7:0x00c6->B:10:0x00d8], SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:8:0x00c8  */
        /* JADX WARN: Type inference failed for: r10v4 */
        /* JADX WARN: Type inference failed for: r10v6, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r5v5, types: [T] */
        /* JADX WARN: Type inference failed for: r6v8, types: [androidx.compose.ui.input.pointer.PointerInputChange, T] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00b8 -> B:6:0x00bb). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            AwaitPointerEventScope awaitPointerEventScope;
            int i;
            Object obj2;
            int size;
            int i2;
            int size2;
            int i3;
            Object awaitPointerEvent;
            int i4;
            boolean m289isPointerUpDmW0f2w;
            PointerInputChange pointerInputChange;
            T t;
            int i5;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.label;
            Object obj3 = null;
            int i7 = 1;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                awaitPointerEventScope = (AwaitPointerEventScope) this.L$0;
                i = 0;
                if (i != 0) {
                }
            } else if (i6 == 1) {
                i = this.I$0;
                awaitPointerEventScope = (AwaitPointerEventScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                obj2 = obj;
                PointerEvent pointerEvent = (PointerEvent) obj2;
                List<PointerInputChange> changes = pointerEvent.getChanges();
                size = changes.size();
                i2 = 0;
                while (true) {
                    if (i2 < size) {
                    }
                    i2 = i4;
                }
                List<PointerInputChange> changes2 = pointerEvent.getChanges();
                size2 = changes2.size();
                i3 = 0;
                while (i3 < size2) {
                }
                this.L$0 = awaitPointerEventScope;
                this.L$1 = pointerEvent;
                this.I$0 = i;
                this.label = 2;
                awaitPointerEvent = awaitPointerEventScope.awaitPointerEvent(PointerEventPass.Final, this);
                if (awaitPointerEvent != coroutine_suspended) {
                }
            } else {
                if (i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = this.I$0;
                PointerEvent pointerEvent2 = (PointerEvent) this.L$1;
                AwaitPointerEventScope awaitPointerEventScope2 = (AwaitPointerEventScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                awaitPointerEvent = obj;
                List<PointerInputChange> changes3 = ((PointerEvent) awaitPointerEvent).getChanges();
                int size3 = changes3.size();
                int i8 = 0;
                while (true) {
                    if (i8 < size3) {
                        break;
                    }
                    i5 = i8 + 1;
                    if (PointerEventKt.positionChangeConsumed(changes3.get(i8))) {
                        i = i7;
                        break;
                    }
                    i8 = i5;
                }
                m289isPointerUpDmW0f2w = DragGestureDetectorKt.m289isPointerUpDmW0f2w(pointerEvent2, this.$currentDown.element.getId());
                if (m289isPointerUpDmW0f2w) {
                    Ref.ObjectRef<PointerInputChange> objectRef = this.$longPress;
                    List<PointerInputChange> changes4 = pointerEvent2.getChanges();
                    Ref.ObjectRef<PointerInputChange> objectRef2 = this.$currentDown;
                    int size4 = changes4.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 >= size4) {
                            t = 0;
                            break;
                        }
                        int i10 = i9 + 1;
                        t = changes4.get(i9);
                        Ref.ObjectRef<PointerInputChange> objectRef3 = objectRef2;
                        if (PointerId.m2723equalsimpl0(((PointerInputChange) t).getId(), objectRef2.element.getId())) {
                            break;
                        }
                        objectRef2 = objectRef3;
                        i9 = i10;
                    }
                    objectRef.element = t;
                } else {
                    List<PointerInputChange> changes5 = pointerEvent2.getChanges();
                    int size5 = changes5.size();
                    int i11 = 0;
                    while (true) {
                        if (i11 >= size5) {
                            pointerInputChange = null;
                            break;
                        }
                        int i12 = i11 + 1;
                        pointerInputChange = changes5.get(i11);
                        if (pointerInputChange.getPressed()) {
                            break;
                        }
                        i11 = i12;
                    }
                    PointerInputChange pointerInputChange2 = pointerInputChange;
                    if (pointerInputChange2 != 0) {
                        this.$currentDown.element = pointerInputChange2;
                        this.$longPress.element = this.$currentDown.element;
                    } else {
                        awaitPointerEventScope = awaitPointerEventScope2;
                        i = 1;
                        obj3 = null;
                        i7 = 1;
                        if (i != 0) {
                            return Unit.INSTANCE;
                        }
                        this.L$0 = awaitPointerEventScope;
                        this.L$1 = obj3;
                        this.I$0 = i;
                        this.label = i7;
                        obj2 = awaitPointerEventScope.awaitPointerEvent(PointerEventPass.Main, this);
                        if (obj2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        PointerEvent pointerEvent3 = (PointerEvent) obj2;
                        List<PointerInputChange> changes6 = pointerEvent3.getChanges();
                        size = changes6.size();
                        i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                i = i7;
                                break;
                            }
                            i4 = i2 + 1;
                            if (!PointerEventKt.changedToUpIgnoreConsumed(changes6.get(i2))) {
                                break;
                            }
                            i2 = i4;
                        }
                        List<PointerInputChange> changes22 = pointerEvent3.getChanges();
                        size2 = changes22.size();
                        i3 = 0;
                        while (i3 < size2) {
                            int i13 = i3 + 1;
                            PointerInputChange pointerInputChange3 = changes22.get(i3);
                            if (pointerInputChange3.getConsumed().getDownChange() || PointerEventKt.m2685isOutOfBoundsjwHxaWs(pointerInputChange3, awaitPointerEventScope.mo2653getSizeYbymL2g(), awaitPointerEventScope.mo2652getExtendedTouchPaddingNHjbRc())) {
                                break;
                            }
                            i3 = i13;
                        }
                        this.L$0 = awaitPointerEventScope;
                        this.L$1 = pointerEvent3;
                        this.I$0 = i;
                        this.label = 2;
                        awaitPointerEvent = awaitPointerEventScope.awaitPointerEvent(PointerEventPass.Final, this);
                        if (awaitPointerEvent != coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        awaitPointerEventScope2 = awaitPointerEventScope;
                        pointerEvent2 = pointerEvent3;
                        List<PointerInputChange> changes32 = ((PointerEvent) awaitPointerEvent).getChanges();
                        int size32 = changes32.size();
                        int i82 = 0;
                        while (true) {
                            if (i82 < size32) {
                            }
                            i82 = i5;
                        }
                        m289isPointerUpDmW0f2w = DragGestureDetectorKt.m289isPointerUpDmW0f2w(pointerEvent2, this.$currentDown.element.getId());
                        if (m289isPointerUpDmW0f2w) {
                        }
                    }
                }
                awaitPointerEventScope = awaitPointerEventScope2;
                obj3 = null;
                i7 = 1;
                if (i != 0) {
                }
            }
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (this.$this_awaitLongPressOrCancellation.awaitPointerEventScope(new AnonymousClass1(this.$currentDown, this.$longPress, null), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
