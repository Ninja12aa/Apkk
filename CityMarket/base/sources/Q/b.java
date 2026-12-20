package Q;

import com.medallia.digital.mobilesdk.C2606t1;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: ByteOrderedDataOutputStream.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends FilterOutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OutputStream f6071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ByteOrder f6072b;

    public b(OutputStream outputStream, ByteOrder byteOrder) {
        super(outputStream);
        this.f6071a = outputStream;
        this.f6072b = byteOrder;
    }

    public final void a(int i10) throws IOException {
        ByteOrder byteOrder = this.f6072b;
        ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
        OutputStream outputStream = this.f6071a;
        if (byteOrder == byteOrder2) {
            outputStream.write(i10 & C2606t1.f25309c);
            outputStream.write((i10 >>> 8) & C2606t1.f25309c);
            outputStream.write((i10 >>> 16) & C2606t1.f25309c);
            outputStream.write((i10 >>> 24) & C2606t1.f25309c);
            return;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            outputStream.write((i10 >>> 24) & C2606t1.f25309c);
            outputStream.write((i10 >>> 16) & C2606t1.f25309c);
            outputStream.write((i10 >>> 8) & C2606t1.f25309c);
            outputStream.write(i10 & C2606t1.f25309c);
        }
    }

    public final void b(short s10) throws IOException {
        ByteOrder byteOrder = this.f6072b;
        ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
        OutputStream outputStream = this.f6071a;
        if (byteOrder == byteOrder2) {
            outputStream.write(s10 & 255);
            outputStream.write((s10 >>> 8) & C2606t1.f25309c);
        } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
            outputStream.write((s10 >>> 8) & C2606t1.f25309c);
            outputStream.write(s10 & 255);
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        this.f6071a.write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i10, int i11) throws IOException {
        this.f6071a.write(bArr, i10, i11);
    }
}
