package androidx.fragment.app;

import android.animation.AnimatorSet;

/* renamed from: androidx.fragment.app.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0660j {

    /* renamed from: a, reason: collision with root package name */
    public static final C0660j f5954a = new C0660j();

    public final void a(AnimatorSet animatorSet) {
        kotlin.jvm.internal.l.f(animatorSet, "animatorSet");
        animatorSet.reverse();
    }

    public final void b(AnimatorSet animatorSet, long j) {
        kotlin.jvm.internal.l.f(animatorSet, "animatorSet");
        animatorSet.setCurrentPlayTime(j);
    }
}
