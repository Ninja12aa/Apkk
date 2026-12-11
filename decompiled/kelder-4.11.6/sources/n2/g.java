package n2;

import B.C0014f;
import D.EnumC0104s;
import D.EnumC0106t;
import D.EnumC0108u;
import D.InterfaceC0110v;
import D.V0;
import F.m;
import F.r;
import G.k;
import a5.o;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.net.ConnectivityManager;
import android.net.LinkAddress;
import android.net.LinkProperties;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Handler;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedOutputSizeQuirk;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.perf.util.Constants;
import g3.B;
import g3.C1419z;
import g3.J1;
import h.C1422a;
import i1.n;
import java.net.InetAddress;
import java.nio.BufferUnderflowException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.l;
import o2.InterfaceC1662b;
import r3.C;
import r3.D;
import r3.E;
import r3.InterfaceC1720y;
import r3.K;
import r3.L;
import r3.N;
import r3.Y;
import r3.Z;
import r3.a0;
import t2.C1741a;
import t2.C1748h;
import t2.j;
import u.AbstractC1781v;
import u.C1770j;
import u.C1777q;
import u.C1778s;
import u.C1785z;
import u.r0;
import v.C1792a;
import v.C1798g;
import v.C1805n;
import v.C1806o;
import x.AbstractC1845a;

/* loaded from: classes.dex */
public class g implements InterfaceC1662b, InterfaceC1720y, InterfaceC0110v, H.c {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f11323S;

    /* renamed from: T, reason: collision with root package name */
    public Object f11324T;

    /* renamed from: U, reason: collision with root package name */
    public Object f11325U;

    public /* synthetic */ g(int i5, Object obj, Object obj2) {
        this.f11323S = i5;
        this.f11324T = obj;
        this.f11325U = obj2;
    }

    public static String f(int i5) {
        return String.format("%d.%d.%d.%d", Arrays.copyOf(new Object[]{Integer.valueOf(i5 & Constants.MAX_HOST_LENGTH), Integer.valueOf((i5 >> 8) & Constants.MAX_HOST_LENGTH), Integer.valueOf((i5 >> 16) & Constants.MAX_HOST_LENGTH), Integer.valueOf((i5 >> 24) & Constants.MAX_HOST_LENGTH)}, 4));
    }

    @Override // D.InterfaceC0110v
    public void a(m mVar) {
        CaptureResult captureResult = (CaptureResult) this.f11325U;
        super.a(mVar);
        try {
            Integer num = (Integer) captureResult.get(CaptureResult.JPEG_ORIENTATION);
            if (num != null) {
                mVar.d(num.intValue());
            }
        } catch (BufferUnderflowException unused) {
            B5.a.h("C2CameraCaptureResult", "Failed to get JPEG orientation.");
        }
        Long l6 = (Long) captureResult.get(CaptureResult.SENSOR_EXPOSURE_TIME);
        ArrayList arrayList = mVar.f1451a;
        if (l6 != null) {
            mVar.c("ExposureTime", arrayList, String.valueOf(l6.longValue() / TimeUnit.SECONDS.toNanos(1L)));
        }
        Float f6 = (Float) captureResult.get(CaptureResult.LENS_APERTURE);
        if (f6 != null) {
            mVar.c("FNumber", arrayList, String.valueOf(f6.floatValue()));
        }
        Integer num2 = (Integer) captureResult.get(CaptureResult.SENSOR_SENSITIVITY);
        if (num2 != null) {
            if (((Integer) captureResult.get(CaptureResult.CONTROL_POST_RAW_SENSITIVITY_BOOST)) != null) {
                num2 = Integer.valueOf(num2.intValue() * ((int) (r3.intValue() / 100.0f)));
            }
            int intValue = num2.intValue();
            mVar.c("SensitivityType", arrayList, String.valueOf(3));
            mVar.c("PhotographicSensitivity", arrayList, String.valueOf(Math.min(65535, intValue)));
        }
        Float f7 = (Float) captureResult.get(CaptureResult.LENS_FOCAL_LENGTH);
        if (f7 != null) {
            mVar.c("FocalLength", arrayList, ((long) (f7.floatValue() * 1000.0f)) + "/1000");
        }
        Integer num3 = (Integer) captureResult.get(CaptureResult.CONTROL_AWB_MODE);
        if (num3 != null) {
            int j = AbstractC1781v.j(num3.intValue() == 0 ? 2 : 1);
            mVar.c("WhiteBalance", arrayList, j != 0 ? j != 1 ? null : String.valueOf(1) : String.valueOf(0));
        }
    }

