package androidx.compose.foundation.relocation;

import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.unit.IntSizeKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BringIntoViewRequester.kt */
@ExperimentalFoundationApi
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001b\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\fR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"Landroidx/compose/foundation/relocation/BringIntoViewRequesterImpl;", "Landroidx/compose/foundation/relocation/BringIntoViewRequester;", "()V", "bringIntoViewUsages", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/foundation/relocation/BringIntoViewData;", "getBringIntoViewUsages", "()Landroidx/compose/runtime/collection/MutableVector;", "bringIntoView", "", "rect", "Landroidx/compose/ui/geometry/Rect;", "(Landroidx/compose/ui/geometry/Rect;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes.dex */
public final class BringIntoViewRequesterImpl implements BringIntoViewRequester {
    private final MutableVector<BringIntoViewData> bringIntoViewUsages = new MutableVector<>(new BringIntoViewData[16], 0);

    public final MutableVector<BringIntoViewData> getBringIntoViewUsages() {
        return this.bringIntoViewUsages;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x00ae, code lost:
    
        if (r11 < r2) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x005d -> B:11:0x00ad). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0063 -> B:11:0x00ad). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x008e -> B:11:0x00ad). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00ab -> B:10:0x00ac). Please report as a decompilation issue!!! */
    @Override // androidx.compose.foundation.relocation.BringIntoViewRequester
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object bringIntoView(Rect rect, Continuation<? super Unit> continuation) {
        BringIntoViewRequesterImpl$bringIntoView$1 bringIntoViewRequesterImpl$bringIntoView$1;
        int i;
        int size;
        Rect rect2;
        int i2;
        Object[] objArr;
        Rect rect3;
        if (continuation instanceof BringIntoViewRequesterImpl$bringIntoView$1) {
            bringIntoViewRequesterImpl$bringIntoView$1 = (BringIntoViewRequesterImpl$bringIntoView$1) continuation;
            if ((bringIntoViewRequesterImpl$bringIntoView$1.label & Integer.MIN_VALUE) != 0) {
                bringIntoViewRequesterImpl$bringIntoView$1.label -= Integer.MIN_VALUE;
                Object obj = bringIntoViewRequesterImpl$bringIntoView$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = bringIntoViewRequesterImpl$bringIntoView$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    MutableVector<BringIntoViewData> bringIntoViewUsages = getBringIntoViewUsages();
                    size = bringIntoViewUsages.getSize();
                    if (size > 0) {
                        BringIntoViewData[] content = bringIntoViewUsages.getContent();
                        rect2 = rect;
                        i2 = 0;
                        objArr = content;
                        BringIntoViewData bringIntoViewData = (BringIntoViewData) objArr[i2];
                        LayoutCoordinates layoutCoordinates = bringIntoViewData.getLayoutCoordinates();
                        if (layoutCoordinates != null && layoutCoordinates.isAttached()) {
                            Rect localRect = bringIntoViewData.getParent().toLocalRect(rect2 == null ? SizeKt.m1306toRectuvyYCjk(IntSizeKt.m3582toSizeozmzZPI(layoutCoordinates.mo2849getSizeYbymL2g())) : rect2, layoutCoordinates);
                            if (Intrinsics.areEqual(bringIntoViewData.getParent(), BringIntoViewResponder.INSTANCE.getRootBringIntoViewResponder())) {
                                bringIntoViewData.getBringRectangleOnScreenRequester().bringRectangleOnScreen(localRect);
                            } else {
                                BringIntoViewResponder parent = bringIntoViewData.getParent();
                                bringIntoViewRequesterImpl$bringIntoView$1.L$0 = rect2;
                                bringIntoViewRequesterImpl$bringIntoView$1.L$1 = objArr;
                                bringIntoViewRequesterImpl$bringIntoView$1.I$0 = size;
                                bringIntoViewRequesterImpl$bringIntoView$1.I$1 = i2;
                                bringIntoViewRequesterImpl$bringIntoView$1.label = 1;
                                if (parent.bringIntoView(localRect, bringIntoViewRequesterImpl$bringIntoView$1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                rect3 = rect2;
                                rect2 = rect3;
                            }
                        }
                        i2++;
                    }
                    return Unit.INSTANCE;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i2 = bringIntoViewRequesterImpl$bringIntoView$1.I$1;
                size = bringIntoViewRequesterImpl$bringIntoView$1.I$0;
                objArr = (Object[]) bringIntoViewRequesterImpl$bringIntoView$1.L$1;
                rect3 = (Rect) bringIntoViewRequesterImpl$bringIntoView$1.L$0;
                ResultKt.throwOnFailure(obj);
                rect2 = rect3;
                i2++;
            }
        }
        bringIntoViewRequesterImpl$bringIntoView$1 = new BringIntoViewRequesterImpl$bringIntoView$1(this, continuation);
        Object obj2 = bringIntoViewRequesterImpl$bringIntoView$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = bringIntoViewRequesterImpl$bringIntoView$1.label;
        if (i != 0) {
        }
    }
}
