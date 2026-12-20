package com.android.volley.toolbox;

import android.os.SystemClock;
import android.text.TextUtils;
import com.android.volley.b;
import com.android.volley.v;
import com.medallia.digital.mobilesdk.j3;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class d implements com.android.volley.b {

    /* renamed from: a, reason: collision with root package name */
    private final Map f6216a;

    /* renamed from: b, reason: collision with root package name */
    private long f6217b;

    /* renamed from: c, reason: collision with root package name */
    private final c f6218c;

    /* renamed from: d, reason: collision with root package name */
    private final int f6219d;

    static class a {

        /* renamed from: a, reason: collision with root package name */
        long f6220a;

        /* renamed from: b, reason: collision with root package name */
        final String f6221b;

        /* renamed from: c, reason: collision with root package name */
        final String f6222c;

        /* renamed from: d, reason: collision with root package name */
        final long f6223d;

        /* renamed from: e, reason: collision with root package name */
        final long f6224e;

        /* renamed from: f, reason: collision with root package name */
        final long f6225f;

        /* renamed from: g, reason: collision with root package name */
        final long f6226g;

        /* renamed from: h, reason: collision with root package name */
        final List f6227h;

        a(String str, b.a aVar) {
            this(str, aVar.f6146b, aVar.f6147c, aVar.f6148d, aVar.f6149e, aVar.f6150f, a(aVar));
        }

        private static List a(b.a aVar) {
            List list = aVar.f6152h;
            return list != null ? list : e.h(aVar.f6151g);
        }

        static a b(b bVar) {
            if (d.l(bVar) == 538247942) {
                return new a(d.n(bVar), d.n(bVar), d.m(bVar), d.m(bVar), d.m(bVar), d.m(bVar), d.k(bVar));
            }
            throw new IOException();
        }

        b.a c(byte[] bArr) {
            b.a aVar = new b.a();
            aVar.f6145a = bArr;
            aVar.f6146b = this.f6222c;
            aVar.f6147c = this.f6223d;
            aVar.f6148d = this.f6224e;
            aVar.f6149e = this.f6225f;
            aVar.f6150f = this.f6226g;
            aVar.f6151g = e.i(this.f6227h);
            aVar.f6152h = Collections.unmodifiableList(this.f6227h);
            return aVar;
        }

        boolean d(OutputStream outputStream) {
            try {
                d.s(outputStream, 538247942);
                d.u(outputStream, this.f6221b);
                String str = this.f6222c;
                if (str == null) {
                    str = "";
                }
                d.u(outputStream, str);
                d.t(outputStream, this.f6223d);
                d.t(outputStream, this.f6224e);
                d.t(outputStream, this.f6225f);
                d.t(outputStream, this.f6226g);
                d.r(this.f6227h, outputStream);
                outputStream.flush();
                return true;
            } catch (IOException e10) {
                v.b("%s", e10.toString());
                return false;
            }
        }

        private a(String str, String str2, long j10, long j11, long j12, long j13, List list) {
            this.f6221b = str;
            this.f6222c = "".equals(str2) ? null : str2;
            this.f6223d = j10;
            this.f6224e = j11;
            this.f6225f = j12;
            this.f6226g = j13;
            this.f6227h = list;
        }
    }

    static class b extends FilterInputStream {

        /* renamed from: a, reason: collision with root package name */
        private final long f6228a;

        /* renamed from: b, reason: collision with root package name */
        private long f6229b;

        b(InputStream inputStream, long j10) {
            super(inputStream);
            this.f6228a = j10;
        }

        long a() {
            return this.f6228a - this.f6229b;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() {
            int read = super.read();
            if (read != -1) {
                this.f6229b++;
            }
            return read;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) {
            int read = super.read(bArr, i10, i11);
            if (read != -1) {
                this.f6229b += read;
            }
            return read;
        }
    }

    public interface c {
        File get();
    }

    public d(c cVar) {
        this(cVar, 5242880);
    }

    private String f(String str) {
        int length = str.length() / 2;
        return String.valueOf(str.substring(0, length).hashCode()) + String.valueOf(str.substring(length).hashCode());
    }

    private void g() {
        if (this.f6218c.get().exists()) {
            return;
        }
        v.b("Re-initializing cache after external clearing.", new Object[0]);
        this.f6216a.clear();
        this.f6217b = 0L;
        initialize();
    }

    private void h() {
        if (this.f6217b < this.f6219d) {
            return;
        }
        if (v.f6245b) {
            v.e("Pruning old cache entries.", new Object[0]);
        }
        long j10 = this.f6217b;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Iterator it = this.f6216a.entrySet().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            a aVar = (a) ((Map.Entry) it.next()).getValue();
            if (e(aVar.f6221b).delete()) {
                this.f6217b -= aVar.f6220a;
            } else {
                String str = aVar.f6221b;
                v.b("Could not delete cache entry for key=%s, filename=%s", str, f(str));
            }
            it.remove();
            i10++;
            if (this.f6217b < this.f6219d * 0.9f) {
                break;
            }
        }
        if (v.f6245b) {
            v.e("pruned %d files, %d bytes, %d ms", Integer.valueOf(i10), Long.valueOf(this.f6217b - j10), Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime));
        }
    }

    private void i(String str, a aVar) {
        if (this.f6216a.containsKey(str)) {
            this.f6217b += aVar.f6220a - ((a) this.f6216a.get(str)).f6220a;
        } else {
            this.f6217b += aVar.f6220a;
        }
        this.f6216a.put(str, aVar);
    }

    private static int j(InputStream inputStream) {
        int read = inputStream.read();
        if (read != -1) {
            return read;
        }
        throw new EOFException();
    }

    static List k(b bVar) {
        int l10 = l(bVar);
        if (l10 < 0) {
            throw new IOException("readHeaderList size=" + l10);
        }
        List emptyList = l10 == 0 ? Collections.emptyList() : new ArrayList();
        for (int i10 = 0; i10 < l10; i10++) {
            emptyList.add(new com.android.volley.g(n(bVar).intern(), n(bVar).intern()));
        }
        return emptyList;
    }

    static int l(InputStream inputStream) {
        return (j(inputStream) << 24) | j(inputStream) | (j(inputStream) << 8) | (j(inputStream) << 16);
    }

    static long m(InputStream inputStream) {
        return (j(inputStream) & 255) | ((j(inputStream) & 255) << 8) | ((j(inputStream) & 255) << 16) | ((j(inputStream) & 255) << 24) | ((j(inputStream) & 255) << 32) | ((j(inputStream) & 255) << 40) | ((j(inputStream) & 255) << 48) | ((255 & j(inputStream)) << 56);
    }

    static String n(b bVar) {
        return new String(q(bVar, m(bVar)), "UTF-8");
    }

    private void p(String str) {
        a aVar = (a) this.f6216a.remove(str);
        if (aVar != null) {
            this.f6217b -= aVar.f6220a;
        }
    }

    static byte[] q(b bVar, long j10) {
        long a10 = bVar.a();
        if (j10 >= 0 && j10 <= a10) {
            int i10 = (int) j10;
            if (i10 == j10) {
                byte[] bArr = new byte[i10];
                new DataInputStream(bVar).readFully(bArr);
                return bArr;
            }
        }
        throw new IOException("streamToBytes length=" + j10 + ", maxLength=" + a10);
    }

    static void r(List list, OutputStream outputStream) {
        if (list == null) {
            s(outputStream, 0);
            return;
        }
        s(outputStream, list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.android.volley.g gVar = (com.android.volley.g) it.next();
            u(outputStream, gVar.a());
            u(outputStream, gVar.b());
        }
    }

    static void s(OutputStream outputStream, int i10) {
        outputStream.write(i10 & j3.f23711c);
        outputStream.write((i10 >> 8) & j3.f23711c);
        outputStream.write((i10 >> 16) & j3.f23711c);
        outputStream.write((i10 >> 24) & j3.f23711c);
    }

    static void t(OutputStream outputStream, long j10) {
        outputStream.write((byte) j10);
        outputStream.write((byte) (j10 >>> 8));
        outputStream.write((byte) (j10 >>> 16));
        outputStream.write((byte) (j10 >>> 24));
        outputStream.write((byte) (j10 >>> 32));
        outputStream.write((byte) (j10 >>> 40));
        outputStream.write((byte) (j10 >>> 48));
        outputStream.write((byte) (j10 >>> 56));
    }

    static void u(OutputStream outputStream, String str) {
        byte[] bytes = str.getBytes("UTF-8");
        t(outputStream, bytes.length);
        outputStream.write(bytes, 0, bytes.length);
    }

    @Override // com.android.volley.b
    public synchronized void a(String str, boolean z10) {
        try {
            b.a aVar = get(str);
            if (aVar != null) {
                aVar.f6150f = 0L;
                if (z10) {
                    aVar.f6149e = 0L;
                }
                b(str, aVar);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.android.volley.b
    public synchronized void b(String str, b.a aVar) {
        BufferedOutputStream bufferedOutputStream;
        a aVar2;
        long j10 = this.f6217b;
        byte[] bArr = aVar.f6145a;
        long length = j10 + bArr.length;
        int i10 = this.f6219d;
        if (length <= i10 || bArr.length <= i10 * 0.9f) {
            File e10 = e(str);
            try {
                bufferedOutputStream = new BufferedOutputStream(d(e10));
                aVar2 = new a(str, aVar);
            } catch (IOException unused) {
                if (!e10.delete()) {
                    v.b("Could not clean up file %s", e10.getAbsolutePath());
                }
                g();
            }
            if (!aVar2.d(bufferedOutputStream)) {
                bufferedOutputStream.close();
                v.b("Failed to write header for %s", e10.getAbsolutePath());
                throw new IOException();
            }
            bufferedOutputStream.write(aVar.f6145a);
            bufferedOutputStream.close();
            aVar2.f6220a = e10.length();
            i(str, aVar2);
            h();
        }
    }

    InputStream c(File file) {
        return new FileInputStream(file);
    }

    OutputStream d(File file) {
        return new FileOutputStream(file);
    }

    public File e(String str) {
        return new File(this.f6218c.get(), f(str));
    }

    @Override // com.android.volley.b
    public synchronized b.a get(String str) {
        a aVar = (a) this.f6216a.get(str);
        if (aVar == null) {
            return null;
        }
        File e10 = e(str);
        try {
            b bVar = new b(new BufferedInputStream(c(e10)), e10.length());
            try {
                a b10 = a.b(bVar);
                if (TextUtils.equals(str, b10.f6221b)) {
                    return aVar.c(q(bVar, bVar.a()));
                }
                v.b("%s: key=%s, found=%s", e10.getAbsolutePath(), str, b10.f6221b);
                p(str);
                return null;
            } finally {
                bVar.close();
            }
        } catch (IOException e11) {
            v.b("%s: %s", e10.getAbsolutePath(), e11.toString());
            o(str);
            return null;
        }
    }

    @Override // com.android.volley.b
    public synchronized void initialize() {
        long length;
        b bVar;
        File file = this.f6218c.get();
        if (!file.exists()) {
            if (!file.mkdirs()) {
                v.c("Unable to create cache dir %s", file.getAbsolutePath());
            }
            return;
        }
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return;
        }
        for (File file2 : listFiles) {
            try {
                length = file2.length();
                bVar = new b(new BufferedInputStream(c(file2)), length);
            } catch (IOException unused) {
                file2.delete();
            }
            try {
                a b10 = a.b(bVar);
                b10.f6220a = length;
                i(b10.f6221b, b10);
                bVar.close();
            } catch (Throwable th) {
                bVar.close();
                throw th;
            }
        }
    }

    public synchronized void o(String str) {
        boolean delete = e(str).delete();
        p(str);
        if (!delete) {
            v.b("Could not delete cache entry for key=%s, filename=%s", str, f(str));
        }
    }

    public d(c cVar, int i10) {
        this.f6216a = new LinkedHashMap(16, 0.75f, true);
        this.f6217b = 0L;
        this.f6218c = cVar;
        this.f6219d = i10;
    }
}
