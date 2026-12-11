package Z3;

import java.nio.charset.StandardCharsets;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f5076a;

    /* renamed from: b, reason: collision with root package name */
    public g f5077b;

    /* renamed from: c, reason: collision with root package name */
    public final StringBuilder f5078c;

    /* renamed from: d, reason: collision with root package name */
    public int f5079d;

    /* renamed from: e, reason: collision with root package name */
    public int f5080e;

    /* renamed from: f, reason: collision with root package name */
    public f f5081f;

    /* renamed from: g, reason: collision with root package name */
    public int f5082g;

    public d(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.ISO_8859_1);
        StringBuilder sb = new StringBuilder(bytes.length);
        int length = bytes.length;
        for (int i5 = 0; i5 < length; i5++) {
            char c6 = (char) (bytes[i5] & 255);
            if (c6 == '?' && str.charAt(i5) != '?') {
                throw new IllegalArgumentException("Message contains characters outside ISO-8859-1 encoding.");
            }
            sb.append(c6);
        }
        this.f5076a = sb.toString();
        this.f5077b = g.f5096S;
        this.f5078c = new StringBuilder(str.length());
        this.f5080e = -1;
    }

    public final char a() {
        return this.f5076a.charAt(this.f5079d);
    }

    public final boolean b() {
        return this.f5079d < this.f5076a.length() - this.f5082g;
    }

    public final void c(int i5) {
        f fVar = this.f5081f;
        if (fVar == null || i5 > fVar.f5089b) {
            this.f5081f = f.e(i5, this.f5077b);
        }
    }

    public final void d(char c6) {
        this.f5078c.append(c6);
    }
}
