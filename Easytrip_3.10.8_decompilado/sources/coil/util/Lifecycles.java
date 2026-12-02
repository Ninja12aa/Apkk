package coil.util;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: Lifecycles.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0081Hø\u0001\u0000¢\u0006\u0002\u0010\u0003\u001a\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u0002H\u0081@ø\u0001\u0000¢\u0006\u0002\u0010\u0003\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0005"}, d2 = {"awaitStarted", "", "Landroidx/lifecycle/Lifecycle;", "(Landroidx/lifecycle/Lifecycle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeStarted", "coil-base_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
/* renamed from: coil.util.-Lifecycles, reason: invalid class name */
/* loaded from: classes3.dex */
public final class Lifecycles {
    public static final Object awaitStarted(Lifecycle lifecycle, Continuation<? super Unit> continuation) {
        Object observeStarted;
        return (!lifecycle.getState().isAtLeast(Lifecycle.State.STARTED) && (observeStarted = observeStarted(lifecycle, continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? observeStarted : Unit.INSTANCE;
    }

    private static final Object awaitStarted$$forInline(Lifecycle lifecycle, Continuation<? super Unit> continuation) {
        if (lifecycle.getState().isAtLeast(Lifecycle.State.STARTED)) {
            return Unit.INSTANCE;
        }
        InlineMarker.mark(0);
        observeStarted(lifecycle, continuation);
        InlineMarker.mark(1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, coil.util.-Lifecycles$observeStarted$2$1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object observeStarted(Lifecycle lifecycle, Continuation<? super Unit> continuation) {
        Lifecycles$observeStarted$1 lifecycles$observeStarted$1;
        int i;
        Lifecycle lifecycle2;
        Ref.ObjectRef objectRef;
        Throwable th;
        LifecycleObserver lifecycleObserver;
        LifecycleObserver lifecycleObserver2;
        if (continuation instanceof Lifecycles$observeStarted$1) {
            lifecycles$observeStarted$1 = (Lifecycles$observeStarted$1) continuation;
            if ((lifecycles$observeStarted$1.label & Integer.MIN_VALUE) != 0) {
                lifecycles$observeStarted$1.label -= Integer.MIN_VALUE;
                Object obj = lifecycles$observeStarted$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = lifecycles$observeStarted$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                    try {
                        lifecycles$observeStarted$1.L$0 = lifecycle;
                        lifecycles$observeStarted$1.L$1 = objectRef2;
                        lifecycles$observeStarted$1.label = 1;
                        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(lifecycles$observeStarted$1), 1);
                        cancellableContinuationImpl.initCancellability();
                        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
                        objectRef2.element = new DefaultLifecycleObserver() { // from class: coil.util.-Lifecycles$observeStarted$2$1
                            @Override // androidx.lifecycle.DefaultLifecycleObserver
                            public /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
                                Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
                            }

                            @Override // androidx.lifecycle.DefaultLifecycleObserver
                            public /* synthetic */ void onDestroy(LifecycleOwner lifecycleOwner) {
                                Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
                            }

                            @Override // androidx.lifecycle.DefaultLifecycleObserver
                            public /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
                                Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
                            }

                            @Override // androidx.lifecycle.DefaultLifecycleObserver
                            public /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
                                Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
                            }

                            @Override // androidx.lifecycle.DefaultLifecycleObserver
                            public /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
                                Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
                            }

                            @Override // androidx.lifecycle.DefaultLifecycleObserver
                            public void onStart(LifecycleOwner owner) {
                                Intrinsics.checkNotNullParameter(owner, "owner");
                                CancellableContinuation<Unit> cancellableContinuation = cancellableContinuationImpl2;
                                Unit unit = Unit.INSTANCE;
                                Result.Companion companion = Result.INSTANCE;
                                cancellableContinuation.resumeWith(Result.m4812constructorimpl(unit));
                            }
                        };
                        Intrinsics.checkNotNull(objectRef2.element);
                        lifecycle.addObserver((LifecycleObserver) objectRef2.element);
                        Object result = cancellableContinuationImpl.getResult();
                        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            DebugProbesKt.probeCoroutineSuspended(lifecycles$observeStarted$1);
                        }
                        if (result == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        lifecycle2 = lifecycle;
                        objectRef = objectRef2;
                    } catch (Throwable th2) {
                        lifecycle2 = lifecycle;
                        objectRef = objectRef2;
                        th = th2;
                        lifecycleObserver = (LifecycleObserver) objectRef.element;
                        if (lifecycleObserver != null) {
                        }
                        throw th;
                    }
                } else if (i == 1) {
                    objectRef = (Ref.ObjectRef) lifecycles$observeStarted$1.L$1;
                    lifecycle2 = (Lifecycle) lifecycles$observeStarted$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        lifecycleObserver = (LifecycleObserver) objectRef.element;
                        if (lifecycleObserver != null) {
                            lifecycle2.removeObserver(lifecycleObserver);
                        }
                        throw th;
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                lifecycleObserver2 = (LifecycleObserver) objectRef.element;
                if (lifecycleObserver2 != null) {
                    lifecycle2.removeObserver(lifecycleObserver2);
                }
                return Unit.INSTANCE;
            }
        }
        lifecycles$observeStarted$1 = new Lifecycles$observeStarted$1(continuation);
        Object obj2 = lifecycles$observeStarted$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = lifecycles$observeStarted$1.label;
        if (i != 0) {
        }
        lifecycleObserver2 = (LifecycleObserver) objectRef.element;
        if (lifecycleObserver2 != null) {
        }
        return Unit.INSTANCE;
    }
}
