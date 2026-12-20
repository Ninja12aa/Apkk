package kb;

import java.io.OutputStream;
import java.nio.channels.WritableByteChannel;

/* loaded from: classes3.dex */
public interface g extends b0, WritableByteChannel {
    g B();

    g N0(long j10);

    g Q();

    OutputStream R0();

    long S0(d0 d0Var);

    @Override // kb.b0, java.io.Flushable
    void flush();

    g g0(String str);

    f l();

    g o0(String str, int i10, int i11);

    g p0(long j10);

    g q0(i iVar);

    g write(byte[] bArr);

    g write(byte[] bArr, int i10, int i11);

    g writeByte(int i10);

    g writeInt(int i10);

    g writeShort(int i10);
}
