package w0;

import java.nio.ByteBuffer;
import org.apache.tika.fork.ForkServer;
import y0.AbstractC1527v;

/* renamed from: w0.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1412k extends AbstractC1409h {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e4 A[ADDED_TO_REGION, LOOP:6: B:42:0x00e4->B:43:0x00e6, LOOP_START, PHI: r0
      0x00e4: PHI (r0v1 int) = (r0v0 int), (r0v2 int) binds: [B:13:0x003e, B:43:0x00e6] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // w0.InterfaceC1408g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(ByteBuffer byteBuffer) {
        int i9;
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i10 = limit - position;
        int i11 = this.f17243b.f17240c;
        if (i11 != 3) {
            if (i11 != 4) {
                if (i11 != 21) {
                    if (i11 != 22) {
                        if (i11 != 268435456) {
                            if (i11 != 1342177280) {
                                if (i11 != 1610612736) {
                                    throw new IllegalStateException();
                                }
                            }
                        }
                        ByteBuffer k2 = k(i10);
                        i9 = this.f17243b.f17240c;
                        if (i9 == 3) {
                            while (position < limit) {
                                k2.put((byte) 0);
                                k2.put((byte) ((byteBuffer.get(position) & ForkServer.ERROR) - 128));
                                position++;
                            }
                        } else if (i9 == 4) {
                            while (position < limit) {
                                short h9 = (short) (AbstractC1527v.h(byteBuffer.getFloat(position), -1.0f, 1.0f) * 32767.0f);
                                k2.put((byte) (h9 & 255));
                                k2.put((byte) ((h9 >> 8) & 255));
                                position += 4;
                            }
                        } else if (i9 == 21) {
                            while (position < limit) {
                                k2.put(byteBuffer.get(position + 1));
                                k2.put(byteBuffer.get(position + 2));
                                position += 3;
                            }
                        } else if (i9 == 22) {
                            while (position < limit) {
                                k2.put(byteBuffer.get(position + 2));
                                k2.put(byteBuffer.get(position + 3));
                                position += 4;
                            }
                        } else if (i9 == 268435456) {
                            while (position < limit) {
                                k2.put(byteBuffer.get(position + 1));
                                k2.put(byteBuffer.get(position));
                                position += 2;
                            }
                        } else if (i9 == 1342177280) {
                            while (position < limit) {
                                k2.put(byteBuffer.get(position + 1));
                                k2.put(byteBuffer.get(position));
                                position += 3;
                            }
                        } else {
                            if (i9 != 1610612736) {
                                throw new IllegalStateException();
                            }
                            while (position < limit) {
                                k2.put(byteBuffer.get(position + 1));
                                k2.put(byteBuffer.get(position));
                                position += 4;
                            }
                        }
                        byteBuffer.position(byteBuffer.limit());
                        k2.flip();
                    }
                }
                i10 /= 3;
            }
            i10 /= 2;
            ByteBuffer k22 = k(i10);
            i9 = this.f17243b.f17240c;
            if (i9 == 3) {
            }
            byteBuffer.position(byteBuffer.limit());
            k22.flip();
        }
        i10 *= 2;
        ByteBuffer k222 = k(i10);
        i9 = this.f17243b.f17240c;
        if (i9 == 3) {
        }
        byteBuffer.position(byteBuffer.limit());
        k222.flip();
    }

    @Override // w0.AbstractC1409h
    public final C1406e g(C1406e c1406e) {
        int i9 = c1406e.f17240c;
        if (i9 == 3 || i9 == 2 || i9 == 268435456 || i9 == 21 || i9 == 1342177280 || i9 == 22 || i9 == 1610612736 || i9 == 4) {
            return i9 != 2 ? new C1406e(c1406e.f17238a, c1406e.f17239b, 2) : C1406e.f17237e;
        }
        throw new C1407f(c1406e);
    }
}
