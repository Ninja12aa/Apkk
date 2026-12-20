package com.google.crypto.tink.shaded.protobuf;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ByteString.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2416i implements Iterable<Byte>, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f21305b = new h(C2432z.f21407b);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f21306c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21307a = 0;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.i$a */
    /* JADX INFO: compiled from: ByteString.java */
    public class a implements Comparator<AbstractC2416i> {
        @Override // java.util.Comparator
        public final int compare(AbstractC2416i abstractC2416i, AbstractC2416i abstractC2416i2) {
            AbstractC2416i abstractC2416i3 = abstractC2416i;
            AbstractC2416i abstractC2416i4 = abstractC2416i2;
            abstractC2416i3.getClass();
            C2415h c2415h = new C2415h(abstractC2416i3);
            abstractC2416i4.getClass();
            C2415h c2415h2 = new C2415h(abstractC2416i4);
            while (c2415h.hasNext() && c2415h2.hasNext()) {
                int iCompare = Integer.compare(c2415h.c() & 255, c2415h2.c() & 255);
                if (iCompare != 0) {
                    return iCompare;
                }
            }
            return Integer.compare(abstractC2416i3.size(), abstractC2416i4.size());
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.i$b */
    /* JADX INFO: compiled from: ByteString.java */
    public static abstract class b implements Iterator {
        @Override // java.util.Iterator
        public final Object next() {
            return Byte.valueOf(((C2415h) this).c());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.i$c */
    /* JADX INFO: compiled from: ByteString.java */
    public static final class c implements e {
        private c() {
        }

        public /* synthetic */ c(int i10) {
            this();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2416i.e
        public final byte[] a(int i10, int i11, byte[] bArr) {
            return Arrays.copyOfRange(bArr, i10, i11 + i10);
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.i$d */
    /* JADX INFO: compiled from: ByteString.java */
    public static final class d extends h {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f21308e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f21309f;

        public d(byte[] bArr, int i10, int i11) {
            super(bArr);
            AbstractC2416i.c(i10, i10 + i11, bArr.length);
            this.f21308e = i10;
            this.f21309f = i11;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2416i.h, com.google.crypto.tink.shaded.protobuf.AbstractC2416i
        public final byte b(int i10) {
            int i11 = this.f21309f;
            if (((i11 - (i10 + 1)) | i10) >= 0) {
                return this.f21312d[this.f21308e + i10];
            }
            if (i10 < 0) {
                throw new ArrayIndexOutOfBoundsException(Dc.a.k(i10, "Index < 0: "));
            }
            throw new ArrayIndexOutOfBoundsException(android.support.v4.media.session.c.e(i10, i11, "Index > length: ", ", "));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2416i.h, com.google.crypto.tink.shaded.protobuf.AbstractC2416i
        public final void e(int i10, byte[] bArr) {
            System.arraycopy(this.f21312d, this.f21308e, bArr, 0, i10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2416i.h, com.google.crypto.tink.shaded.protobuf.AbstractC2416i
        public final byte f(int i10) {
            return this.f21312d[this.f21308e + i10];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2416i.h
        public final int s() {
            return this.f21308e;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2416i.h, com.google.crypto.tink.shaded.protobuf.AbstractC2416i
        public final int size() {
            return this.f21309f;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.i$e */
    /* JADX INFO: compiled from: ByteString.java */
    public interface e {
        byte[] a(int i10, int i11, byte[] bArr);
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.i$f */
    /* JADX INFO: compiled from: ByteString.java */
    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AbstractC2419l.a f21310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f21311b;

        private f(int i10) {
            byte[] bArr = new byte[i10];
            this.f21311b = bArr;
            Logger logger = AbstractC2419l.f21345b;
            this.f21310a = new AbstractC2419l.a(bArr, 0, i10);
        }

        public /* synthetic */ f(int i10, int i11) {
            this(i10);
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.i$g */
    /* JADX INFO: compiled from: ByteString.java */
    public static abstract class g extends AbstractC2416i {
        private g() {
        }

        public /* synthetic */ g(int i10) {
            this();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2416i, java.lang.Iterable
        public final Iterator<Byte> iterator() {
            return new C2415h(this);
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.i$h */
    /* JADX INFO: compiled from: ByteString.java */
    public static class h extends g {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f21312d;

        public h(byte[] bArr) {
            super(0);
            bArr.getClass();
            this.f21312d = bArr;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2416i
        public byte b(int i10) {
            return this.f21312d[i10];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2416i
        public void e(int i10, byte[] bArr) {
            System.arraycopy(this.f21312d, 0, bArr, 0, i10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2416i
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AbstractC2416i) || size() != ((AbstractC2416i) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof h)) {
                return obj.equals(this);
            }
            h hVar = (h) obj;
            int i10 = this.f21307a;
            int i11 = hVar.f21307a;
            if (i10 != 0 && i11 != 0 && i10 != i11) {
                return false;
            }
            int size = size();
            if (size > hVar.size()) {
                throw new IllegalArgumentException("Length too large: " + size + size());
            }
            if (size > hVar.size()) {
                throw new IllegalArgumentException(android.support.v4.media.session.c.e(size, hVar.size(), "Ran off end of other: 0, ", ", "));
            }
            int iS = s() + size;
            int iS2 = s();
            int iS3 = hVar.s();
            while (iS2 < iS) {
                if (this.f21312d[iS2] != hVar.f21312d[iS3]) {
                    return false;
                }
                iS2++;
                iS3++;
            }
            return true;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2416i
        public byte f(int i10) {
            return this.f21312d[i10];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2416i
        public final AbstractC2417j.a g() {
            return AbstractC2417j.f(this.f21312d, s(), size(), true);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2416i
        public final int h(int i10, int i11) {
            int iS = s();
            Charset charset = C2432z.f21406a;
            for (int i12 = iS; i12 < iS + i11; i12++) {
                i10 = (i10 * 31) + this.f21312d[i12];
            }
            return i10;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2416i
        public final h i(int i10) {
            int iC = AbstractC2416i.c(0, i10, size());
            if (iC == 0) {
                return AbstractC2416i.f21305b;
            }
            return new d(this.f21312d, s(), iC);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2416i
        public final void q(AbstractC2419l.a aVar) {
            aVar.V(this.f21312d, s(), size());
        }

        public int s() {
            return 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2416i
        public int size() {
            return this.f21312d.length;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.i$i, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ByteString.java */
    public static final class C0250i implements e {
        private C0250i() {
        }

        public /* synthetic */ C0250i(int i10) {
            this();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2416i.e
        public final byte[] a(int i10, int i11, byte[] bArr) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            return bArr2;
        }
    }

    static {
        int i10 = 0;
        f21306c = C2411d.a() ? new C0250i(i10) : new c(i10);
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
        return new h(f21306c.a(i10, i11, bArr));
    }

    public abstract byte b(int i10);

    public abstract void e(int i10, byte[] bArr);

    public abstract boolean equals(Object obj);

    public abstract byte f(int i10);

    public abstract AbstractC2417j.a g();

    public abstract int h(int i10, int i11);

    public final int hashCode() {
        int iH = this.f21307a;
        if (iH == 0) {
            int size = size();
            iH = h(size, size);
            if (iH == 0) {
                iH = 1;
            }
            this.f21307a = iH;
        }
        return iH;
    }

    public abstract h i(int i10);

    @Override // java.lang.Iterable
    public Iterator<Byte> iterator() {
        return new C2415h(this);
    }

    public final byte[] p() {
        int size = size();
        if (size == 0) {
            return C2432z.f21407b;
        }
        byte[] bArr = new byte[size];
        e(size, bArr);
        return bArr;
    }

    public abstract void q(AbstractC2419l.a aVar);

    public abstract int size();

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        String strA = size() <= 50 ? j0.a(this) : androidx.camera.camera2.pipe.internal.j.l(j0.a(i(47)), "...");
        StringBuilder sb2 = new StringBuilder("<ByteString@");
        sb2.append(hexString);
        sb2.append(" size=");
        sb2.append(size);
        sb2.append(" contents=\"");
        return p246p8.a.h(strA, "\">", sb2);
    }
}
