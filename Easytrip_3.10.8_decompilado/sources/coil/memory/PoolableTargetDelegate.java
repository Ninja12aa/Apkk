package coil.memory;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import coil.EventListener;
import coil.bitmap.BitmapReferenceCounter;
import coil.bitmap.EmptyBitmapReferenceCounter;
import coil.request.ErrorResult;
import coil.request.SuccessResult;
import coil.target.PoolableViewTarget;
import coil.transition.Transition;
import coil.transition.TransitionTarget;
import coil.util.Extensions;
import coil.util.Logger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TargetDelegate.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B+\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\b\u0010\r\u001a\u00020\u000eH\u0016J\u0012\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002J\u0019\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0014H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0015J\u0012\u0010\u0016\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002J0\u0010\u0017\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u001b\u0010\u0018\u001a\u0017\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\u000e0\u0019¢\u0006\u0002\b\u001aH\u0082\bJ\u001c\u0010\u001b\u001a\u00020\u000e2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0011H\u0016J\u0019\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020 H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010!R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\""}, d2 = {"Lcoil/memory/PoolableTargetDelegate;", "Lcoil/memory/TargetDelegate;", TypedValues.AttributesType.S_TARGET, "Lcoil/target/PoolableViewTarget;", "referenceCounter", "Lcoil/bitmap/BitmapReferenceCounter;", "eventListener", "Lcoil/EventListener;", "logger", "Lcoil/util/Logger;", "(Lcoil/target/PoolableViewTarget;Lcoil/bitmap/BitmapReferenceCounter;Lcoil/EventListener;Lcoil/util/Logger;)V", "getTarget", "()Lcoil/target/PoolableViewTarget;", "clear", "", "decrement", "bitmap", "Landroid/graphics/Bitmap;", "error", "result", "Lcoil/request/ErrorResult;", "(Lcoil/request/ErrorResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "increment", "replace", "update", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "start", "placeholder", "Landroid/graphics/drawable/Drawable;", "cached", "success", "Lcoil/request/SuccessResult;", "(Lcoil/request/SuccessResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "coil-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes3.dex */
public final class PoolableTargetDelegate extends TargetDelegate {
    private final EventListener eventListener;
    private final Logger logger;
    private final BitmapReferenceCounter referenceCounter;
    private final PoolableViewTarget<?> target;

    @Override // coil.memory.TargetDelegate
    public PoolableViewTarget<?> getTarget() {
        return this.target;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoolableTargetDelegate(PoolableViewTarget<?> target, BitmapReferenceCounter referenceCounter, EventListener eventListener, Logger logger) {
        super(null);
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(referenceCounter, "referenceCounter");
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        this.target = target;
        this.referenceCounter = referenceCounter;
        this.eventListener = eventListener;
        this.logger = logger;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    @Override // coil.memory.TargetDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object success(SuccessResult successResult, Continuation<? super Unit> continuation) {
        PoolableTargetDelegate$success$1 poolableTargetDelegate$success$1;
        int i;
        EventListener eventListener;
        Bitmap bitmap;
        PoolableTargetDelegate poolableTargetDelegate;
        EventListener eventListener2;
        SuccessResult successResult2 = successResult;
        if (continuation instanceof PoolableTargetDelegate$success$1) {
            poolableTargetDelegate$success$1 = (PoolableTargetDelegate$success$1) continuation;
            if ((poolableTargetDelegate$success$1.label & Integer.MIN_VALUE) != 0) {
                poolableTargetDelegate$success$1.label -= Integer.MIN_VALUE;
                Object obj = poolableTargetDelegate$success$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = poolableTargetDelegate$success$1.label;
                if (i == 0) {
                    if (i == 1) {
                        EventListener eventListener3 = (EventListener) poolableTargetDelegate$success$1.L$1;
                        SuccessResult successResult3 = (SuccessResult) poolableTargetDelegate$success$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        eventListener2 = eventListener3;
                        successResult2 = successResult3;
                        eventListener2.transitionEnd(successResult2.getRequest());
                        return Unit.INSTANCE;
                    }
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    EventListener eventListener4 = (EventListener) poolableTargetDelegate$success$1.L$3;
                    bitmap = (Bitmap) poolableTargetDelegate$success$1.L$2;
                    poolableTargetDelegate = (PoolableTargetDelegate) poolableTargetDelegate$success$1.L$1;
                    SuccessResult successResult4 = (SuccessResult) poolableTargetDelegate$success$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    eventListener = eventListener4;
                    successResult2 = successResult4;
                    eventListener.transitionEnd(successResult2.getRequest());
                    poolableTargetDelegate.decrement(bitmap);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                SuccessResult successResult5 = successResult2;
                Drawable drawable = successResult5.getDrawable();
                BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
                Bitmap bitmap2 = bitmapDrawable == null ? null : bitmapDrawable.getBitmap();
                if (!(this.referenceCounter instanceof EmptyBitmapReferenceCounter)) {
                    increment(bitmap2);
                    PoolableViewTarget<?> target = getTarget();
                    eventListener = this.eventListener;
                    Logger logger = this.logger;
                    Transition transition = successResult.getRequest().getTransition();
                    if (transition == Transition.NONE) {
                        target.onSuccess(successResult.getDrawable());
                    } else if (!(target instanceof TransitionTarget)) {
                        if (successResult.getRequest().getDefined().getTransition() != null && logger != null && logger.getLevel() <= 3) {
                            logger.log("TargetDelegate", 3, "Ignoring '" + transition + "' as '" + target + "' does not implement coil.transition.TransitionTarget.", null);
                        }
                        target.onSuccess(successResult.getDrawable());
                    } else {
                        eventListener.transitionStart(successResult.getRequest());
                        poolableTargetDelegate$success$1.L$0 = successResult2;
                        poolableTargetDelegate$success$1.L$1 = this;
                        poolableTargetDelegate$success$1.L$2 = bitmap2;
                        poolableTargetDelegate$success$1.L$3 = eventListener;
                        poolableTargetDelegate$success$1.label = 2;
                        if (transition.transition((TransitionTarget) target, successResult5, poolableTargetDelegate$success$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        bitmap = bitmap2;
                        poolableTargetDelegate = this;
                        eventListener.transitionEnd(successResult2.getRequest());
                        poolableTargetDelegate.decrement(bitmap);
                        return Unit.INSTANCE;
                    }
                    bitmap = bitmap2;
                    poolableTargetDelegate = this;
                    poolableTargetDelegate.decrement(bitmap);
                    return Unit.INSTANCE;
                }
                PoolableViewTarget<?> target2 = getTarget();
                eventListener2 = this.eventListener;
                Logger logger2 = this.logger;
                Transition transition2 = successResult.getRequest().getTransition();
                if (transition2 == Transition.NONE) {
                    target2.onSuccess(successResult.getDrawable());
                } else if (!(target2 instanceof TransitionTarget)) {
                    if (successResult.getRequest().getDefined().getTransition() != null && logger2 != null && logger2.getLevel() <= 3) {
                        logger2.log("TargetDelegate", 3, "Ignoring '" + transition2 + "' as '" + target2 + "' does not implement coil.transition.TransitionTarget.", null);
                    }
                    target2.onSuccess(successResult.getDrawable());
                } else {
                    eventListener2.transitionStart(successResult.getRequest());
                    poolableTargetDelegate$success$1.L$0 = successResult2;
                    poolableTargetDelegate$success$1.L$1 = eventListener2;
                    poolableTargetDelegate$success$1.label = 1;
                    if (transition2.transition((TransitionTarget) target2, successResult5, poolableTargetDelegate$success$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    eventListener2.transitionEnd(successResult2.getRequest());
                }
                return Unit.INSTANCE;
            }
        }
        poolableTargetDelegate$success$1 = new PoolableTargetDelegate$success$1(this, continuation);
        Object obj2 = poolableTargetDelegate$success$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = poolableTargetDelegate$success$1.label;
        if (i == 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    @Override // coil.memory.TargetDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object error(ErrorResult errorResult, Continuation<? super Unit> continuation) {
        PoolableTargetDelegate$error$1 poolableTargetDelegate$error$1;
        int i;
        PoolableTargetDelegate poolableTargetDelegate;
        ErrorResult errorResult2;
        EventListener eventListener;
        ErrorResult errorResult3;
        EventListener eventListener2;
        if (continuation instanceof PoolableTargetDelegate$error$1) {
            poolableTargetDelegate$error$1 = (PoolableTargetDelegate$error$1) continuation;
            if ((poolableTargetDelegate$error$1.label & Integer.MIN_VALUE) != 0) {
                poolableTargetDelegate$error$1.label -= Integer.MIN_VALUE;
                Object obj = poolableTargetDelegate$error$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = poolableTargetDelegate$error$1.label;
                if (i == 0) {
                    if (i == 1) {
                        eventListener2 = (EventListener) poolableTargetDelegate$error$1.L$1;
                        errorResult3 = (ErrorResult) poolableTargetDelegate$error$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        eventListener2.transitionEnd(errorResult3.getRequest());
                        return Unit.INSTANCE;
                    }
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    eventListener = (EventListener) poolableTargetDelegate$error$1.L$2;
                    poolableTargetDelegate = (PoolableTargetDelegate) poolableTargetDelegate$error$1.L$1;
                    errorResult2 = (ErrorResult) poolableTargetDelegate$error$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    eventListener.transitionEnd(errorResult2.getRequest());
                    poolableTargetDelegate.decrement(null);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                if (!(this.referenceCounter instanceof EmptyBitmapReferenceCounter)) {
                    increment(null);
                    PoolableViewTarget<?> target = getTarget();
                    EventListener eventListener3 = this.eventListener;
                    Logger logger = this.logger;
                    Transition transition = errorResult.getRequest().getTransition();
                    if (transition == Transition.NONE) {
                        target.onError(errorResult.getDrawable());
                    } else if (!(target instanceof TransitionTarget)) {
                        if (errorResult.getRequest().getDefined().getTransition() != null && logger != null && logger.getLevel() <= 3) {
                            logger.log("TargetDelegate", 3, "Ignoring '" + transition + "' as '" + target + "' does not implement coil.transition.TransitionTarget.", null);
                        }
                        target.onError(errorResult.getDrawable());
                    } else {
                        eventListener3.transitionStart(errorResult.getRequest());
                        poolableTargetDelegate$error$1.L$0 = errorResult;
                        poolableTargetDelegate$error$1.L$1 = this;
                        poolableTargetDelegate$error$1.L$2 = eventListener3;
                        poolableTargetDelegate$error$1.label = 2;
                        if (transition.transition((TransitionTarget) target, errorResult, poolableTargetDelegate$error$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        poolableTargetDelegate = this;
                        errorResult2 = errorResult;
                        eventListener = eventListener3;
                        eventListener.transitionEnd(errorResult2.getRequest());
                        poolableTargetDelegate.decrement(null);
                        return Unit.INSTANCE;
                    }
                    poolableTargetDelegate = this;
                    poolableTargetDelegate.decrement(null);
                    return Unit.INSTANCE;
                }
                PoolableViewTarget<?> target2 = getTarget();
                EventListener eventListener4 = this.eventListener;
                Logger logger2 = this.logger;
                Transition transition2 = errorResult.getRequest().getTransition();
                if (transition2 == Transition.NONE) {
                    target2.onError(errorResult.getDrawable());
                } else if (!(target2 instanceof TransitionTarget)) {
                    if (errorResult.getRequest().getDefined().getTransition() != null && logger2 != null && logger2.getLevel() <= 3) {
                        logger2.log("TargetDelegate", 3, "Ignoring '" + transition2 + "' as '" + target2 + "' does not implement coil.transition.TransitionTarget.", null);
                    }
                    target2.onError(errorResult.getDrawable());
                } else {
                    eventListener4.transitionStart(errorResult.getRequest());
                    poolableTargetDelegate$error$1.L$0 = errorResult;
                    poolableTargetDelegate$error$1.L$1 = eventListener4;
                    poolableTargetDelegate$error$1.label = 1;
                    if (transition2.transition((TransitionTarget) target2, errorResult, poolableTargetDelegate$error$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    errorResult3 = errorResult;
                    eventListener2 = eventListener4;
                    eventListener2.transitionEnd(errorResult3.getRequest());
                }
                return Unit.INSTANCE;
            }
        }
        poolableTargetDelegate$error$1 = new PoolableTargetDelegate$error$1(this, continuation);
        Object obj2 = poolableTargetDelegate$error$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = poolableTargetDelegate$error$1.label;
        if (i == 0) {
        }
    }

    private final void replace(Bitmap bitmap, Function1<? super PoolableViewTarget<?>, Unit> update) {
        if (!(this.referenceCounter instanceof EmptyBitmapReferenceCounter)) {
            increment(bitmap);
            update.invoke(getTarget());
            decrement(bitmap);
            return;
        }
        update.invoke(getTarget());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void increment(Bitmap bitmap) {
        if (bitmap == null) {
            return;
        }
        this.referenceCounter.increment(bitmap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View] */
    public final void decrement(Bitmap bitmap) {
        Bitmap put = Extensions.getRequestManager(getTarget().getView()).put(this, bitmap);
        if (put == null) {
            return;
        }
        this.referenceCounter.decrement(put);
    }

    @Override // coil.memory.TargetDelegate
    public void start(Drawable placeholder, Bitmap cached) {
        if (!(this.referenceCounter instanceof EmptyBitmapReferenceCounter)) {
            increment(cached);
            getTarget().onStart(placeholder);
            decrement(cached);
            return;
        }
        getTarget().onStart(placeholder);
    }

    @Override // coil.memory.TargetDelegate
    public void clear() {
        if (!(this.referenceCounter instanceof EmptyBitmapReferenceCounter)) {
            increment(null);
            getTarget().onClear();
            decrement(null);
            return;
        }
        getTarget().onClear();
    }
}
