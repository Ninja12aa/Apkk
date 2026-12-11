package L;

import android.util.Size;
import io.flutter.plugin.platform.PlatformPlugin;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final Size f2322a = new Size(0, 0);

    /* renamed from: b, reason: collision with root package name */
    public static final Size f2323b = new Size(320, 240);

    /* renamed from: c, reason: collision with root package name */
    public static final Size f2324c = new Size(640, 480);

    /* renamed from: d, reason: collision with root package name */
    public static final Size f2325d = new Size(720, 480);

    /* renamed from: e, reason: collision with root package name */
    public static final Size f2326e = new Size(PlatformPlugin.DEFAULT_SYSTEM_UI, 720);

    /* renamed from: f, reason: collision with root package name */
    public static final Size f2327f = new Size(1920, 1080);

    /* renamed from: g, reason: collision with root package name */
    public static final Size f2328g = new Size(1920, 1440);

    public static int a(Size size) {
        return size.getHeight() * size.getWidth();
    }
}
