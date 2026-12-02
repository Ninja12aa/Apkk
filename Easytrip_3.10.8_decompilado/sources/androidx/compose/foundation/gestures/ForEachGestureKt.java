package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.JobKt;

/* compiled from: ForEachGesture.kt */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u0015\u0010\u0003\u001a\u00020\u0004*\u00020\u0002H\u0080@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u001a\u0015\u0010\u0003\u001a\u00020\u0004*\u00020\u0006H\u0080@ø\u0001\u0000¢\u0006\u0002\u0010\u0007\u001a>\u0010\b\u001a\u00020\u0004*\u00020\u00062'\u0010\t\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\n¢\u0006\u0002\b\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000e\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, d2 = {"allPointersUp", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "awaitAllPointersUp", "", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/input/pointer/PointerInputScope;", "(Landroidx/compose/ui/input/pointer/PointerInputScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "forEachGesture", "block", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/ui/input/pointer/PointerInputScope;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ForEachGestureKt {
    /* JADX WARN: Can't wrap try/catch for region: R(6:1|(2:3|(4:5|6|7|(1:(1:(1:(2:12|13)(2:15|16))(6:17|18|19|20|21|(3:25|26|(1:28)(7:29|30|(1:32)|19|20|21|(2:23|24)(0)))(0)))(8:44|45|30|(0)|19|20|21|(0)(0)))(3:46|21|(0)(0))))|49|6|7|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a1, code lost:
    
        r0.L$0 = r8;
        r0.L$1 = null;
        r0.L$2 = null;
        r0.label = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ae, code lost:
    
        if (awaitAllPointersUp(r2, r0) == r1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b0, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:?, code lost:
    
        throw r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b2, code lost:
    
        r8 = r9;
        r2 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x005f, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0060, code lost:
    
        r7 = r9;
        r9 = r8;
        r8 = r10;
        r10 = r7;
        r2 = r2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0076 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0095 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v3, types: [androidx.compose.ui.input.pointer.PointerInputScope, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v13, types: [kotlin.coroutines.CoroutineContext] */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object, kotlin.coroutines.CoroutineContext] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [kotlin.coroutines.CoroutineContext] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0093 -> B:19:0x004c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00b2 -> B:20:0x00b3). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object forEachGesture(PointerInputScope pointerInputScope, Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        ForEachGestureKt$forEachGesture$1 forEachGestureKt$forEachGesture$1;
        ?? r2;
        Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object> function22;
        Object awaitAllPointersUp;
        PointerInputScope pointerInputScope2;
        ?? r8;
        Object obj;
        PointerInputScope pointerInputScope3;
        if (continuation instanceof ForEachGestureKt$forEachGesture$1) {
            forEachGestureKt$forEachGesture$1 = (ForEachGestureKt$forEachGesture$1) continuation;
            if ((forEachGestureKt$forEachGesture$1.label & Integer.MIN_VALUE) != 0) {
                forEachGestureKt$forEachGesture$1.label -= Integer.MIN_VALUE;
                Object obj2 = forEachGestureKt$forEachGesture$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                r2 = forEachGestureKt$forEachGesture$1.label;
                if (r2 != 0) {
                    ResultKt.throwOnFailure(obj2);
                    pointerInputScope2 = pointerInputScope;
                    r8 = forEachGestureKt$forEachGesture$1.get$context();
                    function22 = function2;
                    if (JobKt.isActive(r8)) {
                    }
                } else if (r2 == 1) {
                    ?? r82 = (CoroutineContext) forEachGestureKt$forEachGesture$1.L$2;
                    function2 = (Function2) forEachGestureKt$forEachGesture$1.L$1;
                    PointerInputScope pointerInputScope4 = (PointerInputScope) forEachGestureKt$forEachGesture$1.L$0;
                    ResultKt.throwOnFailure(obj2);
                    r2 = pointerInputScope4;
                    pointerInputScope = r82;
                    forEachGestureKt$forEachGesture$1.L$0 = r2;
                    forEachGestureKt$forEachGesture$1.L$1 = function2;
                    forEachGestureKt$forEachGesture$1.L$2 = pointerInputScope;
                    forEachGestureKt$forEachGesture$1.label = 2;
                    awaitAllPointersUp = awaitAllPointersUp((PointerInputScope) r2, forEachGestureKt$forEachGesture$1);
                    pointerInputScope3 = r2;
                    obj = pointerInputScope;
                    if (awaitAllPointersUp == coroutine_suspended) {
                    }
                    function22 = function2;
                    PointerInputScope pointerInputScope5 = pointerInputScope3;
                    Object obj3 = obj;
                    pointerInputScope2 = pointerInputScope5;
                    r8 = obj3;
                    if (JobKt.isActive(r8)) {
                    }
                } else {
                    if (r2 != 2) {
                        if (r2 == 3) {
                            CancellationException cancellationException = (CancellationException) forEachGestureKt$forEachGesture$1.L$0;
                            ResultKt.throwOnFailure(obj2);
                            throw cancellationException;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Object obj4 = (CoroutineContext) forEachGestureKt$forEachGesture$1.L$2;
                    function2 = (Function2) forEachGestureKt$forEachGesture$1.L$1;
                    PointerInputScope pointerInputScope6 = (PointerInputScope) forEachGestureKt$forEachGesture$1.L$0;
                    ResultKt.throwOnFailure(obj2);
                    pointerInputScope3 = pointerInputScope6;
                    obj = obj4;
                    function22 = function2;
                    PointerInputScope pointerInputScope52 = pointerInputScope3;
                    Object obj32 = obj;
                    pointerInputScope2 = pointerInputScope52;
                    r8 = obj32;
                    if (JobKt.isActive(r8)) {
                        try {
                        } catch (CancellationException e) {
                            PointerInputScope pointerInputScope7 = pointerInputScope2;
                            ?? r9 = r8;
                            CancellationException cancellationException2 = e;
                            PointerInputScope pointerInputScope8 = pointerInputScope7;
                            if (!JobKt.isActive(r9)) {
                            }
                        }
                        forEachGestureKt$forEachGesture$1.L$0 = pointerInputScope2;
                        forEachGestureKt$forEachGesture$1.L$1 = function22;
                        forEachGestureKt$forEachGesture$1.L$2 = r8;
                        forEachGestureKt$forEachGesture$1.label = 1;
                        if (function22.invoke(pointerInputScope2, forEachGestureKt$forEachGesture$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        r2 = pointerInputScope2;
                        function2 = function22;
                        pointerInputScope = r8;
                        forEachGestureKt$forEachGesture$1.L$0 = r2;
                        forEachGestureKt$forEachGesture$1.L$1 = function2;
                        forEachGestureKt$forEachGesture$1.L$2 = pointerInputScope;
                        forEachGestureKt$forEachGesture$1.label = 2;
                        awaitAllPointersUp = awaitAllPointersUp((PointerInputScope) r2, forEachGestureKt$forEachGesture$1);
                        pointerInputScope3 = r2;
                        obj = pointerInputScope;
                        if (awaitAllPointersUp == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        function22 = function2;
                        PointerInputScope pointerInputScope522 = pointerInputScope3;
                        Object obj322 = obj;
                        pointerInputScope2 = pointerInputScope522;
                        r8 = obj322;
                        if (JobKt.isActive(r8)) {
                            return Unit.INSTANCE;
                        }
                    }
                }
            }
        }
        forEachGestureKt$forEachGesture$1 = new ForEachGestureKt$forEachGesture$1(continuation);
        Object obj22 = forEachGestureKt$forEachGesture$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = forEachGestureKt$forEachGesture$1.label;
        if (r2 != 0) {
        }
    }

    public static final boolean allPointersUp(AwaitPointerEventScope awaitPointerEventScope) {
        Intrinsics.checkNotNullParameter(awaitPointerEventScope, "<this>");
        List<PointerInputChange> changes = awaitPointerEventScope.getCurrentEvent().getChanges();
        int size = changes.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            int i2 = i + 1;
            if (changes.get(i).getPressed()) {
                z = true;
                break;
            }
            i = i2;
        }
        return !z;
    }

    public static final Object awaitAllPointersUp(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        Object awaitPointerEventScope = pointerInputScope.awaitPointerEventScope(new ForEachGestureKt$awaitAllPointersUp$2(null), continuation);
        return awaitPointerEventScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? awaitPointerEventScope : Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x003d, code lost:
    
        if (allPointersUp(r6) == false) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0049 -> B:10:0x004c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object awaitAllPointersUp(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
        ForEachGestureKt$awaitAllPointersUp$3 forEachGestureKt$awaitAllPointersUp$3;
        int i;
        if (continuation instanceof ForEachGestureKt$awaitAllPointersUp$3) {
            forEachGestureKt$awaitAllPointersUp$3 = (ForEachGestureKt$awaitAllPointersUp$3) continuation;
            if ((forEachGestureKt$awaitAllPointersUp$3.label & Integer.MIN_VALUE) != 0) {
                forEachGestureKt$awaitAllPointersUp$3.label -= Integer.MIN_VALUE;
                Object obj = forEachGestureKt$awaitAllPointersUp$3.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = forEachGestureKt$awaitAllPointersUp$3.label;
                if (i == 0) {
                    if (i == 1) {
                        awaitPointerEventScope = (AwaitPointerEventScope) forEachGestureKt$awaitAllPointersUp$3.L$0;
                        ResultKt.throwOnFailure(obj);
                        List<PointerInputChange> changes = ((PointerEvent) obj).getChanges();
                        int size = changes.size();
                        int i2 = 0;
                        while (i2 < size) {
                            int i3 = i2 + 1;
                            if (changes.get(i2).getPressed()) {
                                PointerEventPass pointerEventPass = PointerEventPass.Final;
                                forEachGestureKt$awaitAllPointersUp$3.L$0 = awaitPointerEventScope;
                                forEachGestureKt$awaitAllPointersUp$3.label = 1;
                                obj = awaitPointerEventScope.awaitPointerEvent(pointerEventPass, forEachGestureKt$awaitAllPointersUp$3);
                                if (obj == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                List<PointerInputChange> changes2 = ((PointerEvent) obj).getChanges();
                                int size2 = changes2.size();
                                int i22 = 0;
                                while (i22 < size2) {
                                }
                            } else {
                                i22 = i3;
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        }
        forEachGestureKt$awaitAllPointersUp$3 = new ForEachGestureKt$awaitAllPointersUp$3(continuation);
        Object obj2 = forEachGestureKt$awaitAllPointersUp$3.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = forEachGestureKt$awaitAllPointersUp$3.label;
        if (i == 0) {
        }
    }
}
