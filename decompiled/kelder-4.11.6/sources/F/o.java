package F;

import com.google.firebase.perf.util.Constants;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.FilterOutputStream;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class o extends FilterOutputStream {

    /* renamed from: Y, reason: collision with root package name */
    public static final byte[] f1458Y = "Exif\u0000\u0000".getBytes(j.f1438d);

    /* renamed from: S, reason: collision with root package name */
    public final n f1459S;

    /* renamed from: T, reason: collision with root package name */
    public final byte[] f1460T;

    /* renamed from: U, reason: collision with root package name */
    public final ByteBuffer f1461U;

    /* renamed from: V, reason: collision with root package name */
    public int f1462V;

    /* renamed from: W, reason: collision with root package name */
    public int f1463W;

    /* renamed from: X, reason: collision with root package name */
    public int f1464X;

    public o(ByteArrayOutputStream byteArrayOutputStream, n nVar) {
        super(new BufferedOutputStream(byteArrayOutputStream, 65536));
        this.f1460T = new byte[1];
        this.f1461U = ByteBuffer.allocate(4);
        this.f1462V = 0;
        this.f1459S = nVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0383, code lost:
    
        ((java.io.FilterOutputStream) r19).out.write(r20, r4, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0388, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0381, code lost:
    
        if (r5 <= 0) goto L159;
     */
    @Override // java.io.FilterOutputStream, java.io.OutputStream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void write(byte[] r20, int r21, int r22) {
        /*
            Method dump skipped, instructions count: 905
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: F.o.write(byte[], int, int):void");
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(int i5) {
        byte b2 = (byte) (i5 & Constants.MAX_HOST_LENGTH);
        byte[] bArr = this.f1460T;
        bArr[0] = b2;
        write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }
}
