package V;

import android.util.Size;
import io.flutter.plugin.platform.PlatformPlugin;

/* JADX INFO: compiled from: SizeUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Size f8410a = new Size(0, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Size f8411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Size f8412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Size f8413d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Size f8414e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Size f8415f;

    static {
        new Size(320, 240);
        f8411b = new Size(640, 480);
        f8412c = new Size(720, 480);
        f8413d = new Size(PlatformPlugin.DEFAULT_SYSTEM_UI, 720);
        f8414e = new Size(1920, 1080);
        f8415f = new Size(1920, 1440);
        new Size(2560, 1440);
        new Size(3840, 2160);
    }

    private c() {
    }

    public static int a(Size size) {
        return size.getHeight() * size.getWidth();
    }
}
