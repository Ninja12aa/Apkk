package v6;

import B2.x;
import H1.E;
import android.content.Context;
import android.content.IntentFilter;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbEndpoint;
import android.hardware.usb.UsbInterface;
import android.hardware.usb.UsbManager;
import android.os.SystemClock;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import w6.AbstractC1422b;

/* loaded from: classes.dex */
public final class m extends E4.g {

    /* renamed from: F, reason: collision with root package name */
    public static final /* synthetic */ int f17194F = 0;

    /* renamed from: c, reason: collision with root package name */
    public UsbDevice f17200c;

    /* renamed from: d, reason: collision with root package name */
    public UsbManager f17201d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f17202e;

    /* renamed from: f, reason: collision with root package name */
    public UsbDeviceConnection f17203f;

    /* renamed from: t, reason: collision with root package name */
    public UsbInterface f17204t;

    /* renamed from: u, reason: collision with root package name */
    public UsbEndpoint f17205u;

    /* renamed from: v, reason: collision with root package name */
    public UsbEndpoint f17206v;

    /* renamed from: x, reason: collision with root package name */
    public int f17208x;

    /* renamed from: y, reason: collision with root package name */
    public final Y6.f f17209y;

    /* renamed from: z, reason: collision with root package name */
    public E f17210z;

    /* renamed from: w, reason: collision with root package name */
    public boolean f17207w = false;

    /* renamed from: A, reason: collision with root package name */
    public final Object f17195A = new Object();

    /* renamed from: B, reason: collision with root package name */
    public final ByteArrayOutputStream f17196B = new ByteArrayOutputStream();

    /* renamed from: C, reason: collision with root package name */
    public final byte[] f17197C = new byte[64];

    /* renamed from: D, reason: collision with root package name */
    public C1396b f17198D = null;

    /* renamed from: E, reason: collision with root package name */
    public k f17199E = new k(this, 0);

