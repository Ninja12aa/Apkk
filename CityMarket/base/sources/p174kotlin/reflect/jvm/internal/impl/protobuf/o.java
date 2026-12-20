package p174kotlin.reflect.jvm.internal.impl.protobuf;

import B8.h;
import java.io.IOException;
import java.io.OutputStream;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: LiteralByteString.java */
/* JADX INFO: loaded from: classes3.dex */
public class o extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f32491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32492c = 0;

    /* JADX INFO: compiled from: LiteralByteString.java */
    public class b implements c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f32493a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f32494b;

        private b() {
            this.f32493a = 0;
            this.f32494b = o.this.size();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.c.a
        public final byte c() {
            try {
                byte[] bArr = o.this.f32491b;
                int i10 = this.f32493a;
                this.f32493a = i10 + 1;
                return bArr[i10];
            } catch (ArrayIndexOutOfBoundsException e10) {
                throw new NoSuchElementException(e10.getMessage());
            }
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f32493a < this.f32494b;
        }

        @Override // java.util.Iterator
        public final Byte next() {
            return Byte.valueOf(c());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public o(byte[] bArr) {
        this.f32491b = bArr;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.c
    public void e(int i10, byte[] bArr, int i11, int i12) {
        System.arraycopy(this.f32491b, i10, bArr, i11, i12);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c) || size() != ((c) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (obj instanceof o) {
            return y((o) obj, 0, size());
        }
        if (obj instanceof s) {
            return obj.equals(this);
        }
        String strValueOf = String.valueOf(obj.getClass());
        throw new IllegalArgumentException(p246p8.a.h("Has a new type of ByteString been created? Found ", strValueOf, new StringBuilder(strValueOf.length() + 49)));
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.c
    public final int f() {
        return 0;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.c
    public final boolean g() {
        return true;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.c
    public final boolean h() {
        int iZ = z();
        return h.r(iZ, size() + iZ, this.f32491b) == 0;
    }

    public final int hashCode() {
        int iQ = this.f32492c;
        if (iQ == 0) {
            int size = size();
            iQ = q(size, 0, size);
            if (iQ == 0) {
                iQ = 1;
            }
            this.f32492c = iQ;
        }
        return iQ;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.c, java.lang.Iterable
    /* JADX INFO: renamed from: i */
    public c.a iterator() {
        return new b();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.c
    public final int q(int i10, int i11, int i12) {
        int iZ = z() + i11;
        for (int i13 = iZ; i13 < iZ + i12; i13++) {
            i10 = (i10 * 31) + this.f32491b[i13];
        }
        return i10;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x008b  */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        if (r9[r0] > (-65)) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0021, code lost:
    
        r0 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0052, code lost:
    
        if (r9[r0] > (-65)) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x009a, code lost:
    
        if (r9[r8] > (-65)) goto L14;
     */
    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int s(int r8, int r9, int r10) {
        /*
            r7 = this;
            int r0 = r7.z()
            int r0 = r0 + r9
            int r10 = r10 + r0
            byte[] r9 = r7.f32491b
            if (r8 == 0) goto L9d
            if (r0 < r10) goto Le
            goto La1
        Le:
            byte r1 = (byte) r8
            r2 = -65
            r3 = -1
            r4 = -32
            if (r1 >= r4) goto L27
            r8 = -62
            if (r1 < r8) goto L24
            int r8 = r0 + 1
            r0 = r9[r0]
            if (r0 <= r2) goto L21
            goto L24
        L21:
            r0 = r8
            goto L9d
        L24:
            r8 = r3
            goto La1
        L27:
            r5 = -16
            if (r1 >= r5) goto L55
            int r8 = r8 >> 8
            int r8 = ~r8
            byte r8 = (byte) r8
            if (r8 != 0) goto L40
            int r8 = r0 + 1
            r0 = r9[r0]
            if (r8 < r10) goto L3d
            int r8 = B8.h.p(r1, r0)
            goto La1
        L3d:
            r6 = r0
            r0 = r8
            r8 = r6
        L40:
            if (r8 > r2) goto L24
            r5 = -96
            if (r1 != r4) goto L48
            if (r8 < r5) goto L24
        L48:
            r4 = -19
            if (r1 != r4) goto L4e
            if (r8 >= r5) goto L24
        L4e:
            int r8 = r0 + 1
            r0 = r9[r0]
            if (r0 <= r2) goto L21
            goto L24
        L55:
            int r4 = r8 >> 8
            int r4 = ~r4
            byte r4 = (byte) r4
            if (r4 != 0) goto L68
            int r8 = r0 + 1
            r4 = r9[r0]
            if (r8 < r10) goto L66
            int r8 = B8.h.p(r1, r4)
            goto La1
        L66:
            r0 = 0
            goto L6e
        L68:
            int r8 = r8 >> 16
            byte r8 = (byte) r8
            r6 = r0
            r0 = r8
            r8 = r6
        L6e:
            if (r0 != 0) goto L89
            int r0 = r8 + 1
            r8 = r9[r8]
            if (r0 < r10) goto L86
            r9 = -12
            if (r1 > r9) goto L24
            if (r4 > r2) goto L24
            if (r8 <= r2) goto L7f
            goto L24
        L7f:
            int r9 = r4 << 8
            r9 = r9 ^ r1
            int r8 = r8 << 16
            r8 = r8 ^ r9
            goto La1
        L86:
            r6 = r0
            r0 = r8
            r8 = r6
        L89:
            if (r4 > r2) goto L24
            int r1 = r1 << 28
            int r4 = r4 + 112
            int r4 = r4 + r1
            int r1 = r4 >> 30
            if (r1 != 0) goto L24
            if (r0 > r2) goto L24
            int r0 = r8 + 1
            r8 = r9[r8]
            if (r8 <= r2) goto L9d
            goto L24
        L9d:
            int r8 = B8.h.r(r0, r10, r9)
        La1:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p174kotlin.reflect.jvm.internal.impl.protobuf.o.s(int, int, int):int");
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.c
    public int size() {
        return this.f32491b.length;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.c
    public final int t() {
        return this.f32492c;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.c
    public final String v() {
        return new String(this.f32491b, z(), size(), "UTF-8");
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.c
    public final void x(OutputStream outputStream, int i10, int i11) throws IOException {
        outputStream.write(this.f32491b, z() + i10, i11);
    }

    public final boolean y(o oVar, int i10, int i11) {
        if (i11 > oVar.size()) {
            int size = size();
            StringBuilder sb2 = new StringBuilder(40);
            sb2.append("Length too large: ");
            sb2.append(i11);
            sb2.append(size);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (i10 + i11 > oVar.size()) {
            int size2 = oVar.size();
            StringBuilder sb3 = new StringBuilder(59);
            sb3.append("Ran off end of other: ");
            sb3.append(i10);
            sb3.append(", ");
            sb3.append(i11);
            throw new IllegalArgumentException(p183l7.h.i(sb3, ", ", size2));
        }
        int iZ = z() + i11;
        int iZ2 = z();
        int iZ3 = oVar.z() + i10;
        while (iZ2 < iZ) {
            if (this.f32491b[iZ2] != oVar.f32491b[iZ3]) {
                return false;
            }
            iZ2++;
            iZ3++;
        }
        return true;
    }

    public int z() {
        return 0;
    }
}
