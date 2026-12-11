package androidx.fragment.app;

import android.view.View;

/* renamed from: androidx.fragment.app.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0661k {

    /* renamed from: a, reason: collision with root package name */
    public final F0 f5995a;

    public AbstractC0661k(F0 operation) {
        kotlin.jvm.internal.l.f(operation, "operation");
        this.f5995a = operation;
    }

    public final boolean a() {
        int i5;
        F0 f02 = this.f5995a;
        View view = f02.f5853c.mView;
        if (view != null) {
            i5 = 4;
            if (view.getAlpha() != 0.0f || view.getVisibility() != 0) {
                int visibility = view.getVisibility();
                if (visibility == 0) {
                    i5 = 2;
                } else if (visibility != 4) {
                    if (visibility != 8) {
                        throw new IllegalArgumentException(android.support.v4.media.session.a.l(visibility, "Unknown visibility "));
                    }
                    i5 = 3;
                }
            }
        } else {
            i5 = 0;
        }
        int i6 = f02.f5851a;
        if (i5 != i6) {
            return (i5 == 2 || i6 == 2) ? false : true;
        }
        return true;
    }
}
