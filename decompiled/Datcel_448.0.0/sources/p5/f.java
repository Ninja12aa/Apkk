package p5;

import I.RunnableC0054c;
import b5.m;
import e5.x;
import g5.I;
import java.io.DataInputStream;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import org.apache.tika.fork.ForkServer;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public DataInputStream f14961a;

    /* renamed from: b, reason: collision with root package name */
    public c f14962b;

    /* renamed from: c, reason: collision with root package name */
    public m f14963c;

    /* renamed from: d, reason: collision with root package name */
    public byte[] f14964d;

    /* renamed from: e, reason: collision with root package name */
    public a f14965e;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f14966f;

    public static long b(byte[] bArr) {
        return (bArr[2] << 56) + ((bArr[3] & ForkServer.ERROR) << 48) + ((bArr[4] & ForkServer.ERROR) << 40) + ((bArr[5] & ForkServer.ERROR) << 32) + ((bArr[6] & ForkServer.ERROR) << 24) + ((bArr[7] & ForkServer.ERROR) << 16) + ((bArr[8] & ForkServer.ERROR) << 8) + (bArr[9] & ForkServer.ERROR);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(boolean z8, byte b9, byte[] bArr) {
        b bVar;
        if (b9 == 9) {
            if (!z8) {
                throw new d("PING must not fragment across frames");
            }
            if (bArr.length > 125) {
                throw new d("PING frame too long");
            }
            c cVar = this.f14962b;
            synchronized (cVar) {
                cVar.e((byte) 10, bArr);
            }
            return;
        }
        a aVar = this.f14965e;
        if (aVar != null && b9 != 0) {
            throw new d("Failed to continue outstanding frame");
        }
        if (aVar == null && b9 == 0) {
            throw new d("Received continuing frame, but there's nothing to continue");
        }
        if (aVar == null) {
            if (b9 == 2) {
                I i9 = new I();
                i9.f12153b = 0;
                i9.f12152a = new ArrayList();
                bVar = i9;
            } else {
                b bVar2 = new b();
                bVar2.f14946a = new StringBuilder();
                bVar = bVar2;
            }
            this.f14965e = bVar;
        }
        if (!this.f14965e.a(bArr)) {
            throw new d("Failed to decode frame");
        }
        if (z8) {
            e b10 = this.f14965e.b();
            this.f14965e = null;
            m mVar = this.f14963c;
            mVar.getClass();
            String str = b10.f14960a;
            x xVar = (x) mVar.f9452c;
            if (xVar.f11673j.N()) {
                xVar.f11673j.t(U4.e.h("ws message: ", str), null, new Object[0]);
            }
            xVar.f11672i.execute(new RunnableC0054c(20, mVar, str, false));
        }
    }

    public final void c() {
        byte[] bArr;
        byte b9;
        boolean z8;
        long j9;
        this.f14963c = this.f14962b.f14951c;
        while (!this.f14966f) {
            try {
                this.f14961a.readFully(this.f14964d, 0, 1);
                bArr = this.f14964d;
                b9 = bArr[0];
                z8 = (b9 & 128) != 0;
            } catch (SocketTimeoutException unused) {
            } catch (IOException e9) {
                d dVar = new d("IO Error", e9);
                this.f14966f = true;
                c cVar = this.f14962b;
                cVar.f14951c.U(dVar);
                if (cVar.f14949a == 3) {
                    cVar.a();
                }
                cVar.b();
            } catch (d e10) {
                this.f14966f = true;
                c cVar2 = this.f14962b;
                cVar2.f14951c.U(e10);
                if (cVar2.f14949a == 3) {
                    cVar2.a();
                }
                cVar2.b();
            }
            if ((b9 & 112) != 0) {
                throw new d("Invalid frame received");
            }
            byte b10 = (byte) (b9 & 15);
            this.f14961a.readFully(bArr, 1, 1);
            byte[] bArr2 = this.f14964d;
            byte b11 = bArr2[1];
            if (b11 < 126) {
                j9 = b11;
            } else if (b11 == 126) {
                this.f14961a.readFully(bArr2, 2, 2);
                byte[] bArr3 = this.f14964d;
                j9 = ((bArr3[2] & ForkServer.ERROR) << 8) | (bArr3[3] & ForkServer.ERROR);
            } else if (b11 == Byte.MAX_VALUE) {
                this.f14961a.readFully(bArr2, 2, 8);
                j9 = b(this.f14964d);
            } else {
                j9 = 0;
            }
            int i9 = (int) j9;
            byte[] bArr4 = new byte[i9];
            this.f14961a.readFully(bArr4, 0, i9);
            if (b10 == 8) {
                this.f14962b.b();
            } else if (b10 != 10) {
                if (b10 != 1 && b10 != 2 && b10 != 9 && b10 != 0) {
                    throw new d("Unsupported opcode: " + ((int) b10));
                }
                a(z8, b10, bArr4);
            }
        }
    }
}
