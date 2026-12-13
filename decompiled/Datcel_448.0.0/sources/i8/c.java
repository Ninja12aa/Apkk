package i8;

import d8.d;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class c extends OutputStream {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f12648f = 0;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f12649a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public int f12650b;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f12651c;

    /* renamed from: d, reason: collision with root package name */
    public int f12652d;

    /* renamed from: e, reason: collision with root package name */
    public int f12653e;

    public c() {
        a(8192);
    }

    public final void a(int i9) {
        int i10 = this.f12652d;
        ArrayList arrayList = this.f12649a;
        if (i10 < arrayList.size() - 1) {
            this.f12653e += this.f12651c.length;
            int i11 = this.f12652d + 1;
            this.f12652d = i11;
            this.f12651c = (byte[]) arrayList.get(i11);
            return;
        }
        byte[] bArr = this.f12651c;
        if (bArr == null) {
            this.f12653e = 0;
        } else {
            i9 = Math.max(bArr.length << 1, i9 - this.f12653e);
            this.f12653e += this.f12651c.length;
        }
        this.f12652d++;
        byte[] bArr2 = d.f11483a;
        byte[] bArr3 = new byte[i9];
        this.f12651c = bArr3;
        arrayList.add(bArr3);
    }

    public final byte[] b() {
        int i9 = this.f12650b;
        if (i9 == 0) {
            return d.f11483a;
        }
        byte[] bArr = d.f11483a;
        byte[] bArr2 = new byte[i9];
        Iterator it = this.f12649a.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            byte[] bArr3 = (byte[]) it.next();
            int min = Math.min(bArr3.length, i9);
            System.arraycopy(bArr3, 0, bArr2, i10, min);
            i10 += min;
            i9 -= min;
            if (i9 == 0) {
                break;
            }
        }
        return bArr2;
    }

    public final String toString() {
        return new String(b(), Charset.defaultCharset());
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i9, int i10) {
        int i11;
        if (i9 < 0 || i9 > bArr.length || i10 < 0 || (i11 = i9 + i10) > bArr.length || i11 < 0) {
            throw new IndexOutOfBoundsException(String.format("offset=%,d, length=%,d", Integer.valueOf(i9), Integer.valueOf(i10)));
        }
        if (i10 == 0) {
            return;
        }
        int i12 = this.f12650b;
        int i13 = i12 + i10;
        int i14 = i12 - this.f12653e;
        while (i10 > 0) {
            int min = Math.min(i10, this.f12651c.length - i14);
            System.arraycopy(bArr, i11 - i10, this.f12651c, i14, min);
            i10 -= min;
            if (i10 > 0) {
                a(i13);
                i14 = 0;
            }
        }
        this.f12650b = i13;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public final void write(int i9) {
        int i10 = this.f12650b;
        int i11 = i10 - this.f12653e;
        if (i11 == this.f12651c.length) {
            a(i10 + 1);
            i11 = 0;
        }
        this.f12651c[i11] = (byte) i9;
        this.f12650b++;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
