package u;

import H.N0;
import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.util.Size;
import android.view.Display;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import androidx.camera.camera2.internal.compat.quirk.SmallDisplaySizeQuirk;
import java.util.Locale;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class V {

    /* renamed from: e, reason: collision with root package name */
    public static final Size f13167e = new Size(1920, 1080);

    /* renamed from: f, reason: collision with root package name */
    public static final Size f13168f = new Size(320, 240);

    /* renamed from: g, reason: collision with root package name */
    public static final Size f13169g = new Size(640, 480);

    /* renamed from: h, reason: collision with root package name */
    public static final Object f13170h = new Object();

    /* renamed from: i, reason: collision with root package name */
    public static volatile V f13171i;

    /* renamed from: a, reason: collision with root package name */
    public final DisplayManager f13172a;

    /* renamed from: b, reason: collision with root package name */
    public volatile Size f13173b = null;

    /* renamed from: c, reason: collision with root package name */
    public final io.flutter.plugins.googlemaps.r f13174c = new io.flutter.plugins.googlemaps.r(22);

    /* renamed from: d, reason: collision with root package name */
    public final io.flutter.plugin.editing.a f13175d = new io.flutter.plugin.editing.a(22);

    public V(Context context) {
        this.f13172a = (DisplayManager) context.getSystemService("display");
    }

    public static V b(Context context) {
        if (f13171i == null) {
            synchronized (f13170h) {
                try {
                    if (f13171i == null) {
                        f13171i = new V(context);
                    }
                } finally {
                }
            }
        }
        return f13171i;
    }

    public static Display d(Display[] displayArr, boolean z3) {
        Display display = null;
        int i6 = -1;
        for (Display display2 : displayArr) {
            if (!z3 || display2.getState() != 1) {
                Point point = new Point();
                display2.getRealSize(point);
                int i7 = point.x * point.y;
                if (i7 > i6) {
                    display = display2;
                    i6 = i7;
                }
            }
        }
        return display;
    }

    public final Size a() {
        Size b6;
        Size size;
        Point point = new Point();
        c(false).getRealSize(point);
        Size size2 = new Size(point.x, point.y);
        Size size3 = O.a.f2273a;
        if (size2.getHeight() * size2.getWidth() < O.a.a(f13168f)) {
            if (((SmallDisplaySizeQuirk) this.f13175d.f7823L) != null) {
                size = (Size) SmallDisplaySizeQuirk.f5771a.get(Build.MODEL.toUpperCase(Locale.US));
            } else {
                size = null;
            }
            size2 = size;
            if (size2 == null) {
                size2 = f13169g;
            }
        }
        if (size2.getHeight() > size2.getWidth()) {
            size2 = new Size(size2.getHeight(), size2.getWidth());
        }
        int height = size2.getHeight() * size2.getWidth();
        Size size4 = f13167e;
        if (height > size4.getHeight() * size4.getWidth()) {
            size2 = size4;
        }
        if (((ExtraCroppingQuirk) this.f13174c.f8262H) != null && (b6 = ExtraCroppingQuirk.b(N0.PRIV)) != null) {
            if (b6.getHeight() * b6.getWidth() > size2.getHeight() * size2.getWidth()) {
                return b6;
            }
        }
        return size2;
    }

    public final Display c(boolean z3) {
        Display[] displays = this.f13172a.getDisplays();
        if (displays.length == 1) {
            return displays[0];
        }
        Display d6 = d(displays, z3);
        if (d6 == null && z3) {
            d6 = d(displays, false);
        }
        if (d6 != null) {
            return d6;
        }
        throw new IllegalArgumentException("No display can be found from the input display manager!");
    }

    public final Size e() {
        if (this.f13173b != null) {
            return this.f13173b;
        }
        this.f13173b = a();
        return this.f13173b;
    }
}
