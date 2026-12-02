package y;

import E1.x;
import H.C0111y0;
import H.Y;
import androidx.camera.camera2.internal.compat.quirk.ConfigureSurfaceToSecondarySessionFailQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewOrientationIncorrectQuirk;
import androidx.camera.camera2.internal.compat.quirk.TextureViewIsClosedQuirk;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: y.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1909b {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f14089a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f14090b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f14091c;

    public C1909b(C0111y0 c0111y0, C0111y0 c0111y02) {
        this.f14089a = c0111y02.a(TextureViewIsClosedQuirk.class);
        this.f14090b = c0111y0.a(PreviewOrientationIncorrectQuirk.class);
        this.f14091c = c0111y0.a(ConfigureSurfaceToSecondarySessionFailQuirk.class);
    }

    public final void a(ArrayList arrayList) {
        if ((this.f14089a || this.f14090b || this.f14091c) && arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((Y) it.next()).a();
            }
            x.a("ForceCloseDeferrableSurface", "deferrableSurface closed");
        }
    }
}
