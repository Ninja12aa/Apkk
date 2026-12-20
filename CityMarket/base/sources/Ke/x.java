package Ke;

import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.ArrayDeque;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JsonToStringWriter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LKe/x;", "LKe/m;", "<init>", "()V", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class x implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public char[] f4497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4498b;

    public x() {
        char[] cArr;
        C0886e c0886e = C0886e.f4471c;
        synchronized (c0886e) {
            ArrayDeque<char[]> arrayDeque = c0886e.f4472a;
            cArr = null;
            char[] cArrRemoveLast = arrayDeque.isEmpty() ? null : arrayDeque.removeLast();
            if (cArrRemoveLast != null) {
                c0886e.f4473b -= cArrRemoveLast.length;
                cArr = cArrRemoveLast;
            }
        }
        this.f4497a = cArr == null ? new char[128] : cArr;
    }

    @Override // Ke.m
    public final void a(char c10) {
        d(this.f4498b, 1);
        char[] cArr = this.f4497a;
        int i10 = this.f4498b;
        this.f4498b = i10 + 1;
        cArr[i10] = c10;
    }

    @Override // Ke.m
    public final void b(@NotNull String text) {
        byte b10;
        Intrinsics.checkNotNullParameter(text, "text");
        d(this.f4498b, text.length() + 2);
        char[] cArr = this.f4497a;
        int i10 = this.f4498b;
        int i11 = i10 + 1;
        cArr[i10] = '\"';
        int length = text.length();
        text.getChars(0, length, cArr, i11);
        int i12 = length + i11;
        int i13 = i11;
        while (i13 < i12) {
            char c10 = cArr[i13];
            byte[] bArr = K.f4461b;
            if (c10 < bArr.length && bArr[c10] != 0) {
                int length2 = text.length();
                for (int i14 = i13 - i11; i14 < length2; i14++) {
                    d(i13, 2);
                    char cCharAt = text.charAt(i14);
                    byte[] bArr2 = K.f4461b;
                    if (cCharAt >= bArr2.length || (b10 = bArr2[cCharAt]) == 0) {
                        int i15 = i13 + 1;
                        this.f4497a[i13] = cCharAt;
                        i13 = i15;
                    } else if (b10 == 1) {
                        String str = K.f4460a[cCharAt];
                        Intrinsics.c(str);
                        d(i13, str.length());
                        str.getChars(0, str.length(), this.f4497a, i13);
                        int length3 = str.length() + i13;
                        this.f4498b = length3;
                        i13 = length3;
                    } else {
                        char[] cArr2 = this.f4497a;
                        cArr2[i13] = '\\';
                        cArr2[i13 + 1] = (char) b10;
                        i13 += 2;
                        this.f4498b = i13;
                    }
                }
                d(i13, 1);
                this.f4497a[i13] = '\"';
                this.f4498b = i13 + 1;
                return;
            }
            i13++;
        }
        cArr[i12] = '\"';
        this.f4498b = i12 + 1;
    }

    @Override // Ke.m
    public final void c(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        int length = text.length();
        if (length == 0) {
            return;
        }
        d(this.f4498b, length);
        text.getChars(0, text.length(), this.f4497a, this.f4498b);
        this.f4498b += length;
    }

    public final void d(int i10, int i11) {
        int i12 = i11 + i10;
        char[] cArr = this.f4497a;
        if (cArr.length <= i12) {
            int i13 = i10 * 2;
            if (i12 < i13) {
                i12 = i13;
            }
            char[] cArrCopyOf = Arrays.copyOf(cArr, i12);
            Intrinsics.checkNotNullExpressionValue(cArrCopyOf, "copyOf(...)");
            this.f4497a = cArrCopyOf;
        }
    }

    public final void e() {
        C0886e c0886e = C0886e.f4471c;
        char[] array = this.f4497a;
        c0886e.getClass();
        Intrinsics.checkNotNullParameter(array, "array");
        Intrinsics.checkNotNullParameter(array, "array");
        synchronized (c0886e) {
            try {
                int i10 = c0886e.f4473b;
                if (array.length + i10 < C0885d.f4470a) {
                    c0886e.f4473b = i10 + array.length;
                    c0886e.f4472a.addLast(array);
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NotNull
    public final String toString() {
        return new String(this.f4497a, 0, this.f4498b);
    }

    @Override // Ke.m
    public final void writeLong(long j10) {
        c(String.valueOf(j10));
    }
}
