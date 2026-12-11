package q1;

import R4.l;
import androidx.window.sidecar.SidecarDisplayFeature;
import kotlin.jvm.internal.m;

/* loaded from: classes.dex */
public final class d extends m implements l {

    /* renamed from: S, reason: collision with root package name */
    public static final d f11525S = new d(1);

    @Override // R4.l
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Boolean invoke(SidecarDisplayFeature require) {
        kotlin.jvm.internal.l.f(require, "$this$require");
        boolean z2 = true;
        if (require.getType() == 1 && require.getRect().width() != 0 && require.getRect().height() != 0) {
            z2 = false;
        }
        return Boolean.valueOf(z2);
    }
}
