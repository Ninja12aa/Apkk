package q4;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class c implements Closeable, Flushable {

    /* renamed from: m, reason: collision with root package name */
    private static final String[] f14431m = new String[128];

    /* renamed from: n, reason: collision with root package name */
    private static final String[] f14432n;

    /* renamed from: b, reason: collision with root package name */
    private final Writer f14433b;

    /* renamed from: e, reason: collision with root package name */
    private int[] f14434e = new int[32];

    /* renamed from: f, reason: collision with root package name */
    private int f14435f = 0;

    /* renamed from: g, reason: collision with root package name */
    private String f14436g;

    /* renamed from: h, reason: collision with root package name */
    private String f14437h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f14438i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f14439j;

    /* renamed from: k, reason: collision with root package name */
    private String f14440k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f14441l;

    static {
        for (int i6 = 0; i6 <= 31; i6++) {
            f14431m[i6] = String.format("\\u%04x", Integer.valueOf(i6));
        }
        String[] strArr = f14431m;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f14432n = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public c(Writer writer) {
        u0(6);
        this.f14437h = ":";
        this.f14441l = true;
        if (writer != null) {
            this.f14433b = writer;
            return;
        }
        throw new NullPointerException("out == null");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0(String str) {
        String[] strArr;
        String str2;
        if (this.f14439j) {
            strArr = f14432n;
        } else {
            strArr = f14431m;
        }
        this.f14433b.write(34);
        int length = str.length();
        int i6 = 0;
        for (int i7 = 0; i7 < length; i7++) {
            char charAt = str.charAt(i7);
            if (charAt < 128) {
                str2 = strArr[charAt];
                if (str2 == null) {
                }
                if (i6 < i7) {
                    this.f14433b.write(str, i6, i7 - i6);
                }
                this.f14433b.write(str2);
                i6 = i7 + 1;
            } else {
                if (charAt == 8232) {
                    str2 = "\\u2028";
                } else if (charAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i6 < i7) {
                }
                this.f14433b.write(str2);
                i6 = i7 + 1;
            }
        }
        if (i6 < length) {
            this.f14433b.write(str, i6, length - i6);
        }
        this.f14433b.write(34);
    }

    private void G0() {
        if (this.f14440k != null) {
            b();
            A0(this.f14440k);
            this.f14440k = null;
        }
    }

    private void b() {
        int t02 = t0();
        if (t02 == 5) {
            this.f14433b.write(44);
        } else if (t02 != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        d0();
        v0(4);
    }

    private void c() {
        int t02 = t0();
        if (t02 != 1) {
            if (t02 != 2) {
                if (t02 != 4) {
                    if (t02 != 6) {
                        if (t02 == 7) {
                            if (!this.f14438i) {
                                throw new IllegalStateException("JSON must have only one top-level value.");
                            }
                        } else {
                            throw new IllegalStateException("Nesting problem.");
                        }
                    }
                    v0(7);
                    return;
                }
                this.f14433b.append((CharSequence) this.f14437h);
                v0(5);
                return;
            }
            this.f14433b.append(',');
            d0();
            return;
        }
        v0(2);
        d0();
    }

    private void d0() {
        if (this.f14436g != null) {
            this.f14433b.write(10);
            int i6 = this.f14435f;
            for (int i7 = 1; i7 < i6; i7++) {
                this.f14433b.write(this.f14436g);
            }
        }
    }

    private c m0(int i6, char c7) {
        c();
        u0(i6);
        this.f14433b.write(c7);
        return this;
    }

    private int t0() {
        int i6 = this.f14435f;
        if (i6 != 0) {
            return this.f14434e[i6 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    private void u0(int i6) {
        int i7 = this.f14435f;
        int[] iArr = this.f14434e;
        if (i7 == iArr.length) {
            this.f14434e = Arrays.copyOf(iArr, i7 * 2);
        }
        int[] iArr2 = this.f14434e;
        int i8 = this.f14435f;
        this.f14435f = i8 + 1;
        iArr2[i8] = i6;
    }

    private void v0(int i6) {
        this.f14434e[this.f14435f - 1] = i6;
    }

    private c y(int i6, int i7, char c7) {
        int t02 = t0();
        if (t02 != i7 && t02 != i6) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f14440k == null) {
            this.f14435f--;
            if (t02 == i7) {
                d0();
            }
            this.f14433b.write(c7);
            return this;
        }
        throw new IllegalStateException("Dangling name: " + this.f14440k);
    }

    public c B() {
        return y(1, 2, ']');
    }

    public c B0(long j6) {
        G0();
        c();
        this.f14433b.write(Long.toString(j6));
        return this;
    }

    public c C0(Boolean bool) {
        String str;
        if (bool == null) {
            return f0();
        }
        G0();
        c();
        Writer writer = this.f14433b;
        if (bool.booleanValue()) {
            str = "true";
        } else {
            str = "false";
        }
        writer.write(str);
        return this;
    }

    public c D0(Number number) {
        if (number == null) {
            return f0();
        }
        G0();
        String obj = number.toString();
        if (!this.f14438i && (obj.equals("-Infinity") || obj.equals("Infinity") || obj.equals("NaN"))) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
        }
        c();
        this.f14433b.append((CharSequence) obj);
        return this;
    }

    public c E0(String str) {
        if (str == null) {
            return f0();
        }
        G0();
        c();
        A0(str);
        return this;
    }

    public c F0(boolean z6) {
        String str;
        G0();
        c();
        Writer writer = this.f14433b;
        if (z6) {
            str = "true";
        } else {
            str = "false";
        }
        writer.write(str);
        return this;
    }

    public c R() {
        return y(3, 5, '}');
    }

    public final boolean S() {
        return this.f14441l;
    }

    public final boolean T() {
        return this.f14439j;
    }

    public boolean W() {
        return this.f14438i;
    }

    public c b0(String str) {
        if (str != null) {
            if (this.f14440k == null) {
                if (this.f14435f != 0) {
                    this.f14440k = str;
                    return this;
                }
                throw new IllegalStateException("JsonWriter is closed.");
            }
            throw new IllegalStateException();
        }
        throw new NullPointerException("name == null");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f14433b.close();
        int i6 = this.f14435f;
        if (i6 <= 1 && (i6 != 1 || this.f14434e[i6 - 1] == 7)) {
            this.f14435f = 0;
            return;
        }
        throw new IOException("Incomplete document");
    }

    public c f0() {
        if (this.f14440k != null) {
            if (this.f14441l) {
                G0();
            } else {
                this.f14440k = null;
                return this;
            }
        }
        c();
        this.f14433b.write("null");
        return this;
    }

    public void flush() {
        if (this.f14435f != 0) {
            this.f14433b.flush();
            return;
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public c j() {
        G0();
        return m0(1, '[');
    }

    public c m() {
        G0();
        return m0(3, '{');
    }

    public final void w0(boolean z6) {
        this.f14439j = z6;
    }

    public final void x0(String str) {
        if (str.length() == 0) {
            this.f14436g = null;
            this.f14437h = ":";
        } else {
            this.f14436g = str;
            this.f14437h = ": ";
        }
    }

    public final void y0(boolean z6) {
        this.f14438i = z6;
    }

    public final void z0(boolean z6) {
        this.f14441l = z6;
    }
}
