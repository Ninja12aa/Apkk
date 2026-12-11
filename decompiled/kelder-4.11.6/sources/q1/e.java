package q1;

import R4.l;
import androidx.window.sidecar.SidecarDisplayFeature;
import kotlin.jvm.internal.m;

/* loaded from: classes.dex */
public final class e extends m implements l {

    /* renamed from: S, reason: collision with root package name */
    public static final e f11526S = new e(1);

    @Override // R4.l
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Boolean invoke(SidecarDisplayFeature require) {
        kotlin.jvm.internal.l.f(require, "$this$require");
        return Boolean.valueOf(require.getRect().left == 0 || require.getRect().top == 0);
    }
}
