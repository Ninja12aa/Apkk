package B1;

import android.graphics.Color;
import org.apache.tika.fork.ContentHandlerProxy;
import u7.AbstractC1330t;
import y0.AbstractC1506a;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final String f300a;

    /* renamed from: b, reason: collision with root package name */
    public final int f301b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f302c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f303d;

    /* renamed from: e, reason: collision with root package name */
    public final float f304e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f305f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f306g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f307h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f308i;

    /* renamed from: j, reason: collision with root package name */
    public final int f309j;

    public e(String str, int i9, Integer num, Integer num2, float f9, boolean z8, boolean z9, boolean z10, boolean z11, int i10) {
        this.f300a = str;
        this.f301b = i9;
        this.f302c = num;
        this.f303d = num2;
        this.f304e = f9;
        this.f305f = z8;
        this.f306g = z9;
        this.f307h = z10;
        this.f308i = z11;
        this.f309j = i10;
    }

    public static int a(String str) {
        boolean z8;
        try {
            int parseInt = Integer.parseInt(str.trim());
            switch (parseInt) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    z8 = true;
                    break;
                default:
                    z8 = false;
                    break;
            }
            if (z8) {
                return parseInt;
            }
        } catch (NumberFormatException unused) {
        }
        AbstractC1330t.j("Ignoring unknown alignment: ", str, "SsaStyle");
        return -1;
    }

    public static boolean b(String str) {
        try {
            int parseInt = Integer.parseInt(str);
            return parseInt == 1 || parseInt == -1;
        } catch (NumberFormatException e9) {
            AbstractC1506a.B("SsaStyle", "Failed to parse boolean value: '" + str + "'", e9);
            return false;
        }
    }

    public static Integer c(String str) {
        try {
            long parseLong = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            AbstractC1506a.c(parseLong <= 4294967295L);
            return Integer.valueOf(Color.argb(D3.c.l(((parseLong >> 24) & 255) ^ 255), D3.c.l(parseLong & 255), D3.c.l((parseLong >> 8) & 255), D3.c.l((parseLong >> 16) & 255)));
        } catch (IllegalArgumentException e9) {
            AbstractC1506a.B("SsaStyle", "Failed to parse color expression: '" + str + "'", e9);
            return null;
        }
    }
}
