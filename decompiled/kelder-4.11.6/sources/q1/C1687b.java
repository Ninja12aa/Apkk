package q1;

import R4.l;
import androidx.window.sidecar.SidecarDisplayFeature;
import kotlin.jvm.internal.m;

/* renamed from: q1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1687b extends m implements l {

    /* renamed from: S, reason: collision with root package name */
    public static final C1687b f11523S = new C1687b(1);

    @Override // R4.l
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Boolean invoke(SidecarDisplayFeature require) {
        kotlin.jvm.internal.l.f(require, "$this$require");
        boolean z2 = true;
        if (require.getType() != 1 && require.getType() != 2) {
            z2 = false;
        }
        return Boolean.valueOf(z2);
    }
}
