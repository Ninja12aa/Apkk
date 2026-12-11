package b0;

import B.E;
import B.E0;
import D.W0;
import V.C0196l;
import android.util.Range;
import android.util.Size;
import c0.C0714c;
import c0.C0715d;
import c0.C0716e;
import io.flutter.plugin.platform.PlatformPlugin;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public final class d implements v0.d {

    /* renamed from: Y, reason: collision with root package name */
    public static final Size f6320Y = new Size(PlatformPlugin.DEFAULT_SYSTEM_UI, 720);

    /* renamed from: Z, reason: collision with root package name */
    public static final Range f6321Z = new Range(1, 60);

    /* renamed from: S, reason: collision with root package name */
    public final String f6322S;

    /* renamed from: T, reason: collision with root package name */
    public final W0 f6323T;

    /* renamed from: U, reason: collision with root package name */
    public final C0196l f6324U;

    /* renamed from: V, reason: collision with root package name */
    public final Size f6325V;

    /* renamed from: W, reason: collision with root package name */
    public final E f6326W;

    /* renamed from: X, reason: collision with root package name */
    public final Range f6327X;

    public d(String str, W0 w02, C0196l c0196l, Size size, E e6, Range range) {
        this.f6322S = str;
        this.f6323T = w02;
        this.f6324U = c0196l;
        this.f6325V = size;
        this.f6326W = e6;
        this.f6327X = range;
    }

    @Override // v0.d
    public final Object get() {
        Integer num;
        Range range = E0.f79p;
        Range range2 = this.f6327X;
        int intValue = !Objects.equals(range2, range) ? ((Integer) f6321Z.clamp((Integer) range2.getUpper())).intValue() : 30;
        Integer valueOf = Integer.valueOf(intValue);
        boolean equals = Objects.equals(range2, range);
        Object obj = range2;
        if (!equals) {
            obj = "<UNSPECIFIED>";
        }
        B5.a.b("VidEncCfgDefaultRslvr", String.format("Default resolved frame rate: %dfps. [Expected operating range: %s]", valueOf, obj));
        B5.a.b("VidEncCfgDefaultRslvr", "Resolved VIDEO frame rate: " + intValue + "fps");
        Range range3 = this.f6324U.f3381c;
        B5.a.b("VidEncCfgDefaultRslvr", "Using fallback VIDEO bitrate");
        E e6 = this.f6326W;
        int i5 = e6.f78b;
        Size size = this.f6325V;
        int width = size.getWidth();
        Size size2 = f6320Y;
        int c6 = c.c(14000000, i5, 8, intValue, 30, width, size2.getWidth(), size.getHeight(), size2.getHeight(), range3);
        HashMap hashMap = d0.b.f8447e;
        String str = this.f6322S;
        Map map = (Map) hashMap.get(str);
        int intValue2 = (map == null || (num = (Integer) map.get(e6)) == null) ? -1 : num.intValue();
        C0716e a3 = c.a(intValue2, str);
        C0714c d4 = C0715d.d();
        d4.f6411a = str;
        W0 w02 = this.f6323T;
        if (w02 == null) {
            throw new NullPointerException("Null inputTimebase");
        }
        d4.f6417g = w02;
        d4.f6418h = size;
        d4.f6416f = Integer.valueOf(c6);
        d4.f6414d = Integer.valueOf(intValue);
        d4.f6412b = Integer.valueOf(intValue2);
        d4.f6419i = a3;
        return d4.a();
    }
}
