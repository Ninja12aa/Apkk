package okhttp3.internal;

import a6.a0;
import a6.n;
import a6.t;
import a6.u;
import g5.r;
import j$.util.DesugarCollections;
import j$.util.DesugarTimeZone;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.reflect.Field;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.b0;
import kotlin.collections.m;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.l;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.internal.http2.Header;
import okio.BufferedSource;
import okio.Source;
import okio.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s5.g;
import s5.h;
import s5.s;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
@SourceDebugExtension
/* loaded from: classes.dex */
public final class _UtilJvmKt {

    @JvmField
    @NotNull
    public static final TimeZone UTC;

    @JvmField
    public static final boolean assertionsEnabled;

    @JvmField
    @NotNull
    public static final String okHttpName;

    static {
        TimeZone timeZone = DesugarTimeZone.getTimeZone("GMT");
        h.c(timeZone);
        UTC = timeZone;
        assertionsEnabled = false;
        String name = okhttp3.a.class.getName();
        h.e(name, "getName(...)");
        okHttpName = l.j0(l.i0(name, "okhttp3."), "Client");
    }

    @NotNull
    public static final EventListener.Factory asFactory(@NotNull final EventListener eventListener) {
        h.f(eventListener, "<this>");
        return new EventListener.Factory() { // from class: okhttp3.internal.c
            @Override // okhttp3.EventListener.Factory
            public final EventListener a(Call call) {
                EventListener asFactory$lambda$0;
                asFactory$lambda$0 = _UtilJvmKt.asFactory$lambda$0(EventListener.this, call);
                return asFactory$lambda$0;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EventListener asFactory$lambda$0(EventListener eventListener, Call call) {
        h.f(call, "it");
        return eventListener;
    }

    public static final void assertLockNotHeld(@NotNull n nVar) {
        h.f(nVar, "<this>");
        if (assertionsEnabled && Thread.holdsLock(nVar)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + nVar);
        }
    }

    public static final boolean canReuseConnectionFor(@NotNull u uVar, @NotNull u uVar2) {
        h.f(uVar, "<this>");
        h.f(uVar2, "other");
        if (h.a(uVar.h(), uVar2.h()) && uVar.m() == uVar2.m() && h.a(uVar.q(), uVar2.q())) {
            return true;
        }
        return false;
    }

    public static final int checkDuration(@NotNull String str, long j6, @NotNull TimeUnit timeUnit) {
        h.f(str, "name");
        h.f(timeUnit, "unit");
        if (j6 >= 0) {
            long millis = timeUnit.toMillis(j6);
            if (millis <= 2147483647L) {
                if (millis == 0 && j6 > 0) {
                    throw new IllegalArgumentException((str + " too small").toString());
                }
                return (int) millis;
            }
            throw new IllegalArgumentException((str + " too large").toString());
        }
        throw new IllegalStateException((str + " < 0").toString());
    }

    /* renamed from: checkDuration-HG0u8IE, reason: not valid java name */
    public static final int m10checkDurationHG0u8IE(@NotNull String str, long j6) {
        h.f(str, "name");
        if (!kotlin.time.a.j(j6)) {
            long b7 = kotlin.time.a.b(j6);
            if (b7 <= 2147483647L) {
                if (b7 == 0 && kotlin.time.a.k(j6)) {
                    throw new IllegalArgumentException((str + " too small").toString());
                }
                return (int) b7;
            }
            throw new IllegalArgumentException((str + " too large").toString());
        }
        throw new IllegalStateException((str + " < 0").toString());
    }

    public static final void closeQuietly(@NotNull Socket socket) {
        h.f(socket, "<this>");
        try {
            socket.close();
        } catch (AssertionError e6) {
            throw e6;
        } catch (RuntimeException e7) {
            if (!h.a(e7.getMessage(), "bio == null")) {
                throw e7;
            }
        } catch (Exception unused) {
        }
    }

    public static final boolean discard(@NotNull Source source, int i6, @NotNull TimeUnit timeUnit) {
        h.f(source, "<this>");
        h.f(timeUnit, "timeUnit");
        try {
            return skipAll(source, i6, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    @NotNull
    public static final String format(@NotNull String str, @NotNull Object... objArr) {
        h.f(str, "format");
        h.f(objArr, "args");
        s sVar = s.f14613a;
        Locale locale = Locale.US;
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        String format = String.format(locale, str, Arrays.copyOf(copyOf, copyOf.length));
        h.e(format, "format(...)");
        return format;
    }

    public static final long headersContentLength(@NotNull a0 a0Var) {
        h.f(a0Var, "<this>");
        String a7 = a0Var.b0().a("Content-Length");
        if (a7 == null) {
            return -1L;
        }
        return _UtilCommonKt.toLongOrDefault(a7, -1L);
    }

    @SafeVarargs
    @NotNull
    public static final <T> List<T> immutableListOf(@NotNull T... tArr) {
        h.f(tArr, "elements");
        return toImmutableList(tArr);
    }

    public static final boolean isHealthy(@NotNull Socket socket, @NotNull BufferedSource bufferedSource) {
        h.f(socket, "<this>");
        h.f(bufferedSource, "source");
        try {
            int soTimeout = socket.getSoTimeout();
            try {
                socket.setSoTimeout(1);
                return !bufferedSource.u();
            } finally {
                socket.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    @NotNull
    public static final Charset readBomAsCharset(@NotNull BufferedSource bufferedSource, @NotNull Charset charset) {
        h.f(bufferedSource, "<this>");
        h.f(charset, "default");
        int s02 = bufferedSource.s0(_UtilCommonKt.getUNICODE_BOMS());
        if (s02 != -1) {
            if (s02 != 0) {
                if (s02 != 1) {
                    if (s02 != 2) {
                        if (s02 != 3) {
                            if (s02 == 4) {
                                return kotlin.text.d.f13350a.a();
                            }
                            throw new AssertionError();
                        }
                        return kotlin.text.d.f13354e;
                    }
                    return kotlin.text.d.f13350a.b();
                }
                return kotlin.text.d.f13353d;
            }
            return kotlin.text.d.f13351b;
        }
        return charset;
    }

    @Nullable
    public static final <T> T readFieldOrNull(@NotNull Object obj, @NotNull Class<T> cls, @NotNull String str) {
        T t6;
        Object readFieldOrNull;
        h.f(obj, "instance");
        h.f(cls, "fieldType");
        h.f(str, "fieldName");
        Class<?> cls2 = obj.getClass();
        while (true) {
            t6 = null;
            if (!h.a(cls2, Object.class)) {
                try {
                    Field declaredField = cls2.getDeclaredField(str);
                    declaredField.setAccessible(true);
                    Object obj2 = declaredField.get(obj);
                    if (!cls.isInstance(obj2)) {
                        break;
                    }
                    t6 = cls.cast(obj2);
                    break;
                } catch (NoSuchFieldException unused) {
                    cls2 = cls2.getSuperclass();
                    h.e(cls2, "getSuperclass(...)");
                }
            } else {
                if (h.a(str, "delegate") || (readFieldOrNull = readFieldOrNull(obj, Object.class, "delegate")) == null) {
                    return null;
                }
                return (T) readFieldOrNull(readFieldOrNull, cls, str);
            }
        }
        return t6;
    }

    public static final boolean skipAll(@NotNull Source source, int i6, @NotNull TimeUnit timeUnit) {
        h.f(source, "<this>");
        h.f(timeUnit, "timeUnit");
        long nanoTime = System.nanoTime();
        long deadlineNanoTime = source.timeout().hasDeadline() ? source.timeout().deadlineNanoTime() - nanoTime : Long.MAX_VALUE;
        source.timeout().deadlineNanoTime(Math.min(deadlineNanoTime, timeUnit.toNanos(i6)) + nanoTime);
        try {
            e eVar = new e();
            while (source.read(eVar, 8192L) != -1) {
                eVar.b();
            }
            if (deadlineNanoTime == Long.MAX_VALUE) {
                source.timeout().clearDeadline();
                return true;
            }
            source.timeout().deadlineNanoTime(nanoTime + deadlineNanoTime);
            return true;
        } catch (InterruptedIOException unused) {
            if (deadlineNanoTime == Long.MAX_VALUE) {
                source.timeout().clearDeadline();
                return false;
            }
            source.timeout().deadlineNanoTime(nanoTime + deadlineNanoTime);
            return false;
        } catch (Throwable th) {
            if (deadlineNanoTime == Long.MAX_VALUE) {
                source.timeout().clearDeadline();
            } else {
                source.timeout().deadlineNanoTime(nanoTime + deadlineNanoTime);
            }
            throw th;
        }
    }

    @NotNull
    public static final ThreadFactory threadFactory(@NotNull final String str, final boolean z6) {
        h.f(str, "name");
        return new ThreadFactory() { // from class: okhttp3.internal.d
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                Thread threadFactory$lambda$0;
                threadFactory$lambda$0 = _UtilJvmKt.threadFactory$lambda$0(str, z6, runnable);
                return threadFactory$lambda$0;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread threadFactory$lambda$0(String str, boolean z6, Runnable runnable) {
        Thread thread = new Thread(runnable, str);
        thread.setDaemon(z6);
        return thread;
    }

    public static final void threadName(@NotNull String str, @NotNull Function0<r> function0) {
        h.f(str, "name");
        h.f(function0, "block");
        Thread currentThread = Thread.currentThread();
        String name = currentThread.getName();
        currentThread.setName(str);
        try {
            function0.invoke();
        } finally {
            g.b(1);
            currentThread.setName(name);
            g.a(1);
        }
    }

    @NotNull
    public static final List<Header> toHeaderList(@NotNull t tVar) {
        h.f(tVar, "<this>");
        v5.c i6 = v5.d.i(0, tVar.size());
        ArrayList arrayList = new ArrayList(m.t(i6, 10));
        Iterator it = i6.iterator();
        while (it.hasNext()) {
            int nextInt = ((b0) it).nextInt();
            arrayList.add(new Header(tVar.c(nextInt), tVar.f(nextInt)));
        }
        return arrayList;
    }

    @NotNull
    public static final t toHeaders(@NotNull List<Header> list) {
        h.f(list, "<this>");
        t.a aVar = new t.a();
        for (Header header : list) {
            aVar.d(header.component1().F(), header.component2().F());
        }
        return aVar.e();
    }

    @NotNull
    public static final String toHexString(long j6) {
        String hexString = Long.toHexString(j6);
        h.e(hexString, "toHexString(...)");
        return hexString;
    }

    @NotNull
    public static final String toHostHeader(@NotNull u uVar, boolean z6) {
        String h6;
        h.f(uVar, "<this>");
        if (l.H(uVar.h(), ":", false, 2, null)) {
            h6 = '[' + uVar.h() + ']';
        } else {
            h6 = uVar.h();
        }
        if (!z6 && uVar.m() == u.f341j.b(uVar.q())) {
            return h6;
        }
        return h6 + ':' + uVar.m();
    }

    public static /* synthetic */ String toHostHeader$default(u uVar, boolean z6, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z6 = false;
        }
        return toHostHeader(uVar, z6);
    }

    @NotNull
    public static final <T> List<T> toImmutableList(@NotNull List<? extends T> list) {
        h.f(list, "<this>");
        if (list.isEmpty()) {
            return m.j();
        }
        if (list.size() == 1) {
            List<T> singletonList = Collections.singletonList(list.get(0));
            h.e(singletonList, "singletonList(...)");
            return singletonList;
        }
        Object[] array = list.toArray();
        h.e(array, "toArray(...)");
        List<T> unmodifiableList = DesugarCollections.unmodifiableList(kotlin.collections.g.c(array));
        h.e(unmodifiableList, "unmodifiableList(...)");
        h.d(unmodifiableList, "null cannot be cast to non-null type kotlin.collections.List<T of okhttp3.internal._UtilJvmKt.toImmutableList>");
        return unmodifiableList;
    }

    @NotNull
    public static final <T> List<T> unmodifiable(@NotNull List<? extends T> list) {
        h.f(list, "<this>");
        List<T> unmodifiableList = DesugarCollections.unmodifiableList(list);
        h.e(unmodifiableList, "unmodifiableList(...)");
        return unmodifiableList;
    }

    @NotNull
    public static final String toHexString(int i6) {
        String hexString = Integer.toHexString(i6);
        h.e(hexString, "toHexString(...)");
        return hexString;
    }

    @NotNull
    public static final <T> Set<T> unmodifiable(@NotNull Set<? extends T> set) {
        h.f(set, "<this>");
        Set<T> unmodifiableSet = DesugarCollections.unmodifiableSet(set);
        h.e(unmodifiableSet, "unmodifiableSet(...)");
        return unmodifiableSet;
    }

    @NotNull
    public static final <K, V> Map<K, V> unmodifiable(@NotNull Map<K, ? extends V> map) {
        h.f(map, "<this>");
        Map<K, V> unmodifiableMap = DesugarCollections.unmodifiableMap(map);
        h.e(unmodifiableMap, "unmodifiableMap(...)");
        return unmodifiableMap;
    }

    public static final void closeQuietly(@NotNull ServerSocket serverSocket) {
        h.f(serverSocket, "<this>");
        try {
            serverSocket.close();
        } catch (RuntimeException e6) {
            throw e6;
        } catch (Exception unused) {
        }
    }

    @NotNull
    public static final <T> List<T> toImmutableList(@Nullable T[] tArr) {
        if (tArr != null && tArr.length != 0) {
            if (tArr.length == 1) {
                List<T> singletonList = Collections.singletonList(tArr[0]);
                h.e(singletonList, "singletonList(...)");
                return singletonList;
            }
            List<T> unmodifiableList = DesugarCollections.unmodifiableList(kotlin.collections.g.c((Object[]) tArr.clone()));
            h.e(unmodifiableList, "unmodifiableList(...)");
            return unmodifiableList;
        }
        return m.j();
    }

    public static final void skipAll(@NotNull BufferedSource bufferedSource) {
        h.f(bufferedSource, "<this>");
        while (!bufferedSource.u()) {
            bufferedSource.skip(bufferedSource.a().size());
        }
    }
}
