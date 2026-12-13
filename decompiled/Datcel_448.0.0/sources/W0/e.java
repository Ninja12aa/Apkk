package W0;

import java.util.Arrays;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: c, reason: collision with root package name */
    public int f7180c;

    /* renamed from: d, reason: collision with root package name */
    public int f7181d;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f7178a = true;

    /* renamed from: b, reason: collision with root package name */
    public final int f7179b = 65536;

    /* renamed from: e, reason: collision with root package name */
    public int f7182e = 0;

    /* renamed from: f, reason: collision with root package name */
    public a[] f7183f = new a[100];

    public final synchronized void a(int i9) {
        boolean z8 = i9 < this.f7180c;
        this.f7180c = i9;
        if (z8) {
            b();
        }
    }

    public final synchronized void b() {
        int max = Math.max(0, AbstractC1527v.f(this.f7180c, this.f7179b) - this.f7181d);
        int i9 = this.f7182e;
        if (max >= i9) {
            return;
        }
        Arrays.fill(this.f7183f, max, i9, (Object) null);
        this.f7182e = max;
    }
}
