package B0;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.github.dart_lang.jni.R;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B0.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0045h extends AbstractC0050m {

    /* renamed from: b, reason: collision with root package name */
    public final boolean f570b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f571c;

    /* renamed from: d, reason: collision with root package name */
    public io.sentry.internal.debugmeta.b f572d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0045h(k0 k0Var, boolean z3) {
        super(k0Var);
        G5.i.f("operation", k0Var);
        this.f570b = z3;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0064 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final io.sentry.internal.debugmeta.b o(Context context) {
        boolean z3;
        int i6;
        int i7;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        Animation loadAnimation;
        io.sentry.internal.debugmeta.b bVar;
        int i8;
        if (this.f571c) {
            return this.f572d;
        }
        k0 k0Var = (k0) this.f602a;
        C c6 = k0Var.f592c;
        if (k0Var.f590a == o0.VISIBLE) {
            z3 = true;
        } else {
            z3 = false;
        }
        C0062z c0062z = c6.f350C0;
        if (c0062z == null) {
            i6 = 0;
        } else {
            i6 = c0062z.f643f;
        }
        if (this.f570b) {
            if (z3) {
                if (c0062z != null) {
                    i7 = c0062z.f641d;
                    c6.P(0, 0, 0, 0);
                    viewGroup = c6.f391y0;
                    io.sentry.internal.debugmeta.b bVar2 = null;
                    if (viewGroup != null && viewGroup.getTag(R.id.visible_removing_fragment_view_tag) != null) {
                        c6.f391y0.setTag(R.id.visible_removing_fragment_view_tag, null);
                    }
                    viewGroup2 = c6.f391y0;
                    if (viewGroup2 != null || viewGroup2.getLayoutTransition() == null) {
                        if (i7 == 0 && i6 != 0) {
                            if (i6 == 4097) {
                                if (i6 != 8194) {
                                    if (i6 != 8197) {
                                        if (i6 != 4099) {
                                            if (i6 != 4100) {
                                                i8 = -1;
                                            } else if (z3) {
                                                i8 = G1.e.c(context, android.R.attr.activityOpenEnterAnimation);
                                            } else {
                                                i8 = G1.e.c(context, android.R.attr.activityOpenExitAnimation);
                                            }
                                        } else if (z3) {
                                            i8 = R.animator.fragment_fade_enter;
                                        } else {
                                            i8 = R.animator.fragment_fade_exit;
                                        }
                                    } else if (z3) {
                                        i8 = G1.e.c(context, android.R.attr.activityCloseEnterAnimation);
                                    } else {
                                        i8 = G1.e.c(context, android.R.attr.activityCloseExitAnimation);
                                    }
                                } else if (z3) {
                                    i8 = R.animator.fragment_close_enter;
                                } else {
                                    i8 = R.animator.fragment_close_exit;
                                }
                            } else if (z3) {
                                i8 = R.animator.fragment_open_enter;
                            } else {
                                i8 = R.animator.fragment_open_exit;
                            }
                            i7 = i8;
                        }
                        if (i7 != 0) {
                            boolean equals = "anim".equals(context.getResources().getResourceTypeName(i7));
                            try {
                                if (equals) {
                                    try {
                                        loadAnimation = AnimationUtils.loadAnimation(context, i7);
                                    } catch (Resources.NotFoundException e5) {
                                        throw e5;
                                    } catch (RuntimeException unused) {
                                    }
                                    if (loadAnimation != null) {
                                        bVar = new io.sentry.internal.debugmeta.b(2, loadAnimation);
                                        bVar2 = bVar;
                                    }
                                }
                                Animator loadAnimator = AnimatorInflater.loadAnimator(context, i7);
                                if (loadAnimator != null) {
                                    bVar = new io.sentry.internal.debugmeta.b(loadAnimator);
                                    bVar2 = bVar;
                                }
                            } catch (RuntimeException e6) {
                                if (!equals) {
                                    Animation loadAnimation2 = AnimationUtils.loadAnimation(context, i7);
                                    if (loadAnimation2 != null) {
                                        bVar2 = new io.sentry.internal.debugmeta.b(2, loadAnimation2);
                                    }
                                } else {
                                    throw e6;
                                }
                            }
                        }
                    }
                    this.f572d = bVar2;
                    this.f571c = true;
                    return bVar2;
                }
                i7 = 0;
                c6.P(0, 0, 0, 0);
                viewGroup = c6.f391y0;
                io.sentry.internal.debugmeta.b bVar22 = null;
                if (viewGroup != null) {
                    c6.f391y0.setTag(R.id.visible_removing_fragment_view_tag, null);
                }
                viewGroup2 = c6.f391y0;
                if (viewGroup2 != null) {
                }
                if (i7 == 0) {
                    if (i6 == 4097) {
                    }
                    i7 = i8;
                }
                if (i7 != 0) {
                }
                this.f572d = bVar22;
                this.f571c = true;
                return bVar22;
            }
            if (c0062z != null) {
                i7 = c0062z.f642e;
                c6.P(0, 0, 0, 0);
                viewGroup = c6.f391y0;
                io.sentry.internal.debugmeta.b bVar222 = null;
                if (viewGroup != null) {
                }
                viewGroup2 = c6.f391y0;
                if (viewGroup2 != null) {
                }
                if (i7 == 0) {
                }
                if (i7 != 0) {
                }
                this.f572d = bVar222;
                this.f571c = true;
                return bVar222;
            }
            i7 = 0;
            c6.P(0, 0, 0, 0);
            viewGroup = c6.f391y0;
            io.sentry.internal.debugmeta.b bVar2222 = null;
            if (viewGroup != null) {
            }
            viewGroup2 = c6.f391y0;
            if (viewGroup2 != null) {
            }
            if (i7 == 0) {
            }
            if (i7 != 0) {
            }
            this.f572d = bVar2222;
            this.f571c = true;
            return bVar2222;
        }
        if (z3) {
            if (c0062z != null) {
                i7 = c0062z.f639b;
                c6.P(0, 0, 0, 0);
                viewGroup = c6.f391y0;
                io.sentry.internal.debugmeta.b bVar22222 = null;
                if (viewGroup != null) {
                }
                viewGroup2 = c6.f391y0;
                if (viewGroup2 != null) {
                }
                if (i7 == 0) {
                }
                if (i7 != 0) {
                }
                this.f572d = bVar22222;
                this.f571c = true;
                return bVar22222;
            }
            i7 = 0;
            c6.P(0, 0, 0, 0);
            viewGroup = c6.f391y0;
            io.sentry.internal.debugmeta.b bVar222222 = null;
            if (viewGroup != null) {
            }
            viewGroup2 = c6.f391y0;
            if (viewGroup2 != null) {
            }
            if (i7 == 0) {
            }
            if (i7 != 0) {
            }
            this.f572d = bVar222222;
            this.f571c = true;
            return bVar222222;
        }
        if (c0062z != null) {
            i7 = c0062z.f640c;
            c6.P(0, 0, 0, 0);
            viewGroup = c6.f391y0;
            io.sentry.internal.debugmeta.b bVar2222222 = null;
            if (viewGroup != null) {
            }
            viewGroup2 = c6.f391y0;
            if (viewGroup2 != null) {
            }
            if (i7 == 0) {
            }
            if (i7 != 0) {
            }
            this.f572d = bVar2222222;
            this.f571c = true;
            return bVar2222222;
        }
        i7 = 0;
        c6.P(0, 0, 0, 0);
        viewGroup = c6.f391y0;
        io.sentry.internal.debugmeta.b bVar22222222 = null;
        if (viewGroup != null) {
        }
        viewGroup2 = c6.f391y0;
        if (viewGroup2 != null) {
        }
        if (i7 == 0) {
        }
        if (i7 != 0) {
        }
        this.f572d = bVar22222222;
        this.f571c = true;
        return bVar22222222;
    }
}
