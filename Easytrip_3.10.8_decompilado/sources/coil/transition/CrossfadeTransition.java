package coil.transition;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import coil.decode.DataSource;
import coil.drawable.CrossfadeDrawable;
import coil.request.ErrorResult;
import coil.request.ImageResult;
import coil.request.SuccessResult;
import coil.size.Scale;
import coil.util.Extensions;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: CrossfadeTransition.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007\b\u0017¢\u0006\u0002\u0010\u0002B\u0011\b\u0017\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u0019\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0013\u0010\r\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0096\u0002J\b\u0010\u0010\u001a\u00020\u0004H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J!\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0019R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a"}, d2 = {"Lcoil/transition/CrossfadeTransition;", "Lcoil/transition/Transition;", "()V", "durationMillis", "", "(I)V", "preferExactIntrinsicSize", "", "(IZ)V", "getDurationMillis", "()I", "getPreferExactIntrinsicSize", "()Z", "equals", "other", "", "hashCode", "toString", "", "transition", "", TypedValues.AttributesType.S_TARGET, "Lcoil/transition/TransitionTarget;", "result", "Lcoil/request/ImageResult;", "(Lcoil/transition/TransitionTarget;Lcoil/request/ImageResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "coil-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes3.dex */
public final class CrossfadeTransition implements Transition {
    private final int durationMillis;
    private final boolean preferExactIntrinsicSize;

    public CrossfadeTransition(int i, boolean z) {
        this.durationMillis = i;
        this.preferExactIntrinsicSize = z;
        if (!(i > 0)) {
            throw new IllegalArgumentException("durationMillis must be > 0.".toString());
        }
    }

    public /* synthetic */ CrossfadeTransition(int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 100 : i, (i2 & 2) != 0 ? false : z);
    }

    public final int getDurationMillis() {
        return this.durationMillis;
    }

    public final boolean getPreferExactIntrinsicSize() {
        return this.preferExactIntrinsicSize;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /* JADX WARN: Type inference failed for: r15v0, types: [T, coil.drawable.CrossfadeDrawable] */
    @Override // coil.transition.Transition
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object transition(TransitionTarget transitionTarget, ImageResult imageResult, Continuation<? super Unit> continuation) {
        CrossfadeTransition$transition$1 crossfadeTransition$transition$1;
        int i;
        Ref.ObjectRef objectRef;
        CrossfadeDrawable crossfadeDrawable;
        if (continuation instanceof CrossfadeTransition$transition$1) {
            crossfadeTransition$transition$1 = (CrossfadeTransition$transition$1) continuation;
            if ((crossfadeTransition$transition$1.label & Integer.MIN_VALUE) != 0) {
                crossfadeTransition$transition$1.label -= Integer.MIN_VALUE;
                Object obj = crossfadeTransition$transition$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = crossfadeTransition$transition$1.label;
                boolean z = true;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    boolean z2 = imageResult instanceof SuccessResult;
                    if (z2) {
                        SuccessResult successResult = (SuccessResult) imageResult;
                        if (successResult.getMetadata().getDataSource() == DataSource.MEMORY_CACHE) {
                            transitionTarget.onSuccess(successResult.getDrawable());
                            return Unit.INSTANCE;
                        }
                    }
                    if (transitionTarget.getView().getVisibility() != 0) {
                        if (z2) {
                            transitionTarget.onSuccess(((SuccessResult) imageResult).getDrawable());
                        } else if (imageResult instanceof ErrorResult) {
                            transitionTarget.onError(imageResult.getDrawable());
                        }
                        return Unit.INSTANCE;
                    }
                    Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                    try {
                        crossfadeTransition$transition$1.L$0 = this;
                        crossfadeTransition$transition$1.L$1 = transitionTarget;
                        crossfadeTransition$transition$1.L$2 = imageResult;
                        crossfadeTransition$transition$1.L$3 = objectRef2;
                        crossfadeTransition$transition$1.label = 1;
                        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(crossfadeTransition$transition$1), 1);
                        cancellableContinuationImpl.initCancellability();
                        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
                        Drawable drawable = transitionTarget.getDrawable();
                        Drawable drawable2 = imageResult.getDrawable();
                        View view = transitionTarget.getView();
                        Scale scale = null;
                        ImageView imageView = view instanceof ImageView ? (ImageView) view : null;
                        if (imageView != null) {
                            scale = Extensions.getScale(imageView);
                        }
                        Scale scale2 = scale == null ? Scale.FILL : scale;
                        int durationMillis = getDurationMillis();
                        if ((imageResult instanceof SuccessResult) && ((SuccessResult) imageResult).getMetadata().isPlaceholderMemoryCacheKeyPresent()) {
                            z = false;
                        }
                        final ?? crossfadeDrawable2 = new CrossfadeDrawable(drawable, drawable2, scale2, durationMillis, z, getPreferExactIntrinsicSize());
                        objectRef2.element = crossfadeDrawable2;
                        crossfadeDrawable2.registerAnimationCallback(new Animatable2Compat.AnimationCallback() { // from class: coil.transition.CrossfadeTransition$transition$2$1
                            @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat.AnimationCallback
                            public void onAnimationEnd(Drawable drawable3) {
                                CrossfadeDrawable.this.unregisterAnimationCallback(this);
                                CancellableContinuation<Unit> cancellableContinuation = cancellableContinuationImpl2;
                                Unit unit = Unit.INSTANCE;
                                Result.Companion companion = Result.INSTANCE;
                                cancellableContinuation.resumeWith(Result.m4812constructorimpl(unit));
                            }
                        });
                        if (imageResult instanceof SuccessResult) {
                            transitionTarget.onSuccess((Drawable) crossfadeDrawable2);
                        } else if (imageResult instanceof ErrorResult) {
                            transitionTarget.onError((Drawable) crossfadeDrawable2);
                        }
                        Object result = cancellableContinuationImpl.getResult();
                        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            DebugProbesKt.probeCoroutineSuspended(crossfadeTransition$transition$1);
                        }
                        if (result == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } catch (Throwable th) {
                        th = th;
                        objectRef = objectRef2;
                        crossfadeDrawable = (CrossfadeDrawable) objectRef.element;
                        if (crossfadeDrawable != null) {
                            crossfadeDrawable.stop();
                        }
                        throw th;
                    }
                } else if (i == 1) {
                    objectRef = (Ref.ObjectRef) crossfadeTransition$transition$1.L$3;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (Throwable th2) {
                        th = th2;
                        crossfadeDrawable = (CrossfadeDrawable) objectRef.element;
                        if (crossfadeDrawable != null) {
                        }
                        throw th;
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.INSTANCE;
            }
        }
        crossfadeTransition$transition$1 = new CrossfadeTransition$transition$1(this, continuation);
        Object obj2 = crossfadeTransition$transition$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = crossfadeTransition$transition$1.label;
        boolean z3 = true;
        if (i != 0) {
        }
        return Unit.INSTANCE;
    }

    public boolean equals(Object other) {
        return this == other || ((other instanceof CrossfadeTransition) && this.durationMillis == ((CrossfadeTransition) other).durationMillis);
    }

    public int hashCode() {
        return this.durationMillis;
    }

    public String toString() {
        return "CrossfadeTransition(durationMillis=" + this.durationMillis + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CrossfadeTransition() {
        this(0, 0 == true ? 1 : 0, 3, null);
    }

    public CrossfadeTransition(int i) {
        this(i, false, 2, null);
    }

    public /* synthetic */ CrossfadeTransition(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 100 : i);
    }
}
