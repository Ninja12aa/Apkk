package q4;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class c implements Closeable, Flushable {

    /* renamed from: m, reason: collision with root package name */
    private static final String[] f14434m = new String[128];

    /* renamed from: n, reason: collision with root package name */
    private static final String[] f14435n;

    /* renamed from: b, reason: collision with root package name */
    private final Writer f14436b;

    /* renamed from: e, reason: collision with root package name */
    private int[] f14437e = new int[32];

    /* renamed from: f, reason: collision with root package name */
    private int f14438f = 0;

    /* renamed from: g, reason: collision with root package name */
    private String f14439g;

    /* renamed from: h, reason: collision with root package name */
    private String f14440h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f14441i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f14442j;

    /* renamed from: k, reason: collision with root package name */
    private String f14443k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f14444l;

    static {
        for (int i6 = 0; i6 <= 31; i6++) {
            f14434m[i6] = String.format("\\u%04x", Integer.valueOf(i6));
        }
        String[] strArr = f14434m;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f14435n = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public c(Writer writer) {
        u0(6);
        this.f14440h = ":";
        this.f14444l = true;
        if (writer != null) {
            this.f14436b = writer;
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
        if (this.f14442j) {
            strArr = f14435n;
        } else {
            strArr = f14434m;
        }
        this.f14436b.write(34);
        int length = str.length();
        int i6 = 0;
        for (int i7 = 0; i7 < length; i7++) {
            char charAt = str.charAt(i7);
            if (charAt < 128) {
                str2 = strArr[charAt];
                if (str2 == null) {
                }
                if (i6 < i7) {
                    this.f14436b.write(str, i6, i7 - i6);
                }
                this.f14436b.write(str2);
                i6 = i7 + 1;
            } else {
                if (charAt == 8232) {
                    str2 = "\\u2028";
                } else if (charAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i6 < i7) {
                }
                this.f14436b.write(str2);
                i6 = i7 + 1;
            }
        }
        if (i6 < length) {
            this.f14436b.write(str, i6, length - i6);
        }
        this.f14436b.write(34);
    }

    private void G0() {
        if (this.f14443k != null) {
            b();
            A0(this.f14443k);
            this.f14443k = null;
        }
    }

    private void b() {
        int t02 = t0();
        if (t02 == 5) {
            this.f14436b.write(44);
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
                            if (!this.f14441i) {
                                throw new IllegalStateException("JSON must have only one top-level value.");
                            }
                        } else {
                            throw new IllegalStateException("Nesting problem.");
                        }
                    }
                    v0(7);
                    return;
                }
                this.f14436b.append((CharSequence) this.f14440h);
                v0(5);
                return;
            }
            this.f14436b.append(',');
            d0();
            return;
        }
        v0(2);
        d0();
    }

    private void d0() {
        if (this.f14439g != null) {
            this.f14436b.write(10);
            int i6 = this.f14438f;
            for (int i7 = 1; i7 < i6; i7++) {
                this.f14436b.write(this.f14439g);
            }
        }
    }

    private c m0(int i6, char c7) {
        c();
        u0(i6);
        this.f14436b.write(c7);
        return this;
    }

    private int t0() {
        int i6 = this.f14438f;
        if (i6 != 0) {
            return this.f14437e[i6 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    private void u0(int i6) {
        int i7 = this.f14438f;
        int[] iArr = this.f14437e;
        if (i7 == iArr.length) {
            this.f14437e = Arrays.copyOf(iArr, i7 * 2);
        }
        int[] iArr2 = this.f14437e;
        int i8 = this.f14438f;
        this.f14438f = i8 + 1;
        iArr2[i8] = i6;
    }

    private void v0(int i6) {
        this.f14437e[this.f14438f - 1] = i6;
    }

    private c y(int i6, int i7, char c7) {
        int t02 = t0();
        if (t02 != i7 && t02 != i6) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f14443k == null) {
            this.f14438f--;
            if (t02 == i7) {
                d0();
            }
            this.f14436b.write(c7);
            return this;
        }
        throw new IllegalStateException("Dangling name: " + this.f14443k);
    }

    public c B() {
        return y(1, 2, ']');
    }

    public c B0(long j6) {
        G0();
        c();
        this.f14436b.write(Long.toString(j6));
        return this;
    }

    public c C0(Boolean bool) {
        String str;
        if (bool == null) {
            return f0();
        }
        G0();
        c();
        Writer writer = this.f14436b;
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
        if (!this.f14441i && (obj.equals("-Infinity") || obj.equals("Infinity") || obj.equals("NaN"))) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
        }
        c();
        this.f14436b.append((CharSequence) obj);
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
        Writer writer = this.f14436b;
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
        return this.f14444l;
    }

    public final boolean T() {
        return this.f14442j;
    }

    public boolean W() {
        return this.f14441i;
    }

    public c b0(String str) {
        if (str != null) {
            if (this.f14443k == null) {
                if (this.f14438f != 0) {
                    this.f14443k = str;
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
        this.f14436b.close();
        int i6 = this.f14438f;
        if (i6 <= 1 && (i6 != 1 || this.f14437e[i6 - 1] == 7)) {
            this.f14438f = 0;
            return;
        }
        throw new IOException("Incomplete document");
    }

    public c f0() {
        if (this.f14443k != null) {
            if (this.f14444l) {
                G0();
            } else {
                this.f14443k = null;
                return this;
            }
        }
        c();
        this.f14436b.write("null");
        return this;
    }

    public void flush() {
        if (this.f14438f != 0) {
            this.f14436b.flush();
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
        this.f14442j = z6;
    }

    public final void x0(String str) {
        if (str.length() == 0) {
            this.f14439g = null;
            this.f14440h = ":";
        } else {
            this.f14439g = str;
            this.f14440h = ": ";
        }
    }

    public final void y0(boolean z6) {
        this.f14441i = z6;
    }

    public final void z0(boolean z6) {
        this.f14444l = z6;
    }
}
