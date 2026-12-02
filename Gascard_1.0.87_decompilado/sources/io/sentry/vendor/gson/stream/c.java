package io.sentry.vendor.gson.stream;

import com.google.android.libraries.barhopper.RecognitionOptions;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c implements Closeable, Flushable {

    /* renamed from: b0, reason: collision with root package name */
    public static final String[] f10443b0 = new String[RecognitionOptions.ITF];

    /* renamed from: H, reason: collision with root package name */
    public final Writer f10444H;

    /* renamed from: L, reason: collision with root package name */
    public int[] f10445L;

    /* renamed from: M, reason: collision with root package name */
    public int f10446M;

    /* renamed from: Q, reason: collision with root package name */
    public String f10447Q;

    /* renamed from: X, reason: collision with root package name */
    public String f10448X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f10449Y;

    /* renamed from: Z, reason: collision with root package name */
    public String f10450Z;

    /* renamed from: a0, reason: collision with root package name */
    public final boolean f10451a0;

    static {
        for (int i6 = 0; i6 <= 31; i6++) {
            f10443b0[i6] = String.format("\\u%04x", Integer.valueOf(i6));
        }
        String[] strArr = f10443b0;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public c(Writer writer) {
        int[] iArr = new int[8];
        this.f10445L = iArr;
        this.f10446M = 0;
        if (iArr.length == 0) {
            this.f10445L = Arrays.copyOf(iArr, 0);
        }
        int[] iArr2 = this.f10445L;
        int i6 = this.f10446M;
        this.f10446M = i6 + 1;
        iArr2[i6] = 6;
        this.f10448X = ":";
        this.f10451a0 = true;
        this.f10444H = writer;
    }

    public final void C() {
        if (this.f10450Z != null) {
            int q6 = q();
            if (q6 == 5) {
                this.f10444H.write(44);
            } else if (q6 != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            c();
            this.f10445L[this.f10446M - 1] = 4;
            t(this.f10450Z);
            this.f10450Z = null;
        }
    }

    public final void a() {
        int q6 = q();
        if (q6 != 1) {
            Writer writer = this.f10444H;
            if (q6 != 2) {
                if (q6 != 4) {
                    if (q6 != 6) {
                        if (q6 == 7) {
                            if (!this.f10449Y) {
                                throw new IllegalStateException("JSON must have only one top-level value.");
                            }
                        } else {
                            throw new IllegalStateException("Nesting problem.");
                        }
                    }
                    this.f10445L[this.f10446M - 1] = 7;
                    return;
                }
                writer.append((CharSequence) this.f10448X);
                this.f10445L[this.f10446M - 1] = 5;
                return;
            }
            writer.append(',');
            c();
            return;
        }
        this.f10445L[this.f10446M - 1] = 2;
        c();
    }

    public final void b(int i6, int i7, char c6) {
        int q6 = q();
        if (q6 != i7 && q6 != i6) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f10450Z == null) {
            this.f10446M--;
            if (q6 == i7) {
                c();
            }
            this.f10444H.write(c6);
            return;
        }
        throw new IllegalStateException("Dangling name: " + this.f10450Z);
    }

    public final void c() {
        if (this.f10447Q != null) {
            Writer writer = this.f10444H;
            writer.write(10);
            int i6 = this.f10446M;
            for (int i7 = 1; i7 < i6; i7++) {
                writer.write(this.f10447Q);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f10444H.close();
        int i6 = this.f10446M;
        if (i6 <= 1 && (i6 != 1 || this.f10445L[i6 - 1] == 7)) {
            this.f10446M = 0;
            return;
        }
        throw new IOException("Incomplete document");
    }

    @Override // java.io.Flushable
    public final void flush() {
        if (this.f10446M != 0) {
            this.f10444H.flush();
            return;
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public final void o() {
        if (this.f10450Z != null) {
            if (this.f10451a0) {
                C();
            } else {
                this.f10450Z = null;
                return;
            }
        }
        a();
        this.f10444H.write("null");
    }

    public final int q() {
        int i6 = this.f10446M;
        if (i6 != 0) {
            return this.f10445L[i6 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(String str) {
        String str2;
        Writer writer = this.f10444H;
        writer.write(34);
        int length = str.length();
        int i6 = 0;
        for (int i7 = 0; i7 < length; i7++) {
            char charAt = str.charAt(i7);
            if (charAt < 128) {
                str2 = f10443b0[charAt];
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
}
