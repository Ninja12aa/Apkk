package e2;

import androidx.window.sidecar.SidecarDisplayFeature;

/* renamed from: e2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0676c extends kotlin.jvm.internal.l implements I7.l {

    /* renamed from: a, reason: collision with root package name */
    public static final C0676c f11513a = new C0676c(1);

    @Override // I7.l
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Boolean invoke(SidecarDisplayFeature require) {
        kotlin.jvm.internal.k.f(require, "$this$require");
        return Boolean.valueOf((require.getRect().width() == 0 && require.getRect().height() == 0) ? false : true);
    }
}
