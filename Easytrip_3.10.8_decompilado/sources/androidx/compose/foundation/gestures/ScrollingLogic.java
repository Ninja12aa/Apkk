package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.ScrollableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.ui.unit.Velocity;
import androidx.compose.ui.unit.VelocityKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Scrollable.kt */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0002\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000fJ!\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dH\u0086@ø\u0001\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010%J\u001b\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020'ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b)\u0010*J\u0006\u0010+\u001a\u00020\u0005J1\u0010,\u001a\u00020$*\u00020-2\u0006\u0010.\u001a\u00020$2\b\u0010/\u001a\u0004\u0018\u00010'2\u0006\u00100\u001a\u000201ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b2\u00103J\n\u00104\u001a\u00020$*\u00020$J\u0017\u00105\u001a\u00020$*\u00020'ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b6\u00107J\u0017\u00105\u001a\u00020$*\u00020\u001dø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b8\u00107J\u001a\u00109\u001a\u00020'*\u00020$ø\u0001\u0000ø\u0001\u0002ø\u0001\u0001¢\u0006\u0004\b:\u0010;J\u001a\u0010<\u001a\u00020\u001d*\u00020$ø\u0001\u0000ø\u0001\u0002ø\u0001\u0001¢\u0006\u0004\b=\u0010;J\u001f\u0010>\u001a\u00020\u001d*\u00020\u001d2\u0006\u0010?\u001a\u00020$ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b@\u0010AR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006B"}, d2 = {"Landroidx/compose/foundation/gestures/ScrollingLogic;", "", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "reverseDirection", "", "nestedScrollDispatcher", "Landroidx/compose/runtime/State;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;", "scrollableState", "Landroidx/compose/foundation/gestures/ScrollableState;", "flingBehavior", "Landroidx/compose/foundation/gestures/FlingBehavior;", "overScrollController", "Landroidx/compose/foundation/gestures/OverScrollController;", "(Landroidx/compose/foundation/gestures/Orientation;ZLandroidx/compose/runtime/State;Landroidx/compose/foundation/gestures/ScrollableState;Landroidx/compose/foundation/gestures/FlingBehavior;Landroidx/compose/foundation/gestures/OverScrollController;)V", "getFlingBehavior", "()Landroidx/compose/foundation/gestures/FlingBehavior;", "getNestedScrollDispatcher", "()Landroidx/compose/runtime/State;", "getOrientation", "()Landroidx/compose/foundation/gestures/Orientation;", "getOverScrollController", "()Landroidx/compose/foundation/gestures/OverScrollController;", "getReverseDirection", "()Z", "getScrollableState", "()Landroidx/compose/foundation/gestures/ScrollableState;", "doFlingAnimation", "Landroidx/compose/ui/unit/Velocity;", "available", "doFlingAnimation-QWom1Mo", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onDragStopped", "", "axisVelocity", "", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "performRawScroll", "Landroidx/compose/ui/geometry/Offset;", "scroll", "performRawScroll-MK-Hz9U", "(J)J", "shouldScrollImmediately", "dispatchScroll", "Landroidx/compose/foundation/gestures/ScrollScope;", "scrollDelta", "pointerPosition", "source", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "dispatchScroll-iGfEq8s", "(Landroidx/compose/foundation/gestures/ScrollScope;FLandroidx/compose/ui/geometry/Offset;I)F", "reverseIfNeeded", "toFloat", "toFloat-k-4lQ0M", "(J)F", "toFloat-TH1AsA0", "toOffset", "toOffset-tuRUvjQ", "(F)J", "toVelocity", "toVelocity-adjELrA", "update", "newValue", "update-QWom1Mo", "(JF)J", "foundation_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ScrollingLogic {
    private final FlingBehavior flingBehavior;
    private final State<NestedScrollDispatcher> nestedScrollDispatcher;
    private final Orientation orientation;
    private final OverScrollController overScrollController;
    private final boolean reverseDirection;
    private final ScrollableState scrollableState;

    public ScrollingLogic(Orientation orientation, boolean z, State<NestedScrollDispatcher> nestedScrollDispatcher, ScrollableState scrollableState, FlingBehavior flingBehavior, OverScrollController overScrollController) {
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        Intrinsics.checkNotNullParameter(nestedScrollDispatcher, "nestedScrollDispatcher");
        Intrinsics.checkNotNullParameter(scrollableState, "scrollableState");
        Intrinsics.checkNotNullParameter(flingBehavior, "flingBehavior");
        this.orientation = orientation;
        this.reverseDirection = z;
        this.nestedScrollDispatcher = nestedScrollDispatcher;
        this.scrollableState = scrollableState;
        this.flingBehavior = flingBehavior;
        this.overScrollController = overScrollController;
    }

    public final Orientation getOrientation() {
        return this.orientation;
    }

    public final boolean getReverseDirection() {
        return this.reverseDirection;
    }

    public final State<NestedScrollDispatcher> getNestedScrollDispatcher() {
        return this.nestedScrollDispatcher;
    }

    public final ScrollableState getScrollableState() {
        return this.scrollableState;
    }

    public final FlingBehavior getFlingBehavior() {
        return this.flingBehavior;
    }

    public final OverScrollController getOverScrollController() {
        return this.overScrollController;
    }

    /* renamed from: toOffset-tuRUvjQ, reason: not valid java name */
    public final long m340toOffsettuRUvjQ(float f) {
        if (f == 0.0f) {
            return Offset.INSTANCE.m1232getZeroF1C5BW0();
        }
        return this.orientation == Orientation.Horizontal ? OffsetKt.Offset(f, 0.0f) : OffsetKt.Offset(0.0f, f);
    }

    /* renamed from: toVelocity-adjELrA, reason: not valid java name */
    public final long m341toVelocityadjELrA(float f) {
        return this.orientation == Orientation.Horizontal ? VelocityKt.Velocity(f, 0.0f) : VelocityKt.Velocity(0.0f, f);
    }

    /* renamed from: toFloat-k-4lQ0M, reason: not valid java name */
    public final float m339toFloatk4lQ0M(long j) {
        return this.orientation == Orientation.Horizontal ? Offset.m1216getXimpl(j) : Offset.m1217getYimpl(j);
    }

    /* renamed from: toFloat-TH1AsA0, reason: not valid java name */
    public final float m338toFloatTH1AsA0(long j) {
        return this.orientation == Orientation.Horizontal ? Velocity.m3637getXimpl(j) : Velocity.m3638getYimpl(j);
    }

    /* renamed from: update-QWom1Mo, reason: not valid java name */
    public final long m342updateQWom1Mo(long j, float f) {
        return this.orientation == Orientation.Horizontal ? Velocity.m3633copyOhffZ5M$default(j, f, 0.0f, 2, null) : Velocity.m3633copyOhffZ5M$default(j, 0.0f, f, 1, null);
    }

    public final float reverseIfNeeded(float f) {
        return this.reverseDirection ? f * (-1) : f;
    }

    /* renamed from: dispatchScroll-iGfEq8s, reason: not valid java name */
    public final float m335dispatchScrolliGfEq8s(ScrollScope receiver, float f, Offset offset, int i) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        OverScrollController overScrollController = this.overScrollController;
        float m339toFloatk4lQ0M = f - (overScrollController == null ? 0.0f : m339toFloatk4lQ0M(overScrollController.mo269consumePreScrollA0NYTsA(m340toOffsettuRUvjQ(f), offset, i)));
        NestedScrollDispatcher value = this.nestedScrollDispatcher.getValue();
        float m339toFloatk4lQ0M2 = m339toFloatk4lQ0M - m339toFloatk4lQ0M(value.m2640dispatchPreScrollOzD1aCk(m340toOffsettuRUvjQ(m339toFloatk4lQ0M), i));
        float reverseIfNeeded = reverseIfNeeded(receiver.scrollBy(reverseIfNeeded(m339toFloatk4lQ0M2)));
        float f2 = m339toFloatk4lQ0M2 - reverseIfNeeded;
        long m2638dispatchPostScrollDzOQY0M = value.m2638dispatchPostScrollDzOQY0M(m340toOffsettuRUvjQ(reverseIfNeeded), m340toOffsettuRUvjQ(f2), i);
        OverScrollController overScrollController2 = this.overScrollController;
        if (overScrollController2 != null) {
            overScrollController2.mo267consumePostScrolll7mfB5k(m340toOffsettuRUvjQ(m339toFloatk4lQ0M2), m340toOffsettuRUvjQ(f2 - m339toFloatk4lQ0M(m2638dispatchPostScrollDzOQY0M)), offset, i);
        }
        return f2;
    }

    /* renamed from: performRawScroll-MK-Hz9U, reason: not valid java name */
    public final long m337performRawScrollMKHz9U(long scroll) {
        if (this.scrollableState.isScrollInProgress()) {
            return Offset.INSTANCE.m1232getZeroF1C5BW0();
        }
        return m340toOffsettuRUvjQ(reverseIfNeeded(this.scrollableState.dispatchRawDelta(reverseIfNeeded(m339toFloatk4lQ0M(scroll)))));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object onDragStopped(float f, Continuation<? super Unit> continuation) {
        ScrollingLogic$onDragStopped$1 scrollingLogic$onDragStopped$1;
        Object obj;
        Object coroutine_suspended;
        int i;
        long j;
        ScrollingLogic scrollingLogic;
        long j2;
        long j3;
        OverScrollController overScrollController;
        OverScrollController overScrollController2;
        if (continuation instanceof ScrollingLogic$onDragStopped$1) {
            scrollingLogic$onDragStopped$1 = (ScrollingLogic$onDragStopped$1) continuation;
            if ((scrollingLogic$onDragStopped$1.label & Integer.MIN_VALUE) != 0) {
                scrollingLogic$onDragStopped$1.label -= Integer.MIN_VALUE;
                ScrollingLogic$onDragStopped$1 scrollingLogic$onDragStopped$12 = scrollingLogic$onDragStopped$1;
                obj = scrollingLogic$onDragStopped$12.result;
                coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = scrollingLogic$onDragStopped$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    OverScrollController overScrollController3 = getOverScrollController();
                    long m341toVelocityadjELrA = m341toVelocityadjELrA(f - (overScrollController3 == null ? 0.0f : m338toFloatTH1AsA0(overScrollController3.mo268consumePreFlingAH228Gc(m341toVelocityadjELrA(f)))));
                    NestedScrollDispatcher value = getNestedScrollDispatcher().getValue();
                    scrollingLogic$onDragStopped$12.L$0 = this;
                    scrollingLogic$onDragStopped$12.J$0 = m341toVelocityadjELrA;
                    scrollingLogic$onDragStopped$12.label = 1;
                    Object m2639dispatchPreFlingQWom1Mo = value.m2639dispatchPreFlingQWom1Mo(m341toVelocityadjELrA, scrollingLogic$onDragStopped$12);
                    if (m2639dispatchPreFlingQWom1Mo == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    j = m341toVelocityadjELrA;
                    obj = m2639dispatchPreFlingQWom1Mo;
                    scrollingLogic = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                j3 = scrollingLogic$onDragStopped$12.J$0;
                                scrollingLogic = (ScrollingLogic) scrollingLogic$onDragStopped$12.L$0;
                                ResultKt.throwOnFailure(obj);
                                long m3640minusAH228Gc = Velocity.m3640minusAH228Gc(j3, ((Velocity) obj).getPackedValue());
                                overScrollController = scrollingLogic.getOverScrollController();
                                if (overScrollController != null) {
                                    overScrollController.mo266consumePostFlingTH1AsA0(scrollingLogic.m341toVelocityadjELrA(scrollingLogic.m338toFloatTH1AsA0(m3640minusAH228Gc)));
                                }
                                overScrollController2 = scrollingLogic.getOverScrollController();
                                if (overScrollController2 != null) {
                                    overScrollController2.release();
                                }
                                return Unit.INSTANCE;
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        j2 = scrollingLogic$onDragStopped$12.J$0;
                        scrollingLogic = (ScrollingLogic) scrollingLogic$onDragStopped$12.L$0;
                        ResultKt.throwOnFailure(obj);
                        long packedValue = ((Velocity) obj).getPackedValue();
                        NestedScrollDispatcher value2 = scrollingLogic.getNestedScrollDispatcher().getValue();
                        long m3640minusAH228Gc2 = Velocity.m3640minusAH228Gc(j2, packedValue);
                        scrollingLogic$onDragStopped$12.L$0 = scrollingLogic;
                        scrollingLogic$onDragStopped$12.J$0 = packedValue;
                        scrollingLogic$onDragStopped$12.label = 3;
                        obj = value2.m2637dispatchPostFlingRZ2iAVY(m3640minusAH228Gc2, packedValue, scrollingLogic$onDragStopped$12);
                        if (obj != coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        j3 = packedValue;
                        long m3640minusAH228Gc3 = Velocity.m3640minusAH228Gc(j3, ((Velocity) obj).getPackedValue());
                        overScrollController = scrollingLogic.getOverScrollController();
                        if (overScrollController != null) {
                        }
                        overScrollController2 = scrollingLogic.getOverScrollController();
                        if (overScrollController2 != null) {
                        }
                        return Unit.INSTANCE;
                    }
                    j = scrollingLogic$onDragStopped$12.J$0;
                    scrollingLogic = (ScrollingLogic) scrollingLogic$onDragStopped$12.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                long m3640minusAH228Gc4 = Velocity.m3640minusAH228Gc(j, ((Velocity) obj).getPackedValue());
                scrollingLogic$onDragStopped$12.L$0 = scrollingLogic;
                scrollingLogic$onDragStopped$12.J$0 = m3640minusAH228Gc4;
                scrollingLogic$onDragStopped$12.label = 2;
                obj = scrollingLogic.m336doFlingAnimationQWom1Mo(m3640minusAH228Gc4, scrollingLogic$onDragStopped$12);
                if (obj != coroutine_suspended) {
                    return coroutine_suspended;
                }
                j2 = m3640minusAH228Gc4;
                long packedValue2 = ((Velocity) obj).getPackedValue();
                NestedScrollDispatcher value22 = scrollingLogic.getNestedScrollDispatcher().getValue();
                long m3640minusAH228Gc22 = Velocity.m3640minusAH228Gc(j2, packedValue2);
                scrollingLogic$onDragStopped$12.L$0 = scrollingLogic;
                scrollingLogic$onDragStopped$12.J$0 = packedValue2;
                scrollingLogic$onDragStopped$12.label = 3;
                obj = value22.m2637dispatchPostFlingRZ2iAVY(m3640minusAH228Gc22, packedValue2, scrollingLogic$onDragStopped$12);
                if (obj != coroutine_suspended) {
                }
            }
        }
        scrollingLogic$onDragStopped$1 = new ScrollingLogic$onDragStopped$1(this, continuation);
        ScrollingLogic$onDragStopped$1 scrollingLogic$onDragStopped$122 = scrollingLogic$onDragStopped$1;
        obj = scrollingLogic$onDragStopped$122.result;
        coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = scrollingLogic$onDragStopped$122.label;
        if (i != 0) {
        }
        long m3640minusAH228Gc42 = Velocity.m3640minusAH228Gc(j, ((Velocity) obj).getPackedValue());
        scrollingLogic$onDragStopped$122.L$0 = scrollingLogic;
        scrollingLogic$onDragStopped$122.J$0 = m3640minusAH228Gc42;
        scrollingLogic$onDragStopped$122.label = 2;
        obj = scrollingLogic.m336doFlingAnimationQWom1Mo(m3640minusAH228Gc42, scrollingLogic$onDragStopped$122);
        if (obj != coroutine_suspended) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* renamed from: doFlingAnimation-QWom1Mo, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m336doFlingAnimationQWom1Mo(long j, Continuation<? super Velocity> continuation) {
        ScrollingLogic$doFlingAnimation$1 scrollingLogic$doFlingAnimation$1;
        int i;
        Ref.LongRef longRef;
        if (continuation instanceof ScrollingLogic$doFlingAnimation$1) {
            scrollingLogic$doFlingAnimation$1 = (ScrollingLogic$doFlingAnimation$1) continuation;
            if ((scrollingLogic$doFlingAnimation$1.label & Integer.MIN_VALUE) != 0) {
                scrollingLogic$doFlingAnimation$1.label -= Integer.MIN_VALUE;
                ScrollingLogic$doFlingAnimation$1 scrollingLogic$doFlingAnimation$12 = scrollingLogic$doFlingAnimation$1;
                Object obj = scrollingLogic$doFlingAnimation$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = scrollingLogic$doFlingAnimation$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Ref.LongRef longRef2 = new Ref.LongRef();
                    longRef2.element = j;
                    ScrollableState scrollableState = getScrollableState();
                    ScrollingLogic$doFlingAnimation$2 scrollingLogic$doFlingAnimation$2 = new ScrollingLogic$doFlingAnimation$2(this, longRef2, j, null);
                    scrollingLogic$doFlingAnimation$12.L$0 = longRef2;
                    scrollingLogic$doFlingAnimation$12.label = 1;
                    if (ScrollableState.DefaultImpls.scroll$default(scrollableState, null, scrollingLogic$doFlingAnimation$2, scrollingLogic$doFlingAnimation$12, 1, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    longRef = longRef2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    longRef = (Ref.LongRef) scrollingLogic$doFlingAnimation$12.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                return Velocity.m3628boximpl(longRef.element);
            }
        }
        scrollingLogic$doFlingAnimation$1 = new ScrollingLogic$doFlingAnimation$1(this, continuation);
        ScrollingLogic$doFlingAnimation$1 scrollingLogic$doFlingAnimation$122 = scrollingLogic$doFlingAnimation$1;
        Object obj2 = scrollingLogic$doFlingAnimation$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = scrollingLogic$doFlingAnimation$122.label;
        if (i != 0) {
        }
        return Velocity.m3628boximpl(longRef.element);
    }

    public final boolean shouldScrollImmediately() {
        if (!this.scrollableState.isScrollInProgress()) {
            OverScrollController overScrollController = this.overScrollController;
            if (!(overScrollController == null ? false : overScrollController.stopOverscrollAnimation())) {
                return false;
            }
        }
        return true;
    }
}
