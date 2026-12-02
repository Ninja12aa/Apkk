package androidx.compose.ui.input.nestedscroll;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.Velocity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: NestedScrollDelegatingWrapper.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0002\u0010\u0004J)\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0096@ø\u0001\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0011\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0017\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0096@ø\u0001\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0002\u001a\u00020\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00020\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0006\"\u0004\b\n\u0010\b\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006\u001d"}, d2 = {"Landroidx/compose/ui/input/nestedscroll/ParentWrapperNestedScrollConnection;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "parent", "self", "(Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;)V", "getParent", "()Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "setParent", "(Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;)V", "getSelf", "setSelf", "onPostFling", "Landroidx/compose/ui/unit/Velocity;", "consumed", "available", "onPostFling-RZ2iAVY", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPostScroll", "Landroidx/compose/ui/geometry/Offset;", "source", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "onPostScroll-DzOQY0M", "(JJI)J", "onPreFling", "onPreFling-QWom1Mo", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPreScroll", "onPreScroll-OzD1aCk", "(JI)J", "ui_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ParentWrapperNestedScrollConnection implements NestedScrollConnection {
    private NestedScrollConnection parent;
    private NestedScrollConnection self;

    public ParentWrapperNestedScrollConnection(NestedScrollConnection parent, NestedScrollConnection self) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(self, "self");
        this.parent = parent;
        this.self = self;
    }

    public final NestedScrollConnection getParent() {
        return this.parent;
    }

    public final void setParent(NestedScrollConnection nestedScrollConnection) {
        Intrinsics.checkNotNullParameter(nestedScrollConnection, "<set-?>");
        this.parent = nestedScrollConnection;
    }

    public final NestedScrollConnection getSelf() {
        return this.self;
    }

    public final void setSelf(NestedScrollConnection nestedScrollConnection) {
        Intrinsics.checkNotNullParameter(nestedScrollConnection, "<set-?>");
        this.self = nestedScrollConnection;
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPreScroll-OzD1aCk */
    public long mo334onPreScrollOzD1aCk(long available, int source) {
        long mo334onPreScrollOzD1aCk = this.parent.mo334onPreScrollOzD1aCk(available, source);
        return Offset.m1221plusMKHz9U(mo334onPreScrollOzD1aCk, this.self.mo334onPreScrollOzD1aCk(Offset.m1220minusMKHz9U(available, mo334onPreScrollOzD1aCk), source));
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostScroll-DzOQY0M */
    public long mo332onPostScrollDzOQY0M(long consumed, long available, int source) {
        long mo332onPostScrollDzOQY0M = this.self.mo332onPostScrollDzOQY0M(consumed, available, source);
        return Offset.m1221plusMKHz9U(mo332onPostScrollDzOQY0M, this.parent.mo332onPostScrollDzOQY0M(Offset.m1221plusMKHz9U(consumed, mo332onPostScrollDzOQY0M), Offset.m1220minusMKHz9U(available, mo332onPostScrollDzOQY0M), source));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0071 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPreFling-QWom1Mo */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mo333onPreFlingQWom1Mo(long j, Continuation<? super Velocity> continuation) {
        ParentWrapperNestedScrollConnection$onPreFling$1 parentWrapperNestedScrollConnection$onPreFling$1;
        Object obj;
        Object coroutine_suspended;
        int i;
        ParentWrapperNestedScrollConnection parentWrapperNestedScrollConnection;
        long j2;
        if (continuation instanceof ParentWrapperNestedScrollConnection$onPreFling$1) {
            parentWrapperNestedScrollConnection$onPreFling$1 = (ParentWrapperNestedScrollConnection$onPreFling$1) continuation;
            if ((parentWrapperNestedScrollConnection$onPreFling$1.label & Integer.MIN_VALUE) != 0) {
                parentWrapperNestedScrollConnection$onPreFling$1.label -= Integer.MIN_VALUE;
                obj = parentWrapperNestedScrollConnection$onPreFling$1.result;
                coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = parentWrapperNestedScrollConnection$onPreFling$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    NestedScrollConnection parent = getParent();
                    parentWrapperNestedScrollConnection$onPreFling$1.L$0 = this;
                    parentWrapperNestedScrollConnection$onPreFling$1.J$0 = j;
                    parentWrapperNestedScrollConnection$onPreFling$1.label = 1;
                    obj = parent.mo333onPreFlingQWom1Mo(j, parentWrapperNestedScrollConnection$onPreFling$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    parentWrapperNestedScrollConnection = this;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            j2 = parentWrapperNestedScrollConnection$onPreFling$1.J$0;
                            ResultKt.throwOnFailure(obj);
                            return Velocity.m3628boximpl(Velocity.m3641plusAH228Gc(j2, ((Velocity) obj).getPackedValue()));
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j = parentWrapperNestedScrollConnection$onPreFling$1.J$0;
                    parentWrapperNestedScrollConnection = (ParentWrapperNestedScrollConnection) parentWrapperNestedScrollConnection$onPreFling$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                long packedValue = ((Velocity) obj).getPackedValue();
                NestedScrollConnection self = parentWrapperNestedScrollConnection.getSelf();
                long m3640minusAH228Gc = Velocity.m3640minusAH228Gc(j, packedValue);
                parentWrapperNestedScrollConnection$onPreFling$1.L$0 = null;
                parentWrapperNestedScrollConnection$onPreFling$1.J$0 = packedValue;
                parentWrapperNestedScrollConnection$onPreFling$1.label = 2;
                obj = self.mo333onPreFlingQWom1Mo(m3640minusAH228Gc, parentWrapperNestedScrollConnection$onPreFling$1);
                if (obj != coroutine_suspended) {
                    return coroutine_suspended;
                }
                j2 = packedValue;
                return Velocity.m3628boximpl(Velocity.m3641plusAH228Gc(j2, ((Velocity) obj).getPackedValue()));
            }
        }
        parentWrapperNestedScrollConnection$onPreFling$1 = new ParentWrapperNestedScrollConnection$onPreFling$1(this, continuation);
        obj = parentWrapperNestedScrollConnection$onPreFling$1.result;
        coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = parentWrapperNestedScrollConnection$onPreFling$1.label;
        if (i != 0) {
        }
        long packedValue2 = ((Velocity) obj).getPackedValue();
        NestedScrollConnection self2 = parentWrapperNestedScrollConnection.getSelf();
        long m3640minusAH228Gc2 = Velocity.m3640minusAH228Gc(j, packedValue2);
        parentWrapperNestedScrollConnection$onPreFling$1.L$0 = null;
        parentWrapperNestedScrollConnection$onPreFling$1.J$0 = packedValue2;
        parentWrapperNestedScrollConnection$onPreFling$1.label = 2;
        obj = self2.mo333onPreFlingQWom1Mo(m3640minusAH228Gc2, parentWrapperNestedScrollConnection$onPreFling$1);
        if (obj != coroutine_suspended) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostFling-RZ2iAVY */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mo331onPostFlingRZ2iAVY(long j, long j2, Continuation<? super Velocity> continuation) {
        ParentWrapperNestedScrollConnection$onPostFling$1 parentWrapperNestedScrollConnection$onPostFling$1;
        Object obj;
        Object coroutine_suspended;
        int i;
        long j3;
        long j4;
        ParentWrapperNestedScrollConnection parentWrapperNestedScrollConnection;
        long j5;
        if (continuation instanceof ParentWrapperNestedScrollConnection$onPostFling$1) {
            parentWrapperNestedScrollConnection$onPostFling$1 = (ParentWrapperNestedScrollConnection$onPostFling$1) continuation;
            if ((parentWrapperNestedScrollConnection$onPostFling$1.label & Integer.MIN_VALUE) != 0) {
                parentWrapperNestedScrollConnection$onPostFling$1.label -= Integer.MIN_VALUE;
                obj = parentWrapperNestedScrollConnection$onPostFling$1.result;
                coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = parentWrapperNestedScrollConnection$onPostFling$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    NestedScrollConnection self = getSelf();
                    parentWrapperNestedScrollConnection$onPostFling$1.L$0 = this;
                    j3 = j;
                    parentWrapperNestedScrollConnection$onPostFling$1.J$0 = j3;
                    j4 = j2;
                    parentWrapperNestedScrollConnection$onPostFling$1.J$1 = j4;
                    parentWrapperNestedScrollConnection$onPostFling$1.label = 1;
                    obj = self.mo331onPostFlingRZ2iAVY(j, j2, parentWrapperNestedScrollConnection$onPostFling$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    parentWrapperNestedScrollConnection = this;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            j5 = parentWrapperNestedScrollConnection$onPostFling$1.J$0;
                            ResultKt.throwOnFailure(obj);
                            return Velocity.m3628boximpl(Velocity.m3641plusAH228Gc(j5, ((Velocity) obj).getPackedValue()));
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    long j6 = parentWrapperNestedScrollConnection$onPostFling$1.J$1;
                    long j7 = parentWrapperNestedScrollConnection$onPostFling$1.J$0;
                    parentWrapperNestedScrollConnection = (ParentWrapperNestedScrollConnection) parentWrapperNestedScrollConnection$onPostFling$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    j4 = j6;
                    j3 = j7;
                }
                long packedValue = ((Velocity) obj).getPackedValue();
                NestedScrollConnection parent = parentWrapperNestedScrollConnection.getParent();
                long m3641plusAH228Gc = Velocity.m3641plusAH228Gc(j3, packedValue);
                long m3640minusAH228Gc = Velocity.m3640minusAH228Gc(j4, packedValue);
                parentWrapperNestedScrollConnection$onPostFling$1.L$0 = null;
                parentWrapperNestedScrollConnection$onPostFling$1.J$0 = packedValue;
                parentWrapperNestedScrollConnection$onPostFling$1.label = 2;
                obj = parent.mo331onPostFlingRZ2iAVY(m3641plusAH228Gc, m3640minusAH228Gc, parentWrapperNestedScrollConnection$onPostFling$1);
                if (obj != coroutine_suspended) {
                    return coroutine_suspended;
                }
                j5 = packedValue;
                return Velocity.m3628boximpl(Velocity.m3641plusAH228Gc(j5, ((Velocity) obj).getPackedValue()));
            }
        }
        parentWrapperNestedScrollConnection$onPostFling$1 = new ParentWrapperNestedScrollConnection$onPostFling$1(this, continuation);
        obj = parentWrapperNestedScrollConnection$onPostFling$1.result;
        coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = parentWrapperNestedScrollConnection$onPostFling$1.label;
        if (i != 0) {
        }
        long packedValue2 = ((Velocity) obj).getPackedValue();
        NestedScrollConnection parent2 = parentWrapperNestedScrollConnection.getParent();
        long m3641plusAH228Gc2 = Velocity.m3641plusAH228Gc(j3, packedValue2);
        long m3640minusAH228Gc2 = Velocity.m3640minusAH228Gc(j4, packedValue2);
        parentWrapperNestedScrollConnection$onPostFling$1.L$0 = null;
        parentWrapperNestedScrollConnection$onPostFling$1.J$0 = packedValue2;
        parentWrapperNestedScrollConnection$onPostFling$1.label = 2;
        obj = parent2.mo331onPostFlingRZ2iAVY(m3641plusAH228Gc2, m3640minusAH228Gc2, parentWrapperNestedScrollConnection$onPostFling$1);
        if (obj != coroutine_suspended) {
        }
    }
}
