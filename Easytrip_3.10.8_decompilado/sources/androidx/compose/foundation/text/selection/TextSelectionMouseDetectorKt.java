package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.PointerType;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* compiled from: TextSelectionMouseDetector.kt */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0002\u001a\u00020\u0003*\u00020\u0004H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u001a\u001d\u0010\u0006\u001a\u00020\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0080@ø\u0001\u0000¢\u0006\u0002\u0010\u000b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"ClicksSlop", "", "awaitMouseEventDown", "Landroidx/compose/ui/input/pointer/PointerEvent;", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mouseSelectionDetector", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;", "observer", "Landroidx/compose/foundation/text/selection/MouseSelectionObserver;", "(Landroidx/compose/ui/input/pointer/PointerInputScope;Landroidx/compose/foundation/text/selection/MouseSelectionObserver;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes.dex */
public final class TextSelectionMouseDetectorKt {
    public static final double ClicksSlop = 100.0d;

    public static final Object mouseSelectionDetector(PointerInputScope pointerInputScope, MouseSelectionObserver mouseSelectionObserver, Continuation<? super Unit> continuation) {
        Object forEachGesture = ForEachGestureKt.forEachGesture(pointerInputScope, new TextSelectionMouseDetectorKt$mouseSelectionDetector$2(mouseSelectionObserver, null), continuation);
        return forEachGesture == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? forEachGesture : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0045 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0043 -> B:10:0x0046). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object awaitMouseEventDown(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super PointerEvent> continuation) {
        TextSelectionMouseDetectorKt$awaitMouseEventDown$1 textSelectionMouseDetectorKt$awaitMouseEventDown$1;
        int i;
        int size;
        int i2;
        if (continuation instanceof TextSelectionMouseDetectorKt$awaitMouseEventDown$1) {
            textSelectionMouseDetectorKt$awaitMouseEventDown$1 = (TextSelectionMouseDetectorKt$awaitMouseEventDown$1) continuation;
            if ((textSelectionMouseDetectorKt$awaitMouseEventDown$1.label & Integer.MIN_VALUE) != 0) {
                textSelectionMouseDetectorKt$awaitMouseEventDown$1.label -= Integer.MIN_VALUE;
                Object obj = textSelectionMouseDetectorKt$awaitMouseEventDown$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = textSelectionMouseDetectorKt$awaitMouseEventDown$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    PointerEventPass pointerEventPass = PointerEventPass.Main;
                    textSelectionMouseDetectorKt$awaitMouseEventDown$1.L$0 = awaitPointerEventScope;
                    textSelectionMouseDetectorKt$awaitMouseEventDown$1.label = 1;
                    obj = awaitPointerEventScope.awaitPointerEvent(pointerEventPass, textSelectionMouseDetectorKt$awaitMouseEventDown$1);
                    if (obj == coroutine_suspended) {
                    }
                    PointerEvent pointerEvent = (PointerEvent) obj;
                    List<PointerInputChange> changes = pointerEvent.getChanges();
                    size = changes.size();
                    while (i2 < size) {
                    }
                    return pointerEvent;
                }
                if (i == 1) {
                    awaitPointerEventScope = (AwaitPointerEventScope) textSelectionMouseDetectorKt$awaitMouseEventDown$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    PointerEvent pointerEvent2 = (PointerEvent) obj;
                    List<PointerInputChange> changes2 = pointerEvent2.getChanges();
                    size = changes2.size();
                    while (i2 < size) {
                        int i3 = i2 + 1;
                        PointerInputChange pointerInputChange = changes2.get(i2);
                        i2 = (PointerType.m2793equalsimpl0(pointerInputChange.getType(), PointerType.INSTANCE.m2798getMouseT8wyACA()) && PointerEventKt.changedToDown(pointerInputChange)) ? i3 : 0;
                        PointerEventPass pointerEventPass2 = PointerEventPass.Main;
                        textSelectionMouseDetectorKt$awaitMouseEventDown$1.L$0 = awaitPointerEventScope;
                        textSelectionMouseDetectorKt$awaitMouseEventDown$1.label = 1;
                        obj = awaitPointerEventScope.awaitPointerEvent(pointerEventPass2, textSelectionMouseDetectorKt$awaitMouseEventDown$1);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        PointerEvent pointerEvent22 = (PointerEvent) obj;
                        List<PointerInputChange> changes22 = pointerEvent22.getChanges();
                        size = changes22.size();
                        while (i2 < size) {
                        }
                    }
                    return pointerEvent22;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
        textSelectionMouseDetectorKt$awaitMouseEventDown$1 = new TextSelectionMouseDetectorKt$awaitMouseEventDown$1(continuation);
        Object obj2 = textSelectionMouseDetectorKt$awaitMouseEventDown$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = textSelectionMouseDetectorKt$awaitMouseEventDown$1.label;
        if (i != 0) {
        }
    }
}
