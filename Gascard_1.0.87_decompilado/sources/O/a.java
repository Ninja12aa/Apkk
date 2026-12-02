package O;

import android.util.Size;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final Size f2273a = new Size(0, 0);

    /* renamed from: b, reason: collision with root package name */
    public static final Size f2274b;

    /* renamed from: c, reason: collision with root package name */
    public static final Size f2275c;

    /* renamed from: d, reason: collision with root package name */
    public static final Size f2276d;

    /* renamed from: e, reason: collision with root package name */
    public static final Size f2277e;

    /* renamed from: f, reason: collision with root package name */
    public static final Size f2278f;

    static {
        new Size(320, 240);
        f2274b = new Size(640, 480);
        f2275c = new Size(720, 480);
        f2276d = new Size(1280, 720);
        f2277e = new Size(1920, 1080);
        f2278f = new Size(1920, 1440);
        new Size(2560, 1440);
        new Size(3840, 2160);
    }

    public static int a(Size size) {
        return size.getHeight() * size.getWidth();
    }
}
