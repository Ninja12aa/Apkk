package E0;

import java.nio.ByteBuffer;
import org.apache.tika.fork.ForkServer;
import w0.AbstractC1409h;
import w0.C1406e;
import w0.C1407f;

/* loaded from: classes.dex */
public final class F extends AbstractC1409h {

    /* renamed from: i, reason: collision with root package name */
    public static final int f1886i = Float.floatToIntBits(Float.NaN);

    public static void l(int i9, ByteBuffer byteBuffer) {
        int floatToIntBits = Float.floatToIntBits((float) (i9 * 4.656612875245797E-10d));
        if (floatToIntBits == f1886i) {
            floatToIntBits = Float.floatToIntBits(0.0f);
        }
        byteBuffer.putInt(floatToIntBits);
    }

    @Override // w0.InterfaceC1408g
    public final void f(ByteBuffer byteBuffer) {
        ByteBuffer k2;
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i9 = limit - position;
        int i10 = this.f17243b.f17240c;
        if (i10 == 21) {
            k2 = k((i9 / 3) * 4);
            while (position < limit) {
                l(((byteBuffer.get(position) & ForkServer.ERROR) << 8) | ((byteBuffer.get(position + 1) & ForkServer.ERROR) << 16) | ((byteBuffer.get(position + 2) & ForkServer.ERROR) << 24), k2);
                position += 3;
            }
        } else if (i10 == 22) {
            k2 = k(i9);
            while (position < limit) {
                l((byteBuffer.get(position) & ForkServer.ERROR) | ((byteBuffer.get(position + 1) & ForkServer.ERROR) << 8) | ((byteBuffer.get(position + 2) & ForkServer.ERROR) << 16) | ((byteBuffer.get(position + 3) & ForkServer.ERROR) << 24), k2);
                position += 4;
            }
        } else if (i10 == 1342177280) {
            k2 = k((i9 / 3) * 4);
            while (position < limit) {
                l(((byteBuffer.get(position + 2) & ForkServer.ERROR) << 8) | ((byteBuffer.get(position + 1) & ForkServer.ERROR) << 16) | ((byteBuffer.get(position) & ForkServer.ERROR) << 24), k2);
                position += 3;
            }
        } else {
            if (i10 != 1610612736) {
                throw new IllegalStateException();
            }
            k2 = k(i9);
            while (position < limit) {
                l((byteBuffer.get(position + 3) & ForkServer.ERROR) | ((byteBuffer.get(position + 2) & ForkServer.ERROR) << 8) | ((byteBuffer.get(position + 1) & ForkServer.ERROR) << 16) | ((byteBuffer.get(position) & ForkServer.ERROR) << 24), k2);
                position += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        k2.flip();
    }

    @Override // w0.AbstractC1409h
    public final C1406e g(C1406e c1406e) {
        int i9 = c1406e.f17240c;
        if (i9 == 21 || i9 == 1342177280 || i9 == 22 || i9 == 1610612736 || i9 == 4) {
            return i9 != 4 ? new C1406e(c1406e.f17238a, c1406e.f17239b, 4) : C1406e.f17237e;
        }
        throw new C1407f(c1406e);
    }
}
