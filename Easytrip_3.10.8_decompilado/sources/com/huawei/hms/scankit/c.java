package com.huawei.hms.scankit;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import com.huawei.hms.hmsscankit.DetailRect;
import com.huawei.hms.hmsscankit.api.IRemoteDecoderCreator;
import com.huawei.hms.hmsscankit.api.IRemoteFrameDecoderDelegate;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.scankit.p.g0;
import com.huawei.hms.scankit.p.h4;
import com.huawei.hms.scankit.p.i8;
import com.huawei.hms.scankit.p.j0;
import com.huawei.hms.scankit.p.k0;
import com.huawei.hms.scankit.p.l1;
import com.huawei.hms.scankit.p.m0;
import com.huawei.hms.scankit.p.o4;
import com.huawei.hms.scankit.p.s6;
import com.huawei.hms.scankit.p.w3;
import com.huawei.hms.scankit.p.y6;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DecodeHandler.java */
/* loaded from: classes5.dex */
public final class c extends Handler {
    private static a j;
    private static long k;
    private final Context a;
    private final j0 b;
    private final com.huawei.hms.scankit.a c;
    private boolean d = true;
    private int e = 50;
    private Rect f;
    private int g;
    private IRemoteFrameDecoderDelegate h;
    private boolean i;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DecodeHandler.java */
    /* loaded from: classes5.dex */
    public static class a extends AsyncTask<Object, Object, Object> {
        private WeakReference<c> a;
        private List<k0.a> e;
        private List<k0.a> f;
        private boolean b = true;
        private boolean c = false;
        private int d = 0;
        private int g = 0;
        private int h = 0;

        public a(c cVar) {
            this.a = new WeakReference<>(cVar);
        }

        public void b(int i) {
            this.h = i;
            c cVar = this.a.get();
            if (cVar != null) {
                try {
                    cVar.a(this.h, this.f);
                    o4.d("DecodeHandler", "ScanCode handle global value" + this.h);
                } catch (RuntimeException e) {
                    o4.b("DecodeHandler", "RuntimeException: " + e.getMessage());
                } catch (Exception unused) {
                    o4.b("DecodeHandler", "Exception");
                }
            }
        }

        @Override // android.os.AsyncTask
        protected Object doInBackground(Object... objArr) {
            Log.i("ScankitDecode", "doInBackground: ");
            if (c.j.isCancelled()) {
                return null;
            }
            while (!this.c) {
                if (this.b) {
                    try {
                        Thread.sleep(400L);
                    } catch (InterruptedException unused) {
                        o4.d("ScankitDecode", "doInBackground  get InterruptedException  error!!!");
                    }
                    this.b = false;
                } else {
                    c cVar = this.a.get();
                    int i = this.g;
                    if (i == 0) {
                        this.b = true;
                    } else if (cVar != null) {
                        try {
                            cVar.a(this.d / i, this.e);
                            o4.d("DecodeHandler", "ScanCode handle auto value" + (this.d / this.g));
                            a();
                            this.b = true;
                        } catch (RuntimeException e) {
                            o4.b("DecodeHandler", "RuntimeException: " + e.getMessage());
                        } catch (Exception unused2) {
                            o4.b("DecodeHandler", "Exception");
                        }
                    }
                }
            }
            return null;
        }

        public void a(int i) {
            this.d += i;
            this.g++;
        }

        public void a(List<Rect> list, int i, int i2, boolean z) {
            if (list == null) {
                o4.a("ScankitDecode", "areas is null");
                return;
            }
            if (list.size() == 0) {
                this.f = Collections.singletonList(new k0.a(new Rect(-100, -100, 100, 100), 1000));
                return;
            }
            this.f = new ArrayList();
            for (Rect rect : list) {
                int centerX = ((rect.centerX() * 2000) / i) - 1000;
                int centerY = ((rect.centerY() * 2000) / i2) - 1000;
                int width = ((rect.width() * 2000) / i) / 2;
                int height = ((rect.height() * 2000) / i2) / 2;
                this.f.add(new k0.a(new Rect(centerX - (width / 2), centerY - (height / 2), centerX + width, centerY + height), 1000 / list.size()));
            }
            list.clear();
        }

