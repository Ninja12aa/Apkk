package u;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.util.Size;
import android.view.Display;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import androidx.camera.camera2.internal.compat.quirk.SmallDisplaySizeQuirk;
import com.google.firebase.messaging.Constants;
import java.util.Locale;
import y.C1889c;

/* loaded from: classes.dex */
public final class f0 {

    /* renamed from: e, reason: collision with root package name */
    public static final Size f11965e = new Size(1920, 1080);

    /* renamed from: f, reason: collision with root package name */
    public static final Size f11966f = new Size(320, 240);

    /* renamed from: g, reason: collision with root package name */
    public static final Size f11967g = new Size(640, 480);

    /* renamed from: h, reason: collision with root package name */
    public static final Object f11968h = new Object();

    /* renamed from: i, reason: collision with root package name */
    public static volatile f0 f11969i;

    /* renamed from: a, reason: collision with root package name */
    public final DisplayManager f11970a;

    /* renamed from: b, reason: collision with root package name */
    public volatile Size f11971b = null;

    /* renamed from: c, reason: collision with root package name */
    public final C1889c f11972c = new C1889c(0);

    /* renamed from: d, reason: collision with root package name */
    public final i1.n f11973d = new i1.n(23);

    public f0(Context context) {
        this.f11970a = (DisplayManager) context.getSystemService(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION);
    }

    public static f0 b(Context context) {
        if (f11969i == null) {
            synchronized (f11968h) {
                try {
                    if (f11969i == null) {
                        f11969i = new f0(context);
                    }
                } finally {
                }
            }
        }
        return f11969i;
    }

    public static Display d(Display[] displayArr, boolean z2) {
        Display display = null;
        int i5 = -1;
        for (Display display2 : displayArr) {
            if (!z2 || display2.getState() != 1) {
                Point point = new Point();
                display2.getRealSize(point);
                int i6 = point.x * point.y;
                if (i6 > i5) {
                    display = display2;
                    i5 = i6;
                }
            }
        }
        return display;
    }

    public final Size a() {
        Size e6;
        Point point = new Point();
        c(false).getRealSize(point);
        Size size = new Size(point.x, point.y);
        Size size2 = L.b.f2322a;
        if (size.getHeight() * size.getWidth() < L.b.a(f11966f)) {
            size = ((SmallDisplaySizeQuirk) this.f11973d.f9994T) != null ? (Size) SmallDisplaySizeQuirk.f5535a.get(Build.MODEL.toUpperCase(Locale.US)) : null;
            if (size == null) {
                size = f11967g;
            }
        }
        if (size.getHeight() > size.getWidth()) {
            size = new Size(size.getHeight(), size.getWidth());
        }
        int height = size.getHeight() * size.getWidth();
        Size size3 = f11965e;
        if (height > size3.getHeight() * size3.getWidth()) {
            size = size3;
        }
        if (this.f11972c.f12638a != null && (e6 = ExtraCroppingQuirk.e(1)) != null) {
            if (e6.getHeight() * e6.getWidth() > size.getHeight() * size.getWidth()) {
                return e6;
            }
        }
        return size;
    }

    public final Display c(boolean z2) {
        Display[] displays = this.f11970a.getDisplays();
        if (displays.length == 1) {
            return displays[0];
        }
        Display d4 = d(displays, z2);
        if (d4 == null && z2) {
            d4 = d(displays, false);
        }
        if (d4 != null) {
            return d4;
        }
        throw new IllegalArgumentException("No display can be found from the input display manager!");
    }

    public final Size e() {
        if (this.f11971b != null) {
            return this.f11971b;
        }
        this.f11971b = a();
        return this.f11971b;
    }
}
