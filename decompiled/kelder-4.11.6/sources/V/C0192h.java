package V;

import android.util.Size;
import io.flutter.plugin.platform.PlatformPlugin;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/* renamed from: V.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0192h {

    /* renamed from: d, reason: collision with root package name */
    public static final C0192h f3344d;

    /* renamed from: e, reason: collision with root package name */
    public static final C0192h f3345e;

    /* renamed from: f, reason: collision with root package name */
    public static final C0192h f3346f;

    /* renamed from: g, reason: collision with root package name */
    public static final C0192h f3347g;

    /* renamed from: h, reason: collision with root package name */
    public static final C0192h f3348h;

    /* renamed from: i, reason: collision with root package name */
    public static final C0192h f3349i;
    public static final C0192h j;

    /* renamed from: k, reason: collision with root package name */
    public static final HashSet f3350k;

    /* renamed from: l, reason: collision with root package name */
    public static final List f3351l;

    /* renamed from: a, reason: collision with root package name */
    public final int f3352a;

    /* renamed from: b, reason: collision with root package name */
    public final String f3353b;

    /* renamed from: c, reason: collision with root package name */
    public final List f3354c;

    static {
        C0192h c0192h = new C0192h("SD", 4, Collections.unmodifiableList(Arrays.asList(new Size(720, 480), new Size(640, 480))));
        f3344d = c0192h;
        C0192h c0192h2 = new C0192h("HD", 5, Collections.singletonList(new Size(PlatformPlugin.DEFAULT_SYSTEM_UI, 720)));
        f3345e = c0192h2;
        C0192h c0192h3 = new C0192h("FHD", 6, Collections.singletonList(new Size(1920, 1080)));
        f3346f = c0192h3;
        C0192h c0192h4 = new C0192h("UHD", 8, Collections.singletonList(new Size(3840, 2160)));
        f3347g = c0192h4;
        List list = Collections.EMPTY_LIST;
        C0192h c0192h5 = new C0192h("LOWEST", 0, list);
        f3348h = c0192h5;
        C0192h c0192h6 = new C0192h("HIGHEST", 1, list);
        f3349i = c0192h6;
        j = new C0192h("NONE", -1, list);
        f3350k = new HashSet(Arrays.asList(c0192h5, c0192h6, c0192h, c0192h2, c0192h3, c0192h4));
        f3351l = Arrays.asList(c0192h4, c0192h3, c0192h2, c0192h);
    }

    public C0192h(String str, int i5, List list) {
        this.f3352a = i5;
        this.f3353b = str;
        if (list == null) {
            throw new NullPointerException("Null typicalSizes");
        }
        this.f3354c = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0192h) {
            C0192h c0192h = (C0192h) obj;
            if (this.f3352a == c0192h.f3352a && this.f3353b.equals(c0192h.f3353b) && this.f3354c.equals(c0192h.f3354c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f3352a ^ 1000003) * 1000003) ^ this.f3353b.hashCode()) * 1000003) ^ this.f3354c.hashCode();
    }

    public final String toString() {
        return "ConstantQuality{value=" + this.f3352a + ", name=" + this.f3353b + ", typicalSizes=" + this.f3354c + "}";
    }
}