        public void b(List<Rect> list, int i, int i2, boolean z) {
            if (list == null) {
                o4.a("ScankitDecode", "areas is null");
                return;
            }
            if (list.size() == 0) {
                this.e = Collections.singletonList(new k0.a(new Rect(-100, -100, 100, 100), 1000));
                return;
            }
            this.e = new ArrayList();
            if (z) {
                int i3 = (i2 > i ? i2 - i : i - i2) >> 1;
                for (Rect rect : list) {
                    int centerY = (((rect.centerY() + i3) * 2000) / i) - 1000;
                    int centerX = ((rect.centerX() * 2000) / i2) - 1000;
                    int height = ((rect.height() * 2000) / i) / 2;
                    int width = ((rect.width() * 2000) / i2) / 2;
                    this.e.add(new k0.a(new Rect(centerY - (height / 2), centerX - (width / 2), centerY + height, centerX + width), 1000 / list.size()));
                }
                return;
            }
            for (Rect rect2 : list) {
                int centerX2 = ((rect2.centerX() * 2000) / i) - 1000;
                int centerY2 = ((rect2.centerY() * 2000) / i2) - 1000;
                int width2 = ((rect2.width() * 2000) / i) / 2;
                int height2 = ((rect2.height() * 2000) / i2) / 2;
                this.e.add(new k0.a(new Rect(centerX2 - (width2 / 2), centerY2 - (height2 / 2), centerX2 + width2, centerY2 + height2), 1000 / list.size()));
            }
            list.clear();
        }

        private void a() {
            this.d = 0;
            this.g = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(Context context, j0 j0Var, com.huawei.hms.scankit.a aVar, Map<l1, Object> map, Rect rect, boolean z) {
        this.i = false;
        this.a = context;
        this.b = j0Var;
        this.c = aVar;
        this.f = rect;
        if (j == null) {
            a aVar2 = new a(this);
            j = aVar2;
            aVar2.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Object[0]);
        }
        this.g = 0;
        this.i = z;
        a(context);
    }

    private boolean d() {
        Context context = this.a;
        if (context == null) {
            return true;
        }
        Object systemService = context.getSystemService("window");
        if (systemService instanceof WindowManager) {
            Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getSize(point);
            return point.x < point.y;
        }
        o4.d("ScankitDecode", "isScreenPortrait  getSystemService  WINDOW_SERVICE  error!!!");
        return true;
    }

    public boolean b(float f) {
        boolean z;
        com.huawei.hms.scankit.a aVar = this.c;
        if (aVar != null && aVar.a()) {
            return false;
        }
        try {
            m0 g = this.b.g();
            if (g == null) {
                o4.d("ScankitDecode", "Zoom not supported,data is null");
                return false;
            }
            int c = g.c();
            int b = g.b();
            float intValue = ((r1.get(b).intValue() * 1.0f) / 100.0f) * f;
            if (((int) (intValue * 100.0f)) > g.a().get(c).intValue()) {
                intValue = (c * 1.0f) / 100.0f;
            }
            if (this.b.j()) {
                int a2 = a(intValue);
                if (a2 > b) {
                    this.b.d(a2);
                    z = true;
                } else {
                    this.b.d(b);
                    z = false;
                }
                this.b.a(Collections.singletonList(new k0.a(new Rect(-150, -150, 150, 150), 1000)));
                return z;
            }
            o4.d("ScankitDecode", "Zoom not supported");
            return false;
        } catch (RuntimeException unused) {
            o4.b("ScankitDecode", "Zoom not supported,RuntimeException happen");
            return false;
        } catch (Exception unused2) {
            o4.b("ScankitDecode", "Zoom not supported,Exception happen");
            return false;
        }
    }

