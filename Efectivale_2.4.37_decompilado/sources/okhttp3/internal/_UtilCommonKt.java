package okhttp3.internal;

import com.onesignal.NotificationBundleProcessor;
import g5.r;
import java.io.Closeable;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.g;
import kotlin.collections.m;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.l;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Sink;
import okio.e;
import okio.f;
import okio.j;
import okio.m0;
import okio.o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s5.h;
import s5.t;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
@SourceDebugExtension
/* loaded from: classes.dex */
public final class _UtilCommonKt {

    @JvmField
    @NotNull
    public static final byte[] EMPTY_BYTE_ARRAY = new byte[0];

    @NotNull
    private static final m0 UNICODE_BOMS;

    @NotNull
    public static final String USER_AGENT = "okhttp/5.3.0";

    static {
        m0.a aVar = m0.f14202g;
        f.a aVar2 = f.f14177g;
        UNICODE_BOMS = aVar.d(aVar2.b("efbbbf"), aVar2.b("feff"), aVar2.b("fffe0000"), aVar2.b("fffe"), aVar2.b("0000feff"));
    }

    public static final <E> void addIfAbsent(@NotNull List<E> list, E e6) {
        h.f(list, "<this>");
        if (!list.contains(e6)) {
            list.add(e6);
        }
    }

    public static final int and(byte b7, int i6) {
        return b7 & i6;
    }

    public static final void checkOffsetAndCount(long j6, long j7, long j8) {
        if ((j7 | j8) >= 0 && j7 <= j6 && j6 - j7 >= j8) {
            return;
        }
        throw new ArrayIndexOutOfBoundsException("length=" + j6 + ", offset=" + j7 + ", count=" + j7);
    }

    public static final void closeQuietly(@NotNull Closeable closeable) {
        h.f(closeable, "<this>");
        try {
            closeable.close();
        } catch (RuntimeException e6) {
            throw e6;
        } catch (Exception unused) {
        }
    }

    @NotNull
    public static final String[] concat(@NotNull String[] strArr, @NotNull String str) {
        h.f(strArr, "<this>");
        h.f(str, "value");
        Object[] copyOf = Arrays.copyOf(strArr, strArr.length + 1);
        h.e(copyOf, "copyOf(...)");
        String[] strArr2 = (String[]) copyOf;
        strArr2[g.s(strArr2)] = str;
        return strArr2;
    }

    public static final void deleteContents(@NotNull j jVar, @NotNull o0 o0Var) {
        h.f(jVar, "<this>");
        h.f(o0Var, "directory");
        try {
            IOException iOException = null;
            for (o0 o0Var2 : jVar.list(o0Var)) {
                try {
                    if (jVar.metadata(o0Var2).e()) {
                        deleteContents(jVar, o0Var2);
                    }
                    jVar.delete(o0Var2);
                } catch (IOException e6) {
                    if (iOException == null) {
                        iOException = e6;
                    }
                }
            }
            if (iOException != null) {
                throw iOException;
            }
        } catch (FileNotFoundException unused) {
        }
    }

    public static final void deleteIfExists(@NotNull j jVar, @NotNull o0 o0Var) {
        h.f(jVar, "<this>");
        h.f(o0Var, "path");
        try {
            jVar.delete(o0Var);
        } catch (FileNotFoundException unused) {
        }
    }

    public static final int delimiterOffset(@NotNull String str, @NotNull String str2, int i6, int i7) {
        h.f(str, "<this>");
        h.f(str2, "delimiters");
        while (i6 < i7) {
            if (l.G(str2, str.charAt(i6), false, 2, null)) {
                return i6;
            }
            i6++;
        }
        return i7;
    }

