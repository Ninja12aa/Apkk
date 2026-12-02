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

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class a implements Closeable {

    /* renamed from: b, reason: collision with root package name */
    private final File f13961b;

    /* renamed from: e, reason: collision with root package name */
    private final File f13962e;

    /* renamed from: f, reason: collision with root package name */
    private final File f13963f;

    /* renamed from: g, reason: collision with root package name */
    private final File f13964g;

    /* renamed from: h, reason: collision with root package name */
    private final int f13965h;

    /* renamed from: i, reason: collision with root package name */
    private long f13966i;

    /* renamed from: j, reason: collision with root package name */
    private final int f13967j;

    /* renamed from: l, reason: collision with root package name */
    private Writer f13969l;

    /* renamed from: n, reason: collision with root package name */
    private int f13971n;

    /* renamed from: k, reason: collision with root package name */
    private long f13968k = 0;

    /* renamed from: m, reason: collision with root package name */
    private final LinkedHashMap f13970m = new LinkedHashMap(0, 0.75f, true);

    /* renamed from: o, reason: collision with root package name */
    private long f13972o = 0;

    /* renamed from: p, reason: collision with root package name */
    final ThreadPoolExecutor f13973p = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b(null));

    /* renamed from: q, reason: collision with root package name */
    private final Callable f13974q = new CallableC0155a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
                    if (a.this.f13969l != null) {
                        a.this.E0();
                        if (a.this.w0()) {
                            a.this.B0();
                            a.this.f13971n = 0;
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

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public final class c {

        /* renamed from: a, reason: collision with root package name */
        private final d f13976a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean[] f13977b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f13978c;

        /* synthetic */ c(a aVar, d dVar, CallableC0155a callableC0155a) {
            this(dVar);
        }

        public void a() {
            a.this.b0(this, false);
        }

        public void b() {
            if (!this.f13978c) {
                try {
                    a();
                } catch (IOException unused) {
                }
            }
        }

        public void e() {
            a.this.b0(this, true);
            this.f13978c = true;
        }

        public File f(int i6) {
            File k6;
            synchronized (a.this) {
                try {
                    if (this.f13976a.f13985f == this) {
                        if (!this.f13976a.f13984e) {
                            this.f13977b[i6] = true;
                        }
                        k6 = this.f13976a.k(i6);
                        a.this.f13961b.mkdirs();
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
            this.f13976a = dVar;
            this.f13977b = dVar.f13984e ? null : new boolean[a.this.f13967j];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public final class d {

        /* renamed from: a, reason: collision with root package name */
        private final String f13980a;

        /* renamed from: b, reason: collision with root package name */
        private final long[] f13981b;

        /* renamed from: c, reason: collision with root package name */
        File[] f13982c;

        /* renamed from: d, reason: collision with root package name */
        File[] f13983d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f13984e;

        /* renamed from: f, reason: collision with root package name */
        private c f13985f;

        /* renamed from: g, reason: collision with root package name */
        private long f13986g;

        /* synthetic */ d(a aVar, String str, CallableC0155a callableC0155a) {
            this(str);
        }

        private IOException m(String[] strArr) {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void n(String[] strArr) {
            if (strArr.length == a.this.f13967j) {
                for (int i6 = 0; i6 < strArr.length; i6++) {
                    try {
                        this.f13981b[i6] = Long.parseLong(strArr[i6]);
                    } catch (NumberFormatException unused) {
                        throw m(strArr);
                    }
                }
                return;
            }
            throw m(strArr);
        }

        public File j(int i6) {
            return this.f13982c[i6];
        }

        public File k(int i6) {
            return this.f13983d[i6];
        }

        public String l() {
            StringBuilder sb = new StringBuilder();
            for (long j6 : this.f13981b) {
                sb.append(' ');
                sb.append(j6);
            }
            return sb.toString();
        }

        private d(String str) {
            this.f13980a = str;
            this.f13981b = new long[a.this.f13967j];
            this.f13982c = new File[a.this.f13967j];
            this.f13983d = new File[a.this.f13967j];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i6 = 0; i6 < a.this.f13967j; i6++) {
                sb.append(i6);
                this.f13982c[i6] = new File(a.this.f13961b, sb.toString());
                sb.append(".tmp");
                this.f13983d[i6] = new File(a.this.f13961b, sb.toString());
                sb.setLength(length);
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public final class e {

        /* renamed from: a, reason: collision with root package name */
        private final String f13988a;

        /* renamed from: b, reason: collision with root package name */
        private final long f13989b;

        /* renamed from: c, reason: collision with root package name */
        private final long[] f13990c;

        /* renamed from: d, reason: collision with root package name */
        private final File[] f13991d;

        /* synthetic */ e(a aVar, String str, long j6, File[] fileArr, long[] jArr, CallableC0155a callableC0155a) {
            this(str, j6, fileArr, jArr);
        }

        public File a(int i6) {
            return this.f13991d[i6];
        }

        private e(String str, long j6, File[] fileArr, long[] jArr) {
            this.f13988a = str;
            this.f13989b = j6;
            this.f13991d = fileArr;
            this.f13990c = jArr;
        }
    }

    private a(File file, int i6, int i7, long j6) {
        this.f13961b = file;
        this.f13965h = i6;
        this.f13962e = new File(file, "journal");
        this.f13963f = new File(file, "journal.tmp");
        this.f13964g = new File(file, "journal.bkp");
        this.f13967j = i7;
        this.f13966i = j6;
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
                    this.f13970m.remove(substring);
                    return;
                }
            } else {
                substring = str.substring(i6, indexOf2);
            }
            d dVar = (d) this.f13970m.get(substring);
            CallableC0155a callableC0155a = null;
            if (dVar == null) {
                dVar = new d(this, substring, callableC0155a);
                this.f13970m.put(substring, dVar);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith("CLEAN")) {
                String[] split = str.substring(indexOf2 + 1).split(" ");
                dVar.f13984e = true;
                dVar.f13985f = null;
                dVar.n(split);
                return;
            }
            if (indexOf2 == -1 && indexOf == 5 && str.startsWith("DIRTY")) {
                dVar.f13985f = new c(this, dVar, callableC0155a);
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
            Writer writer = this.f13969l;
            if (writer != null) {
                W(writer);
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f13963f), o0.c.f13999a));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write("1");
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f13965h));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f13967j));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (d dVar : this.f13970m.values()) {
                    if (dVar.f13985f != null) {
                        bufferedWriter.write("DIRTY " + dVar.f13980a + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + dVar.f13980a + dVar.l() + '\n');
                    }
                }
                W(bufferedWriter);
                if (this.f13962e.exists()) {
                    D0(this.f13962e, this.f13964g, true);
                }
                D0(this.f13963f, this.f13962e, false);
                this.f13964g.delete();
                this.f13969l = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f13962e, true), o0.c.f13999a));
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
        while (this.f13968k > this.f13966i) {
            C0((String) ((Map.Entry) this.f13970m.entrySet().iterator().next()).getKey());
        }
    }

    private void T() {
        if (this.f13969l != null) {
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
        d dVar = cVar.f13976a;
        if (dVar.f13985f == cVar) {
            if (z6 && !dVar.f13984e) {
                for (int i6 = 0; i6 < this.f13967j; i6++) {
                    if (cVar.f13977b[i6]) {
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
            for (int i7 = 0; i7 < this.f13967j; i7++) {
                File k6 = dVar.k(i7);
                if (z6) {
                    if (k6.exists()) {
                        File j6 = dVar.j(i7);
                        k6.renameTo(j6);
                        long j7 = dVar.f13981b[i7];
                        long length = j6.length();
                        dVar.f13981b[i7] = length;
                        this.f13968k = (this.f13968k - j7) + length;
                    }
                } else {
                    f0(k6);
                }
            }
            this.f13971n++;
            dVar.f13985f = null;
            if (dVar.f13984e | z6) {
                dVar.f13984e = true;
                this.f13969l.append((CharSequence) "CLEAN");
                this.f13969l.append(' ');
                this.f13969l.append((CharSequence) dVar.f13980a);
                this.f13969l.append((CharSequence) dVar.l());
                this.f13969l.append('\n');
                if (z6) {
                    long j8 = this.f13972o;
                    this.f13972o = 1 + j8;
                    dVar.f13986g = j8;
                }
            } else {
                this.f13970m.remove(dVar.f13980a);
                this.f13969l.append((CharSequence) "REMOVE");
                this.f13969l.append(' ');
                this.f13969l.append((CharSequence) dVar.f13980a);
                this.f13969l.append('\n');
            }
            u0(this.f13969l);
            if (this.f13968k > this.f13966i || w0()) {
                this.f13973p.submit(this.f13974q);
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
        d dVar = (d) this.f13970m.get(str);
        CallableC0155a callableC0155a = null;
        if (j6 != -1 && (dVar == null || dVar.f13986g != j6)) {
            return null;
        }
        if (dVar == null) {
            dVar = new d(this, str, callableC0155a);
            this.f13970m.put(str, dVar);
        } else if (dVar.f13985f != null) {
            return null;
        }
        c cVar = new c(this, dVar, callableC0155a);
        dVar.f13985f = cVar;
        this.f13969l.append((CharSequence) "DIRTY");
        this.f13969l.append(' ');
        this.f13969l.append((CharSequence) str);
        this.f13969l.append('\n');
        u0(this.f13969l);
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
        int i6 = this.f13971n;
        if (i6 >= 2000 && i6 >= this.f13970m.size()) {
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
                if (aVar.f13962e.exists()) {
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
        f0(this.f13963f);
        Iterator it = this.f13970m.values().iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            int i6 = 0;
            if (dVar.f13985f != null) {
                dVar.f13985f = null;
                while (i6 < this.f13967j) {
                    f0(dVar.j(i6));
                    f0(dVar.k(i6));
                    i6++;
                }
                it.remove();
            } else {
                while (i6 < this.f13967j) {
                    this.f13968k += dVar.f13981b[i6];
                    i6++;
                }
            }
        }
    }

    private void z0() {
        o0.b bVar = new o0.b(new FileInputStream(this.f13962e), o0.c.f13999a);
        try {
            String m6 = bVar.m();
            String m7 = bVar.m();
            String m8 = bVar.m();
            String m9 = bVar.m();
            String m10 = bVar.m();
            if ("libcore.io.DiskLruCache".equals(m6) && "1".equals(m7) && Integer.toString(this.f13965h).equals(m8) && Integer.toString(this.f13967j).equals(m9) && "".equals(m10)) {
                int i6 = 0;
                while (true) {
                    try {
                        A0(bVar.m());
                        i6++;
                    } catch (EOFException unused) {
                        this.f13971n = i6 - this.f13970m.size();
                        if (bVar.j()) {
                            B0();
                        } else {
                            this.f13969l = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f13962e, true), o0.c.f13999a));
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
            d dVar = (d) this.f13970m.get(str);
            if (dVar != null && dVar.f13985f == null) {
                for (int i6 = 0; i6 < this.f13967j; i6++) {
                    File j6 = dVar.j(i6);
                    if (j6.exists() && !j6.delete()) {
                        throw new IOException("failed to delete " + j6);
                    }
                    this.f13968k -= dVar.f13981b[i6];
                    dVar.f13981b[i6] = 0;
                }
                this.f13971n++;
                this.f13969l.append((CharSequence) "REMOVE");
                this.f13969l.append(' ');
                this.f13969l.append((CharSequence) str);
                this.f13969l.append('\n');
                this.f13970m.remove(str);
                if (w0()) {
                    this.f13973p.submit(this.f13974q);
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
            if (this.f13969l == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.f13970m.values());
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                d dVar = (d) obj;
                if (dVar.f13985f != null) {
                    dVar.f13985f.a();
                }
            }
            E0();
            W(this.f13969l);
            this.f13969l = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public void d0() {
        close();
        o0.c.b(this.f13961b);
    }

    public c m0(String str) {
        return t0(str, -1L);
    }

    public synchronized e v0(String str) {
        Throwable th;
        try {
            try {
                T();
                d dVar = (d) this.f13970m.get(str);
                if (dVar == null) {
                    return null;
                }
                if (!dVar.f13984e) {
                    return null;
                }
                for (File file : dVar.f13982c) {
                    try {
                        if (!file.exists()) {
                            return null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
                this.f13971n++;
                this.f13969l.append((CharSequence) "READ");
                this.f13969l.append(' ');
                this.f13969l.append((CharSequence) str);
                this.f13969l.append('\n');
                if (w0()) {
                    this.f13973p.submit(this.f13974q);
                }
                return new e(this, str, dVar.f13986g, dVar.f13982c, dVar.f13981b, null);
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
