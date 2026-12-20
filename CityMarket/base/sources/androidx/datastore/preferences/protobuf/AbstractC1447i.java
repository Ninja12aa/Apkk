package androidx.datastore.preferences.protobuf;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import java.util.logging.Logger;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ByteString.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1447i implements Iterable<Byte>, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f14717b = new h(C1463z.f14838b);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f14718c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14719a = 0;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i$a */
    /* JADX INFO: compiled from: ByteString.java */
    public class a implements Comparator<AbstractC1447i> {
        @Override // java.util.Comparator
        public final int compare(AbstractC1447i abstractC1447i, AbstractC1447i abstractC1447i2) {
            AbstractC1447i abstractC1447i3 = abstractC1447i;
            AbstractC1447i abstractC1447i4 = abstractC1447i2;
            abstractC1447i3.getClass();
            C1446h c1446h = new C1446h(abstractC1447i3);
            abstractC1447i4.getClass();
            C1446h c1446h2 = new C1446h(abstractC1447i4);
            while (c1446h.hasNext() && c1446h2.hasNext()) {
                int iCompareTo = Integer.valueOf(c1446h.c() & 255).compareTo(Integer.valueOf(c1446h2.c() & 255));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
            }
            return Integer.valueOf(abstractC1447i3.size()).compareTo(Integer.valueOf(abstractC1447i4.size()));
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i$b */
    /* JADX INFO: compiled from: ByteString.java */
    public static abstract class b implements Iterator {
        @Override // java.util.Iterator
        public final Object next() {
            return Byte.valueOf(((C1446h) this).c());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i$c */
    /* JADX INFO: compiled from: ByteString.java */
    public static final class c implements e {
        private c() {
        }

        public /* synthetic */ c(C1446h c1446h) {
            this();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1447i.e
        public final byte[] a(int i10, int i11, byte[] bArr) {
            return Arrays.copyOfRange(bArr, i10, i11 + i10);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i$d */
    /* JADX INFO: compiled from: ByteString.java */
    public static final class d extends h {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f14720e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f14721f;

        public d(byte[] bArr, int i10, int i11) {
            super(bArr);
            AbstractC1447i.c(i10, i10 + i11, bArr.length);
            this.f14720e = i10;
            this.f14721f = i11;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1447i.h, androidx.datastore.preferences.protobuf.AbstractC1447i
        public final byte b(int i10) {
            int i11 = this.f14721f;
            if (((i11 - (i10 + 1)) | i10) >= 0) {
                return this.f14724d[this.f14720e + i10];
            }
            if (i10 < 0) {
                throw new ArrayIndexOutOfBoundsException(Dc.a.k(i10, "Index < 0: "));
            }
            throw new ArrayIndexOutOfBoundsException(android.support.v4.media.session.c.e(i10, i11, "Index > length: ", ", "));
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1447i.h, androidx.datastore.preferences.protobuf.AbstractC1447i
        public final void e(int i10, byte[] bArr) {
            System.arraycopy(this.f14724d, this.f14720e, bArr, 0, i10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1447i.h, androidx.datastore.preferences.protobuf.AbstractC1447i
        public final byte f(int i10) {
            return this.f14724d[this.f14720e + i10];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1447i.h
        public final int q() {
            return this.f14720e;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1447i.h, androidx.datastore.preferences.protobuf.AbstractC1447i
        public final int size() {
            return this.f14721f;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i$e */
    /* JADX INFO: compiled from: ByteString.java */
    public interface e {
        byte[] a(int i10, int i11, byte[] bArr);
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i$f */
    /* JADX INFO: compiled from: ByteString.java */
    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AbstractC1450l.c f14722a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f14723b;

        private f(int i10) {
            byte[] bArr = new byte[i10];
            this.f14723b = bArr;
            Logger logger = AbstractC1450l.f14774b;
            this.f14722a = new AbstractC1450l.c(bArr, 0, i10);
        }

        public /* synthetic */ f(int i10, C1446h c1446h) {
            this(i10);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i$g */
    /* JADX INFO: compiled from: ByteString.java */
    public static abstract class g extends AbstractC1447i {
        private g() {
        }

        public /* synthetic */ g(C1446h c1446h) {
            this();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1447i, java.lang.Iterable
        public final Iterator<Byte> iterator() {
            return new C1446h(this);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i$h */
    /* JADX INFO: compiled from: ByteString.java */
    public static class h extends g {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f14724d;

        public h(byte[] bArr) {
            super(null);
            bArr.getClass();
            this.f14724d = bArr;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1447i
        public byte b(int i10) {
            return this.f14724d[i10];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1447i
        public void e(int i10, byte[] bArr) {
            System.arraycopy(this.f14724d, 0, bArr, 0, i10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1447i
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AbstractC1447i) || size() != ((AbstractC1447i) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof h)) {
                return obj.equals(this);
            }
            h hVar = (h) obj;
            int i10 = this.f14719a;
            int i11 = hVar.f14719a;
            if (i10 != 0 && i11 != 0 && i10 != i11) {
                return false;
            }
            int size = size();
            if (size > hVar.size()) {
                throw new IllegalArgumentException("Length too large: " + size + size());
            }
            if (size > hVar.size()) {
                StringBuilder sbK = E.z.k(size, "Ran off end of other: 0, ", ", ");
                sbK.append(hVar.size());
                throw new IllegalArgumentException(sbK.toString());
            }
            int iQ = q() + size;
            int iQ2 = q();
            int iQ3 = hVar.q();
            while (iQ2 < iQ) {
                if (this.f14724d[iQ2] != hVar.f14724d[iQ3]) {
                    return false;
                }
                iQ2++;
                iQ3++;
            }
            return true;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1447i
        public byte f(int i10) {
            return this.f14724d[i10];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1447i
        public final AbstractC1448j.b g() {
            return AbstractC1448j.d(this.f14724d, q(), size(), true);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1447i
        public final int h(int i10, int i11) {
            int iQ = q();
            Charset charset = C1463z.f14837a;
            for (int i12 = iQ; i12 < iQ + i11; i12++) {
                i10 = (i10 * 31) + this.f14724d[i12];
            }
            return i10;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1447i
        public final h i(int i10) {
            int iC = AbstractC1447i.c(0, i10, size());
            if (iC == 0) {
                return AbstractC1447i.f14717b;
            }
            return new d(this.f14724d, q(), iC);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1447i
        public final void p(AbstractC1450l abstractC1450l) {
            abstractC1450l.a(q(), size(), this.f14724d);
        }

        public int q() {
            return 0;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1447i
        public int size() {
            return this.f14724d.length;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i$i, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ByteString.java */
    public static final class C0188i implements e {
        private C0188i() {
        }

        public /* synthetic */ C0188i(C1446h c1446h) {
            this();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1447i.e
        public final byte[] a(int i10, int i11, byte[] bArr) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            return bArr2;
        }
    }

    static {
        C1446h c1446h = null;
        f14718c = C1442d.a() ? new C0188i(c1446h) : new c(c1446h);
        new a();
    }

    public static int c(int i10, int i11, int i12) {
        int i13 = i11 - i10;
        if ((i10 | i11 | i13 | (i12 - i11)) >= 0) {
            return i13;
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException(p183l7.i.h("Beginning index: ", i10, " < 0"));
        }
        if (i11 < i10) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.c.e(i10, i11, "Beginning index larger than ending index: ", ", "));
        }
        throw new IndexOutOfBoundsException(android.support.v4.media.session.c.e(i11, i12, "End index: ", " >= "));
    }

    public static h d(int i10, int i11, byte[] bArr) {
        c(i10, i10 + i11, bArr.length);
        return new h(f14718c.a(i10, i11, bArr));
    }

    public abstract byte b(int i10);

    public abstract void e(int i10, byte[] bArr);

    public abstract boolean equals(Object obj);

    public abstract byte f(int i10);

    public abstract AbstractC1448j.b g();

    public abstract int h(int i10, int i11);

    public final int hashCode() {
        int iH = this.f14719a;
        if (iH == 0) {
            int size = size();
            iH = h(size, size);
            if (iH == 0) {
                iH = 1;
            }
            this.f14719a = iH;
        }
        return iH;
    }

    public abstract h i(int i10);

    @Override // java.lang.Iterable
    public Iterator<Byte> iterator() {
        return new C1446h(this);
    }

    public abstract void p(AbstractC1450l abstractC1450l);

    public abstract int size();

    public final String toString() {
        String strA;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            strA = k0.a(this);
        } else {
            strA = k0.a(i(47)) + "...";
        }
        StringBuilder sb2 = new StringBuilder("<ByteString@");
        sb2.append(hexString);
        sb2.append(" size=");
        sb2.append(size);
        sb2.append(" contents=\"");
        return p246p8.a.h(strA, "\">", sb2);
    }
}
