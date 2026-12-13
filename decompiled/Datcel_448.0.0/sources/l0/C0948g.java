package l0;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.linn.datcel.R;

/* renamed from: l0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0948g extends com.google.crypto.tink.internal.g {

    /* renamed from: b, reason: collision with root package name */
    public final boolean f13907b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f13908c;

    /* renamed from: d, reason: collision with root package name */
    public b5.m f13909d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0948g(a0 operation, boolean z8) {
        super(operation);
        kotlin.jvm.internal.k.f(operation, "operation");
        this.f13907b = z8;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0063 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final b5.m l(Context context) {
        int i9;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        Animation loadAnimation;
        b5.m mVar;
        if (this.f13908c) {
            return this.f13909d;
        }
        a0 a0Var = (a0) this.f10757a;
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = a0Var.f13873c;
        boolean z8 = a0Var.f13871a == 2;
        C0963v c0963v = abstractComponentCallbacksC0965x.f13987X;
        int i10 = c0963v == null ? 0 : c0963v.f13958f;
        if (!this.f13907b) {
            if (z8) {
                if (c0963v != null) {
                    i9 = c0963v.f13954b;
                    abstractComponentCallbacksC0965x.W(0, 0, 0, 0);
                    viewGroup = abstractComponentCallbacksC0965x.f13983T;
                    b5.m mVar2 = null;
                    if (viewGroup != null) {
                    }
                    viewGroup2 = abstractComponentCallbacksC0965x.f13983T;
                    if (viewGroup2 != null) {
                    }
                    if (i9 == 0) {
                    }
                    if (i9 != 0) {
                    }
                    this.f13909d = mVar2;
                    this.f13908c = true;
                    return mVar2;
                }
                i9 = 0;
                abstractComponentCallbacksC0965x.W(0, 0, 0, 0);
                viewGroup = abstractComponentCallbacksC0965x.f13983T;
                b5.m mVar22 = null;
                if (viewGroup != null) {
                }
                viewGroup2 = abstractComponentCallbacksC0965x.f13983T;
                if (viewGroup2 != null) {
                }
                if (i9 == 0) {
                }
                if (i9 != 0) {
                }
                this.f13909d = mVar22;
                this.f13908c = true;
                return mVar22;
            }
            if (c0963v != null) {
                i9 = c0963v.f13955c;
                abstractComponentCallbacksC0965x.W(0, 0, 0, 0);
                viewGroup = abstractComponentCallbacksC0965x.f13983T;
                b5.m mVar222 = null;
                if (viewGroup != null) {
                }
                viewGroup2 = abstractComponentCallbacksC0965x.f13983T;
                if (viewGroup2 != null) {
                }
                if (i9 == 0) {
                }
                if (i9 != 0) {
                }
                this.f13909d = mVar222;
                this.f13908c = true;
                return mVar222;
            }
            i9 = 0;
            abstractComponentCallbacksC0965x.W(0, 0, 0, 0);
            viewGroup = abstractComponentCallbacksC0965x.f13983T;
            b5.m mVar2222 = null;
            if (viewGroup != null) {
            }
            viewGroup2 = abstractComponentCallbacksC0965x.f13983T;
            if (viewGroup2 != null) {
            }
            if (i9 == 0) {
            }
            if (i9 != 0) {
            }
            this.f13909d = mVar2222;
            this.f13908c = true;
            return mVar2222;
        }
        if (!z8) {
            if (c0963v != null) {
                i9 = c0963v.f13957e;
                abstractComponentCallbacksC0965x.W(0, 0, 0, 0);
                viewGroup = abstractComponentCallbacksC0965x.f13983T;
                b5.m mVar22222 = null;
                if (viewGroup != null) {
                }
                viewGroup2 = abstractComponentCallbacksC0965x.f13983T;
                if (viewGroup2 != null) {
                }
                if (i9 == 0) {
                }
                if (i9 != 0) {
                }
                this.f13909d = mVar22222;
                this.f13908c = true;
                return mVar22222;
            }
            i9 = 0;
            abstractComponentCallbacksC0965x.W(0, 0, 0, 0);
            viewGroup = abstractComponentCallbacksC0965x.f13983T;
            b5.m mVar222222 = null;
            if (viewGroup != null) {
            }
            viewGroup2 = abstractComponentCallbacksC0965x.f13983T;
            if (viewGroup2 != null) {
            }
            if (i9 == 0) {
            }
            if (i9 != 0) {
            }
            this.f13909d = mVar222222;
            this.f13908c = true;
            return mVar222222;
        }
        if (c0963v != null) {
            i9 = c0963v.f13956d;
            abstractComponentCallbacksC0965x.W(0, 0, 0, 0);
            viewGroup = abstractComponentCallbacksC0965x.f13983T;
            b5.m mVar2222222 = null;
            if (viewGroup != null && viewGroup.getTag(R.id.visible_removing_fragment_view_tag) != null) {
                abstractComponentCallbacksC0965x.f13983T.setTag(R.id.visible_removing_fragment_view_tag, null);
            }
            viewGroup2 = abstractComponentCallbacksC0965x.f13983T;
            if (viewGroup2 != null || viewGroup2.getLayoutTransition() == null) {
                if (i9 == 0 && i10 != 0) {
                    i9 = i10 == 4097 ? i10 != 8194 ? i10 != 8197 ? i10 != 4099 ? i10 != 4100 ? -1 : z8 ? B2.x.w(context, android.R.attr.activityOpenEnterAnimation) : B2.x.w(context, android.R.attr.activityOpenExitAnimation) : z8 ? R.animator.fragment_fade_enter : R.animator.fragment_fade_exit : z8 ? B2.x.w(context, android.R.attr.activityCloseEnterAnimation) : B2.x.w(context, android.R.attr.activityCloseExitAnimation) : z8 ? R.animator.fragment_close_enter : R.animator.fragment_close_exit : z8 ? R.animator.fragment_open_enter : R.animator.fragment_open_exit;
                }
                if (i9 != 0) {
                    boolean equals = "anim".equals(context.getResources().getResourceTypeName(i9));
                    try {
                        if (equals) {
                            try {
                                loadAnimation = AnimationUtils.loadAnimation(context, i9);
                            } catch (Resources.NotFoundException e9) {
                                throw e9;
                            } catch (RuntimeException unused) {
                            }
                            if (loadAnimation != null) {
                                mVar = new b5.m(loadAnimation);
                                mVar2222222 = mVar;
                            }
                        }
                        Animator loadAnimator = AnimatorInflater.loadAnimator(context, i9);
                        if (loadAnimator != null) {
                            mVar = new b5.m(loadAnimator);
                            mVar2222222 = mVar;
                        }
                    } catch (RuntimeException e10) {
                        if (equals) {
                            throw e10;
                        }
                        Animation loadAnimation2 = AnimationUtils.loadAnimation(context, i9);
                        if (loadAnimation2 != null) {
                            mVar2222222 = new b5.m(loadAnimation2);
                        }
                    }
                }
            }
            this.f13909d = mVar2222222;
            this.f13908c = true;
            return mVar2222222;
        }
        i9 = 0;
        abstractComponentCallbacksC0965x.W(0, 0, 0, 0);
        viewGroup = abstractComponentCallbacksC0965x.f13983T;
        b5.m mVar22222222 = null;
        if (viewGroup != null) {
            abstractComponentCallbacksC0965x.f13983T.setTag(R.id.visible_removing_fragment_view_tag, null);
        }
        viewGroup2 = abstractComponentCallbacksC0965x.f13983T;
        if (viewGroup2 != null) {
        }
        if (i9 == 0) {
            i9 = i10 == 4097 ? i10 != 8194 ? i10 != 8197 ? i10 != 4099 ? i10 != 4100 ? -1 : z8 ? B2.x.w(context, android.R.attr.activityOpenEnterAnimation) : B2.x.w(context, android.R.attr.activityOpenExitAnimation) : z8 ? R.animator.fragment_fade_enter : R.animator.fragment_fade_exit : z8 ? B2.x.w(context, android.R.attr.activityCloseEnterAnimation) : B2.x.w(context, android.R.attr.activityCloseExitAnimation) : z8 ? R.animator.fragment_close_enter : R.animator.fragment_close_exit : z8 ? R.animator.fragment_open_enter : R.animator.fragment_open_exit;
        }
        if (i9 != 0) {
        }
        this.f13909d = mVar22222222;
        this.f13908c = true;
        return mVar22222222;
    }
}
