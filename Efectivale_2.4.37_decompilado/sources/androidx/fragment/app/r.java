package androidx.fragment.app;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Transformation;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
abstract class r {
    private static int a(Fragment fragment, boolean z6, boolean z7) {
        if (z7) {
            if (z6) {
                return fragment.getPopEnterAnim();
            }
            return fragment.getPopExitAnim();
        }
        if (z6) {
            return fragment.getEnterAnim();
        }
        return fragment.getExitAnim();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a b(Context context, Fragment fragment, boolean z6, boolean z7) {
        int nextTransition = fragment.getNextTransition();
        int a7 = a(fragment, z6, z7);
        fragment.setAnimations(0, 0, 0, 0);
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            int i6 = u.b.f15229c;
            if (viewGroup.getTag(i6) != null) {
                fragment.mContainer.setTag(i6, null);
            }
        }
        ViewGroup viewGroup2 = fragment.mContainer;
        if (viewGroup2 != null && viewGroup2.getLayoutTransition() != null) {
            return null;
        }
        Animation onCreateAnimation = fragment.onCreateAnimation(nextTransition, z6, a7);
        if (onCreateAnimation != null) {
            return new a(onCreateAnimation);
        }
        Animator onCreateAnimator = fragment.onCreateAnimator(nextTransition, z6, a7);
        if (onCreateAnimator != null) {
            return new a(onCreateAnimator);
        }
        if (a7 == 0 && nextTransition != 0) {
            a7 = d(context, nextTransition, z6);
        }
        if (a7 != 0) {
            boolean equals = "anim".equals(context.getResources().getResourceTypeName(a7));
            if (equals) {
                try {
                    Animation loadAnimation = AnimationUtils.loadAnimation(context, a7);
                    if (loadAnimation != null) {
                        return new a(loadAnimation);
                    }
                } catch (Resources.NotFoundException e6) {
                    throw e6;
                } catch (RuntimeException unused) {
                }
            }
            try {
                Animator loadAnimator = AnimatorInflater.loadAnimator(context, a7);
                if (loadAnimator != null) {
                    return new a(loadAnimator);
                }
            } catch (RuntimeException e7) {
                if (!equals) {
                    Animation loadAnimation2 = AnimationUtils.loadAnimation(context, a7);
                    if (loadAnimation2 != null) {
                        return new a(loadAnimation2);
                    }
                } else {
                    throw e7;
                }
            }
        }
        return null;
    }

    private static int c(Context context, int i6) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i6});
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    private static int d(Context context, int i6, boolean z6) {
        if (i6 != 4097) {
            if (i6 != 8194) {
                if (i6 != 8197) {
                    if (i6 != 4099) {
                        if (i6 != 4100) {
                            return -1;
                        }
                        if (z6) {
                            return c(context, R.attr.activityOpenEnterAnimation);
                        }
                        return c(context, R.attr.activityOpenExitAnimation);
                    }
                    if (z6) {
                        return u.a.f15223c;
                    }
                    return u.a.f15224d;
                }
                if (z6) {
                    return c(context, R.attr.activityCloseEnterAnimation);
                }
                return c(context, R.attr.activityCloseExitAnimation);
            }
            if (z6) {
                return u.a.f15221a;
            }
            return u.a.f15222b;
        }
        if (z6) {
            return u.a.f15225e;
        }
        return u.a.f15226f;
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class a {

        /* renamed from: a, reason: collision with root package name */
        public final Animation f3681a;

        /* renamed from: b, reason: collision with root package name */
        public final Animator f3682b;

        a(Animation animation) {
            this.f3681a = animation;
            this.f3682b = null;
            if (animation == null) {
                throw new IllegalStateException("Animation cannot be null");
            }
        }

        a(Animator animator) {
            this.f3681a = null;
            this.f3682b = animator;
            if (animator == null) {
                throw new IllegalStateException("Animator cannot be null");
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class b extends AnimationSet implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private final ViewGroup f3683b;

        /* renamed from: e, reason: collision with root package name */
        private final View f3684e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f3685f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f3686g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f3687h;

        /* JADX INFO: Access modifiers changed from: package-private */
        public b(Animation animation, ViewGroup viewGroup, View view) {
            super(false);
            this.f3687h = true;
            this.f3683b = viewGroup;
            this.f3684e = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j6, Transformation transformation) {
            this.f3687h = true;
            if (this.f3685f) {
                return !this.f3686g;
            }
            if (!super.getTransformation(j6, transformation)) {
                this.f3685f = true;
                androidx.core.view.n.a(this.f3683b, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f3685f && this.f3687h) {
                this.f3687h = false;
                this.f3683b.post(this);
            } else {
                this.f3683b.endViewTransition(this.f3684e);
                this.f3686g = true;
            }
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j6, Transformation transformation, float f6) {
            this.f3687h = true;
            if (this.f3685f) {
                return !this.f3686g;
            }
            if (!super.getTransformation(j6, transformation, f6)) {
                this.f3685f = true;
                androidx.core.view.n.a(this.f3683b, this);
            }
            return true;
        }
    }
}
