package E4;

import java.nio.charset.StandardCharsets;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f907a;

    /* renamed from: b, reason: collision with root package name */
    public g f908b;

    /* renamed from: c, reason: collision with root package name */
    public final StringBuilder f909c;

    /* renamed from: d, reason: collision with root package name */
    public int f910d;

    /* renamed from: e, reason: collision with root package name */
    public int f911e;

    /* renamed from: f, reason: collision with root package name */
    public f f912f;

    /* renamed from: g, reason: collision with root package name */
    public int f913g;

    public d(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.ISO_8859_1);
        StringBuilder sb = new StringBuilder(bytes.length);
        int length = bytes.length;
        for (int i6 = 0; i6 < length; i6++) {
            char c6 = (char) (bytes[i6] & 255);
            if (c6 == '?' && str.charAt(i6) != '?') {
                throw new IllegalArgumentException("Message contains characters outside ISO-8859-1 encoding.");
            }
            sb.append(c6);
        }
        this.f907a = sb.toString();
        this.f908b = g.FORCE_NONE;
        this.f909c = new StringBuilder(str.length());
        this.f911e = -1;
    }

    public final char a() {
        return this.f907a.charAt(this.f910d);
    }

    public final boolean b() {
        if (this.f910d < this.f907a.length() - this.f913g) {
            return true;
        }
        return false;
    }

    public final void c(int i6) {
        f fVar = this.f912f;
        if (fVar != null && i6 <= fVar.f920b) {
            return;
        }
        this.f912f = f.e(i6, this.f908b);
    }

    public final void d(char c6) {
        this.f909c.append(c6);
    }
}
