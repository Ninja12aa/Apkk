package o0;

import android.os.Build;
import android.os.StrictMode;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class a implements Closeable {

    /* renamed from: b, reason: collision with root package name */
    private final File f13958b;

    /* renamed from: e, reason: collision with root package name */
    private final File f13959e;

    /* renamed from: f, reason: collision with root package name */
    private final File f13960f;

    /* renamed from: g, reason: collision with root package name */
    private final File f13961g;

    /* renamed from: h, reason: collision with root package name */
    private final int f13962h;

    /* renamed from: i, reason: collision with root package name */
    private long f13963i;

    /* renamed from: j, reason: collision with root package name */
    private final int f13964j;

    /* renamed from: l, reason: collision with root package name */
    private Writer f13966l;

    /* renamed from: n, reason: collision with root package name */
    private int f13968n;

    /* renamed from: k, reason: collision with root package name */
    private long f13965k = 0;

    /* renamed from: m, reason: collision with root package name */
    private final LinkedHashMap f13967m = new LinkedHashMap(0, 0.75f, true);

    /* renamed from: o, reason: collision with root package name */
    private long f13969o = 0;

    /* renamed from: p, reason: collision with root package name */
    final ThreadPoolExecutor f13970p = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b(null));

    /* renamed from: q, reason: collision with root package name */
    private final Callable f13971q = new CallableC0155a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* renamed from: o0.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class CallableC0155a implements Callable {
        CallableC0155a() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            synchronized (a.this) {
                try {
                    if (a.this.f13966l != null) {
                        a.this.E0();
                        if (a.this.w0()) {
                            a.this.B0();
                            a.this.f13968n = 0;
                        }
                        return null;
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    private static final class b implements ThreadFactory {
        private b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }

        /* synthetic */ b(CallableC0155a callableC0155a) {
            this();
        }
    }

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public final class c {

        /* renamed from: a, reason: collision with root package name */
        private final d f13973a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean[] f13974b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f13975c;

        /* synthetic */ c(a aVar, d dVar, CallableC0155a callableC0155a) {
            this(dVar);
        }

        public void a() {
            a.this.b0(this, false);
        }

        public void b() {
            if (!this.f13975c) {
                try {
                    a();
                } catch (IOException unused) {
                }
            }
        }

        public void e() {
            a.this.b0(this, true);
            this.f13975c = true;
        }

        public File f(int i6) {
            File k6;
            synchronized (a.this) {
                try {
                    if (this.f13973a.f13982f == this) {
                        if (!this.f13973a.f13981e) {
                            this.f13974b[i6] = true;
                        }
                        k6 = this.f13973a.k(i6);
                        a.this.f13958b.mkdirs();
                    } else {
                        throw new IllegalStateException();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return k6;
        }

        private c(d dVar) {
            this.f13973a = dVar;
            this.f13974b = dVar.f13981e ? null : new boolean[a.this.f13964j];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public final class d {

        /* renamed from: a, reason: collision with root package name */
        private final String f13977a;

        /* renamed from: b, reason: collision with root package name */
        private final long[] f13978b;

        /* renamed from: c, reason: collision with root package name */
        File[] f13979c;

        /* renamed from: d, reason: collision with root package name */
        File[] f13980d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f13981e;

        /* renamed from: f, reason: collision with root package name */
        private c f13982f;

        /* renamed from: g, reason: collision with root package name */
        private long f13983g;

        /* synthetic */ d(a aVar, String str, CallableC0155a callableC0155a) {
            this(str);
        }

        private IOException m(String[] strArr) {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void n(String[] strArr) {
            if (strArr.length == a.this.f13964j) {
                for (int i6 = 0; i6 < strArr.length; i6++) {
                    try {
                        this.f13978b[i6] = Long.parseLong(strArr[i6]);
                    } catch (NumberFormatException unused) {
                        throw m(strArr);
                    }
                }
                return;
            }
            throw m(strArr);
        }

        public File j(int i6) {
            return this.f13979c[i6];
        }

        public File k(int i6) {
            return this.f13980d[i6];
        }

        public String l() {
            StringBuilder sb = new StringBuilder();
            for (long j6 : this.f13978b) {
                sb.append(' ');
                sb.append(j6);
            }
            return sb.toString();
        }

        private d(String str) {
            this.f13977a = str;
            this.f13978b = new long[a.this.f13964j];
            this.f13979c = new File[a.this.f13964j];
            this.f13980d = new File[a.this.f13964j];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i6 = 0; i6 < a.this.f13964j; i6++) {
                sb.append(i6);
                this.f13979c[i6] = new File(a.this.f13958b, sb.toString());
                sb.append(".tmp");
                this.f13980d[i6] = new File(a.this.f13958b, sb.toString());
                sb.setLength(length);
            }
        }
    }

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public final class e {

        /* renamed from: a, reason: collision with root package name */
        private final String f13985a;

        /* renamed from: b, reason: collision with root package name */
        private final long f13986b;

        /* renamed from: c, reason: collision with root package name */
        private final long[] f13987c;

        /* renamed from: d, reason: collision with root package name */
        private final File[] f13988d;

        /* synthetic */ e(a aVar, String str, long j6, File[] fileArr, long[] jArr, CallableC0155a callableC0155a) {
            this(str, j6, fileArr, jArr);
        }

        public File a(int i6) {
            return this.f13988d[i6];
        }

        private e(String str, long j6, File[] fileArr, long[] jArr) {
            this.f13985a = str;
            this.f13986b = j6;
            this.f13988d = fileArr;
            this.f13987c = jArr;
        }
    }

    private a(File file, int i6, int i7, long j6) {
        this.f13958b = file;
        this.f13962h = i6;
        this.f13959e = new File(file, "journal");
        this.f13960f = new File(file, "journal.tmp");
        this.f13961g = new File(file, "journal.bkp");
        this.f13964j = i7;
        this.f13963i = j6;
    }

    private void A0(String str) {
        String substring;
        int indexOf = str.indexOf(32);
        if (indexOf != -1) {
            int i6 = indexOf + 1;
            int indexOf2 = str.indexOf(32, i6);
            if (indexOf2 == -1) {
                substring = str.substring(i6);
                if (indexOf == 6 && str.startsWith("REMOVE")) {
                    this.f13967m.remove(substring);
                    return;
                }
            } else {
                substring = str.substring(i6, indexOf2);
            }
            d dVar = (d) this.f13967m.get(substring);
            CallableC0155a callableC0155a = null;
            if (dVar == null) {
                dVar = new d(this, substring, callableC0155a);
                this.f13967m.put(substring, dVar);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith("CLEAN")) {
                String[] split = str.substring(indexOf2 + 1).split(" ");
                dVar.f13981e = true;
                dVar.f13982f = null;
                dVar.n(split);
                return;
            }
            if (indexOf2 == -1 && indexOf == 5 && str.startsWith("DIRTY")) {
                dVar.f13982f = new c(this, dVar, callableC0155a);
                return;
            }
            if (indexOf2 == -1 && indexOf == 4 && str.startsWith("READ")) {
                return;
            }
            throw new IOException("unexpected journal line: " + str);
        }
        throw new IOException("unexpected journal line: " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void B0() {
        try {
            Writer writer = this.f13966l;
            if (writer != null) {
                W(writer);
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f13960f), o0.c.f13996a));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write("1");
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f13962h));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f13964j));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (d dVar : this.f13967m.values()) {
                    if (dVar.f13982f != null) {
                        bufferedWriter.write("DIRTY " + dVar.f13977a + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + dVar.f13977a + dVar.l() + '\n');
                    }
                }
                W(bufferedWriter);
                if (this.f13959e.exists()) {
                    D0(this.f13959e, this.f13961g, true);
                }
                D0(this.f13960f, this.f13959e, false);
                this.f13961g.delete();
                this.f13966l = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f13959e, true), o0.c.f13996a));
            } catch (Throwable th) {
                W(bufferedWriter);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private static void D0(File file, File file2, boolean z6) {
        if (z6) {
            f0(file2);
        }
        if (file.renameTo(file2)) {
        } else {
            throw new IOException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E0() {
        while (this.f13965k > this.f13963i) {
            C0((String) ((Map.Entry) this.f13967m.entrySet().iterator().next()).getKey());
        }
    }

    private void T() {
        if (this.f13966l != null) {
        } else {
            throw new IllegalStateException("cache is closed");
        }
    }

    private static void W(Writer writer) {
        if (Build.VERSION.SDK_INT < 26) {
            writer.close();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void b0(c cVar, boolean z6) {
        d dVar = cVar.f13973a;
        if (dVar.f13982f == cVar) {
            if (z6 && !dVar.f13981e) {
                for (int i6 = 0; i6 < this.f13964j; i6++) {
                    if (cVar.f13974b[i6]) {
                        if (!dVar.k(i6).exists()) {
                            cVar.a();
                            return;
                        }
                    } else {
                        cVar.a();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i6);
                    }
                }
            }
            for (int i7 = 0; i7 < this.f13964j; i7++) {
                File k6 = dVar.k(i7);
                if (z6) {
                    if (k6.exists()) {
                        File j6 = dVar.j(i7);
                        k6.renameTo(j6);
                        long j7 = dVar.f13978b[i7];
                        long length = j6.length();
                        dVar.f13978b[i7] = length;
                        this.f13965k = (this.f13965k - j7) + length;
                    }
                } else {
                    f0(k6);
                }
            }
            this.f13968n++;
            dVar.f13982f = null;
            if (dVar.f13981e | z6) {
                dVar.f13981e = true;
                this.f13966l.append((CharSequence) "CLEAN");
                this.f13966l.append(' ');
                this.f13966l.append((CharSequence) dVar.f13977a);
                this.f13966l.append((CharSequence) dVar.l());
                this.f13966l.append('\n');
                if (z6) {
                    long j8 = this.f13969o;
                    this.f13969o = 1 + j8;
                    dVar.f13983g = j8;
                }
            } else {
                this.f13967m.remove(dVar.f13977a);
                this.f13966l.append((CharSequence) "REMOVE");
                this.f13966l.append(' ');
                this.f13966l.append((CharSequence) dVar.f13977a);
                this.f13966l.append('\n');
            }
            u0(this.f13966l);
            if (this.f13965k > this.f13963i || w0()) {
                this.f13970p.submit(this.f13971q);
            }
            return;
        }
        throw new IllegalStateException();
    }

    private static void f0(File file) {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    private synchronized c t0(String str, long j6) {
        T();
        d dVar = (d) this.f13967m.get(str);
        CallableC0155a callableC0155a = null;
        if (j6 != -1 && (dVar == null || dVar.f13983g != j6)) {
            return null;
        }
        if (dVar == null) {
            dVar = new d(this, str, callableC0155a);
            this.f13967m.put(str, dVar);
        } else if (dVar.f13982f != null) {
            return null;
        }
        c cVar = new c(this, dVar, callableC0155a);
        dVar.f13982f = cVar;
        this.f13966l.append((CharSequence) "DIRTY");
        this.f13966l.append(' ');
        this.f13966l.append((CharSequence) str);
        this.f13966l.append('\n');
        u0(this.f13966l);
        return cVar;
    }

    private static void u0(Writer writer) {
        if (Build.VERSION.SDK_INT < 26) {
            writer.flush();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean w0() {
        int i6 = this.f13968n;
        if (i6 >= 2000 && i6 >= this.f13967m.size()) {
            return true;
        }
        return false;
    }

    public static a x0(File file, int i6, int i7, long j6) {
        if (j6 > 0) {
            if (i7 > 0) {
                File file2 = new File(file, "journal.bkp");
                if (file2.exists()) {
                    File file3 = new File(file, "journal");
                    if (file3.exists()) {
                        file2.delete();
                    } else {
                        D0(file2, file3, false);
                    }
                }
                a aVar = new a(file, i6, i7, j6);
                if (aVar.f13959e.exists()) {
                    try {
                        aVar.z0();
                        aVar.y0();
                        return aVar;
                    } catch (IOException e6) {
                        System.out.println("DiskLruCache " + file + " is corrupt: " + e6.getMessage() + ", removing");
                        aVar.d0();
                    }
                }
                file.mkdirs();
                a aVar2 = new a(file, i6, i7, j6);
                aVar2.B0();
                return aVar2;
            }
            throw new IllegalArgumentException("valueCount <= 0");
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    private void y0() {
        f0(this.f13960f);
        Iterator it = this.f13967m.values().iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            int i6 = 0;
            if (dVar.f13982f != null) {
                dVar.f13982f = null;
                while (i6 < this.f13964j) {
                    f0(dVar.j(i6));
                    f0(dVar.k(i6));
                    i6++;
                }
                it.remove();
            } else {
                while (i6 < this.f13964j) {
                    this.f13965k += dVar.f13978b[i6];
                    i6++;
                }
            }
        }
    }

    private void z0() {
        o0.b bVar = new o0.b(new FileInputStream(this.f13959e), o0.c.f13996a);
        try {
            String m6 = bVar.m();
            String m7 = bVar.m();
            String m8 = bVar.m();
            String m9 = bVar.m();
            String m10 = bVar.m();
            if ("libcore.io.DiskLruCache".equals(m6) && "1".equals(m7) && Integer.toString(this.f13962h).equals(m8) && Integer.toString(this.f13964j).equals(m9) && "".equals(m10)) {
                int i6 = 0;
                while (true) {
                    try {
                        A0(bVar.m());
                        i6++;
                    } catch (EOFException unused) {
                        this.f13968n = i6 - this.f13967m.size();
                        if (bVar.j()) {
                            B0();
                        } else {
                            this.f13966l = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f13959e, true), o0.c.f13996a));
                        }
                        o0.c.a(bVar);
                        return;
                    }
                }
            } else {
                throw new IOException("unexpected journal header: [" + m6 + ", " + m7 + ", " + m9 + ", " + m10 + "]");
            }
        } catch (Throwable th) {
            o0.c.a(bVar);
            throw th;
        }
    }

    public synchronized boolean C0(String str) {
        try {
            T();
            d dVar = (d) this.f13967m.get(str);
            if (dVar != null && dVar.f13982f == null) {
                for (int i6 = 0; i6 < this.f13964j; i6++) {
                    File j6 = dVar.j(i6);
                    if (j6.exists() && !j6.delete()) {
                        throw new IOException("failed to delete " + j6);
                    }
                    this.f13965k -= dVar.f13978b[i6];
                    dVar.f13978b[i6] = 0;
                }
                this.f13968n++;
                this.f13966l.append((CharSequence) "REMOVE");
                this.f13966l.append(' ');
                this.f13966l.append((CharSequence) str);
                this.f13966l.append('\n');
                this.f13967m.remove(str);
                if (w0()) {
                    this.f13970p.submit(this.f13971q);
                }
                return true;
            }
            return false;
        } finally {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            if (this.f13966l == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.f13967m.values());
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                d dVar = (d) obj;
                if (dVar.f13982f != null) {
                    dVar.f13982f.a();
                }
            }
            E0();
            W(this.f13966l);
            this.f13966l = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public void d0() {
        close();
        o0.c.b(this.f13958b);
    }

    public c m0(String str) {
        return t0(str, -1L);
    }

    public synchronized e v0(String str) {
        Throwable th;
        try {
            try {
                T();
                d dVar = (d) this.f13967m.get(str);
                if (dVar == null) {
                    return null;
                }
                if (!dVar.f13981e) {
                    return null;
                }
                for (File file : dVar.f13979c) {
                    try {
                        if (!file.exists()) {
                            return null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
                this.f13968n++;
                this.f13966l.append((CharSequence) "READ");
                this.f13966l.append(' ');
                this.f13966l.append((CharSequence) str);
                this.f13966l.append('\n');
                if (w0()) {
                    this.f13970p.submit(this.f13971q);
                }
                return new e(this, str, dVar.f13983g, dVar.f13979c, dVar.f13978b, null);
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
    }
}
