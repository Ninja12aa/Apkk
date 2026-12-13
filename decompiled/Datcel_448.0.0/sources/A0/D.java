package A0;

import android.net.Uri;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* loaded from: classes.dex */
public final class D extends AbstractC0004c {

    /* renamed from: e, reason: collision with root package name */
    public final int f4e;

    /* renamed from: f, reason: collision with root package name */
    public final byte[] f5f;

    /* renamed from: t, reason: collision with root package name */
    public final DatagramPacket f6t;

    /* renamed from: u, reason: collision with root package name */
    public Uri f7u;

    /* renamed from: v, reason: collision with root package name */
    public DatagramSocket f8v;

    /* renamed from: w, reason: collision with root package name */
    public MulticastSocket f9w;

    /* renamed from: x, reason: collision with root package name */
    public InetAddress f10x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f11y;

    /* renamed from: z, reason: collision with root package name */
    public int f12z;

    public D(int i9) {
        super(true);
        this.f4e = i9;
        byte[] bArr = new byte[2000];
        this.f5f = bArr;
        this.f6t = new DatagramPacket(bArr, 0, 2000);
    }

    @Override // A0.h
    public final void close() {
        this.f7u = null;
        MulticastSocket multicastSocket = this.f9w;
        if (multicastSocket != null) {
            try {
                InetAddress inetAddress = this.f10x;
                inetAddress.getClass();
                multicastSocket.leaveGroup(inetAddress);
            } catch (IOException unused) {
            }
            this.f9w = null;
        }
        DatagramSocket datagramSocket = this.f8v;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f8v = null;
        }
        this.f10x = null;
        this.f12z = 0;
        if (this.f11y) {
            this.f11y = false;
            c();
        }
    }

    @Override // v0.InterfaceC1365h
    public final int read(byte[] bArr, int i9, int i10) {
        if (i10 == 0) {
            return 0;
        }
        int i11 = this.f12z;
        DatagramPacket datagramPacket = this.f6t;
        if (i11 == 0) {
            try {
                DatagramSocket datagramSocket = this.f8v;
                datagramSocket.getClass();
                datagramSocket.receive(datagramPacket);
                int length = datagramPacket.getLength();
                this.f12z = length;
                b(length);
            } catch (SocketTimeoutException e9) {
                throw new C(e9, 2002);
            } catch (IOException e10) {
                throw new C(e10, 2001);
            }
        }
        int length2 = datagramPacket.getLength();
        int i12 = this.f12z;
        int min = Math.min(i12, i10);
        System.arraycopy(this.f5f, length2 - i12, bArr, i9, min);
        this.f12z -= min;
        return min;
    }

    @Override // A0.h
    public final Uri s() {
        return this.f7u;
    }

    @Override // A0.h
    public final long z(k kVar) {
        Uri uri = kVar.f40a;
        this.f7u = uri;
        String host = uri.getHost();
        host.getClass();
        int port = this.f7u.getPort();
        e();
        try {
            this.f10x = InetAddress.getByName(host);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.f10x, port);
            if (this.f10x.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.f9w = multicastSocket;
                multicastSocket.joinGroup(this.f10x);
                this.f8v = this.f9w;
            } else {
                this.f8v = new DatagramSocket(inetSocketAddress);
            }
            this.f8v.setSoTimeout(this.f4e);
            this.f11y = true;
            h(kVar);
            return -1L;
        } catch (IOException e9) {
            throw new C(e9, 2001);
        } catch (SecurityException e10) {
            throw new C(e10, 2006);
        }
    }
}
