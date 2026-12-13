package E0;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import w0.AbstractC1409h;
import w0.C1406e;
import w0.C1407f;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class q extends AbstractC1409h {

    /* renamed from: i, reason: collision with root package name */
    public int[] f1983i;

    /* renamed from: j, reason: collision with root package name */
    public int[] f1984j;

    @Override // w0.InterfaceC1408g
    public final void f(ByteBuffer byteBuffer) {
        int[] iArr = this.f1984j;
        iArr.getClass();
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        ByteBuffer k2 = k(((limit - position) / this.f17243b.f17241d) * this.f17244c.f17241d);
        while (position < limit) {
            for (int i9 : iArr) {
                int r9 = (AbstractC1527v.r(this.f17243b.f17240c) * i9) + position;
                int i10 = this.f17243b.f17240c;
                if (i10 != 2) {
                    if (i10 == 3) {
                        k2.put(byteBuffer.get(r9));
                    } else if (i10 != 4) {
                        if (i10 != 21) {
                            if (i10 != 22) {
                                if (i10 != 268435456) {
                                    if (i10 != 1342177280) {
                                        if (i10 != 1610612736) {
                                            throw new IllegalStateException("Unexpected encoding: " + this.f17243b.f17240c);
                                        }
                                    }
                                }
                            }
                            k2.putInt(byteBuffer.getInt(r9));
                        }
                        ByteOrder order = byteBuffer.order();
                        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
                        byte b9 = byteBuffer.get(order == byteOrder ? r9 : r9 + 2);
                        byte b10 = byteBuffer.get(r9 + 1);
                        if (byteBuffer.order() == byteOrder) {
                            r9 += 2;
                        }
                        int i11 = ((((b9 << 24) & (-16777216)) | ((b10 << 16) & 16711680)) | ((byteBuffer.get(r9) << 8) & 65280)) >> 8;
                        AbstractC1506a.b("Value out of range of 24-bit integer: " + Integer.toHexString(i11), (i11 & (-16777216)) == 0 || (i11 & (-8388608)) == -8388608);
                        AbstractC1506a.c(k2.remaining() >= 3);
                        k2.put((byte) (k2.order() == byteOrder ? (i11 & 16711680) >> 16 : i11 & 255)).put((byte) ((i11 & 65280) >> 8)).put((byte) (k2.order() == byteOrder ? i11 & 255 : (i11 & 16711680) >> 16));
                    } else {
                        k2.putFloat(byteBuffer.getFloat(r9));
                    }
                }
                k2.putShort(byteBuffer.getShort(r9));
            }
            position += this.f17243b.f17241d;
        }
        byteBuffer.position(limit);
        k2.flip();
    }

    @Override // w0.AbstractC1409h
    public final C1406e g(C1406e c1406e) {
        int[] iArr = this.f1983i;
        if (iArr == null) {
            return C1406e.f17237e;
        }
        int i9 = c1406e.f17240c;
        if (!AbstractC1527v.G(i9)) {
            throw new C1407f(c1406e);
        }
        int length = iArr.length;
        int i10 = c1406e.f17239b;
        boolean z8 = i10 != length;
        int i11 = 0;
        while (i11 < iArr.length) {
            int i12 = iArr[i11];
            if (i12 >= i10) {
                throw new C1407f("Channel map (" + Arrays.toString(iArr) + ") trying to access non-existent input channel.", c1406e);
            }
            z8 |= i12 != i11;
            i11++;
        }
        if (z8) {
            return new C1406e(c1406e.f17238a, iArr.length, i9);
        }
        return C1406e.f17237e;
    }

    @Override // w0.AbstractC1409h
    public final void h() {
        this.f1984j = this.f1983i;
    }

    @Override // w0.AbstractC1409h
    public final void j() {
        this.f1984j = null;
        this.f1983i = null;
    }
}