    public static /* synthetic */ int delimiterOffset$default(String str, String str2, int i6, int i7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i6 = 0;
        }
        if ((i8 & 4) != 0) {
            i7 = str.length();
        }
        return delimiterOffset(str, str2, i6, i7);
    }

    @NotNull
    public static final <T> List<T> filterList(@NotNull Iterable<? extends T> iterable, @NotNull Function1<? super T, Boolean> function1) {
        h.f(iterable, "<this>");
        h.f(function1, "predicate");
        List<T> j6 = m.j();
        for (T t6 : iterable) {
            if (((Boolean) function1.invoke(t6)).booleanValue()) {
                if (j6.isEmpty()) {
                    j6 = new ArrayList<>();
                }
                h.d(j6, "null cannot be cast to non-null type kotlin.collections.MutableList<T of okhttp3.internal._UtilCommonKt.filterList>");
                t.a(j6).add(t6);
            }
        }
        return j6;
    }

    @NotNull
    public static final m0 getUNICODE_BOMS() {
        return UNICODE_BOMS;
    }

    public static final boolean hasIntersection(@NotNull String[] strArr, @Nullable String[] strArr2, @NotNull Comparator<? super String> comparator) {
        h.f(strArr, "<this>");
        h.f(comparator, "comparator");
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            for (String str : strArr) {
                for (String str2 : strArr2) {
                    if (comparator.compare(str, str2) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final void ignoreIoExceptions(@NotNull Function0<r> function0) {
        h.f(function0, "block");
        try {
            function0.invoke();
        } catch (IOException unused) {
        }
    }

    public static final int indexOf(@NotNull String[] strArr, @NotNull String str, @NotNull Comparator<String> comparator) {
        h.f(strArr, "<this>");
        h.f(str, "value");
        h.f(comparator, "comparator");
        int length = strArr.length;
        for (int i6 = 0; i6 < length; i6++) {
            if (comparator.compare(strArr[i6], str) == 0) {
                return i6;
            }
        }
        return -1;
    }

    public static final int indexOfControlOrNonAscii(@NotNull String str) {
        h.f(str, "<this>");
        int length = str.length();
        for (int i6 = 0; i6 < length; i6++) {
            char charAt = str.charAt(i6);
            if (h.h(charAt, 31) <= 0 || h.h(charAt, 127) >= 0) {
                return i6;
            }
        }
        return -1;
    }

    public static final int indexOfFirstNonAsciiWhitespace(@NotNull String str, int i6, int i7) {
        h.f(str, "<this>");
        while (i6 < i7) {
            char charAt = str.charAt(i6);
            if (charAt != '\t' && charAt != '\n' && charAt != '\f' && charAt != '\r' && charAt != ' ') {
                return i6;
            }
            i6++;
        }
        return i7;
    }

    public static /* synthetic */ int indexOfFirstNonAsciiWhitespace$default(String str, int i6, int i7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i6 = 0;
        }
        if ((i8 & 2) != 0) {
            i7 = str.length();
        }
        return indexOfFirstNonAsciiWhitespace(str, i6, i7);
    }

    public static final int indexOfLastNonAsciiWhitespace(@NotNull String str, int i6, int i7) {
        h.f(str, "<this>");
        int i8 = i7 - 1;
        if (i6 <= i8) {
            while (true) {
                char charAt = str.charAt(i8);
                if (charAt != '\t' && charAt != '\n' && charAt != '\f' && charAt != '\r' && charAt != ' ') {
                    return i8 + 1;
                }
                if (i8 == i6) {
                    break;
                }
                i8--;
            }
        }
        return i6;
    }

    public static /* synthetic */ int indexOfLastNonAsciiWhitespace$default(String str, int i6, int i7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i6 = 0;
        }
        if ((i8 & 2) != 0) {
            i7 = str.length();
        }
        return indexOfLastNonAsciiWhitespace(str, i6, i7);
    }

    public static final int indexOfNonWhitespace(@NotNull String str, int i6) {
        h.f(str, "<this>");
        int length = str.length();
        while (i6 < length) {
            char charAt = str.charAt(i6);
            if (charAt != ' ' && charAt != '\t') {
                return i6;
            }
            i6++;
        }
        return str.length();
    }

    public static /* synthetic */ int indexOfNonWhitespace$default(String str, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i6 = 0;
        }
        return indexOfNonWhitespace(str, i6);
    }

    @NotNull
    public static final <T> List<T> interleave(@NotNull Iterable<? extends T> iterable, @NotNull Iterable<? extends T> iterable2) {
        h.f(iterable, NotificationBundleProcessor.PUSH_ADDITIONAL_DATA_KEY);
        h.f(iterable2, "b");
        Iterator<? extends T> it = iterable.iterator();
        Iterator<? extends T> it2 = iterable2.iterator();
        List c7 = m.c();
        while (true) {
            if (!it.hasNext() && !it2.hasNext()) {
                return m.a(c7);
            }
            if (it.hasNext()) {
                c7.add(it.next());
            }
            if (it2.hasNext()) {
                c7.add(it2.next());
            }
        }
    }

    @NotNull
    public static final String[] intersect(@NotNull String[] strArr, @NotNull String[] strArr2, @NotNull Comparator<? super String> comparator) {
        h.f(strArr, "<this>");
        h.f(strArr2, "other");
        h.f(comparator, "comparator");
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            int length = strArr2.length;
            int i6 = 0;
            while (true) {
                if (i6 >= length) {
                    break;
                }
                if (comparator.compare(str, strArr2[i6]) == 0) {
                    arrayList.add(str);
                    break;
                }
                i6++;
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean isCivilized(@NotNull j jVar, @NotNull o0 o0Var) {
        Throwable th;
        h.f(jVar, "<this>");
        h.f(o0Var, "file");
        Sink sink = jVar.sink(o0Var);
        try {
            try {
                jVar.delete(o0Var);
                if (sink != null) {
                    try {
                        sink.close();
                    } catch (Throwable unused) {
                    }
                }
                return true;
            } catch (IOException unused2) {
                r rVar = r.f11914a;
                if (sink != null) {
                    try {
                        sink.close();
                    } catch (Throwable th2) {
                        th = th2;
                        if (th == null) {
                        }
                    }
                }
                th = null;
                if (th == null) {
                    jVar.delete(o0Var);
                    return false;
                }
                throw th;
            }
        } catch (Throwable th3) {
            if (sink != null) {
                try {
                    sink.close();
                } catch (Throwable th4) {
                    g5.b.a(th3, th4);
                }
            }
            th = th3;
            if (th == null) {
            }
        }
    }

    public static final boolean isSensitiveHeader(@NotNull String str) {
        h.f(str, "name");
        if (l.r(str, "Authorization", true) || l.r(str, "Cookie", true) || l.r(str, "Proxy-Authorization", true) || l.r(str, "Set-Cookie", true)) {
            return true;
        }
        return false;
    }

    public static final int parseHexDigit(char c7) {
        if ('0' <= c7 && c7 < ':') {
            return c7 - '0';
        }
        if ('a' <= c7 && c7 < 'g') {
            return c7 - 'W';
        }
        if ('A' <= c7 && c7 < 'G') {
            return c7 - '7';
        }
        return -1;
    }

    public static final int readMedium(@NotNull BufferedSource bufferedSource) {
        h.f(bufferedSource, "<this>");
        return and(bufferedSource.readByte(), 255) | (and(bufferedSource.readByte(), 255) << 16) | (and(bufferedSource.readByte(), 255) << 8);
    }

    public static final int skipAll(@NotNull e eVar, byte b7) {
        h.f(eVar, "<this>");
        int i6 = 0;
        while (!eVar.u() && eVar.R(0L) == b7) {
            i6++;
            eVar.readByte();
        }
        return i6;
    }

    public static final long toLongOrDefault(@NotNull String str, long j6) {
        h.f(str, "<this>");
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return j6;
        }
    }

    public static final int toNonNegativeInt(@Nullable String str, int i6) {
        if (str != null) {
            try {
                long parseLong = Long.parseLong(str);
                if (parseLong > 2147483647L) {
                    return Integer.MAX_VALUE;
                }
                if (parseLong < 0) {
                    return 0;
                }
                return (int) parseLong;
            } catch (NumberFormatException unused) {
            }
        }
        return i6;
    }

    @NotNull
    public static final String trimSubstring(@NotNull String str, int i6, int i7) {
        h.f(str, "<this>");
        int indexOfFirstNonAsciiWhitespace = indexOfFirstNonAsciiWhitespace(str, i6, i7);
        String substring = str.substring(indexOfFirstNonAsciiWhitespace, indexOfLastNonAsciiWhitespace(str, indexOfFirstNonAsciiWhitespace, i7));
        h.e(substring, "substring(...)");
        return substring;
    }

    public static /* synthetic */ String trimSubstring$default(String str, int i6, int i7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i6 = 0;
        }
        if ((i8 & 2) != 0) {
            i7 = str.length();
        }
        return trimSubstring(str, i6, i7);
    }

    @NotNull
    public static final Throwable withSuppressed(@NotNull Exception exc, @NotNull List<? extends Exception> list) {
        h.f(exc, "<this>");
        h.f(list, "suppressed");
        Iterator<? extends Exception> it = list.iterator();
        while (it.hasNext()) {
            g5.b.a(exc, it.next());
        }
        return exc;
    }

    public static final void writeMedium(@NotNull BufferedSink bufferedSink, int i6) {
        h.f(bufferedSink, "<this>");
        bufferedSink.writeByte((i6 >>> 16) & 255);
        bufferedSink.writeByte((i6 >>> 8) & 255);
        bufferedSink.writeByte(i6 & 255);
    }

    public static final int and(short s6, int i6) {
        return s6 & i6;
    }

    public static final int delimiterOffset(@NotNull String str, char c7, int i6, int i7) {
        h.f(str, "<this>");
        while (i6 < i7) {
            if (str.charAt(i6) == c7) {
                return i6;
            }
            i6++;
        }
        return i7;
    }

    public static final long and(int i6, long j6) {
        return j6 & i6;
    }

    public static /* synthetic */ int delimiterOffset$default(String str, char c7, int i6, int i7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i6 = 0;
        }
        if ((i8 & 4) != 0) {
            i7 = str.length();
        }
        return delimiterOffset(str, c7, i6, i7);
    }
}
