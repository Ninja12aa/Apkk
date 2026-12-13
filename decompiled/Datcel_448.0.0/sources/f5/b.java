package f5;

import java.io.IOException;
import java.io.Reader;
import java.nio.CharBuffer;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class b extends Reader {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f11999a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f12000b = false;

    /* renamed from: c, reason: collision with root package name */
    public int f12001c;

    /* renamed from: e, reason: collision with root package name */
    public int f12003e = this.f12001c;

    /* renamed from: d, reason: collision with root package name */
    public int f12002d;

    /* renamed from: f, reason: collision with root package name */
    public int f12004f = this.f12002d;

    /* renamed from: t, reason: collision with root package name */
    public boolean f12005t = false;

    public b() {
        this.f11999a = null;
        this.f11999a = new ArrayList();
    }

    public final long a(long j9) {
        long j10 = 0;
        while (this.f12002d < this.f11999a.size() && j10 < j9) {
            String c3 = c();
            long j11 = j9 - j10;
            long length = c3 == null ? 0 : c3.length() - this.f12001c;
            if (j11 < length) {
                this.f12001c = (int) (this.f12001c + j11);
                j10 += j11;
            } else {
                j10 += length;
                this.f12001c = 0;
                this.f12002d++;
            }
        }
        return j10;
    }

    public final void b() {
        if (this.f12000b) {
            throw new IOException("Stream already closed");
        }
        if (!this.f12005t) {
            throw new IOException("Reader needs to be frozen before read operations can be called");
        }
    }

    public final String c() {
        int i9 = this.f12002d;
        ArrayList arrayList = this.f11999a;
        if (i9 < arrayList.size()) {
            return (String) arrayList.get(this.f12002d);
        }
        return null;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        b();
        this.f12000b = true;
    }

    @Override // java.io.Reader
    public final void mark(int i9) {
        b();
        this.f12003e = this.f12001c;
        this.f12004f = this.f12002d;
    }

    @Override // java.io.Reader
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.Reader, java.lang.Readable
    public final int read(CharBuffer charBuffer) {
        b();
        int remaining = charBuffer.remaining();
        String c3 = c();
        int i9 = 0;
        while (remaining > 0 && c3 != null) {
            int min = Math.min(c3.length() - this.f12001c, remaining);
            String str = (String) this.f11999a.get(this.f12002d);
            int i10 = this.f12001c;
            charBuffer.put(str, i10, i10 + min);
            remaining -= min;
            i9 += min;
            a(min);
            c3 = c();
        }
        if (i9 > 0 || c3 != null) {
            return i9;
        }
        return -1;
    }

    @Override // java.io.Reader
    public final boolean ready() {
        b();
        return true;
    }

    @Override // java.io.Reader
    public final void reset() {
        this.f12001c = this.f12003e;
        this.f12002d = this.f12004f;
    }

    @Override // java.io.Reader
    public final long skip(long j9) {
        b();
        return a(j9);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        Iterator it = this.f11999a.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
        }
        return sb.toString();
    }

    @Override // java.io.Reader
    public final int read() {
        b();
        String c3 = c();
        if (c3 == null) {
            return -1;
        }
        char charAt = c3.charAt(this.f12001c);
        a(1L);
        return charAt;
    }

    @Override // java.io.Reader
    public final int read(char[] cArr, int i9, int i10) {
        b();
        String c3 = c();
        int i11 = 0;
        while (c3 != null && i11 < i10) {
            String c9 = c();
            int min = Math.min(c9 == null ? 0 : c9.length() - this.f12001c, i10 - i11);
            int i12 = this.f12001c;
            c3.getChars(i12, i12 + min, cArr, i9 + i11);
            i11 += min;
            a(min);
            c3 = c();
        }
        if (i11 > 0 || c3 != null) {
            return i11;
        }
        return -1;
    }
}
