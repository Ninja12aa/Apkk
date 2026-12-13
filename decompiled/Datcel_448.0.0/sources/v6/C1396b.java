package v6;

import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbEndpoint;
import java.io.InputStream;
import java.util.UUID;
import r0.RunnableC1185c;
import w6.AbstractC1422b;

/* renamed from: v6.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1396b extends Thread {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17140a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f17141b = true;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ E4.g f17142c;

    public /* synthetic */ C1396b(E4.g gVar, int i9) {
        this.f17140a = i9;
        this.f17142c = gVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        i iVar;
        int i9;
        e eVar;
        int i10 = 3;
        int i11 = 5;
        int i12 = 0;
        int i13 = 1;
        switch (this.f17140a) {
            case 0:
                while (this.f17141b) {
                    try {
                        UUID uuid = c.f17143B;
                        AbstractC1422b.b("c", 5, "读数据...");
                        c cVar = (c) this.f17142c;
                        cVar.f17148f = ((InputStream) cVar.f2062a).read(cVar.f17152w);
                        AbstractC1422b.b("c", 5, "len..." + ((c) this.f17142c).f17148f);
                        c cVar2 = (c) this.f17142c;
                        if (cVar2.f17148f > 0) {
                            synchronized (cVar2.f17154y) {
                                c cVar3 = (c) this.f17142c;
                                byte[] bArr = cVar3.f17152w;
                                int i14 = cVar3.f17148f;
                                byte[] bArr2 = new byte[i14];
                                System.arraycopy(bArr, 0, bArr2, 0, i14);
                                ((c) this.f17142c).f17144A.write(bArr2);
                                ((c) this.f17142c).f17154y.notifyAll();
                                Thread.sleep(10L);
                                E2.e.B(new RunnableC1185c(this, bArr2, i10));
                            }
                        }
                    } catch (Exception unused) {
                        if (((c) this.f17142c).f17150u != null) {
                            E2.e.B(new t3.e(this, i13));
                            return;
                        }
                        return;
                    }
                }
                return;
            case 1:
                while (this.f17141b) {
                    try {
                        try {
                            AbstractC1422b.b("g", 5, "IoReader thread run...");
                            g gVar = (g) this.f17142c;
                            gVar.f17166e = ((InputStream) gVar.f2062a).read(gVar.f17172x);
                            g gVar2 = (g) this.f17142c;
                            int i15 = gVar2.f17166e;
                            if (i15 > 0) {
                                AbstractC1422b.b("g", 5, "rend " + ((g) this.f17142c).f17166e + " bytes");
                                synchronized (((g) this.f17142c).f17173y) {
                                    g gVar3 = (g) this.f17142c;
                                    byte[] bArr3 = gVar3.f17172x;
                                    int i16 = gVar3.f17166e;
                                    byte[] bArr4 = new byte[i16];
                                    System.arraycopy(bArr3, 0, bArr4, 0, i16);
                                    ((g) this.f17142c).f17174z.write(bArr4);
                                    ((g) this.f17142c).f17173y.notifyAll();
                                    Thread.sleep(10L);
                                    E2.e.B(new RunnableC1185c(this, bArr4, 4));
                                }
                            } else if (i15 == -1 && gVar2.f17168t != null) {
                                E2.e.B(new e(this, i12));
                            }
                        } catch (Exception e9) {
                            e9.printStackTrace();
                            if (((g) this.f17142c).f17168t == null) {
                                return;
                            } else {
                                eVar = new e(this, i13);
                            }
                        }
                    } finally {
                        if (((g) this.f17142c).f17168t != null) {
                            E2.e.B(new e(this, i13));
                        }
                    }
                }
                if (((g) this.f17142c).f17168t != null) {
                    eVar = new e(this, i13);
                    E2.e.B(eVar);
                    return;
                }
                return;
            case 2:
                while (this.f17141b) {
                    try {
                        i iVar2 = (i) this.f17142c;
                        iVar2.f17178d = ((InputStream) iVar2.f2062a).read(iVar2.f17183v);
                        i iVar3 = (i) this.f17142c;
                        if (iVar3.f17178d > 0) {
                            synchronized (iVar3.f17185x) {
                                int i17 = 0;
                                while (true) {
                                    try {
                                        iVar = (i) this.f17142c;
                                        i9 = iVar.f17178d;
                                        if (i17 < i9) {
                                            byte b9 = iVar.f17183v[i17];
                                            if (b9 == 19) {
                                                iVar.f17180f = true;
                                            } else if (b9 == 17) {
                                                iVar.f17180f = false;
                                            } else {
                                                i17++;
                                            }
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                byte[] bArr5 = iVar.f17183v;
                                byte[] bArr6 = new byte[i9];
                                System.arraycopy(bArr5, 0, bArr6, 0, i9);
                                ((i) this.f17142c).f17186y.write(bArr6);
                                ((i) this.f17142c).f17185x.notifyAll();
                                Thread.sleep(10L);
                                E2.e.B(new RunnableC1185c(this, bArr6, i11));
                            }
                        }
                    } catch (Exception unused2) {
                        if (((i) this.f17142c).f17182u != null) {
                            E2.e.B(new t3.e(this, 2));
                            return;
                        }
                        return;
                    }
                }
                return;
            default:
                while (this.f17141b) {
                    try {
                        m mVar = (m) this.f17142c;
                        UsbDeviceConnection usbDeviceConnection = mVar.f17203f;
                        if (usbDeviceConnection != null) {
                            UsbEndpoint usbEndpoint = mVar.f17205u;
                            byte[] bArr7 = mVar.f17197C;
                            int bulkTransfer = usbDeviceConnection.bulkTransfer(usbEndpoint, bArr7, bArr7.length, 200);
                            AbstractC1422b.a("长度" + bulkTransfer);
                            if (bulkTransfer > 0) {
                                synchronized (((m) this.f17142c).f17195A) {
                                    byte[] bArr8 = new byte[bulkTransfer];
                                    System.arraycopy(((m) this.f17142c).f17197C, 0, bArr8, 0, bulkTransfer);
                                    ((m) this.f17142c).f17196B.write(bArr8);
                                    AbstractC1422b.b("m", 5, "byteArrayOutputStream write size:" + ((m) this.f17142c).f17196B.size());
                                    ((m) this.f17142c).f17195A.notifyAll();
                                    E2.e.B(new RunnableC1185c(this, bArr8, 6));
                                }
                            } else {
                                continue;
                            }
                        }
                    } catch (Exception unused3) {
                        if (((m) this.f17142c).f17209y != null) {
                            E2.e.B(new t3.e(this, i10));
                            return;
                        }
                        return;
                    }
                }
                return;
        }
    }
}