    public m(E e9) {
        this.f17208x = 0;
        this.f17210z = null;
        this.f17210z = e9;
        Context context = (Context) e9.f2520c;
        this.f17202e = context;
        this.f17200c = null;
        this.f17209y = (Y6.f) e9.f2523f;
        this.f17208x = e9.f2519b;
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.android.example.USB_PERMISSION");
            intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_DETACHED");
            context.registerReceiver(this.f17199E, intentFilter);
        } catch (Exception e10) {
            AbstractC1422b.a(e10.getMessage());
        }
    }

    @Override // E4.g
    public final synchronized boolean e() {
        UsbDeviceConnection usbDeviceConnection;
        Log.e("m", "close");
        try {
            k kVar = this.f17199E;
            if (kVar != null) {
                this.f17202e.unregisterReceiver(kVar);
                this.f17199E = null;
            }
        } catch (Exception e9) {
            Log.e("m", "close" + e9.getMessage());
        }
        this.f17210z = null;
        this.f17207w = false;
        C1396b c1396b = this.f17198D;
        if (c1396b != null) {
            c1396b.f17141b = false;
            c1396b.interrupt();
            this.f17198D = null;
        }
        this.f17208x = 0;
        if (this.f17201d != null) {
            this.f17201d = null;
        }
        if (this.f17200c != null) {
            this.f17200c = null;
        }
        UsbInterface usbInterface = this.f17204t;
        if (usbInterface == null || (usbDeviceConnection = this.f17203f) == null) {
            return false;
        }
        usbDeviceConnection.releaseInterface(usbInterface);
        this.f17203f.close();
        this.f17203f = null;
        this.f17204t = null;
        this.f17205u = null;
        this.f17206v = null;
        return true;
    }

    @Override // E4.g
    public final boolean r(byte[] bArr) {
        if (bArr == null) {
            throw new RuntimeException("data is empty");
        }
        if (this.f17203f == null) {
            throw new IOException("no connect");
        }
        ArrayList J8 = D3.c.J(bArr);
        int i9 = 0;
        int i10 = 0;
        while (true) {
            if (i9 >= J8.size()) {
                break;
            }
            int bulkTransfer = this.f17203f.bulkTransfer(this.f17206v, (byte[]) J8.get(i9), ((byte[]) J8.get(i9)).length, PipesIterator.DEFAULT_QUEUE_SIZE);
            Log.e("m", "send result" + bulkTransfer);
            if (bulkTransfer > 0) {
                i10 += bulkTransfer;
                i9++;
            } else {
                Log.e("m", "send error");
                try {
                    Thread.sleep(50L);
                } catch (InterruptedException unused) {
                }
            }
            if (!this.f17207w) {
                Log.e("m", "Interrupt transmission");
                break;
            }
        }
        J8.clear();
        if (i10 != bArr.length) {
            return false;
        }
        Log.e("m", "send success");
        return true;
    }

    public final void s() {
        if (this.f17203f == null) {
            throw new IOException("no connect");
        }
        byte[] bArr = new byte[256];
        int controlTransfer = this.f17203f.controlTransfer(161, 0, 0, this.f17204t.getId() << 8, bArr, 256, 2000);
        if (controlTransfer > 0) {
            AbstractC1422b.b("hex \t", 5, x.a(bArr));
            AbstractC1422b.a(new String(bArr, 2, controlTransfer - 2));
        }
    }

    public final int t(int i9) {
        int i10;
        if (this.f17206v == null || this.f17205u == null || this.f17203f == null) {
            throw new IOException("Please connect Printer First...");
        }
        if (i9 != 0) {
            synchronized (this.f17195A) {
                try {
                    if (this.f17196B.size() > 0) {
                        this.f17196B.reset();
                        AbstractC1422b.b("m", 5, "byteArrayOutputStream getPrinterStatus reset size:" + this.f17196B.size());
                    }
                } finally {
                }
            }
            int d4 = B.j.d(i9);
            if (d4 == 0) {
                this.f17203f.bulkTransfer(this.f17206v, new byte[]{16, 4, 2}, 3, PipesIterator.DEFAULT_QUEUE_SIZE);
            } else if (d4 == 1) {
                AbstractC1422b.b("m", 5, " getPrinterStatus TSC bulkTransfer:" + this.f17205u);
                this.f17203f.bulkTransfer(this.f17206v, new byte[]{27, 33, 63, 13, 10}, 5, PipesIterator.DEFAULT_QUEUE_SIZE);
            } else if (d4 == 2) {
                this.f17203f.bulkTransfer(this.f17206v, new byte[]{27, 104}, 2, PipesIterator.DEFAULT_QUEUE_SIZE);
            } else if (d4 == 3) {
                r("~HS".getBytes());
            }
            long elapsedRealtime = SystemClock.elapsedRealtime() + 2000;
            byte[] bArr = new byte[1];
            if (this.f17198D == null) {
                while (this.f17205u != null) {
                    AbstractC1422b.b("m", 5, " getPrinterStatus bulkTransfer:" + this.f17205u);
                    i10 = this.f17203f.bulkTransfer(this.f17205u, bArr, 1, 2000);
                    if (i10 <= 0) {
                        try {
                            Thread.sleep(100L);
                        } catch (InterruptedException unused) {
                        }
                        if (elapsedRealtime <= SystemClock.elapsedRealtime()) {
                        }
                    }
                }
                throw new IOException("Please connect Printer first...");
            }
            synchronized (this.f17195A) {
                if (i9 == 4) {
                    while (elapsedRealtime > SystemClock.elapsedRealtime()) {
                        try {
                            this.f17195A.wait(1000L);
                        } catch (InterruptedException unused2) {
                        }
                    }
                } else {
                    while (this.f17196B.size() == 0 && elapsedRealtime > SystemClock.elapsedRealtime()) {
                        try {
                            AbstractC1422b.b("m", 5, "byteArrayOutputStream getPrinterStatus wait:" + this.f17196B.size());
                            this.f17195A.wait(500L);
                        } catch (InterruptedException unused3) {
                        }
                    }
                }
                AbstractC1422b.b("m", 5, "byteArrayOutputStream getPrinterStatus size:" + this.f17196B.size());
                ByteArrayOutputStream byteArrayOutputStream = this.f17196B;
                if (byteArrayOutputStream == null || byteArrayOutputStream.size() <= 0) {
                    i10 = -1;
                } else {
                    int size = this.f17196B.size();
                    bArr = this.f17196B.toByteArray();
                    i10 = size;
                }
            }
            if (i10 > 0) {
                return D2.e.z(bArr, i9);
            }
        }
        return -1;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:67:0x00e1
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1179)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public final boolean u() {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v6.m.u():boolean");
    }

    public final void v() {
        if (this.f17209y != null) {
            E2.e.B(new l(this, 3));
        }
    }

    public final void w(int i9) {
        this.f17208x = i9;
        this.f17210z.f2519b = i9;
        if (this.f17209y != null) {
            E2.e.B(new l(this, 2));
        }
    }
}
