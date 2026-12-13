package U5;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import org.apache.tika.metadata.TikaCoreProperties;

/* loaded from: classes.dex */
public class c implements Closeable, Flushable {

    /* renamed from: v, reason: collision with root package name */
    public static final Pattern f6826v = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");

    /* renamed from: w, reason: collision with root package name */
    public static final String[] f6827w = new String[128];

    /* renamed from: x, reason: collision with root package name */
    public static final String[] f6828x;

    /* renamed from: a, reason: collision with root package name */
    public final Writer f6829a;

    /* renamed from: b, reason: collision with root package name */
    public int[] f6830b;

    /* renamed from: c, reason: collision with root package name */
    public int f6831c;

    /* renamed from: d, reason: collision with root package name */
    public final String f6832d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f6833e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f6834f;

    /* renamed from: t, reason: collision with root package name */
    public String f6835t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f6836u;

    static {
        for (int i9 = 0; i9 <= 31; i9++) {
            f6827w[i9] = String.format("\\u%04x", Integer.valueOf(i9));
        }
        String[] strArr = f6827w;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f6828x = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public c(Writer writer) {
        int[] iArr = new int[32];
        this.f6830b = iArr;
        this.f6831c = 0;
        if (iArr.length == 0) {
            this.f6830b = Arrays.copyOf(iArr, 0);
        }
        int[] iArr2 = this.f6830b;
        int i9 = this.f6831c;
        this.f6831c = i9 + 1;
        iArr2[i9] = 6;
        this.f6832d = TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER;
        this.f6836u = true;
        Objects.requireNonNull(writer, "out == null");
        this.f6829a = writer;
    }

    public final void a() {
        int j9 = j();
        if (j9 == 1) {
            this.f6830b[this.f6831c - 1] = 2;
            h();
            return;
        }
        Writer writer = this.f6829a;
        if (j9 == 2) {
            writer.append(',');
            h();
        } else {
            if (j9 == 4) {
                writer.append((CharSequence) this.f6832d);
                this.f6830b[this.f6831c - 1] = 5;
                return;
            }
            if (j9 != 6) {
                if (j9 != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (!this.f6833e) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            this.f6830b[this.f6831c - 1] = 7;
        }
    }

    public void b() {
        r();
        a();
        int i9 = this.f6831c;
        int[] iArr = this.f6830b;
        if (i9 == iArr.length) {
            this.f6830b = Arrays.copyOf(iArr, i9 * 2);
        }
        int[] iArr2 = this.f6830b;
        int i10 = this.f6831c;
        this.f6831c = i10 + 1;
        iArr2[i10] = 1;
        this.f6829a.write(91);
    }

    public void c() {
        r();
        a();
        int i9 = this.f6831c;
        int[] iArr = this.f6830b;
        if (i9 == iArr.length) {
            this.f6830b = Arrays.copyOf(iArr, i9 * 2);
        }
        int[] iArr2 = this.f6830b;
        int i10 = this.f6831c;
        this.f6831c = i10 + 1;
        iArr2[i10] = 3;
        this.f6829a.write(123);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f6829a.close();
        int i9 = this.f6831c;
        if (i9 > 1 || (i9 == 1 && this.f6830b[i9 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f6831c = 0;
    }

    public final void d(int i9, int i10, char c3) {
        int j9 = j();
        if (j9 != i10 && j9 != i9) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f6835t != null) {
            throw new IllegalStateException("Dangling name: " + this.f6835t);
        }
        this.f6831c--;
        if (j9 == i10) {
            h();
        }
        this.f6829a.write(c3);
    }

    public void e() {
        d(1, 2, ']');
    }

    public void f() {
        d(3, 5, '}');
    }

    @Override // java.io.Flushable
    public void flush() {
        if (this.f6831c == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f6829a.flush();
    }

    public void g(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f6835t != null) {
            throw new IllegalStateException();
        }
        if (this.f6831c == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f6835t = str;
    }

    public c i() {
        if (this.f6835t != null) {
            if (!this.f6836u) {
                this.f6835t = null;
                return this;
            }
            r();
        }
        a();
        this.f6829a.write("null");
        return this;
    }

    public final int j() {
        int i9 = this.f6831c;
        if (i9 != 0) {
            return this.f6830b[i9 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(String str) {
        int i9;
        String str2;
        String[] strArr = this.f6834f ? f6828x : f6827w;
        Writer writer = this.f6829a;
        writer.write(34);
        int length = str.length();
        int i10 = 0;
        while (i9 < length) {
            char charAt = str.charAt(i9);
            if (charAt < 128) {
                str2 = strArr[charAt];
                i9 = str2 == null ? i9 + 1 : 0;
                if (i10 < i9) {
                    writer.write(str, i10, i9 - i10);
                }
                writer.write(str2);
                i10 = i9 + 1;
            } else {
                if (charAt == 8232) {
                    str2 = "\\u2028";
                } else if (charAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i10 < i9) {
                }
                writer.write(str2);
                i10 = i9 + 1;
            }
        }
        if (i10 < length) {
            writer.write(str, i10, length - i10);
        }
        writer.write(34);
    }

    public void l(double d4) {
        r();
        if (this.f6833e || !(Double.isNaN(d4) || Double.isInfinite(d4))) {
            a();
            this.f6829a.append((CharSequence) Double.toString(d4));
        } else {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + d4);
        }
    }

    public void m(long j9) {
        r();
        a();
        this.f6829a.write(Long.toString(j9));
    }

    public void n(Boolean bool) {
        if (bool == null) {
            i();
            return;
        }
        r();
        a();
        this.f6829a.write(bool.booleanValue() ? "true" : "false");
    }

    public void o(Number number) {
        if (number == null) {
            i();
            return;
        }
        r();
        String obj = number.toString();
        if (!obj.equals("-Infinity") && !obj.equals("Infinity") && !obj.equals("NaN")) {
            Class<?> cls = number.getClass();
            if (cls != Integer.class && cls != Long.class && cls != Double.class && cls != Float.class && cls != Byte.class && cls != Short.class && cls != BigDecimal.class && cls != BigInteger.class && cls != AtomicInteger.class && cls != AtomicLong.class && !f6826v.matcher(obj).matches()) {
                throw new IllegalArgumentException("String created by " + cls + " is not a valid JSON number: " + obj);
            }
        } else if (!this.f6833e) {
            throw new IllegalArgumentException("Numeric values must be finite, but was ".concat(obj));
        }
        a();
        this.f6829a.append((CharSequence) obj);
    }

    public void p(String str) {
        if (str == null) {
            i();
            return;
        }
        r();
        a();
        k(str);
    }

    public void q(boolean z8) {
        r();
        a();
        this.f6829a.write(z8 ? "true" : "false");
    }

    public final void r() {
        if (this.f6835t != null) {
            int j9 = j();
            if (j9 == 5) {
                this.f6829a.write(44);
            } else if (j9 != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            h();
            this.f6830b[this.f6831c - 1] = 4;
            k(this.f6835t);
            this.f6835t = null;
        }
    }

    public final void h() {
    }
}