    @Override // D.InterfaceC0110v
    public V0 b() {
        return (V0) this.f11324T;
    }

    @Override // D.InterfaceC0110v
    public long c() {
        Long l6 = (Long) ((CaptureResult) this.f11325U).get(CaptureResult.SENSOR_TIMESTAMP);
        if (l6 == null) {
            return -1L;
        }
        return l6.longValue();
    }

    @Override // r3.InterfaceC1720y
    public ListenableFuture call() {
        int i5 = E.f11615W;
        if (((E) this.f11324T).compareAndSet(D.f11611S, D.f11613U)) {
            return ((InterfaceC1720y) this.f11325U).call();
        }
        L l6 = L.f11626Z;
        return l6 != null ? l6 : new L();
    }

    public void d() {
        J1 j12 = (J1) this.f11324T;
        if (j12 != null) {
            ((AtomicBoolean) j12.f9191V).set(true);
            ((ScheduledFuture) j12.f9189T).cancel(true);
        }
        this.f11324T = null;
    }

    public int e(ArrayList arrayList, k kVar, CameraCaptureSession.CaptureCallback captureCallback) {
        return ((CameraCaptureSession) this.f11324T).captureBurst(arrayList, new C1770j(kVar, captureCallback), ((C1798g) this.f11325U).f12217a);
    }

    public int g() {
        Integer num = (Integer) ((CaptureResult) this.f11325U).get(CaptureResult.CONTROL_AF_MODE);
        if (num == null) {
            return 1;
        }
        int intValue = num.intValue();
        if (intValue != 0) {
            if (intValue == 1 || intValue == 2) {
                return 3;
            }
            if (intValue == 3 || intValue == 4) {
                return 4;
            }
            if (intValue != 5) {
                B5.a.c("C2CameraCaptureResult", "Undefined af mode: " + num);
                return 1;
            }
        }
        return 2;
    }

    @Override // E4.a
    public Object get() {
        switch (this.f11323S) {
            case 0:
                return new f((Context) ((C1422a) this.f11324T).f9862S, (d) ((e) this.f11325U).get());
            default:
                return new C1748h(new C1419z(14), new g3.D(13), C1741a.f11813f, (j) ((e) this.f11324T).get(), (E4.a) this.f11325U);
        }
    }

    public CameraCharacteristics h(String str) {
        try {
            return ((CameraManager) this.f11324T).getCameraCharacteristics(str);
        } catch (CameraAccessException e6) {
            throw new C1792a(e6);
        }
    }

    @Override // D.InterfaceC0110v
    public EnumC0104s i() {
        Integer num = (Integer) ((CaptureResult) this.f11325U).get(CaptureResult.CONTROL_AE_STATE);
        EnumC0104s enumC0104s = EnumC0104s.f1161S;
        if (num == null) {
            return enumC0104s;
        }
        int intValue = num.intValue();
        if (intValue == 0) {
            return EnumC0104s.f1162T;
        }
        if (intValue != 1) {
            if (intValue == 2) {
                return EnumC0104s.f1165W;
            }
            if (intValue == 3) {
                return EnumC0104s.f1166X;
            }
            if (intValue == 4) {
                return EnumC0104s.f1164V;
            }
            if (intValue != 5) {
                B5.a.c("C2CameraCaptureResult", "Undefined ae state: " + num);
                return enumC0104s;
            }
        }
        return EnumC0104s.f1163U;
    }

    public Set j() {
        return Collections.EMPTY_SET;
    }

    @Override // D.InterfaceC0110v
    public EnumC0108u k() {
        Integer num = (Integer) ((CaptureResult) this.f11325U).get(CaptureResult.CONTROL_AWB_STATE);
        EnumC0108u enumC0108u = EnumC0108u.f1176S;
        if (num == null) {
            return enumC0108u;
        }
        int intValue = num.intValue();
        if (intValue == 0) {
            return EnumC0108u.f1177T;
        }
        if (intValue == 1) {
            return EnumC0108u.f1178U;
        }
        if (intValue == 2) {
            return EnumC0108u.f1179V;
        }
        if (intValue == 3) {
            return EnumC0108u.f1180W;
        }
        B5.a.c("C2CameraCaptureResult", "Undefined awb state: " + num);
        return enumC0108u;
    }

