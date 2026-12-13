package Y0;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;
import y0.AbstractC1506a;
import y0.C1513h;

/* loaded from: classes.dex */
public final class n extends Surface {

    /* renamed from: d, reason: collision with root package name */
    public static int f7739d;

    /* renamed from: e, reason: collision with root package name */
    public static boolean f7740e;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f7741a;

    /* renamed from: b, reason: collision with root package name */
    public final m f7742b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f7743c;

    public n(m mVar, SurfaceTexture surfaceTexture, boolean z8) {
        super(surfaceTexture);
        this.f7742b = mVar;
        this.f7741a = z8;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0034 A[Catch: h -> 0x0040, TRY_LEAVE, TryCatch #0 {h -> 0x0040, blocks: (B:3:0x0001, B:5:0x0007, B:7:0x0011, B:11:0x0034, B:19:0x001f, B:22:0x002c), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0042 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(Context context) {
        boolean t5;
        try {
            int i9 = Build.VERSION.SDK_INT;
            if ((i9 >= 26 || (!"samsung".equals(Build.MANUFACTURER) && !"XT1650".equals(Build.MODEL))) && (i9 >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance"))) {
                t5 = AbstractC1506a.t("EGL_EXT_protected_content");
                if (t5) {
                    return 0;
                }
                return AbstractC1506a.t("EGL_KHR_surfaceless_context") ? 1 : 2;
            }
            t5 = false;
            if (t5) {
            }
        } catch (C1513h e9) {
            AbstractC1506a.m("PlaceholderSurface", "Failed to determine secure mode due to GL error: " + e9.getMessage());
            return 0;
        }
    }

    public static synchronized boolean b(Context context) {
        boolean z8;
        synchronized (n.class) {
            try {
                if (!f7740e) {
                    f7739d = a(context);
                    f7740e = true;
                }
                z8 = f7739d != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z8;
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        synchronized (this.f7742b) {
            try {
                if (!this.f7743c) {
                    m mVar = this.f7742b;
                    mVar.f7735b.getClass();
                    mVar.f7735b.sendEmptyMessage(2);
                    this.f7743c = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
