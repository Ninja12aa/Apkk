package androidx.fragment.app;

import E0.Q;
import E0.V;
import E0.ViewTreeObserverOnPreDrawListenerC0603y;
import O.RunnableC0950a;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.transition.Transition;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.citymarket.nuevaapp.R;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.WeakHashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.fragment.app.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001:\b\u0006\u0007\b\t\n\u000b\f\rB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u000e"}, d2 = {"Landroidx/fragment/app/d;", "Landroidx/fragment/app/SpecialEffectsController;", "Landroid/view/ViewGroup;", "container", "<init>", "(Landroid/view/ViewGroup;)V", "a", "b", "c", "d", "e", "f", "g", "h", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class C1467d extends SpecialEffectsController {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f15003h = 0;

    /* JADX INFO: renamed from: androidx.fragment.app.d$a */
    /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/fragment/app/d$a;", "Landroidx/fragment/app/SpecialEffectsController$b;", "Landroidx/fragment/app/d$b;", "animationInfo", "<init>", "(Landroidx/fragment/app/d$b;)V", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a extends SpecialEffectsController.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final b f15004c;

        /* JADX INFO: renamed from: androidx.fragment.app.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
        @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"androidx/fragment/app/d$a$a", "Landroid/view/animation/Animation$AnimationListener;", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class AnimationAnimationListenerC0191a implements Animation.AnimationListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ SpecialEffectsController.Operation f15005a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ViewGroup f15006b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ View f15007c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ a f15008d;

            public AnimationAnimationListenerC0191a(SpecialEffectsController.Operation operation, ViewGroup viewGroup, View view, a aVar) {
                this.f15005a = operation;
                this.f15006b = viewGroup;
                this.f15007c = view;
                this.f15008d = aVar;
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(@NotNull Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view = this.f15007c;
                a aVar = this.f15008d;
                ViewGroup viewGroup = this.f15006b;
                viewGroup.post(new Cc.g(1, viewGroup, view, aVar));
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "Animation from operation " + this.f15005a + " has ended.");
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(@NotNull Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(@NotNull Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "Animation from operation " + this.f15005a + " has reached onAnimationStart.");
                }
            }
        }

        public a(@NotNull b animationInfo) {
            Intrinsics.checkNotNullParameter(animationInfo, "animationInfo");
            this.f15004c = animationInfo;
        }

        @Override // androidx.fragment.app.SpecialEffectsController.b
        public final void b(@NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            b bVar = this.f15004c;
            SpecialEffectsController.Operation operation = bVar.f15021a;
            View view = operation.f14969c.mView;
            view.clearAnimation();
            container.endViewTransition(view);
            bVar.f15021a.c(this);
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "Animation from operation " + operation + " has been cancelled.");
            }
        }

        @Override // androidx.fragment.app.SpecialEffectsController.b
        public final void c(@NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            b bVar = this.f15004c;
            if (bVar.a()) {
                bVar.f15021a.c(this);
                return;
            }
            Context context = container.getContext();
            SpecialEffectsController.Operation operation = bVar.f15021a;
            View view = operation.f14969c.mView;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            C1474k.a aVarB = bVar.b(context);
            if (aVarB == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Animation animation = aVarB.f15104a;
            if (animation == null) {
                throw new IllegalStateException("Required value was null.");
            }
            if (operation.f14967a != SpecialEffectsController.Operation.State.REMOVED) {
                view.startAnimation(animation);
                bVar.f15021a.c(this);
                return;
            }
            container.startViewTransition(view);
            C1474k.b bVar2 = new C1474k.b(animation, container, view);
            bVar2.setAnimationListener(new AnimationAnimationListenerC0191a(operation, container, view, this));
            view.startAnimation(bVar2);
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "Animation from operation " + operation + " has started.");
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.d$b */
    /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/fragment/app/d$b;", "Landroidx/fragment/app/d$f;", "Landroidx/fragment/app/SpecialEffectsController$Operation;", "operation", "", "isPop", "<init>", "(Landroidx/fragment/app/SpecialEffectsController$Operation;Z)V", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b extends f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f15009b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f15010c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public C1474k.a f15011d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull SpecialEffectsController.Operation operation, boolean z10) {
            super(operation);
            Intrinsics.checkNotNullParameter(operation, "operation");
            this.f15009b = z10;
        }

        /* JADX WARN: Code duplicated, block: B:26:0x005b  */
        /* JADX WARN: Code duplicated, block: B:73:0x00fc A[Catch: RuntimeException -> 0x0102, TRY_LEAVE, TryCatch #1 {RuntimeException -> 0x0102, blocks: (B:71:0x00f6, B:73:0x00fc), top: B:84:0x00f6 }] */
        @Nullable
        public final C1474k.a b(@NotNull Context context) {
            int enterAnim;
            C1474k.a aVar;
            C1474k.a aVar2;
            Animator animatorLoadAnimator;
            int iA;
            Intrinsics.checkNotNullParameter(context, "context");
            if (this.f15010c) {
                return this.f15011d;
            }
            SpecialEffectsController.Operation operation = this.f15021a;
            ComponentCallbacksC1470g componentCallbacksC1470g = operation.f14969c;
            boolean z10 = operation.f14967a == SpecialEffectsController.Operation.State.VISIBLE;
            int nextTransition = componentCallbacksC1470g.getNextTransition();
            if (this.f15009b) {
                enterAnim = z10 ? componentCallbacksC1470g.getPopEnterAnim() : componentCallbacksC1470g.getPopExitAnim();
            } else {
                enterAnim = z10 ? componentCallbacksC1470g.getEnterAnim() : componentCallbacksC1470g.getExitAnim();
            }
            componentCallbacksC1470g.setAnimations(0, 0, 0, 0);
            ViewGroup viewGroup = componentCallbacksC1470g.mContainer;
            if (viewGroup != null && viewGroup.getTag(R.id.visible_removing_fragment_view_tag) != null) {
                componentCallbacksC1470g.mContainer.setTag(R.id.visible_removing_fragment_view_tag, null);
            }
            ViewGroup viewGroup2 = componentCallbacksC1470g.mContainer;
            if (viewGroup2 == null || viewGroup2.getLayoutTransition() == null) {
                Animation animationOnCreateAnimation = componentCallbacksC1470g.onCreateAnimation(nextTransition, z10, enterAnim);
                if (animationOnCreateAnimation != null) {
                    aVar2 = new C1474k.a(animationOnCreateAnimation);
                } else {
                    Animator animatorOnCreateAnimator = componentCallbacksC1470g.onCreateAnimator(nextTransition, z10, enterAnim);
                    if (animatorOnCreateAnimator != null) {
                        aVar2 = new C1474k.a(animatorOnCreateAnimator);
                    } else {
                        if (enterAnim == 0 && nextTransition != 0) {
                            if (nextTransition == 4097) {
                                iA = z10 ? R.animator.fragment_open_enter : R.animator.fragment_open_exit;
                            } else if (nextTransition == 8194) {
                                iA = z10 ? R.animator.fragment_close_enter : R.animator.fragment_close_exit;
                            } else if (nextTransition == 8197) {
                                iA = z10 ? C1474k.a(context, android.R.attr.activityCloseEnterAnimation) : C1474k.a(context, android.R.attr.activityCloseExitAnimation);
                            } else if (nextTransition == 4099) {
                                iA = z10 ? R.animator.fragment_fade_enter : R.animator.fragment_fade_exit;
                            } else if (nextTransition != 4100) {
                                iA = -1;
                            } else {
                                iA = z10 ? C1474k.a(context, android.R.attr.activityOpenEnterAnimation) : C1474k.a(context, android.R.attr.activityOpenExitAnimation);
                            }
                            enterAnim = iA;
                        }
                        if (enterAnim == 0) {
                            aVar2 = null;
                        } else {
                            boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(enterAnim));
                            if (zEquals) {
                                try {
                                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, enterAnim);
                                    if (animationLoadAnimation != null) {
                                        aVar = new C1474k.a(animationLoadAnimation);
                                        aVar2 = aVar;
                                    } else {
                                        aVar2 = null;
                                    }
                                } catch (Resources.NotFoundException e10) {
                                    throw e10;
                                } catch (RuntimeException unused) {
                                    try {
                                        animatorLoadAnimator = AnimatorInflater.loadAnimator(context, enterAnim);
                                        if (animatorLoadAnimator != null) {
                                            aVar = new C1474k.a(animatorLoadAnimator);
                                            aVar2 = aVar;
                                        }
                                    } catch (RuntimeException e11) {
                                        if (zEquals) {
                                            throw e11;
                                        }
                                        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, enterAnim);
                                        if (animationLoadAnimation2 != null) {
                                            aVar2 = new C1474k.a(animationLoadAnimation2);
                                        }
                                        this.f15011d = aVar2;
                                        this.f15010c = true;
                                        return aVar2;
                                    }
                                    this.f15011d = aVar2;
                                    this.f15010c = true;
                                    return aVar2;
                                }
                            } else {
                                animatorLoadAnimator = AnimatorInflater.loadAnimator(context, enterAnim);
                                if (animatorLoadAnimator != null) {
                                    aVar = new C1474k.a(animatorLoadAnimator);
                                    aVar2 = aVar;
                                } else {
                                    aVar2 = null;
                                }
                            }
                        }
                    }
                }
            } else {
                aVar2 = null;
            }
            this.f15011d = aVar2;
            this.f15010c = true;
            return aVar2;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.d$c */
    /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/fragment/app/d$c;", "Landroidx/fragment/app/SpecialEffectsController$b;", "Landroidx/fragment/app/d$b;", "animatorInfo", "<init>", "(Landroidx/fragment/app/d$b;)V", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class c extends SpecialEffectsController.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final b f15012c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public AnimatorSet f15013d;

        /* JADX INFO: renamed from: androidx.fragment.app.d$c$a */
        /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
        @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"androidx/fragment/app/d$c$a", "Landroid/animation/AnimatorListenerAdapter;", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class a extends AnimatorListenerAdapter {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ ViewGroup f15014a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ View f15015b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ boolean f15016c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ SpecialEffectsController.Operation f15017d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ c f15018e;

            public a(ViewGroup viewGroup, View view, boolean z10, SpecialEffectsController.Operation operation, c cVar) {
                this.f15014a = viewGroup;
                this.f15015b = view;
                this.f15016c = z10;
                this.f15017d = operation;
                this.f15018e = cVar;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(@NotNull Animator anim) {
                Intrinsics.checkNotNullParameter(anim, "anim");
                ViewGroup viewGroup = this.f15014a;
                View viewToAnimate = this.f15015b;
                viewGroup.endViewTransition(viewToAnimate);
                boolean z10 = this.f15016c;
                SpecialEffectsController.Operation operation = this.f15017d;
                if (z10 || operation.f14967a == SpecialEffectsController.Operation.State.GONE) {
                    SpecialEffectsController.Operation.State state = operation.f14967a;
                    Intrinsics.checkNotNullExpressionValue(viewToAnimate, "viewToAnimate");
                    state.applyState(viewToAnimate, viewGroup);
                }
                c cVar = this.f15018e;
                cVar.f15012c.f15021a.c(cVar);
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "Animator from operation " + operation + " has ended.");
                }
            }
        }

        public c(@NotNull b animatorInfo) {
            Intrinsics.checkNotNullParameter(animatorInfo, "animatorInfo");
            this.f15012c = animatorInfo;
        }

        @Override // androidx.fragment.app.SpecialEffectsController.b
        public final void b(@NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            AnimatorSet animatorSet = this.f15013d;
            b bVar = this.f15012c;
            if (animatorSet == null) {
                bVar.f15021a.c(this);
                return;
            }
            SpecialEffectsController.Operation operation = bVar.f15021a;
            if (operation.f14973g) {
                e.f15020a.a(animatorSet);
            } else {
                animatorSet.end();
            }
            if (Log.isLoggable("FragmentManager", 2)) {
                StringBuilder sb2 = new StringBuilder("Animator from operation ");
                sb2.append(operation);
                sb2.append(" has been canceled");
                sb2.append(operation.f14973g ? " with seeking." : ".");
                sb2.append(' ');
                Log.v("FragmentManager", sb2.toString());
            }
        }

        @Override // androidx.fragment.app.SpecialEffectsController.b
        public final void c(@NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            SpecialEffectsController.Operation operation = this.f15012c.f15021a;
            AnimatorSet animatorSet = this.f15013d;
            if (animatorSet == null) {
                operation.c(this);
                return;
            }
            animatorSet.start();
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "Animator from operation " + operation + " has started.");
            }
        }

        @Override // androidx.fragment.app.SpecialEffectsController.b
        public final void d(@NotNull p079f.b backEvent, @NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(backEvent, "backEvent");
            Intrinsics.checkNotNullParameter(container, "container");
            SpecialEffectsController.Operation operation = this.f15012c.f15021a;
            AnimatorSet animatorSet = this.f15013d;
            if (animatorSet == null) {
                operation.c(this);
                return;
            }
            if (Build.VERSION.SDK_INT < 34 || !operation.f14969c.mTransitioning) {
                return;
            }
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "Adding BackProgressCallbacks for Animators to operation " + operation);
            }
            long jA = C0192d.f15019a.a(animatorSet);
            long j10 = (long) (backEvent.f27120c * jA);
            if (j10 == 0) {
                j10 = 1;
            }
            if (j10 == jA) {
                j10 = jA - 1;
            }
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "Setting currentPlayTime to " + j10 + " for Animator " + animatorSet + " on operation " + operation);
            }
            e.f15020a.b(animatorSet, j10);
        }

        @Override // androidx.fragment.app.SpecialEffectsController.b
        public final void e(@NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            b bVar = this.f15012c;
            if (bVar.a()) {
                return;
            }
            Context context = container.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            C1474k.a aVarB = bVar.b(context);
            this.f15013d = aVarB != null ? aVarB.f15105b : null;
            SpecialEffectsController.Operation operation = bVar.f15021a;
            ComponentCallbacksC1470g componentCallbacksC1470g = operation.f14969c;
            boolean z10 = operation.f14967a == SpecialEffectsController.Operation.State.GONE;
            View view = componentCallbacksC1470g.mView;
            container.startViewTransition(view);
            AnimatorSet animatorSet = this.f15013d;
            if (animatorSet != null) {
                animatorSet.addListener(new a(container, view, z10, operation, this));
            }
            AnimatorSet animatorSet2 = this.f15013d;
            if (animatorSet2 != null) {
                animatorSet2.setTarget(view);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/fragment/app/d$d;", "", "<init>", "()V", "Landroid/animation/AnimatorSet;", "animatorSet", "", "a", "(Landroid/animation/AnimatorSet;)J", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class C0192d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final C0192d f15019a = new C0192d();

        private C0192d() {
        }

        public final long a(@NotNull AnimatorSet animatorSet) {
            Intrinsics.checkNotNullParameter(animatorSet, "animatorSet");
            return animatorSet.getTotalDuration();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.d$e */
    /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/fragment/app/d$e;", "", "<init>", "()V", "Landroid/animation/AnimatorSet;", "animatorSet", "", "a", "(Landroid/animation/AnimatorSet;)V", "", CrashHianalyticsData.TIME, "b", "(Landroid/animation/AnimatorSet;J)V", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final e f15020a = new e();

        private e() {
        }

        public final void a(@NotNull AnimatorSet animatorSet) {
            Intrinsics.checkNotNullParameter(animatorSet, "animatorSet");
            animatorSet.reverse();
        }

        public final void b(@NotNull AnimatorSet animatorSet, long time) {
            Intrinsics.checkNotNullParameter(animatorSet, "animatorSet");
            animatorSet.setCurrentPlayTime(time);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.d$f */
    /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/fragment/app/d$f;", "", "Landroidx/fragment/app/SpecialEffectsController$Operation;", "operation", "<init>", "(Landroidx/fragment/app/SpecialEffectsController$Operation;)V", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final SpecialEffectsController.Operation f15021a;

        public f(@NotNull SpecialEffectsController.Operation operation) {
            Intrinsics.checkNotNullParameter(operation, "operation");
            this.f15021a = operation;
        }

        public final boolean a() {
            SpecialEffectsController.Operation.State stateA;
            SpecialEffectsController.Operation.State state;
            SpecialEffectsController.Operation operation = this.f15021a;
            View view = operation.f14969c.mView;
            if (view != null) {
                SpecialEffectsController.Operation.State.INSTANCE.getClass();
                stateA = SpecialEffectsController.Operation.State.Companion.a(view);
            } else {
                stateA = null;
            }
            SpecialEffectsController.Operation.State state2 = operation.f14967a;
            return stateA == state2 || !(stateA == (state = SpecialEffectsController.Operation.State.VISIBLE) || state2 == state);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.d$g */
    /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001Bß\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e\u0012\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e\u0012\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00120\fj\b\u0012\u0004\u0012\u00020\u0012`\u000e\u0012\u0016\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00120\fj\b\u0012\u0004\u0012\u00020\u0012`\u000e\u0012\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r0\u0011\u0012\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r0\u0011\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Landroidx/fragment/app/d$g;", "Landroidx/fragment/app/SpecialEffectsController$b;", "", "Landroidx/fragment/app/d$h;", "transitionInfos", "Landroidx/fragment/app/SpecialEffectsController$Operation;", "firstOut", "lastIn", "Landroidx/fragment/app/I;", "transitionImpl", "", "sharedElementTransition", "Ljava/util/ArrayList;", "Landroid/view/View;", "Lkotlin/collections/ArrayList;", "sharedElementFirstOutViews", "sharedElementLastInViews", "Lf0/a;", "", "sharedElementNameMapping", "enteringNames", "exitingNames", "firstOutViews", "lastInViews", "", "isPop", "<init>", "(Ljava/util/List;Landroidx/fragment/app/SpecialEffectsController$Operation;Landroidx/fragment/app/SpecialEffectsController$Operation;Landroidx/fragment/app/I;Ljava/lang/Object;Ljava/util/ArrayList;Ljava/util/ArrayList;Lf0/a;Ljava/util/ArrayList;Ljava/util/ArrayList;Lf0/a;Lf0/a;Z)V", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class g extends SpecialEffectsController.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final List<h> f15022c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public final SpecialEffectsController.Operation f15023d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public final SpecialEffectsController.Operation f15024e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @NotNull
        public final I f15025f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Nullable
        public final Object f15026g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @NotNull
        public final ArrayList<View> f15027h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @NotNull
        public final ArrayList<View> f15028i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @NotNull
        public final p080f0.a<String, String> f15029j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @NotNull
        public final ArrayList<String> f15030k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @NotNull
        public final ArrayList<String> f15031l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @NotNull
        public final p080f0.a<String, View> f15032m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        @NotNull
        public final p080f0.a<String, View> f15033n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final boolean f15034o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        @NotNull
        public final A0.d f15035p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public boolean f15036q;

        /* JADX INFO: renamed from: androidx.fragment.app.d$g$a */
        /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
        public static final class a extends Lambda implements Function0<Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ViewGroup f15038b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Object f15039c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ViewGroup viewGroup, Object obj) {
                super(0);
                this.f15038b = viewGroup;
                this.f15039c = obj;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Unit invoke() {
                g.this.f15025f.c(this.f15038b, this.f15039c);
                return Unit.f31176a;
            }
        }

        public g(@NotNull List<h> transitionInfos, @Nullable SpecialEffectsController.Operation operation, @Nullable SpecialEffectsController.Operation operation2, @NotNull I transitionImpl, @Nullable Object obj, @NotNull ArrayList<View> sharedElementFirstOutViews, @NotNull ArrayList<View> sharedElementLastInViews, @NotNull p080f0.a<String, String> sharedElementNameMapping, @NotNull ArrayList<String> enteringNames, @NotNull ArrayList<String> exitingNames, @NotNull p080f0.a<String, View> firstOutViews, @NotNull p080f0.a<String, View> lastInViews, boolean z10) {
            Intrinsics.checkNotNullParameter(transitionInfos, "transitionInfos");
            Intrinsics.checkNotNullParameter(transitionImpl, "transitionImpl");
            Intrinsics.checkNotNullParameter(sharedElementFirstOutViews, "sharedElementFirstOutViews");
            Intrinsics.checkNotNullParameter(sharedElementLastInViews, "sharedElementLastInViews");
            Intrinsics.checkNotNullParameter(sharedElementNameMapping, "sharedElementNameMapping");
            Intrinsics.checkNotNullParameter(enteringNames, "enteringNames");
            Intrinsics.checkNotNullParameter(exitingNames, "exitingNames");
            Intrinsics.checkNotNullParameter(firstOutViews, "firstOutViews");
            Intrinsics.checkNotNullParameter(lastInViews, "lastInViews");
            this.f15022c = transitionInfos;
            this.f15023d = operation;
            this.f15024e = operation2;
            this.f15025f = transitionImpl;
            this.f15026g = obj;
            this.f15027h = sharedElementFirstOutViews;
            this.f15028i = sharedElementLastInViews;
            this.f15029j = sharedElementNameMapping;
            this.f15030k = enteringNames;
            this.f15031l = exitingNames;
            this.f15032m = firstOutViews;
            this.f15033n = lastInViews;
            this.f15034o = z10;
            this.f15035p = new A0.d();
        }

        public static void f(ArrayList arrayList, View view) {
            if (!(view instanceof ViewGroup)) {
                if (arrayList.contains(view)) {
                    return;
                }
                arrayList.add(view);
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            if (Q.b(viewGroup)) {
                if (arrayList.contains(view)) {
                    return;
                }
                arrayList.add(view);
                return;
            }
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View child = viewGroup.getChildAt(i10);
                if (child.getVisibility() == 0) {
                    Intrinsics.checkNotNullExpressionValue(child, "child");
                    f(arrayList, child);
                }
            }
        }

        @Override // androidx.fragment.app.SpecialEffectsController.b
        public final boolean a() {
            this.f15025f.i();
            return false;
        }

        @Override // androidx.fragment.app.SpecialEffectsController.b
        public final void b(@NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            this.f15035p.a();
        }

        /* JADX WARN: Code duplicated, block: B:49:0x0199  */
        /* JADX WARN: Code duplicated, block: B:51:0x019e  */
        /* JADX WARN: Code duplicated, block: B:54:0x01aa  */
        /* JADX WARN: Code duplicated, block: B:57:0x01ca A[LOOP:2: B:55:0x01c4->B:57:0x01ca, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:60:0x01f2  */
        /* JADX WARN: Code duplicated, block: B:62:0x0204  */
        /* JADX WARN: Code duplicated, block: B:65:0x0226 A[LOOP:3: B:63:0x0220->B:65:0x0226, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:66:0x023f  */
        /* JADX WARN: Code duplicated, block: B:69:0x0246  */
        /* JADX WARN: Code duplicated, block: B:72:0x025d  */
        /* JADX WARN: Instruction removed from duplicated block: B:54:0x01aa, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:57:0x01ca, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:62:0x0204, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:65:0x0226, please report this as an issue */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.fragment.app.SpecialEffectsController.b
        public final void c(@NotNull ViewGroup container) {
            g gVar;
            ArrayList<View> arrayList;
            Object obj;
            ArrayList<View> arrayList2;
            SpecialEffectsController.Operation operation;
            String str;
            View view;
            Iterator<View> it;
            g gVar2 = this;
            String str2 = "View: ";
            p080f0.a<String, String> aVar = gVar2.f15029j;
            I i10 = gVar2.f15025f;
            Object obj2 = gVar2.f15026g;
            ArrayList<View> arrayList3 = gVar2.f15027h;
            Intrinsics.checkNotNullParameter(container, "container");
            boolean zIsLaidOut = container.isLaidOut();
            List<h> list = gVar2.f15022c;
            String str3 = "FragmentManager";
            if (!zIsLaidOut || gVar2.f15036q) {
                for (h hVar : list) {
                    SpecialEffectsController.Operation operation2 = hVar.f15021a;
                    if (Log.isLoggable("FragmentManager", 2)) {
                        gVar = this;
                        if (gVar.f15036q) {
                            Log.v("FragmentManager", "SpecialEffectsController: TransitionSeekController was not created. Completing operation " + operation2);
                        } else {
                            Log.v("FragmentManager", "SpecialEffectsController: Container " + container + " has not been laid out. Completing operation " + operation2);
                        }
                    } else {
                        gVar = this;
                    }
                    hVar.f15021a.c(gVar);
                }
                this.f15036q = false;
                return;
            }
            SpecialEffectsController.Operation operation3 = gVar2.f15024e;
            SpecialEffectsController.Operation operation4 = gVar2.f15023d;
            View view2 = new View(container.getContext());
            Rect rect = new Rect();
            Iterator<h> it2 = list.iterator();
            View view3 = null;
            boolean z10 = false;
            while (true) {
                boolean zHasNext = it2.hasNext();
                arrayList = gVar2.f15028i;
                if (!zHasNext) {
                    break;
                }
                if (it2.next().f15042d != null && operation4 != null && operation3 != null && !aVar.isEmpty() && obj2 != null) {
                    ComponentCallbacksC1470g componentCallbacksC1470g = operation3.f14969c;
                    ComponentCallbacksC1470g componentCallbacksC1470g2 = operation4.f14969c;
                    boolean z11 = gVar2.f15034o;
                    p080f0.a<String, View> aVar2 = gVar2.f15032m;
                    C.a(componentCallbacksC1470g, componentCallbacksC1470g2, z11, aVar2);
                    ViewTreeObserverOnPreDrawListenerC0603y.a(container, new RunnableC0950a(7, operation3, operation4, gVar2));
                    arrayList3.addAll(aVar2.values());
                    ArrayList<String> arrayList4 = gVar2.f15031l;
                    if (!arrayList4.isEmpty()) {
                        String str4 = arrayList4.get(0);
                        Intrinsics.checkNotNullExpressionValue(str4, "exitingNames[0]");
                        View view4 = aVar2.get(str4);
                        i10.n(view4, obj2);
                        view3 = view4;
                    }
                    p080f0.a<String, View> aVar3 = gVar2.f15033n;
                    arrayList.addAll(aVar3.values());
                    ArrayList<String> arrayList5 = gVar2.f15030k;
                    if (!arrayList5.isEmpty()) {
                        String str5 = arrayList5.get(0);
                        Intrinsics.checkNotNullExpressionValue(str5, "enteringNames[0]");
                        View view5 = aVar3.get(str5);
                        if (view5 != null) {
                            ViewTreeObserverOnPreDrawListenerC0603y.a(container, new Cc.g(2, i10, view5, rect));
                            z10 = true;
                        }
                    }
                    i10.q(obj2, view2, arrayList3);
                    I i11 = gVar2.f15025f;
                    Object obj3 = gVar2.f15026g;
                    i11.m(obj3, null, null, obj3, gVar2.f15028i);
                }
                aVar = aVar;
                str2 = str2;
            }
            String str6 = str2;
            p080f0.a<String, String> aVar4 = aVar;
            ArrayList arrayList6 = new ArrayList();
            Iterator<h> it3 = list.iterator();
            Object objK = null;
            Object objK2 = null;
            while (it3.hasNext()) {
                Iterator<h> it4 = it3;
                h next = it3.next();
                list = list;
                SpecialEffectsController.Operation operation5 = next.f15021a;
                Object obj4 = objK2;
                Object objF = i10.f(next.f15040b);
                if (objF != null) {
                    Object obj5 = objK;
                    ArrayList<View> arrayList7 = new ArrayList<>();
                    View view6 = operation5.f14969c.mView;
                    String str7 = str3;
                    Intrinsics.checkNotNullExpressionValue(view6, "operation.fragment.mView");
                    f(arrayList7, view6);
                    if (obj2 != null && (operation5 == operation4 || operation5 == operation3)) {
                        if (operation5 == operation4) {
                            arrayList7.removeAll(CollectionsKt.l0(arrayList3));
                        } else {
                            arrayList7.removeAll(CollectionsKt.l0(arrayList));
                        }
                    }
                    if (arrayList7.isEmpty()) {
                        i10.a(view2, objF);
                    } else {
                        i10.b(objF, arrayList7);
                        gVar2.f15025f.m(objF, objF, arrayList7, null, null);
                        if (operation5.f14967a == SpecialEffectsController.Operation.State.GONE) {
                            operation5.f14975i = false;
                            ArrayList<View> arrayList8 = new ArrayList<>(arrayList7);
                            ComponentCallbacksC1470g componentCallbacksC1470g3 = operation5.f14969c;
                            arrayList8.remove(componentCallbacksC1470g3.mView);
                            i10.l(objF, componentCallbacksC1470g3.mView, arrayList8);
                            ViewTreeObserverOnPreDrawListenerC0603y.a(container, new F.D(1, arrayList7));
                        }
                        if (operation5.f14967a == SpecialEffectsController.Operation.State.VISIBLE) {
                            arrayList6.addAll(arrayList7);
                            if (z10) {
                                i10.o(objF, rect);
                            }
                            str3 = str7;
                            if (Log.isLoggable(str3, 2)) {
                                Log.v(str3, "Entering Transition: " + objF);
                                Log.v(str3, ">>>>> EnteringViews <<<<<");
                                for (it = arrayList7.iterator(); it.hasNext(); it = it) {
                                    View transitioningViews = it.next();
                                    Intrinsics.checkNotNullExpressionValue(transitioningViews, "transitioningViews");
                                    Log.v(str3, str6 + transitioningViews);
                                }
                            }
                            str = str6;
                            view3 = view3;
                            rect = rect;
                        } else {
                            view = view3;
                            str = str6;
                            str3 = str7;
                            i10.n(view, objF);
                            rect = rect;
                            if (Log.isLoggable(str3, 2)) {
                                view3 = view;
                                Log.v(str3, "Exiting Transition: " + objF);
                                Log.v(str3, ">>>>> ExitingViews <<<<<");
                                for (View transitioningViews2 : arrayList7) {
                                    Intrinsics.checkNotNullExpressionValue(transitioningViews2, "transitioningViews");
                                    Log.v(str3, str + transitioningViews2);
                                }
                            } else {
                                view3 = view;
                            }
                        }
                        if (next.f15041c) {
                            objK = i10.k(obj5, objF);
                            objK2 = obj4;
                        } else {
                            objK2 = i10.k(obj4, objF);
                            objK = obj5;
                        }
                        arrayList = arrayList;
                    }
                    if (operation5.f14967a == SpecialEffectsController.Operation.State.VISIBLE) {
                        arrayList6.addAll(arrayList7);
                        if (z10) {
                            i10.o(objF, rect);
                        }
                        str3 = str7;
                        if (Log.isLoggable(str3, 2)) {
                            Log.v(str3, "Entering Transition: " + objF);
                            Log.v(str3, ">>>>> EnteringViews <<<<<");
                            while (it.hasNext()) {
                                View transitioningViews3 = it.next();
                                Intrinsics.checkNotNullExpressionValue(transitioningViews3, "transitioningViews");
                                Log.v(str3, str6 + transitioningViews3);
                            }
                        }
                        str = str6;
                        view3 = view3;
                        rect = rect;
                    } else {
                        view = view3;
                        str = str6;
                        str3 = str7;
                        i10.n(view, objF);
                        rect = rect;
                        if (Log.isLoggable(str3, 2)) {
                            view3 = view;
                            Log.v(str3, "Exiting Transition: " + objF);
                            Log.v(str3, ">>>>> ExitingViews <<<<<");
                            while (r7.hasNext()) {
                                Intrinsics.checkNotNullExpressionValue(transitioningViews2, "transitioningViews");
                                Log.v(str3, str + transitioningViews2);
                            }
                        } else {
                            view3 = view;
                        }
                    }
                    if (next.f15041c) {
                        objK = i10.k(obj5, objF);
                        objK2 = obj4;
                    } else {
                        objK2 = i10.k(obj4, objF);
                        objK = obj5;
                    }
                    arrayList = arrayList;
                } else {
                    str = str6;
                    objK2 = obj4;
                    list = list;
                    objK = objK;
                    rect = rect;
                    view3 = view3;
                }
                str6 = str;
                it3 = it4;
            }
            List<h> list2 = list;
            String str8 = str3;
            String str9 = str6;
            Object objJ = i10.j(objK, objK2, obj2);
            if (Log.isLoggable(str8, 2)) {
                Log.v(str8, "Final merged transition: " + objJ + " for container " + container);
            }
            Pair pair = new Pair(arrayList6, objJ);
            ArrayList arrayList9 = (ArrayList) pair.f31174a;
            List<h> list3 = list2;
            ArrayList arrayList10 = new ArrayList(p174kotlin.collections.q.m(list3, 10));
            Iterator<T> it5 = list3.iterator();
            while (it5.hasNext()) {
                arrayList10.add(((h) it5.next()).f15021a);
            }
            Iterator it6 = arrayList10.iterator();
            while (true) {
                boolean zHasNext2 = it6.hasNext();
                obj = pair.f31175b;
                if (!zHasNext2) {
                    break;
                }
                SpecialEffectsController.Operation operation6 = (SpecialEffectsController.Operation) it6.next();
                ComponentCallbacksC1470g componentCallbacksC1470g4 = operation6.f14969c;
                i10.p(obj, gVar2.f15035p, new A3.c(24, operation6, gVar2));
            }
            a aVar5 = gVar2.new a(container, obj);
            C.c(4, arrayList9);
            I i12 = gVar2.f15025f;
            i12.getClass();
            ArrayList arrayList11 = new ArrayList();
            ArrayList<View> arrayList12 = gVar2.f15028i;
            int i13 = 0;
            for (int size = arrayList12.size(); i13 < size; size = size) {
                View view7 = arrayList12.get(i13);
                WeakHashMap<View, V> weakHashMap = E0.L.f1469a;
                arrayList11.add(E0.L.d.k(view7));
                E0.L.d.v(view7, null);
                i13++;
            }
            if (Log.isLoggable(str8, 2)) {
                Log.v(str8, ">>>>> Beginning transition <<<<<");
                Log.v(str8, ">>>>> SharedElementFirstOutViews <<<<<");
                Iterator<View> it7 = arrayList3.iterator();
                while (it7.hasNext()) {
                    View sharedElementFirstOutViews = it7.next();
                    Iterator<View> it8 = it7;
                    Intrinsics.checkNotNullExpressionValue(sharedElementFirstOutViews, "sharedElementFirstOutViews");
                    View view8 = sharedElementFirstOutViews;
                    StringBuilder sb2 = new StringBuilder(str9);
                    sb2.append(view8);
                    sb2.append(" Name: ");
                    WeakHashMap<View, V> weakHashMap2 = E0.L.f1469a;
                    sb2.append(E0.L.d.k(view8));
                    Log.v(str8, sb2.toString());
                    it7 = it8;
                }
                Log.v(str8, ">>>>> SharedElementLastInViews <<<<<");
                Iterator<View> it9 = arrayList12.iterator();
                while (it9.hasNext()) {
                    View sharedElementLastInViews = it9.next();
                    Iterator<View> it10 = it9;
                    Intrinsics.checkNotNullExpressionValue(sharedElementLastInViews, "sharedElementLastInViews");
                    View view9 = sharedElementLastInViews;
                    StringBuilder sb3 = new StringBuilder(str9);
                    sb3.append(view9);
                    sb3.append(" Name: ");
                    WeakHashMap<View, V> weakHashMap3 = E0.L.f1469a;
                    sb3.append(E0.L.d.k(view9));
                    Log.v(str8, sb3.toString());
                    it9 = it10;
                }
            }
            aVar5.invoke();
            int size2 = arrayList12.size();
            ArrayList arrayList13 = new ArrayList();
            int i14 = 0;
            while (true) {
                arrayList2 = gVar2.f15027h;
                if (i14 >= size2) {
                    break;
                }
                View view10 = arrayList2.get(i14);
                WeakHashMap<View, V> weakHashMap4 = E0.L.f1469a;
                String strK = E0.L.d.k(view10);
                arrayList13.add(strK);
                if (strK == null) {
                    operation = operation3;
                    break;
                }
                E0.L.d.v(view10, null);
                p080f0.a<String, String> aVar6 = aVar4;
                String str10 = aVar6.get(strK);
                aVar4 = aVar6;
                int i15 = 0;
                while (true) {
                    if (i15 >= size2) {
                        operation = operation3;
                        break;
                    }
                    operation = operation3;
                    if (str10.equals(arrayList11.get(i15))) {
                        E0.L.d.v(arrayList12.get(i15), strK);
                        break;
                    } else {
                        i15++;
                        operation3 = operation;
                    }
                }
                i14++;
                gVar2 = this;
                operation3 = operation;
            }
            SpecialEffectsController.Operation operation7 = operation3;
            ViewTreeObserverOnPreDrawListenerC0603y.a(container, new H(i12, size2, arrayList12, arrayList11, arrayList2, arrayList13));
            C.c(0, arrayList9);
            i12.r(obj2, arrayList3, arrayList12);
            if (Log.isLoggable(str8, 2)) {
                Log.v(str8, "Completed executing operations from " + operation4 + " to " + operation7);
            }
        }

        @Override // androidx.fragment.app.SpecialEffectsController.b
        public final void d(@NotNull p079f.b backEvent, @NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(backEvent, "backEvent");
            Intrinsics.checkNotNullParameter(container, "container");
        }

        @Override // androidx.fragment.app.SpecialEffectsController.b
        public final void e(@NotNull ViewGroup container) {
            Object obj;
            Intrinsics.checkNotNullParameter(container, "container");
            if (!container.isLaidOut()) {
                Iterator<T> it = this.f15022c.iterator();
                while (it.hasNext()) {
                    SpecialEffectsController.Operation operation = ((h) it.next()).f15021a;
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Container " + container + " has not been laid out. Skipping onStart for operation " + operation);
                    }
                }
                return;
            }
            List<h> list = this.f15022c;
            boolean z10 = true;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    if (!((h) it2.next()).f15021a.f14969c.mTransitioning) {
                        z10 = false;
                        break;
                    }
                }
            }
            if (z10 && (obj = this.f15026g) != null) {
                a();
                Log.i("FragmentManager", "Ignoring shared elements transition " + obj + " between " + this.f15023d + " and " + this.f15024e + " as neither fragment has set a Transition. In order to run a SharedElementTransition, you must also set either an enter or exit transition on a fragment involved in the transaction. The sharedElementTransition will run after the back gesture has been committed.");
            }
            a();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.d$h */
    /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/fragment/app/d$h;", "Landroidx/fragment/app/d$f;", "Landroidx/fragment/app/SpecialEffectsController$Operation;", "operation", "", "isPop", "providesSharedElementTransition", "<init>", "(Landroidx/fragment/app/SpecialEffectsController$Operation;ZZ)V", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class h extends f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final Object f15040b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f15041c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public final Object f15042d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(@NotNull SpecialEffectsController.Operation operation, boolean z10, boolean z11) {
            super(operation);
            Intrinsics.checkNotNullParameter(operation, "operation");
            SpecialEffectsController.Operation.State state = operation.f14967a;
            SpecialEffectsController.Operation.State state2 = SpecialEffectsController.Operation.State.VISIBLE;
            ComponentCallbacksC1470g componentCallbacksC1470g = operation.f14969c;
            this.f15040b = state == state2 ? z10 ? componentCallbacksC1470g.getReenterTransition() : componentCallbacksC1470g.getEnterTransition() : z10 ? componentCallbacksC1470g.getReturnTransition() : componentCallbacksC1470g.getExitTransition();
            this.f15041c = operation.f14967a == state2 ? z10 ? componentCallbacksC1470g.getAllowReturnTransitionOverlap() : componentCallbacksC1470g.getAllowEnterTransitionOverlap() : true;
            this.f15042d = z11 ? z10 ? componentCallbacksC1470g.getSharedElementReturnTransition() : componentCallbacksC1470g.getSharedElementEnterTransition() : null;
        }

        @Nullable
        public final I b() {
            Object obj = this.f15040b;
            I iC = c(obj);
            Object obj2 = this.f15042d;
            I iC2 = c(obj2);
            if (iC == null || iC2 == null || iC == iC2) {
                return iC == null ? iC2 : iC;
            }
            throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + this.f15021a.f14969c + " returned Transition " + obj + " which uses a different Transition  type than its shared element transition " + obj2).toString());
        }

        public final I c(Object obj) {
            if (obj == null) {
                return null;
            }
            E e10 = C.f14925a;
            if (e10 != null && (obj instanceof Transition)) {
                return e10;
            }
            I i10 = C.f14926b;
            if (i10 != null && i10.e(obj)) {
                return i10;
            }
            throw new IllegalArgumentException("Transition " + obj + " for fragment " + this.f15021a.f14969c + " is not a valid framework Transition or AndroidX Transition");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1467d(@NotNull ViewGroup container) {
        super(container);
        Intrinsics.checkNotNullParameter(container, "container");
    }

    public static void r(p080f0.a aVar, View view) {
        WeakHashMap<View, V> weakHashMap = E0.L.f1469a;
        String strK = E0.L.d.k(view);
        if (strK != null) {
            aVar.put(strK, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View child = viewGroup.getChildAt(i10);
                if (child.getVisibility() == 0) {
                    Intrinsics.checkNotNullExpressionValue(child, "child");
                    r(aVar, child);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:163:0x051a A[LOOP:19: B:161:0x0514->B:163:0x051a, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.SpecialEffectsController
    public final void b(@NotNull ArrayList operations, boolean z10) {
        Object next;
        Object objPrevious;
        g gVar;
        String str;
        ArrayList<b> arrayList;
        Iterator it;
        String str2;
        String str3;
        String strB;
        String str4;
        z10 = z10;
        Intrinsics.checkNotNullParameter(operations, "operations");
        String str5 = "FragmentManager";
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Collecting Effects");
        }
        Iterator it2 = operations.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            SpecialEffectsController.Operation operation = (SpecialEffectsController.Operation) next;
            SpecialEffectsController.Operation.State.Companion companion = SpecialEffectsController.Operation.State.INSTANCE;
            View view = operation.f14969c.mView;
            Intrinsics.checkNotNullExpressionValue(view, "operation.fragment.mView");
            companion.getClass();
            SpecialEffectsController.Operation.State stateA = SpecialEffectsController.Operation.State.Companion.a(view);
            SpecialEffectsController.Operation.State state = SpecialEffectsController.Operation.State.VISIBLE;
            if (stateA == state && operation.f14967a != state) {
                break;
            }
        }
        SpecialEffectsController.Operation operation2 = (SpecialEffectsController.Operation) next;
        ListIterator listIterator = operations.listIterator(operations.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            SpecialEffectsController.Operation operation3 = (SpecialEffectsController.Operation) objPrevious;
            SpecialEffectsController.Operation.State.Companion companion2 = SpecialEffectsController.Operation.State.INSTANCE;
            View view2 = operation3.f14969c.mView;
            Intrinsics.checkNotNullExpressionValue(view2, "operation.fragment.mView");
            companion2.getClass();
            SpecialEffectsController.Operation.State stateA2 = SpecialEffectsController.Operation.State.Companion.a(view2);
            SpecialEffectsController.Operation.State state2 = SpecialEffectsController.Operation.State.VISIBLE;
            if (stateA2 != state2 && operation3.f14967a == state2) {
                break;
            }
        }
        SpecialEffectsController.Operation operation4 = (SpecialEffectsController.Operation) objPrevious;
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Executing operations from " + operation2 + " to " + operation4);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ComponentCallbacksC1470g componentCallbacksC1470g = ((SpecialEffectsController.Operation) CollectionsKt.P(operations)).f14969c;
        Iterator it3 = operations.iterator();
        while (it3.hasNext()) {
            ComponentCallbacksC1470g.k kVar = ((SpecialEffectsController.Operation) it3.next()).f14969c.mAnimationInfo;
            ComponentCallbacksC1470g.k kVar2 = componentCallbacksC1470g.mAnimationInfo;
            kVar.f15080b = kVar2.f15080b;
            kVar.f15081c = kVar2.f15081c;
            kVar.f15082d = kVar2.f15082d;
            kVar.f15083e = kVar2.f15083e;
        }
        Iterator it4 = operations.iterator();
        while (it4.hasNext()) {
            SpecialEffectsController.Operation operation5 = (SpecialEffectsController.Operation) it4.next();
            arrayList2.add(new b(operation5, z10));
            arrayList3.add(new h(operation5, z10, !z10 ? operation5 != operation4 : operation5 != operation2));
            L listener = new L(this, operation5, 1);
            operation5.getClass();
            Intrinsics.checkNotNullParameter(listener, "listener");
            operation5.f14970d.add(listener);
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : arrayList3) {
            if (!((h) obj).a()) {
                arrayList4.add(obj);
            }
        }
        ArrayList<h> arrayList5 = new ArrayList();
        for (Object obj2 : arrayList4) {
            if (((h) obj2).b() != null) {
                arrayList5.add(obj2);
            }
        }
        I i10 = null;
        for (h hVar : arrayList5) {
            I iB = hVar.b();
            if (i10 != null && iB != i10) {
                throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + hVar.f15021a.f14969c + " returned Transition " + hVar.f15040b + " which uses a different Transition type than other Fragments.").toString());
            }
            i10 = iB;
        }
        String str6 = "effect";
        if (i10 == null) {
            str = "effect";
            arrayList = arrayList2;
        } else {
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = new ArrayList();
            p080f0.a aVar = new p080f0.a();
            ArrayList<String> arrayList8 = new ArrayList<>();
            ArrayList arrayList9 = new ArrayList();
            p080f0.a aVar2 = new p080f0.a();
            p080f0.a namedViews = new p080f0.a();
            Iterator it5 = arrayList5.iterator();
            ArrayList<String> sharedElementTargetNames = arrayList8;
            ArrayList sharedElementSourceNames = arrayList9;
            Object obj3 = null;
            while (it5.hasNext()) {
                Object obj4 = ((h) it5.next()).f15042d;
                if (obj4 == null || operation2 == null || operation4 == null) {
                    z10 = z10;
                    str6 = str6;
                    arrayList2 = arrayList2;
                    i10 = i10;
                    arrayList5 = arrayList5;
                    arrayList6 = arrayList6;
                } else {
                    Object objS = i10.s(i10.f(obj4));
                    ComponentCallbacksC1470g componentCallbacksC1470g2 = operation4.f14969c;
                    sharedElementSourceNames = componentCallbacksC1470g2.getSharedElementSourceNames();
                    str6 = str6;
                    Intrinsics.checkNotNullExpressionValue(sharedElementSourceNames, "lastIn.fragment.sharedElementSourceNames");
                    ComponentCallbacksC1470g componentCallbacksC1470g3 = operation2.f14969c;
                    arrayList2 = arrayList2;
                    ArrayList<String> sharedElementSourceNames2 = componentCallbacksC1470g3.getSharedElementSourceNames();
                    Intrinsics.checkNotNullExpressionValue(sharedElementSourceNames2, "firstOut.fragment.sharedElementSourceNames");
                    ArrayList<String> sharedElementTargetNames2 = componentCallbacksC1470g3.getSharedElementTargetNames();
                    i10 = i10;
                    Intrinsics.checkNotNullExpressionValue(sharedElementTargetNames2, "firstOut.fragment.sharedElementTargetNames");
                    int size = sharedElementTargetNames2.size();
                    arrayList5 = arrayList5;
                    int i11 = 0;
                    while (i11 < size) {
                        int i12 = size;
                        int iIndexOf = sharedElementSourceNames.indexOf(sharedElementTargetNames2.get(i11));
                        ArrayList<String> arrayList10 = sharedElementTargetNames2;
                        if (iIndexOf != -1) {
                            sharedElementSourceNames.set(iIndexOf, sharedElementSourceNames2.get(i11));
                        }
                        i11++;
                        size = i12;
                        sharedElementTargetNames2 = arrayList10;
                    }
                    sharedElementTargetNames = componentCallbacksC1470g2.getSharedElementTargetNames();
                    Intrinsics.checkNotNullExpressionValue(sharedElementTargetNames, "lastIn.fragment.sharedElementTargetNames");
                    Pair pair = !z10 ? new Pair(componentCallbacksC1470g3.getExitTransitionCallback(), componentCallbacksC1470g2.getEnterTransitionCallback()) : new Pair(componentCallbacksC1470g3.getEnterTransitionCallback(), componentCallbacksC1470g2.getExitTransitionCallback());
                    p238p0.K k10 = (p238p0.K) pair.f31174a;
                    p238p0.K k11 = (p238p0.K) pair.f31175b;
                    int size2 = sharedElementSourceNames.size();
                    arrayList6 = arrayList6;
                    int i13 = 0;
                    while (true) {
                        str2 = "enteringNames[i]";
                        obj3 = objS;
                        if (i13 >= size2) {
                            break;
                        }
                        int i14 = size2;
                        Object obj5 = sharedElementSourceNames.get(i13);
                        Intrinsics.checkNotNullExpressionValue(obj5, "exitingNames[i]");
                        String str7 = sharedElementTargetNames.get(i13);
                        Intrinsics.checkNotNullExpressionValue(str7, "enteringNames[i]");
                        aVar.put((String) obj5, str7);
                        i13++;
                        objS = obj3;
                        size2 = i14;
                    }
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", ">>> entering view names <<<");
                        Iterator<String> it6 = sharedElementTargetNames.iterator();
                        while (true) {
                            str3 = str2;
                            if (!it6.hasNext()) {
                                break;
                            }
                            Log.v("FragmentManager", "Name: " + it6.next());
                            str2 = str3;
                            it6 = it6;
                        }
                        Log.v("FragmentManager", ">>> exiting view names <<<");
                        for (Iterator it7 = sharedElementSourceNames.iterator(); it7.hasNext(); it7 = it7) {
                            Log.v("FragmentManager", "Name: " + ((String) it7.next()));
                        }
                    } else {
                        str3 = "enteringNames[i]";
                    }
                    View view3 = componentCallbacksC1470g3.mView;
                    Intrinsics.checkNotNullExpressionValue(view3, "firstOut.fragment.mView");
                    r(aVar2, view3);
                    aVar2.m(sharedElementSourceNames);
                    if (k10 != null) {
                        if (Log.isLoggable("FragmentManager", 2)) {
                            Log.v("FragmentManager", "Executing exit callback for operation " + operation2);
                        }
                        int size3 = sharedElementSourceNames.size() - 1;
                        if (size3 >= 0) {
                            while (true) {
                                int i15 = size3 - 1;
                                Object obj6 = sharedElementSourceNames.get(size3);
                                Intrinsics.checkNotNullExpressionValue(obj6, "exitingNames[i]");
                                String str8 = (String) obj6;
                                View view4 = (View) aVar2.get(str8);
                                if (view4 == null) {
                                    aVar.remove(str8);
                                } else {
                                    WeakHashMap<View, V> weakHashMap = E0.L.f1469a;
                                    if (!Intrinsics.a(str8, E0.L.d.k(view4))) {
                                        aVar.put(E0.L.d.k(view4), (String) aVar.remove(str8));
                                    }
                                }
                                if (i15 < 0) {
                                    break;
                                } else {
                                    size3 = i15;
                                }
                            }
                        }
                    } else {
                        aVar.m(aVar2.keySet());
                    }
                    View view5 = componentCallbacksC1470g2.mView;
                    Intrinsics.checkNotNullExpressionValue(view5, "lastIn.fragment.mView");
                    r(namedViews, view5);
                    namedViews.m(sharedElementTargetNames);
                    namedViews.m(aVar.values());
                    if (k11 != null) {
                        if (Log.isLoggable("FragmentManager", 2)) {
                            Log.v("FragmentManager", "Executing enter callback for operation " + operation4);
                        }
                        int size4 = sharedElementTargetNames.size() - 1;
                        if (size4 >= 0) {
                            while (true) {
                                int i16 = size4 - 1;
                                String str9 = sharedElementTargetNames.get(size4);
                                String str10 = str3;
                                Intrinsics.checkNotNullExpressionValue(str9, str10);
                                String str11 = str9;
                                View view6 = (View) namedViews.get(str11);
                                if (view6 == null) {
                                    String strB2 = C.b(aVar, str11);
                                    if (strB2 != null) {
                                        aVar.remove(strB2);
                                    }
                                } else {
                                    WeakHashMap<View, V> weakHashMap2 = E0.L.f1469a;
                                    if (!Intrinsics.a(str11, E0.L.d.k(view6)) && (strB = C.b(aVar, str11)) != null) {
                                        aVar.put(strB, E0.L.d.k(view6));
                                    }
                                }
                                if (i16 < 0) {
                                    break;
                                }
                                str3 = str10;
                                size4 = i16;
                            }
                        }
                    } else {
                        E e10 = C.f14925a;
                        Intrinsics.checkNotNullParameter(aVar, "<this>");
                        Intrinsics.checkNotNullParameter(namedViews, "namedViews");
                        for (int i17 = aVar.f27214c - 1; -1 < i17; i17--) {
                            if (!namedViews.containsKey((String) aVar.j(i17))) {
                                aVar.h(i17);
                            }
                        }
                    }
                    Set setKeySet = aVar.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet, "sharedElementNameMapping.keys");
                    Set entries = aVar2.entrySet();
                    Intrinsics.checkNotNullExpressionValue(entries, "entries");
                    C1468e predicate = new C1468e(setKeySet);
                    Intrinsics.checkNotNullParameter(entries, "<this>");
                    Intrinsics.checkNotNullParameter(predicate, "predicate");
                    p174kotlin.collections.u.t(entries, predicate, false);
                    Collection collectionValues = aVar.values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues, "sharedElementNameMapping.values");
                    Set entries2 = namedViews.entrySet();
                    Intrinsics.checkNotNullExpressionValue(entries2, "entries");
                    C1468e predicate2 = new C1468e(collectionValues);
                    Intrinsics.checkNotNullParameter(entries2, "<this>");
                    Intrinsics.checkNotNullParameter(predicate2, "predicate");
                    p174kotlin.collections.u.t(entries2, predicate2, false);
                    if (aVar.isEmpty()) {
                        Log.i("FragmentManager", "Ignoring shared elements transition " + obj3 + " between " + operation2 + " and " + operation4 + " as there are no matching elements in both the entering and exiting fragment. In order to run a SharedElementTransition, both fragments involved must have the element.");
                        arrayList6.clear();
                        arrayList7.clear();
                        obj3 = null;
                    }
                }
            }
            I i18 = i10;
            ArrayList arrayList11 = arrayList6;
            String str12 = str6;
            ArrayList arrayList12 = arrayList5;
            ArrayList arrayList13 = arrayList2;
            if (obj3 != null) {
                str = str12;
                arrayList = arrayList13;
                gVar = new g(arrayList12, operation2, operation4, i18, obj3, arrayList11, arrayList7, aVar, sharedElementTargetNames, sharedElementSourceNames, aVar2, namedViews, z10);
                it = arrayList12.iterator();
                while (it.hasNext()) {
                    SpecialEffectsController.Operation operation6 = ((h) it.next()).f15021a;
                    operation6.getClass();
                    Intrinsics.checkNotNullParameter(gVar, str);
                    operation6.f14976j.add(gVar);
                }
            } else {
                if (!arrayList12.isEmpty()) {
                    Iterator it8 = arrayList12.iterator();
                    while (true) {
                        if (it8.hasNext()) {
                            if (((h) it8.next()).f15040b != null) {
                                str = str12;
                                arrayList = arrayList13;
                                gVar = new g(arrayList12, operation2, operation4, i18, obj3, arrayList11, arrayList7, aVar, sharedElementTargetNames, sharedElementSourceNames, aVar2, namedViews, z10);
                                it = arrayList12.iterator();
                                while (it.hasNext()) {
                                    SpecialEffectsController.Operation operation7 = ((h) it.next()).f15021a;
                                    operation7.getClass();
                                    Intrinsics.checkNotNullParameter(gVar, str);
                                    operation7.f14976j.add(gVar);
                                }
                            }
                        }
                    }
                }
                str = str12;
                arrayList = arrayList13;
            }
        }
        ArrayList<b> arrayList14 = new ArrayList();
        ArrayList arrayList15 = new ArrayList();
        Iterator it9 = arrayList.iterator();
        while (it9.hasNext()) {
            p174kotlin.collections.u.q(((b) it9.next()).f15021a.f14977k, arrayList15);
        }
        boolean zIsEmpty = arrayList15.isEmpty();
        boolean z11 = false;
        for (b bVar : arrayList) {
            Context context = this.f14961a.getContext();
            SpecialEffectsController.Operation operation8 = bVar.f15021a;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            C1474k.a aVarB = bVar.b(context);
            if (aVarB != null) {
                if (aVarB.f15105b == null) {
                    arrayList14.add(bVar);
                } else {
                    ComponentCallbacksC1470g componentCallbacksC1470g4 = operation8.f14969c;
                    if (operation8.f14977k.isEmpty()) {
                        String str13 = str5;
                        if (operation8.f14967a == SpecialEffectsController.Operation.State.GONE) {
                            operation8.f14975i = false;
                        }
                        c cVar = new c(bVar);
                        Intrinsics.checkNotNullParameter(cVar, str);
                        operation8.f14976j.add(cVar);
                        str5 = str13;
                        z11 = true;
                    } else {
                        str4 = str5;
                        if (Log.isLoggable(str4, 2)) {
                            Log.v(str4, "Ignoring Animator set on " + componentCallbacksC1470g4 + " as this Fragment was involved in a Transition.");
                        }
                        str5 = str4;
                    }
                }
            }
            str4 = str5;
            str5 = str4;
        }
        String str14 = str5;
        for (b bVar2 : arrayList14) {
            SpecialEffectsController.Operation operation9 = bVar2.f15021a;
            ComponentCallbacksC1470g componentCallbacksC1470g5 = operation9.f14969c;
            if (zIsEmpty) {
                if (!z11) {
                    a aVar3 = new a(bVar2);
                    Intrinsics.checkNotNullParameter(aVar3, str);
                    operation9.f14976j.add(aVar3);
                } else if (Log.isLoggable(str14, 2)) {
                    Log.v(str14, "Ignoring Animation set on " + componentCallbacksC1470g5 + " as Animations cannot run alongside Animators.");
                }
            } else if (Log.isLoggable(str14, 2)) {
                Log.v(str14, "Ignoring Animation set on " + componentCallbacksC1470g5 + " as Animations cannot run alongside Transitions.");
            }
        }
    }
}
