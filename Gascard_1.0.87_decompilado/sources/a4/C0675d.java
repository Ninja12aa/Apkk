package a4;

import com.google.android.libraries.barhopper.RecognitionOptions;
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

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: a4.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0675d implements Closeable, Flushable {

    /* renamed from: b0, reason: collision with root package name */
    public static final Pattern f5490b0 = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");

    /* renamed from: c0, reason: collision with root package name */
    public static final String[] f5491c0 = new String[RecognitionOptions.ITF];

    /* renamed from: d0, reason: collision with root package name */
    public static final String[] f5492d0;

    /* renamed from: H, reason: collision with root package name */
    public final Writer f5493H;

    /* renamed from: L, reason: collision with root package name */
    public int[] f5494L;

    /* renamed from: M, reason: collision with root package name */
    public int f5495M;

    /* renamed from: Q, reason: collision with root package name */
    public final String f5496Q;

    /* renamed from: X, reason: collision with root package name */
    public boolean f5497X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f5498Y;

    /* renamed from: Z, reason: collision with root package name */
    public String f5499Z;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f5500a0;

    static {
        for (int i6 = 0; i6 <= 31; i6++) {
            f5491c0[i6] = String.format("\\u%04x", Integer.valueOf(i6));
        }
        String[] strArr = f5491c0;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f5492d0 = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public C0675d(Writer writer) {
        int[] iArr = new int[32];
        this.f5494L = iArr;
        this.f5495M = 0;
        if (iArr.length == 0) {
            this.f5494L = Arrays.copyOf(iArr, 0);
        }
        int[] iArr2 = this.f5494L;
        int i6 = this.f5495M;
        this.f5495M = i6 + 1;
        iArr2[i6] = 6;
        this.f5496Q = ":";
        this.f5500a0 = true;
        Objects.requireNonNull(writer, "out == null");
        this.f5493H = writer;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(String str) {
        String[] strArr;
        String str2;
        if (this.f5498Y) {
            strArr = f5492d0;
        } else {
            strArr = f5491c0;
        }
        Writer writer = this.f5493H;
        writer.write(34);
        int length = str.length();
        int i6 = 0;
        for (int i7 = 0; i7 < length; i7++) {
            char charAt = str.charAt(i7);
            if (charAt < 128) {
                str2 = strArr[charAt];
                if (str2 == null) {
                }
                if (i6 < i7) {
                    writer.write(str, i6, i7 - i6);
                }
                writer.write(str2);
                i6 = i7 + 1;
            } else {
                if (charAt == 8232) {
                    str2 = "\\u2028";
                } else if (charAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i6 < i7) {
                }
                writer.write(str2);
                i6 = i7 + 1;
            }
        }
        if (i6 < length) {
            writer.write(str, i6, length - i6);
        }
        writer.write(34);
    }

    public void E(double d6) {
        R();
        if (!this.f5497X && (Double.isNaN(d6) || Double.isInfinite(d6))) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + d6);
        }
        a();
        this.f5493H.append((CharSequence) Double.toString(d6));
    }

    public void F() {
        b(1, 2, ']');
    }

    public void H(long j) {
        R();
        a();
        this.f5493H.write(Long.toString(j));
    }

    public void J() {
        R();
        a();
        int i6 = this.f5495M;
        int[] iArr = this.f5494L;
        if (i6 == iArr.length) {
            this.f5494L = Arrays.copyOf(iArr, i6 * 2);
        }
        int[] iArr2 = this.f5494L;
        int i7 = this.f5495M;
        this.f5495M = i7 + 1;
        iArr2[i7] = 1;
        this.f5493H.write(91);
    }

    public void L(Boolean bool) {
        String str;
        if (bool == null) {
            q();
            return;
        }
        R();
        a();
        if (bool.booleanValue()) {
            str = "true";
        } else {
            str = "false";
        }
        this.f5493H.write(str);
    }

    public void N(Number number) {
        if (number == null) {
            q();
            return;
        }
        R();
        String obj = number.toString();
        if (!obj.equals("-Infinity") && !obj.equals("Infinity") && !obj.equals("NaN")) {
            Class<?> cls = number.getClass();
            if (cls != Integer.class && cls != Long.class && cls != Double.class && cls != Float.class && cls != Byte.class && cls != Short.class && cls != BigDecimal.class && cls != BigInteger.class && cls != AtomicInteger.class && cls != AtomicLong.class && !f5490b0.matcher(obj).matches()) {
                throw new IllegalArgumentException("String created by " + cls + " is not a valid JSON number: " + obj);
            }
        } else if (!this.f5497X) {
            throw new IllegalArgumentException("Numeric values must be finite, but was ".concat(obj));
        }
        a();
        this.f5493H.append((CharSequence) obj);
    }

    public void P(String str) {
        if (str == null) {
            q();
            return;
        }
        R();
        a();
        C(str);
    }

    public void Q(boolean z3) {
        String str;
        R();
        a();
        if (z3) {
            str = "true";
        } else {
            str = "false";
        }
        this.f5493H.write(str);
    }

    public final void R() {
        if (this.f5499Z != null) {
            int t6 = t();
            if (t6 == 5) {
                this.f5493H.write(44);
            } else if (t6 != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            o();
            this.f5494L[this.f5495M - 1] = 4;
            C(this.f5499Z);
            this.f5499Z = null;
        }
    }

    public final void a() {
        int t6 = t();
        if (t6 != 1) {
            Writer writer = this.f5493H;
            if (t6 != 2) {
                if (t6 != 4) {
                    if (t6 != 6) {
                        if (t6 == 7) {
                            if (!this.f5497X) {
                                throw new IllegalStateException("JSON must have only one top-level value.");
                            }
                        } else {
                            throw new IllegalStateException("Nesting problem.");
                        }
                    }
                    this.f5494L[this.f5495M - 1] = 7;
                    return;
                }
                writer.append((CharSequence) this.f5496Q);
                this.f5494L[this.f5495M - 1] = 5;
                return;
            }
            writer.append(',');
            o();
            return;
        }
        this.f5494L[this.f5495M - 1] = 2;
        o();
    }

    public final void b(int i6, int i7, char c6) {
        int t6 = t();
        if (t6 != i7 && t6 != i6) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f5499Z == null) {
            this.f5495M--;
            if (t6 == i7) {
                o();
            }
            this.f5493H.write(c6);
            return;
        }
        throw new IllegalStateException("Dangling name: " + this.f5499Z);
    }

    public void c(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f5499Z == null) {
            if (this.f5495M != 0) {
                this.f5499Z = str;
                return;
            }
            throw new IllegalStateException("JsonWriter is closed.");
        }
        throw new IllegalStateException();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f5493H.close();
        int i6 = this.f5495M;
        if (i6 <= 1 && (i6 != 1 || this.f5494L[i6 - 1] == 7)) {
            this.f5495M = 0;
            return;
        }
        throw new IOException("Incomplete document");
    }

    public void d() {
        R();
        a();
        int i6 = this.f5495M;
        int[] iArr = this.f5494L;
        if (i6 == iArr.length) {
            this.f5494L = Arrays.copyOf(iArr, i6 * 2);
        }
        int[] iArr2 = this.f5494L;
        int i7 = this.f5495M;
        this.f5495M = i7 + 1;
        iArr2[i7] = 3;
        this.f5493H.write(123);
    }

    public void f() {
        b(3, 5, '}');
    }

    public void flush() {
        if (this.f5495M != 0) {
            this.f5493H.flush();
            return;
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public C0675d q() {
        if (this.f5499Z != null) {
            if (this.f5500a0) {
                R();
            } else {
                this.f5499Z = null;
                return this;
            }
        }
        a();
        this.f5493H.write("null");
        return this;
    }

    public final int t() {
        int i6 = this.f5495M;
        if (i6 != 0) {
            return this.f5494L[i6 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public final void o() {
    }
}
