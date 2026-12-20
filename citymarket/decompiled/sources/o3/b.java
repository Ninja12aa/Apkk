package o3;

import u3.g0;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public short f32112a;

    /* renamed from: b, reason: collision with root package name */
    public int f32113b;

    /* renamed from: c, reason: collision with root package name */
    public int f32114c;

    public b(int i10, String str) {
        int parseInt;
        this.f32112a = (short) 2;
        this.f32113b = 512;
        this.f32114c = i10;
        if (g0.f34473r.i(str)) {
            try {
                if (str.contains("x")) {
                    this.f32112a = (short) 1;
                    String[] split = str.split("x", -1);
                    if (split.length <= 0) {
                        return;
                    } else {
                        parseInt = Integer.parseInt(split[0]);
                    }
                } else {
                    this.f32112a = (short) 2;
                    parseInt = Integer.parseInt(str);
                }
                this.f32113b = parseInt;
            } catch (NumberFormatException unused) {
            }
        }
    }
}