    @Override // D.InterfaceC0110v
    public int l() {
        Integer num = (Integer) ((CaptureResult) this.f11325U).get(CaptureResult.FLASH_STATE);
        if (num == null) {
            return 1;
        }
        int intValue = num.intValue();
        if (intValue == 0 || intValue == 1) {
            return 2;
        }
        if (intValue == 2) {
            return 3;
        }
        if (intValue == 3 || intValue == 4) {
            return 4;
        }
        B5.a.c("C2CameraCaptureResult", "Undefined flash state: " + num);
        return 1;
    }

    public String m() {
        Object obj;
        InetAddress address;
        LinkProperties linkProperties;
        if (Build.VERSION.SDK_INT >= 31) {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f11325U;
            List<LinkAddress> linkAddresses = (connectivityManager == null || (linkProperties = connectivityManager.getLinkProperties(connectivityManager.getActiveNetwork())) == null) ? null : linkProperties.getLinkAddresses();
            if (linkAddresses != null) {
                Iterator<T> it = linkAddresses.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    String hostAddress = ((LinkAddress) obj).getAddress().getHostAddress();
                    if (hostAddress != null ? o.b(hostAddress, '.') : false) {
                        break;
                    }
                }
                LinkAddress linkAddress = (LinkAddress) obj;
                if (linkAddress != null && (address = linkAddress.getAddress()) != null) {
                    return address.getHostAddress();
                }
            }
        } else {
            WifiInfo connectionInfo = ((WifiManager) this.f11324T).getConnectionInfo();
            l.e(connectionInfo, "getConnectionInfo(...)");
            int ipAddress = connectionInfo.getIpAddress();
            if (ipAddress != 0) {
                return f(ipAddress);
            }
        }
        return null;
    }

    public void n(t0.e eVar) {
        int i5 = eVar.f11797b;
        G.a aVar = (G.a) this.f11325U;
        n nVar = (n) this.f11324T;
        if (i5 != 0) {
            aVar.execute(new A3.a(nVar, i5));
        } else {
            aVar.execute(new H.k(23, nVar, eVar.f11796a));
        }
    }

    @Override // D.InterfaceC0110v
    public CaptureResult o() {
        return (CaptureResult) this.f11325U;
    }

    @Override // H.c
    public void onSuccess(Object obj) {
        ((Surface) this.f11324T).release();
        ((SurfaceTexture) this.f11325U).release();
    }

    @Override // D.InterfaceC0110v
    public EnumC0106t p() {
        Integer num = (Integer) ((CaptureResult) this.f11325U).get(CaptureResult.CONTROL_AF_STATE);
        EnumC0106t enumC0106t = EnumC0106t.f1168S;
        if (num == null) {
            return enumC0106t;
        }
        switch (num.intValue()) {
            case 0:
                break;
            case 1:
            case 3:
                break;
            case 2:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            default:
                B5.a.c("C2CameraCaptureResult", "Undefined af state: " + num);
                break;
        }
        return enumC0106t;
    }

    @Override // H.c
    public void q(Throwable th) {
        throw new IllegalStateException("Future should never fail. Did it get completed by GC?", th);
    }

    public void r(String str, k kVar, CameraDevice.StateCallback stateCallback) {
        kVar.getClass();
        stateCallback.getClass();
        try {
            ((CameraManager) this.f11324T).openCamera(str, new C1777q(kVar, stateCallback), (Handler) ((g) this.f11325U).f11325U);
        } catch (CameraAccessException e6) {
            throw new C1792a(e6);
        }
    }

    public void s(k kVar, C1778s c1778s) {
        C1805n c1805n;
        g gVar = (g) this.f11325U;
        synchronized (((HashMap) gVar.f11324T)) {
            try {
                c1805n = (C1805n) ((HashMap) gVar.f11324T).get(c1778s);
                if (c1805n == null) {
                    c1805n = new C1805n(kVar, c1778s);
                    ((HashMap) gVar.f11324T).put(c1778s, c1805n);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ((CameraManager) this.f11324T).registerAvailabilityCallback(c1805n, (Handler) gVar.f11325U);
    }

    public int t(CaptureRequest captureRequest, k kVar, CameraCaptureSession.CaptureCallback captureCallback) {
        return ((CameraCaptureSession) this.f11324T).setRepeatingRequest(captureRequest, new C1770j(kVar, captureCallback), ((C1798g) this.f11325U).f12217a);
    }

    public String toString() {
        switch (this.f11323S) {
            case 2:
                return ((InterfaceC1720y) this.f11325U).toString();
            default:
                return super.toString();
        }
    }

    public ListenableFuture u(InterfaceC1720y interfaceC1720y, Executor executor) {
        executor.getClass();
        E e6 = new E(D.f11611S);
        e6.f11617T = executor;
        e6.f11616S = this;
        g gVar = new g(2, e6, interfaceC1720y);
        Y y6 = new Y();
        ListenableFuture listenableFuture = (ListenableFuture) ((AtomicReference) this.f11324T).getAndSet(y6);
        a0 a0Var = new a0();
        a0Var.f11652a0 = new Z(a0Var, gVar);
        listenableFuture.addListener(a0Var, e6);
        ListenableFuture e7 = K.e(a0Var);
        U1.a aVar = new U1.a(a0Var, y6, listenableFuture, e7, e6, 4);
        C c6 = C.f11609S;
        e7.addListener(aVar, c6);
        a0Var.addListener(aVar, c6);
        return e7;
    }

    public void v(CameraManager.AvailabilityCallback availabilityCallback) {
        C1805n c1805n;
        if (availabilityCallback != null) {
            g gVar = (g) this.f11325U;
            synchronized (((HashMap) gVar.f11324T)) {
                c1805n = (C1805n) ((HashMap) gVar.f11324T).remove(availabilityCallback);
            }
        } else {
            c1805n = null;
        }
        if (c1805n != null) {
            synchronized (c1805n.f12232c) {
                c1805n.f12233d = true;
            }
        }
        ((CameraManager) this.f11324T).unregisterAvailabilityCallback(c1805n);
    }

    public g(k kVar) {
        this.f11323S = 12;
        this.f11324T = kVar;
        this.f11325U = new AtomicInteger(0);
    }

    public g(CameraCaptureSession cameraCaptureSession, C1798g c1798g) {
        this.f11323S = 13;
        cameraCaptureSession.getClass();
        this.f11324T = cameraCaptureSession;
        this.f11325U = c1798g;
    }

    public g(D.K k6) {
        this.f11323S = 10;
        this.f11324T = k6;
        androidx.lifecycle.E e6 = new androidx.lifecycle.E();
        this.f11325U = e6;
        e6.postValue(new C0014f(5, null));
    }

    public g(Context context, g gVar) {
        this.f11323S = 15;
        this.f11324T = (CameraManager) context.getSystemService("camera");
        this.f11325U = gVar;
    }

    public g(String str) {
        this.f11323S = 16;
        this.f11324T = (ExtraSupportedOutputSizeQuirk) AbstractC1845a.f12383a.c(ExtraSupportedOutputSizeQuirk.class);
        this.f11325U = new H0.o(str, 4);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public g(CaptureResult captureResult) {
        this(7, V0.f1005b, captureResult);
        this.f11323S = 7;
    }

    public g(Context context, Object obj, LinkedHashSet linkedHashSet) {
        C1806o a3;
        this.f11323S = 9;
        B b2 = new B(13);
        this.f11324T = new HashMap();
        this.f11325U = b2;
        if (obj instanceof C1806o) {
            a3 = (C1806o) obj;
        } else {
            a3 = C1806o.a(context, r.b());
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            ((HashMap) this.f11324T).put(str, new r0(context, str, a3, (B) this.f11325U));
        }
    }

    public g() {
        this.f11323S = 3;
        this.f11324T = new AtomicReference(N.f11627T);
        this.f11325U = new J1(9);
    }

    public g(Handler handler) {
        this.f11323S = 14;
        this.f11324T = new HashMap();
        this.f11325U = handler;
    }

    public g(C1785z c1785z) {
        this.f11323S = 8;
        this.f11325U = c1785z;
        this.f11324T = null;
    }
}