    public float c() {
        if (b() == null) {
            return 1.0f;
        }
        return Math.round(r0.get(r0.size() - 1).intValue() / 100.0f);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message == null || !this.d) {
            return;
        }
        int i = message.what;
        if (i == R.id.scankit_decode) {
            int i2 = this.g;
            if (i2 <= 1) {
                this.g = i2 + 1;
                this.c.sendEmptyMessage(R.id.scankit_decode_failed);
                return;
            } else {
                Object obj = message.obj;
                if (obj instanceof byte[]) {
                    a((byte[]) obj, d());
                    return;
                }
                return;
            }
        }
        if (i == R.id.scankit_quit) {
            this.d = false;
            a aVar = j;
            if (aVar != null) {
                aVar.c = true;
                j.cancel(true);
            }
            Looper.myLooper().quit();
            return;
        }
        o4.d("ScankitDecode", "handleMessage  message.what:" + message.what);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0056 A[Catch: RemoteException -> 0x0061, TryCatch #0 {RemoteException -> 0x0061, blocks: (B:7:0x0045, B:9:0x0049, B:12:0x0056, B:14:0x005a), top: B:6:0x0045 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0049 A[Catch: RemoteException -> 0x0061, TryCatch #0 {RemoteException -> 0x0061, blocks: (B:7:0x0045, B:9:0x0049, B:12:0x0056, B:14:0x005a), top: B:6:0x0045 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void a(Context context) {
        Object obj;
        try {
            try {
                if (this.i) {
                    Log.d("ScankitDecode", "use local decoder");
                    obj = DecoderCreator.class.newInstance();
                } else {
                    Log.d("ScankitDecode", "use remote decoder");
                    try {
                        context = com.huawei.hms.hmsscankit.g.e(context);
                    } catch (NoSuchMethodException | InvocationTargetException unused) {
                    }
                    Class<?> loadClass = context.getClassLoader().loadClass("com.huawei.hms.scankit.DecoderCreator");
                    context.getClassLoader().loadClass("com.huawei.hms.scankit.aiscan.common.BarcodeFormat");
                    obj = loadClass.newInstance();
                }
            } catch (ClassNotFoundException unused2) {
                o4.a("ScankitDecode", "ClassNotFoundException");
                obj = null;
                if (!(obj instanceof IBinder)) {
                }
            } catch (IllegalAccessException unused3) {
                o4.a("ScankitDecode", "IllegalAccessException");
                obj = null;
                if (!(obj instanceof IBinder)) {
                }
            } catch (InstantiationException unused4) {
                o4.a("ScankitDecode", "InstantiationException");
                obj = null;
                if (!(obj instanceof IBinder)) {
                }
            }
            if (!(obj instanceof IBinder)) {
                this.h = IRemoteDecoderCreator.Stub.asInterface((IBinder) obj).newRemoteFrameDecoderDelegate();
            } else if (this.h == null) {
                this.h = h4.a();
            }
        } catch (RemoteException unused5) {
            o4.a("ScankitDecode", "RemoteException");
        }
    }

