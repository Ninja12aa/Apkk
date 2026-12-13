package O0;

import android.net.Uri;
import java.net.DatagramSocket;
import java.util.Locale;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class J implements InterfaceC0194e {

    /* renamed from: a, reason: collision with root package name */
    public final A0.D f4816a = new A0.D(D3.c.l(8000));

    /* renamed from: b, reason: collision with root package name */
    public J f4817b;

    @Override // O0.InterfaceC0194e
    public final String a() {
        int f9 = f();
        AbstractC1506a.i(f9 != -1);
        String str = AbstractC1527v.f17731a;
        Locale locale = Locale.US;
        return U4.e.f("RTP/AVP;unicast;client_port=", f9, 1 + f9, "-");
    }

    @Override // A0.h
    public final void close() {
        this.f4816a.close();
        J j9 = this.f4817b;
        if (j9 != null) {
            j9.close();
        }
    }

    @Override // O0.InterfaceC0194e
    public final int f() {
        DatagramSocket datagramSocket = this.f4816a.f8v;
        int localPort = datagramSocket == null ? -1 : datagramSocket.getLocalPort();
        if (localPort == -1) {
            return -1;
        }
        return localPort;
    }

    @Override // A0.h
    public final void i(A0.B b9) {
        this.f4816a.i(b9);
    }

    @Override // O0.InterfaceC0194e
    public final boolean r() {
        return true;
    }

    @Override // v0.InterfaceC1365h
    public final int read(byte[] bArr, int i9, int i10) {
        try {
            return this.f4816a.read(bArr, i9, i10);
        } catch (A0.C e9) {
            if (e9.f33a == 2002) {
                return -1;
            }
            throw e9;
        }
    }

    @Override // A0.h
    public final Uri s() {
        return this.f4816a.f7u;
    }

    @Override // O0.InterfaceC0194e
    public final H x() {
        return null;
    }

    @Override // A0.h
    public final long z(A0.k kVar) {
        this.f4816a.z(kVar);
        return -1L;
    }
}
