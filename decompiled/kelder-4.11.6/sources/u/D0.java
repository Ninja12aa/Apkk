package u;

import android.hardware.camera2.CameraCharacteristics;
import android.media.ImageWriter;
import androidx.camera.camera2.internal.compat.quirk.ZslDisablerQuirk;
import v.C1800i;
import x.AbstractC1845a;

/* loaded from: classes.dex */
public final class D0 {

    /* renamed from: a, reason: collision with root package name */
    public final C1800i f11863a;

    /* renamed from: b, reason: collision with root package name */
    public final L.c f11864b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f11865c = false;

    /* renamed from: d, reason: collision with root package name */
    public boolean f11866d = false;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f11867e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f11868f;

    /* renamed from: g, reason: collision with root package name */
    public B.u0 f11869g;

    /* renamed from: h, reason: collision with root package name */
    public B.m0 f11870h;

    /* renamed from: i, reason: collision with root package name */
    public B.A0 f11871i;
    public ImageWriter j;

    public D0(C1800i c1800i) {
        boolean z2;
        this.f11867e = false;
        this.f11868f = false;
        this.f11863a = c1800i;
        int[] iArr = (int[]) c1800i.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        if (iArr != null) {
            for (int i5 : iArr) {
                if (i5 == 4) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        this.f11867e = z2;
        this.f11868f = AbstractC1845a.f12383a.c(ZslDisablerQuirk.class) != null;
        this.f11864b = new L.c(3, new com.google.firebase.c(19));
    }
}
