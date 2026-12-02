package androidx.compose.runtime;

import androidx.compose.runtime.collection.IdentityArraySet;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.huawei.location.lite.common.http.exception.ErrorCode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Recomposer.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "parentFrameClock", "Landroidx/compose/runtime/MonotonicFrameClock;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "androidx.compose.runtime.Recomposer$runRecomposeAndApplyChanges$2", f = "Recomposer.kt", i = {0, 0, 0, 1, 1, 1}, l = {ErrorCode.HTTP_PROXY_AUTH, TypedValues.CycleType.TYPE_WAVE_PHASE}, m = "invokeSuspend", n = {"parentFrameClock", "toRecompose", "toApply", "parentFrameClock", "toRecompose", "toApply"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
/* loaded from: classes.dex */
public final class Recomposer$runRecomposeAndApplyChanges$2 extends SuspendLambda implements Function3<CoroutineScope, MonotonicFrameClock, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ Recomposer this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Recomposer$runRecomposeAndApplyChanges$2(Recomposer recomposer, Continuation<? super Recomposer$runRecomposeAndApplyChanges$2> continuation) {
        super(3, continuation);
        this.this$0 = recomposer;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(CoroutineScope coroutineScope, MonotonicFrameClock monotonicFrameClock, Continuation<? super Unit> continuation) {
        Recomposer$runRecomposeAndApplyChanges$2 recomposer$runRecomposeAndApplyChanges$2 = new Recomposer$runRecomposeAndApplyChanges$2(this.this$0, continuation);
        recomposer$runRecomposeAndApplyChanges$2.L$0 = monotonicFrameClock;
        return recomposer$runRecomposeAndApplyChanges$2.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0078 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x008a -> B:6:0x0053). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00a5 -> B:6:0x0053). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MonotonicFrameClock monotonicFrameClock;
        final ArrayList arrayList;
        final ArrayList arrayList2;
        Object obj2;
        boolean hasFrameWorkLocked;
        boolean z;
        boolean hasFrameWorkLocked2;
        boolean shouldKeepRecomposing;
        Object awaitWorkAvailable;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            monotonicFrameClock = (MonotonicFrameClock) this.L$0;
            arrayList = new ArrayList();
            arrayList2 = new ArrayList();
        } else if (i == 1) {
            ?? r1 = (List) this.L$2;
            ?? r4 = (List) this.L$1;
            MonotonicFrameClock monotonicFrameClock2 = (MonotonicFrameClock) this.L$0;
            ResultKt.throwOnFailure(obj);
            monotonicFrameClock = monotonicFrameClock2;
            arrayList2 = r1;
            arrayList = r4;
            obj2 = this.this$0.stateLock;
            Recomposer recomposer = this.this$0;
            synchronized (obj2) {
                hasFrameWorkLocked = recomposer.getHasFrameWorkLocked();
                z = false;
                if (!hasFrameWorkLocked) {
                    recomposer.recordComposerModificationsLocked();
                    hasFrameWorkLocked2 = recomposer.getHasFrameWorkLocked();
                    if (!hasFrameWorkLocked2) {
                        z = true;
                    }
                }
            }
            if (!z) {
                final Recomposer recomposer2 = this.this$0;
                this.L$0 = monotonicFrameClock;
                this.L$1 = arrayList;
                this.L$2 = arrayList2;
                this.label = 2;
                if (monotonicFrameClock.withFrameNanos(new Function1<Long, CancellableContinuation<? super Unit>>() { // from class: androidx.compose.runtime.Recomposer$runRecomposeAndApplyChanges$2.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ CancellableContinuation<? super Unit> invoke(Long l) {
                        return invoke(l.longValue());
                    }

                    public final CancellableContinuation<Unit> invoke(long j) {
                        BroadcastFrameClock broadcastFrameClock;
                        Object beginSection;
                        int i2;
                        CancellableContinuation<Unit> deriveStateLocked;
                        ControlledComposition performRecompose;
                        BroadcastFrameClock broadcastFrameClock2;
                        broadcastFrameClock = Recomposer.this.broadcastFrameClock;
                        if (broadcastFrameClock.getHasAwaiters()) {
                            Recomposer recomposer3 = Recomposer.this;
                            beginSection = Trace.INSTANCE.beginSection("Recomposer:animation");
                            try {
                                broadcastFrameClock2 = recomposer3.broadcastFrameClock;
                                broadcastFrameClock2.sendFrame(j);
                                Snapshot.INSTANCE.sendApplyNotifications();
                                Unit unit = Unit.INSTANCE;
                            } finally {
                            }
                        }
                        Recomposer recomposer4 = Recomposer.this;
                        List<ControlledComposition> list = arrayList;
                        List<ControlledComposition> list2 = arrayList2;
                        beginSection = Trace.INSTANCE.beginSection("Recomposer:recompose");
                        try {
                            synchronized (recomposer4.stateLock) {
                                recomposer4.recordComposerModificationsLocked();
                                List list3 = recomposer4.compositionInvalidations;
                                int size = list3.size();
                                i2 = 0;
                                for (int i3 = 0; i3 < size; i3++) {
                                    list.add((ControlledComposition) list3.get(i3));
                                }
                                recomposer4.compositionInvalidations.clear();
                                Unit unit2 = Unit.INSTANCE;
                            }
                            IdentityArraySet identityArraySet = new IdentityArraySet();
                            IdentityArraySet identityArraySet2 = new IdentityArraySet();
                            while (!list.isEmpty()) {
                                try {
                                    int size2 = list.size();
                                    int i4 = 0;
                                    while (i4 < size2) {
                                        int i5 = i4 + 1;
                                        ControlledComposition controlledComposition = list.get(i4);
                                        identityArraySet2.add(controlledComposition);
                                        performRecompose = recomposer4.performRecompose(controlledComposition, identityArraySet);
                                        if (performRecompose != null) {
                                            list2.add(performRecompose);
                                        }
                                        i4 = i5;
                                    }
                                    list.clear();
                                    if (identityArraySet.isNotEmpty()) {
                                        synchronized (recomposer4.stateLock) {
                                            List list4 = recomposer4.knownCompositions;
                                            int size3 = list4.size();
                                            int i6 = 0;
                                            while (i6 < size3) {
                                                int i7 = i6 + 1;
                                                ControlledComposition controlledComposition2 = (ControlledComposition) list4.get(i6);
                                                if (!identityArraySet2.contains(controlledComposition2) && controlledComposition2.observesAnyOf(identityArraySet)) {
                                                    list.add(controlledComposition2);
                                                }
                                                i6 = i7;
                                            }
                                            Unit unit3 = Unit.INSTANCE;
                                        }
                                    }
                                } catch (Throwable th) {
                                    list.clear();
                                    throw th;
                                }
                            }
                            if (!list2.isEmpty()) {
                                recomposer4.changeCount = recomposer4.getChangeCount() + 1;
                                try {
                                    int size4 = list2.size();
                                    while (i2 < size4) {
                                        int i8 = i2 + 1;
                                        list2.get(i2).applyChanges();
                                        i2 = i8;
                                    }
                                    list2.clear();
                                } catch (Throwable th2) {
                                    list2.clear();
                                    throw th2;
                                }
                            }
                            synchronized (recomposer4.stateLock) {
                                deriveStateLocked = recomposer4.deriveStateLocked();
                            }
                            return deriveStateLocked;
                        } finally {
                        }
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ?? r12 = (List) this.L$2;
            ?? r42 = (List) this.L$1;
            MonotonicFrameClock monotonicFrameClock3 = (MonotonicFrameClock) this.L$0;
            ResultKt.throwOnFailure(obj);
            monotonicFrameClock = monotonicFrameClock3;
            arrayList2 = r12;
            arrayList = r42;
        }
        shouldKeepRecomposing = this.this$0.getShouldKeepRecomposing();
        if (shouldKeepRecomposing) {
            this.L$0 = monotonicFrameClock;
            this.L$1 = arrayList;
            this.L$2 = arrayList2;
            this.label = 1;
            awaitWorkAvailable = this.this$0.awaitWorkAvailable(this);
            if (awaitWorkAvailable == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj2 = this.this$0.stateLock;
            Recomposer recomposer3 = this.this$0;
            synchronized (obj2) {
            }
        } else {
            return Unit.INSTANCE;
        }
    }
}
