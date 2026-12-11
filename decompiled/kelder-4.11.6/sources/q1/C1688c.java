package q1;

import R4.l;
import androidx.window.sidecar.SidecarDisplayFeature;
import kotlin.jvm.internal.m;

/* renamed from: q1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1688c extends m implements l {

    /* renamed from: S, reason: collision with root package name */
    public static final C1688c f11524S = new C1688c(1);

    @Override // R4.l
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Boolean invoke(SidecarDisplayFeature require) {
        kotlin.jvm.internal.l.f(require, "$this$require");
        return Boolean.valueOf((require.getRect().width() == 0 && require.getRect().height() == 0) ? false : true);
    }
}
