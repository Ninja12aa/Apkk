package e2;

import androidx.window.sidecar.SidecarDisplayFeature;

/* renamed from: e2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0675b extends kotlin.jvm.internal.l implements I7.l {

    /* renamed from: a, reason: collision with root package name */
    public static final C0675b f11512a = new C0675b(1);

    @Override // I7.l
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Boolean invoke(SidecarDisplayFeature require) {
        kotlin.jvm.internal.k.f(require, "$this$require");
        boolean z8 = true;
        if (require.getType() != 1 && require.getType() != 2) {
            z8 = false;
        }
        return Boolean.valueOf(z8);
    }
}
