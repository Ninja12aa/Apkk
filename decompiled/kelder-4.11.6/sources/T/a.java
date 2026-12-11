package T;

import B.AbstractC0012e;
import B.C0010d;
import B.J;
import X2.AbstractC0329u;
import android.media.ImageWriter;
import android.os.Build;
import android.util.Size;
import android.view.Surface;
import androidx.camera.extensions.internal.compat.quirk.CaptureOutputSurfaceOccupiedQuirk;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: b, reason: collision with root package name */
    public final ImageWriter f3058b;

    /* renamed from: c, reason: collision with root package name */
    public final C0010d f3059c;

    /* renamed from: e, reason: collision with root package name */
    public final Surface f3061e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f3062f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f3063g;

    /* renamed from: a, reason: collision with root package name */
    public final Object f3057a = new Object();

    /* renamed from: d, reason: collision with root package name */
    public boolean f3060d = false;

    /* renamed from: h, reason: collision with root package name */
    public long f3064h = -1;

    public a(Surface surface, Size size, boolean z2) {
        ImageWriter newInstance;
        this.f3063g = z2;
        boolean z6 = S.a.f3002a.c(CaptureOutputSurfaceOccupiedQuirk.class) != null || z2;
        this.f3062f = z6;
        if (Build.VERSION.SDK_INT < 29 || !z6) {
            this.f3061e = surface;
            this.f3059c = null;
            this.f3058b = null;
            return;
        }
        B5.a.b("CaptureOutputSurface", "Enabling intermediate surface");
        C0010d a3 = AbstractC0012e.a(size.getWidth(), size.getHeight(), 35, 2);
        this.f3059c = a3;
        this.f3061e = a3.getSurface();
        newInstance = ImageWriter.newInstance(surface, 2, 35);
        this.f3058b = newInstance;
        a3.i(new J(13, this), AbstractC0329u.a());
    }
}
