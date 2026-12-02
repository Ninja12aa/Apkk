package io.sentry.cache.tape;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.H0;
import g5.C1023q;
import java.io.ByteArrayOutputStream;
import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c extends e {

    /* renamed from: H, reason: collision with root package name */
    public final h f9825H;

    /* renamed from: L, reason: collision with root package name */
    public final C1023q f9826L = new ByteArrayOutputStream();

    /* renamed from: M, reason: collision with root package name */
    public final d f9827M;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.ByteArrayOutputStream, g5.q] */
    public c(h hVar, d dVar) {
        this.f9825H = hVar;
        this.f9827M = dVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0070, code lost:
    
        if (r8 >= r4) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0074, code lost:
    
        r8 = r8 + r6;
        r6 = r6 << r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0079, code lost:
    
        if (r8 < r4) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x007b, code lost:
    
        r3.f9836H.setLength(r6);
        r3.f9836H.getChannel().force(r28);
        r4 = r3.Y((r3.f9841Y.f9829a + r17) + r4.f9830b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x009f, code lost:
    
        if (r4 > r3.f9840X.f9829a) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a1, code lost:
    
        r8 = r3.f9836H.getChannel();
        r8.position(r3.f9838M);
        r22 = r4 - 32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00ba, code lost:
    
        if (r8.transferTo(32, r22, r8) != r22) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00c4, code lost:
    
        throw new java.lang.AssertionError("Copied insufficient number of bytes!");
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00c7, code lost:
    
        r9 = r3.f9841Y.f9829a;
        r4 = r3.f9840X.f9829a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00d1, code lost:
    
        if (r9 >= r4) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00d3, code lost:
    
        r19 = 0;
        r9 = (r3.f9838M + r9) - 32;
        r4 = r6;
        r3.Z(r4, r3.f9839Q, r4, r9);
        r3.f9841Y = new io.sentry.cache.tape.f(r9, r3.f9841Y.f9830b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00fe, code lost:
    
        r3.f9838M = r4;
        r6 = 32;
        r4 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0105, code lost:
    
        if (r4 <= r19) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0107, code lost:
    
        r8 = (int) java.lang.Math.min(r4, com.google.android.libraries.barhopper.RecognitionOptions.AZTEC);
        r3.X(r8, r6, io.sentry.cache.tape.h.f9835e0);
        r8 = r8;
        r4 = r4 - r8;
        r6 = r6 + r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00f1, code lost:
    
        r4 = r6;
        r19 = 0;
        r3.Z(r4, r3.f9839Q, r4, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c5, code lost:
    
        r22 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x011b, code lost:
    
        if (r3.f9839Q != 0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x011d, code lost:
    
        r12 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0120, code lost:
    
        if (r12 == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0122, code lost:
    
        r9 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0133, code lost:
    
        r13 = new io.sentry.cache.tape.f(r9, r1);
        io.sentry.cache.tape.h.a0(r11, 0, r1);
        r3.X(4, r9, r11);
        r3.X(r1, r9 + r17, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0144, code lost:
    
        if (r12 == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0146, code lost:
    
        r7 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x014d, code lost:
    
        r3.Z(r3.f9838M, r3.f9839Q + 1, r7, r9);
        r3.f9841Y = r13;
        r3.f9839Q++;
        r3.f9843a0++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0163, code lost:
    
        if (r12 == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0165, code lost:
    
        r3.f9840X = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0167, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0148, code lost:
    
        r7 = r3.f9840X.f9829a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0124, code lost:
    
        r15 = r3.Y((r3.f9841Y.f9829a + r17) + r4.f9830b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x011f, code lost:
    
        r12 = false;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r28v1 */
    /* JADX WARN: Type inference failed for: r28v2 */
    /* JADX WARN: Type inference failed for: r28v3, types: [long] */
    /* JADX WARN: Type inference failed for: r28v4 */
    @Override // io.sentry.cache.tape.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(Comparable comparable) {
        long j;
        boolean z3;
        long j6;
        C1023q c1023q = this.f9826L;
        c1023q.reset();
        this.f9827M.d(comparable, c1023q);
        byte[] b6 = c1023q.b();
        int size = c1023q.size();
        h hVar = this.f9825H;
        hVar.getClass();
        byte[] bArr = hVar.f9842Z;
        if (b6 != null) {
            if (size >= 0 && size <= b6.length) {
                if (!hVar.f9846d0) {
                    int i6 = hVar.f9844b0;
                    if (i6 != -1 && hVar.f9839Q == i6) {
                        hVar.U(1);
                    }
                    long j7 = size + 4;
                    long j8 = hVar.f9838M;
                    long j9 = 32;
                    if (hVar.f9839Q == 0) {
                        z3 = 1;
                        j = 4;
                        j6 = 32;
                    } else {
                        f fVar = hVar.f9841Y;
                        long j10 = fVar.f9829a;
                        int i7 = fVar.f9830b;
                        j = 4;
                        long j11 = hVar.f9840X.f9829a;
                        if (j10 >= j11) {
                            j6 = (j10 - j11) + 4 + i7 + 32;
                            z3 = 1;
                        } else {
                            z3 = 1;
                            j6 = (((j10 + 4) + i7) + j8) - j11;
                        }
                    }
                    long j12 = j8 - j6;
                } else {
                    throw new IllegalStateException("closed");
                }
            } else {
                throw new IndexOutOfBoundsException();
            }
        } else {
            throw new NullPointerException("data == null");
        }
    }

    @Override // io.sentry.cache.tape.e
    public final void R(int i6) {
        this.f9825H.U(i6);
    }

    @Override // io.sentry.cache.tape.e
    public final void S() {
        h hVar = this.f9825H;
        if (!hVar.f9845c0) {
            hVar.f9836H.getChannel().force(false);
        }
    }

    @Override // io.sentry.cache.tape.e
    public final void clear() {
        this.f9825H.clear();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f9825H.close();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        h hVar = this.f9825H;
        hVar.getClass();
        return new H0(this, new g(hVar));
    }

    @Override // io.sentry.cache.tape.e
    public final int size() {
        return this.f9825H.f9839Q;
    }

    public final String toString() {
        return "FileObjectQueue{queueFile=" + this.f9825H + '}';
    }
}