    public List<Integer> b() {
        return this.b.g().a();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void a(byte[] bArr, boolean z) {
        s6[] s6VarArr;
        s6[] s6VarArr2;
        int i = this.b.e().x;
        int i2 = this.b.e().y;
        Context context = this.a;
        int rotation = (context == null || !(context instanceof Activity)) ? 0 : ((Activity) context).getWindowManager().getDefaultDisplay().getRotation();
        if (this.c == null) {
            return;
        }
        w3.c a2 = b.J != null ? b.J.a(false, i * i2) : null;
        Bundle bundle = new Bundle();
        bundle.putParcelable("Rect", this.f);
        Point b = i8.b(this.a);
        if (b != null) {
            bundle.putParcelable("Screen", b);
        }
        bundle.putBoolean(DetailRect.SUPPORT_ROLLBACK, com.huawei.hms.hmsscankit.g.c);
        bundle.putBoolean(DetailRect.USE_APK, com.huawei.hms.hmsscankit.g.a);
        try {
            if (b.I != null) {
                b.I.a(System.currentTimeMillis());
            }
            s6VarArr = this.h.decode(bArr, i, i2, rotation, this.c.b(), ObjectWrapper.wrap(bundle));
        } catch (RemoteException unused) {
            s6VarArr = null;
        }
        try {
            com.huawei.hms.hmsscankit.f.a(s6VarArr);
        } catch (RemoteException unused2) {
            Log.e("ScankitDecode", "RemoteException");
            s6VarArr2 = s6VarArr;
            if (s6VarArr2 == null) {
            }
            this.c.sendEmptyMessage(R.id.scankit_decode_failed);
            if (b.J != null) {
            }
        }
        if (com.huawei.hms.hmsscankit.g.a()) {
            Log.e("ScankitDecode", "iRemoteFrameDecoderDelegate decode rollback");
            a(this.a);
            s6VarArr2 = this.h.decode(bArr, i, i2, rotation, this.c.b(), ObjectWrapper.wrap(bundle));
            if (s6VarArr2 == null && s6VarArr2.length > 0 && s6VarArr2[0] != null) {
                if (this.c.d() && s6VarArr2[0].l() != 1.0f && System.currentTimeMillis() - k > 1000) {
                    o4.d("ScankitDecode", "need to zoom" + s6VarArr2[0].l());
                    if (a(s6VarArr2[0].l(), s6VarArr2, a2)) {
                        k = System.currentTimeMillis();
                        return;
                    }
                }
                if (s6VarArr2[0].k() == null) {
                    if (s6VarArr2[0].o()) {
                        o4.d("ScankitDecode", "ScanCode need to focus area");
                        a(s6VarArr2[0].d().get(0), z);
                    } else if (s6VarArr2[0].n()) {
                        o4.d("ScankitDecode", "ScanCode need to globalexposure" + s6VarArr2[0].h());
                        j.a(s6VarArr2[0].g(), i, i2, false);
                        j.b(s6VarArr2[0].h());
                    } else {
                        o4.d("ScankitDecode", "ScanCode need to exposure" + s6VarArr2[0].f());
                        j.a(s6VarArr2[0].f());
                        j.b(s6VarArr2[0].d(), i, i2, z);
                    }
                }
                a(s6VarArr2, bArr, i, i2, a2);
                return;
            }
            this.c.sendEmptyMessage(R.id.scankit_decode_failed);
            if (b.J != null) {
                b.J.a((HmsScan[]) null, a2);
                return;
            }
            return;
        }
        s6VarArr2 = s6VarArr;
        if (s6VarArr2 == null) {
        }
        this.c.sendEmptyMessage(R.id.scankit_decode_failed);
        if (b.J != null) {
        }
    }

    private boolean a(float f, s6[] s6VarArr, w3.c cVar) {
        if (!b(f)) {
            return false;
        }
        Message obtain = Message.obtain();
        obtain.what = R.id.scankit_decode_succeeded;
        HmsScan[] a2 = y6.a(s6VarArr);
        obtain.obj = a2;
        if (b.J != null) {
            b.J.a(a2, cVar);
        }
        this.c.sendMessage(obtain);
        return true;
    }

    private void a(s6[] s6VarArr, byte[] bArr, int i, int i2, w3.c cVar) {
        if (this.c != null) {
            Message obtain = Message.obtain(this.c, R.id.scankit_decode_succeeded, y6.a(s6VarArr));
            Log.d("ScankitDecode", "scankit decode succeed msg SCAN_MODE: FULLSDK VERSION_CODE: 21200301 VERSION_NAME: 2.12.0.301");
            try {
                if (b.I != null) {
                    b.I.a(s6VarArr[0].e(), s6VarArr[0].b(), s6VarArr[0].m());
                }
            } catch (Exception unused) {
                Log.d("ScankitDecode", "ha is null");
            }
            if (this.c.c()) {
                Bundle bundle = new Bundle();
                a(bArr, i, i2, bundle);
                obtain.setData(bundle);
            }
            obtain.sendToTarget();
        }
    }

    private static void a(byte[] bArr, int i, int i2, Bundle bundle) {
        if (bArr == null || bArr.length == 0) {
            return;
        }
        YuvImage yuvImage = new YuvImage(bArr, 17, i, i2, null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        yuvImage.compressToJpeg(new Rect(0, 0, i, i2), 100, byteArrayOutputStream);
        bundle.putByteArray("barcode_bitmap", byteArrayOutputStream.toByteArray());
        bundle.putFloat("barcode_scaled_factor", 1.0f);
        try {
            byteArrayOutputStream.close();
        } catch (IOException unused) {
            Log.e("ScankitDecode", "RemoteException");
        }
    }

    public void a(Rect rect, boolean z) {
        com.huawei.hms.scankit.a aVar = this.c;
        if (aVar == null || !aVar.a()) {
            this.b.a(rect, z);
        }
    }

    public void a(int i, List<k0.a> list) {
        g0 b = this.b.b();
        int b2 = b.b();
        int c = b.c();
        int a2 = b.a();
        if (i == 0) {
            return;
        }
        int i2 = a2 + i;
        if (i2 <= b2) {
            b2 = i2 < c ? c : i2;
        }
        this.b.c(b2);
        k0 c2 = this.b.c();
        Rect b3 = c2.b();
        if (c2.a() > 0) {
            if (c2.a() == 1) {
                int centerX = b3.centerX();
                int centerY = b3.centerY();
                if (Math.sqrt(((centerX - list.get(0).a.centerX()) * (centerX - list.get(0).a.centerX())) + (centerY - list.get(0).a.centerY()) + (centerY - list.get(0).a.centerY())) > this.e) {
                    list.set(0, new k0.a(list.get(0).a, 1000));
                    this.b.a(list.subList(0, 1));
                    return;
                }
                return;
            }
            this.b.a(list);
        }
    }

    public int a(float f) {
        List<Integer> b = b();
        if (b == null) {
            return -3;
        }
        if (b.size() <= 0) {
            return -4;
        }
        if (Math.abs(f - 1.0f) < 1.0E-6f) {
            return 0;
        }
        if (f == c()) {
            return b.size() - 1;
        }
        for (int i = 1; i < b.size(); i++) {
            float f2 = 100.0f * f;
            if (b.get(i).intValue() >= f2 && b.get(i - 1).intValue() <= f2) {
                return i;
            }
        }
        return -1;
    }
}
