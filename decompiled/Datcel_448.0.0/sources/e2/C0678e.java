package e2;

import androidx.window.sidecar.SidecarDisplayFeature;

/* renamed from: e2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0678e extends kotlin.jvm.internal.l implements I7.l {

    /* renamed from: a, reason: collision with root package name */
    public static final C0678e f11515a = new C0678e(1);

    @Override // I7.l
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Boolean invoke(SidecarDisplayFeature require) {
        kotlin.jvm.internal.k.f(require, "$this$require");
        return Boolean.valueOf(require.getRect().left == 0 || require.getRect().top == 0);
    }
}
