package p174kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: ByteString.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c implements Iterable<Byte> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f32436a = new o(new byte[0]);

    /* JADX INFO: compiled from: ByteString.java */
    public interface a extends Iterator<Byte> {
        byte c();
    }

    /* JADX INFO: compiled from: ByteString.java */
    public static final class b extends OutputStream {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final byte[] f32437f = new byte[0];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f32438a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList<c> f32439b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f32440c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte[] f32441d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f32442e;

        public b(int i10) {
            if (i10 < 0) {
                throw new IllegalArgumentException("Buffer size < 0");
            }
            this.f32438a = i10;
            this.f32439b = new ArrayList<>();
            this.f32441d = new byte[i10];
        }

        public final void a(int i10) {
            this.f32439b.add(new o(this.f32441d));
            int length = this.f32440c + this.f32441d.length;
            this.f32440c = length;
            this.f32441d = new byte[Math.max(this.f32438a, Math.max(i10, length >>> 1))];
            this.f32442e = 0;
        }

        public final void b() {
            int i10 = this.f32442e;
            byte[] bArr = this.f32441d;
            int length = bArr.length;
            ArrayList<c> arrayList = this.f32439b;
            if (i10 >= length) {
                arrayList.add(new o(this.f32441d));
                this.f32441d = f32437f;
            } else if (i10 > 0) {
                byte[] bArr2 = new byte[i10];
                System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, i10));
                arrayList.add(new o(bArr2));
            }
            this.f32440c += this.f32442e;
            this.f32442e = 0;
        }

        public final synchronized c c() {
            ArrayList<c> arrayList;
            b();
            arrayList = this.f32439b;
            o oVar = c.f32436a;
            if (arrayList == null) {
                ArrayList<c> arrayList2 = new ArrayList<>();
                Iterator<c> it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(it.next());
                }
                arrayList = arrayList2;
            }
            return arrayList.isEmpty() ? c.f32436a : c.b(arrayList.iterator(), arrayList.size());
        }

        public final String toString() {
            int i10;
            String hexString = Integer.toHexString(System.identityHashCode(this));
            synchronized (this) {
                i10 = this.f32440c + this.f32442e;
            }
            return String.format("<ByteString.Output@%s size=%d>", hexString, Integer.valueOf(i10));
        }

        @Override // java.io.OutputStream
        public final synchronized void write(int i10) {
            try {
                if (this.f32442e == this.f32441d.length) {
                    a(1);
                }
                byte[] bArr = this.f32441d;
                int i11 = this.f32442e;
                this.f32442e = i11 + 1;
                bArr[i11] = (byte) i10;
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // java.io.OutputStream
        public final synchronized void write(byte[] bArr, int i10, int i11) {
            try {
                byte[] bArr2 = this.f32441d;
                int length = bArr2.length;
                int i12 = this.f32442e;
                if (i11 <= length - i12) {
                    System.arraycopy(bArr, i10, bArr2, i12, i11);
                    this.f32442e += i11;
                } else {
                    int length2 = bArr2.length - i12;
                    System.arraycopy(bArr, i10, bArr2, i12, length2);
                    int i13 = i11 - length2;
                    a(i13);
                    System.arraycopy(bArr, i10 + length2, this.f32441d, 0, i13);
                    this.f32442e = i13;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static c b(Iterator<c> it, int i10) {
        if (i10 == 1) {
            return it.next();
        }
        int i11 = i10 >>> 1;
        return b(it, i11).c(b(it, i10 - i11));
    }

    public static b p() {
        return new b(128);
    }

    public final c c(c cVar) {
        int size = size();
        int size2 = cVar.size();
        if (((long) size) + ((long) size2) < 2147483647L) {
            return s.y(this, cVar);
        }
        StringBuilder sb2 = new StringBuilder(53);
        sb2.append("ByteString would be too long: ");
        sb2.append(size);
        sb2.append("+");
        sb2.append(size2);
        throw new IllegalArgumentException(sb2.toString());
    }

    public final void d(int i10, byte[] bArr, int i11, int i12) {
        if (i10 < 0) {
            StringBuilder sb2 = new StringBuilder(30);
            sb2.append("Source offset < 0: ");
            sb2.append(i10);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        if (i11 < 0) {
            StringBuilder sb3 = new StringBuilder(30);
            sb3.append("Target offset < 0: ");
            sb3.append(i11);
            throw new IndexOutOfBoundsException(sb3.toString());
        }
        if (i12 < 0) {
            StringBuilder sb4 = new StringBuilder(23);
            sb4.append("Length < 0: ");
            sb4.append(i12);
            throw new IndexOutOfBoundsException(sb4.toString());
        }
        int i13 = i10 + i12;
        if (i13 > size()) {
            StringBuilder sb5 = new StringBuilder(34);
            sb5.append("Source end offset < 0: ");
            sb5.append(i13);
            throw new IndexOutOfBoundsException(sb5.toString());
        }
        int i14 = i11 + i12;
        if (i14 <= bArr.length) {
            if (i12 > 0) {
                e(i10, bArr, i11, i12);
            }
        } else {
            StringBuilder sb6 = new StringBuilder(34);
            sb6.append("Target end offset < 0: ");
            sb6.append(i14);
            throw new IndexOutOfBoundsException(sb6.toString());
        }
    }

    public abstract void e(int i10, byte[] bArr, int i11, int i12);

    public abstract int f();

    public abstract boolean g();

    public abstract boolean h();

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public abstract a iterator();

    public abstract int q(int i10, int i11, int i12);

    public abstract int s(int i10, int i11, int i12);

    public abstract int size();

    public abstract int t();

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }

    public abstract String v();

    public final String w() {
        try {
            return v();
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("UTF-8 not supported?", e10);
        }
    }

    public abstract void x(OutputStream outputStream, int i10, int i11);
}
