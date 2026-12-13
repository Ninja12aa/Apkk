package O0;

import A0.AbstractC0004c;
import android.net.Uri;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class H extends AbstractC0004c implements InterfaceC0194e {

    /* renamed from: e, reason: collision with root package name */
    public final LinkedBlockingQueue f4812e;

    /* renamed from: f, reason: collision with root package name */
    public final long f4813f;

    /* renamed from: t, reason: collision with root package name */
    public byte[] f4814t;

    /* renamed from: u, reason: collision with root package name */
    public int f4815u;

    public H() {
        super(true);
        this.f4813f = 8000L;
        this.f4812e = new LinkedBlockingQueue();
        this.f4814t = new byte[0];
        this.f4815u = -1;
    }

    @Override // O0.InterfaceC0194e
    public final String a() {
        AbstractC1506a.i(this.f4815u != -1);
        int i9 = this.f4815u;
        int i10 = this.f4815u + 1;
        String str = AbstractC1527v.f17731a;
        Locale locale = Locale.US;
        return U4.e.f("RTP/AVP/TCP;unicast;interleaved=", i9, i10, "-");
    }

    @Override // O0.InterfaceC0194e
    public final int f() {
        return this.f4815u;
    }

    @Override // O0.InterfaceC0194e
    public final boolean r() {
        return false;
    }

    @Override // v0.InterfaceC1365h
    public final int read(byte[] bArr, int i9, int i10) {
        if (i10 == 0) {
            return 0;
        }
        int min = Math.min(i10, this.f4814t.length);
        System.arraycopy(this.f4814t, 0, bArr, i9, min);
        byte[] bArr2 = this.f4814t;
        this.f4814t = Arrays.copyOfRange(bArr2, min, bArr2.length);
        if (min == i10) {
            return min;
        }
        try {
            byte[] bArr3 = (byte[]) this.f4812e.poll(this.f4813f, TimeUnit.MILLISECONDS);
            if (bArr3 == null) {
                return -1;
            }
            int min2 = Math.min(i10 - min, bArr3.length);
            System.arraycopy(bArr3, 0, bArr, i9 + min, min2);
            if (min2 < bArr3.length) {
                this.f4814t = Arrays.copyOfRange(bArr3, min2, bArr3.length);
            }
            return min + min2;
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return -1;
        }
    }

    @Override // A0.h
    public final Uri s() {
        return null;
    }

    @Override // A0.h
    public final long z(A0.k kVar) {
        this.f4815u = kVar.f40a.getPort();
        return -1L;
    }

    @Override // A0.h
    public final void close() {
    }

    @Override // O0.InterfaceC0194e
    public final H x() {
        return this;
    }
}
