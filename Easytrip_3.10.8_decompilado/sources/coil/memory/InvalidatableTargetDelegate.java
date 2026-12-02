package coil.memory;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import coil.EventListener;
import coil.bitmap.BitmapReferenceCounter;
import coil.request.ErrorResult;
import coil.request.SuccessResult;
import coil.target.Target;
import coil.transition.Transition;
import coil.transition.TransitionTarget;
import coil.util.Logger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TargetDelegate.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u0019\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0011J\u001c\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u0019\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0018H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0019R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a"}, d2 = {"Lcoil/memory/InvalidatableTargetDelegate;", "Lcoil/memory/TargetDelegate;", TypedValues.AttributesType.S_TARGET, "Lcoil/target/Target;", "referenceCounter", "Lcoil/bitmap/BitmapReferenceCounter;", "eventListener", "Lcoil/EventListener;", "logger", "Lcoil/util/Logger;", "(Lcoil/target/Target;Lcoil/bitmap/BitmapReferenceCounter;Lcoil/EventListener;Lcoil/util/Logger;)V", "getTarget", "()Lcoil/target/Target;", "error", "", "result", "Lcoil/request/ErrorResult;", "(Lcoil/request/ErrorResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "start", "placeholder", "Landroid/graphics/drawable/Drawable;", "cached", "Landroid/graphics/Bitmap;", "success", "Lcoil/request/SuccessResult;", "(Lcoil/request/SuccessResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "coil-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes3.dex */
public final class InvalidatableTargetDelegate extends TargetDelegate {
    private final EventListener eventListener;
    private final Logger logger;
    private final BitmapReferenceCounter referenceCounter;
    private final Target target;

    @Override // coil.memory.TargetDelegate
    public Target getTarget() {
        return this.target;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvalidatableTargetDelegate(Target target, BitmapReferenceCounter referenceCounter, EventListener eventListener, Logger logger) {
        super(null);
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(referenceCounter, "referenceCounter");
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        this.target = target;
        this.referenceCounter = referenceCounter;
        this.eventListener = eventListener;
        this.logger = logger;
    }

    @Override // coil.memory.TargetDelegate
    public void start(Drawable placeholder, Bitmap cached) {
        BitmapReferenceCounter bitmapReferenceCounter = this.referenceCounter;
        if (cached != null) {
            bitmapReferenceCounter.setValid(cached, false);
        }
        getTarget().onStart(placeholder);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // coil.memory.TargetDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object success(SuccessResult successResult, Continuation<? super Unit> continuation) {
        InvalidatableTargetDelegate$success$1 invalidatableTargetDelegate$success$1;
        int i;
        SuccessResult successResult2;
        EventListener eventListener;
        if (continuation instanceof InvalidatableTargetDelegate$success$1) {
            invalidatableTargetDelegate$success$1 = (InvalidatableTargetDelegate$success$1) continuation;
            if ((invalidatableTargetDelegate$success$1.label & Integer.MIN_VALUE) != 0) {
                invalidatableTargetDelegate$success$1.label -= Integer.MIN_VALUE;
                Object obj = invalidatableTargetDelegate$success$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = invalidatableTargetDelegate$success$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    BitmapReferenceCounter bitmapReferenceCounter = this.referenceCounter;
                    SuccessResult successResult3 = successResult;
                    Drawable drawable = successResult3.getDrawable();
                    BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
                    Bitmap bitmap = bitmapDrawable == null ? null : bitmapDrawable.getBitmap();
                    if (bitmap != null) {
                        bitmapReferenceCounter.setValid(bitmap, false);
                    }
                    Target target = getTarget();
                    EventListener eventListener2 = this.eventListener;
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
                        eventListener2.transitionStart(successResult.getRequest());
                        invalidatableTargetDelegate$success$1.L$0 = successResult;
                        invalidatableTargetDelegate$success$1.L$1 = eventListener2;
                        invalidatableTargetDelegate$success$1.label = 1;
                        if (transition.transition((TransitionTarget) target, successResult3, invalidatableTargetDelegate$success$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        successResult2 = successResult;
                        eventListener = eventListener2;
                    }
                    return Unit.INSTANCE;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                eventListener = (EventListener) invalidatableTargetDelegate$success$1.L$1;
                successResult2 = (SuccessResult) invalidatableTargetDelegate$success$1.L$0;
                ResultKt.throwOnFailure(obj);
                eventListener.transitionEnd(successResult2.getRequest());
                return Unit.INSTANCE;
            }
        }
        invalidatableTargetDelegate$success$1 = new InvalidatableTargetDelegate$success$1(this, continuation);
        Object obj2 = invalidatableTargetDelegate$success$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = invalidatableTargetDelegate$success$1.label;
        if (i != 0) {
        }
        eventListener.transitionEnd(successResult2.getRequest());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // coil.memory.TargetDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object error(ErrorResult errorResult, Continuation<? super Unit> continuation) {
        InvalidatableTargetDelegate$error$1 invalidatableTargetDelegate$error$1;
        int i;
        ErrorResult errorResult2;
        EventListener eventListener;
        if (continuation instanceof InvalidatableTargetDelegate$error$1) {
            invalidatableTargetDelegate$error$1 = (InvalidatableTargetDelegate$error$1) continuation;
            if ((invalidatableTargetDelegate$error$1.label & Integer.MIN_VALUE) != 0) {
                invalidatableTargetDelegate$error$1.label -= Integer.MIN_VALUE;
                Object obj = invalidatableTargetDelegate$error$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = invalidatableTargetDelegate$error$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Target target = getTarget();
                    EventListener eventListener2 = this.eventListener;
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
                        eventListener2.transitionStart(errorResult.getRequest());
                        invalidatableTargetDelegate$error$1.L$0 = errorResult;
                        invalidatableTargetDelegate$error$1.L$1 = eventListener2;
                        invalidatableTargetDelegate$error$1.label = 1;
                        if (transition.transition((TransitionTarget) target, errorResult, invalidatableTargetDelegate$error$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        errorResult2 = errorResult;
                        eventListener = eventListener2;
                    }
                    return Unit.INSTANCE;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                eventListener = (EventListener) invalidatableTargetDelegate$error$1.L$1;
                errorResult2 = (ErrorResult) invalidatableTargetDelegate$error$1.L$0;
                ResultKt.throwOnFailure(obj);
                eventListener.transitionEnd(errorResult2.getRequest());
                return Unit.INSTANCE;
            }
        }
        invalidatableTargetDelegate$error$1 = new InvalidatableTargetDelegate$error$1(this, continuation);
        Object obj2 = invalidatableTargetDelegate$error$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = invalidatableTargetDelegate$error$1.label;
        if (i != 0) {
        }
        eventListener.transitionEnd(errorResult2.getRequest());
        return Unit.INSTANCE;
    }
}
