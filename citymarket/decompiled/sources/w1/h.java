package w1;

import androidx.core.os.s;

/* loaded from: classes.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private final String[] f35373a = new String[5];

    /* renamed from: b, reason: collision with root package name */
    private final long[] f35374b = new long[5];

    /* renamed from: c, reason: collision with root package name */
    private int f35375c = 0;

    /* renamed from: d, reason: collision with root package name */
    private int f35376d = 0;

    public void a(String str) {
        int i10 = this.f35375c;
        if (i10 == 5) {
            this.f35376d++;
            return;
        }
        this.f35373a[i10] = str;
        this.f35374b[i10] = System.nanoTime();
        s.a(str);
        this.f35375c++;
    }

    public float b(String str) {
        int i10 = this.f35376d;
        if (i10 > 0) {
            this.f35376d = i10 - 1;
            return 0.0f;
        }
        int i11 = this.f35375c - 1;
        this.f35375c = i11;
        if (i11 == -1) {
            throw new IllegalStateException("Can't end trace section. There are none.");
        }
        if (str.equals(this.f35373a[i11])) {
            s.b();
            return (System.nanoTime() - this.f35374b[this.f35375c]) / 1000000.0f;
        }
        throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + this.f35373a[this.f35375c] + ".");
    }
}
