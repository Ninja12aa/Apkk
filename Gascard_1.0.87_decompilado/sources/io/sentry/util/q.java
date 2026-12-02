package io.sentry.util;

import B.C0010f;
import B.C0012g;
import B.EnumC0033v;
import B0.RunnableC0053p;
import E1.x;
import H.D;
import H.EnumC0098s;
import H.EnumC0100t;
import H.EnumC0102u;
import H.InterfaceC0104v;
import H.L;
import H.M;
import H.R0;
import N2.u;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.res.Resources;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Messenger;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.Editable;
import android.text.Spannable;
import android.text.SpannableString;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedOutputSizeQuirk;
import androidx.lifecycle.B;
import b3.InterfaceC0734a;
import com.github.dart_lang.jni.R;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.internal.auth.AbstractC0792e;
import com.google.android.gms.internal.auth.C0810q;
import com.google.android.gms.internal.auth.F;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import m4.C1402a;
import n.AbstractC1433n;
import n2.AbstractC1479b;
import n2.InterfaceC1482e;
import r.AbstractServiceConnectionC1630c;
import r2.C1635b;
import t2.C1709e;
import u.C1737A;
import u.C1750j;
import u.C1759t;
import u.N;
import v.C1821a;
import v.t;
import w0.InterfaceC1867m;
import w0.v;
import x.AbstractC1880a;
import y0.C1913a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class q implements InterfaceC1482e, InterfaceC0734a, InterfaceC0104v, K.c, b3.d, InterfaceC1867m {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f10416H;

    /* renamed from: L, reason: collision with root package name */
    public Object f10417L;

    /* renamed from: M, reason: collision with root package name */
    public Object f10418M;

    public /* synthetic */ q(int i6, boolean z3) {
        this.f10416H = i6;
    }

    public static boolean o(Context context, String str, AbstractServiceConnectionC1630c abstractServiceConnectionC1630c) {
        abstractServiceConnectionC1630c.f12483a = context.getApplicationContext();
        Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
        if (!str.isEmpty()) {
            intent.setPackage(str);
            return context.bindService(intent, abstractServiceConnectionC1630c, 33);
        }
        throw new IllegalArgumentException("Service Intents must be explicit");
    }

    public void A(CameraManager.AvailabilityCallback availabilityCallback) {
        v.o oVar;
        if (availabilityCallback != null) {
            t tVar = (t) this.f10418M;
            synchronized (tVar.f13678a) {
                oVar = (v.o) tVar.f13678a.remove(availabilityCallback);
            }
        } else {
            oVar = null;
        }
        if (oVar != null) {
            synchronized (oVar.f13674c) {
                oVar.f13675d = true;
            }
        }
        ((CameraManager) this.f10417L).unregisterAvailabilityCallback(oVar);
    }

    public void B(D d6, C0012g c0012g) {
        C0010f c0010f;
        if (c0012g != null && c0012g.f245a == 8) {
            c0010f = new C0010f(EnumC0033v.CLOSED, c0012g);
        } else {
            switch (N.f13144a[d6.ordinal()]) {
                case 1:
                    M m6 = (M) this.f10417L;
                    synchronized (m6.f1196b) {
                        Iterator it = m6.f1199e.entrySet().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (((L) ((Map.Entry) it.next()).getValue()).f1191a == D.CLOSING) {
                                    c0010f = new C0010f(EnumC0033v.OPENING, null);
                                }
                            } else {
                                c0010f = new C0010f(EnumC0033v.PENDING_OPEN, null);
                            }
                        }
                    }
                    break;
                case 2:
                    c0010f = new C0010f(EnumC0033v.OPENING, c0012g);
                    break;
                case 3:
                case 4:
                    c0010f = new C0010f(EnumC0033v.OPEN, c0012g);
                    break;
                case 5:
                case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                    c0010f = new C0010f(EnumC0033v.CLOSING, c0012g);
                    break;
                case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                case 8:
                    c0010f = new C0010f(EnumC0033v.CLOSED, c0012g);
                    break;
                default:
                    throw new IllegalStateException("Unknown internal camera state: " + d6);
            }
        }
        x.a("CameraStateMachine", "New public camera state " + c0010f + " from " + d6 + " and " + c0012g);
        if (!Objects.equals((C0010f) ((androidx.lifecycle.D) this.f10418M).d(), c0010f)) {
            x.a("CameraStateMachine", "Publishing new public camera state " + c0010f);
            ((androidx.lifecycle.D) this.f10418M).i(c0010f);
        }
    }

    @Override // K.c
    public void C(Throwable th) {
        throw new IllegalStateException("Future should never fail. Did it get completed by GC?", th);
    }

    public void D(boolean z3, Status status) {
        HashMap hashMap;
        HashMap hashMap2;
        synchronized (((Map) this.f10417L)) {
            hashMap = new HashMap((Map) this.f10417L);
        }
        synchronized (((Map) this.f10418M)) {
            hashMap2 = new HashMap((Map) this.f10418M);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if (z3 || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).d(status);
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (z3 || ((Boolean) entry2.getValue()).booleanValue()) {
                ((b3.j) entry2.getKey()).c(new C1709e(status));
            }
        }
    }

    @Override // H.InterfaceC0104v
    public R0 a() {
        return (R0) this.f10417L;
    }

    @Override // H.InterfaceC0104v
    public EnumC0102u b() {
        Integer num = (Integer) ((CaptureResult) this.f10418M).get(CaptureResult.FLASH_STATE);
        if (num == null) {
            return EnumC0102u.UNKNOWN;
        }
        int intValue = num.intValue();
        if (intValue != 0 && intValue != 1) {
            if (intValue != 2) {
                if (intValue != 3 && intValue != 4) {
                    x.c("C2CameraCaptureResult", "Undefined flash state: " + num);
                    return EnumC0102u.UNKNOWN;
                }
                return EnumC0102u.FIRED;
            }
            return EnumC0102u.READY;
        }
        return EnumC0102u.NONE;
    }

    @Override // K.c, b3.f
    public void c(Object obj) {
        ((Surface) this.f10417L).release();
        ((SurfaceTexture) this.f10418M).release();
    }

    @Override // H.InterfaceC0104v
    public long d() {
        Long l4 = (Long) ((CaptureResult) this.f10418M).get(CaptureResult.SENSOR_TIMESTAMP);
        if (l4 == null) {
            return -1L;
        }
        return l4.longValue();
    }

    @Override // w0.InterfaceC1867m
    public Object e() {
        return (v) this.f10417L;
    }

    @Override // w0.InterfaceC1867m
    public boolean f(CharSequence charSequence, int i6, int i7, w0.s sVar) {
        Spannable spannableString;
        if ((sVar.f13915c & 4) > 0) {
            return true;
        }
        if (((v) this.f10417L) == null) {
            if (charSequence instanceof Spannable) {
                spannableString = (Spannable) charSequence;
            } else {
                spannableString = new SpannableString(charSequence);
            }
            this.f10417L = new v(spannableString);
        }
        ((C1402a) this.f10418M).getClass();
        ((v) this.f10417L).setSpan(new w0.t(sVar), i6, i7, 33);
        return true;
    }

    @Override // H.InterfaceC0104v
    public H.r g() {
        Integer num = (Integer) ((CaptureResult) this.f10418M).get(CaptureResult.CONTROL_AE_STATE);
        if (num == null) {
            return H.r.UNKNOWN;
        }
        int intValue = num.intValue();
        if (intValue != 0) {
            if (intValue != 1) {
                if (intValue != 2) {
                    if (intValue != 3) {
                        if (intValue != 4) {
                            if (intValue != 5) {
                                x.c("C2CameraCaptureResult", "Undefined ae state: " + num);
                                return H.r.UNKNOWN;
                            }
                        } else {
                            return H.r.FLASH_REQUIRED;
                        }
                    } else {
                        return H.r.LOCKED;
                    }
                } else {
                    return H.r.CONVERGED;
                }
            }
            return H.r.SEARCHING;
        }
        return H.r.INACTIVE;
    }

    @Override // b3.d
    public void h(b3.i iVar) {
        ((Map) ((q) this.f10418M).f10418M).remove((b3.j) this.f10417L);
    }

    @Override // b3.InterfaceC0734a
    public Object i(b3.i iVar) {
        C1635b c1635b = (C1635b) this.f10417L;
        Bundle bundle = (Bundle) this.f10418M;
        c1635b.getClass();
        if (!iVar.g()) {
            return iVar;
        }
        Bundle bundle2 = (Bundle) iVar.d();
        if (bundle2 != null && bundle2.containsKey("google.messenger")) {
            return c1635b.a(bundle).n(r2.h.f12508M, r2.d.f12503Q);
        }
        return iVar;
    }

    @Override // H.InterfaceC0104v
    public EnumC0100t j() {
        Integer num = (Integer) ((CaptureResult) this.f10418M).get(CaptureResult.CONTROL_AWB_STATE);
        if (num == null) {
            return EnumC0100t.UNKNOWN;
        }
        int intValue = num.intValue();
        if (intValue != 0) {
            if (intValue != 1) {
                if (intValue != 2) {
                    if (intValue != 3) {
                        x.c("C2CameraCaptureResult", "Undefined awb state: " + num);
                        return EnumC0100t.UNKNOWN;
                    }
                    return EnumC0100t.LOCKED;
                }
                return EnumC0100t.CONVERGED;
            }
            return EnumC0100t.METERING;
        }
        return EnumC0100t.INACTIVE;
    }

    @Override // n2.InterfaceC1482e
    public Object k(IBinder iBinder) {
        IInterface aVar;
        int i6 = F.f6560f;
        if (iBinder == null) {
            aVar = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.auth.IAuthManagerService");
            if (queryLocalInterface instanceof com.google.android.gms.internal.auth.N) {
                aVar = (com.google.android.gms.internal.auth.N) queryLocalInterface;
            } else {
                aVar = new H2.a(iBinder, "com.google.android.auth.IAuthManagerService", 7);
            }
        }
        String str = (String) this.f10417L;
        Bundle bundle = (Bundle) this.f10418M;
        C0810q c0810q = (C0810q) aVar;
        c0810q.getClass();
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(c0810q.f1416g);
        obtain.writeString(str);
        AbstractC0792e.b(obtain, bundle);
        Parcel p6 = c0810q.p(obtain, 2);
        Bundle bundle2 = (Bundle) AbstractC0792e.a(p6, Bundle.CREATOR);
        p6.recycle();
        if (bundle2 != null) {
            String string = bundle2.getString("Error");
            if (bundle2.getBoolean("booleanResult")) {
                return null;
            }
            throw new Exception(string);
        }
        AbstractC1479b.f12154c.c("Service call returned null.", new Object[0]);
        throw new IOException("Service unavailable.");
    }

    @Override // H.InterfaceC0104v
    public CaptureResult l() {
        return (CaptureResult) this.f10418M;
    }

    @Override // H.InterfaceC0104v
    public EnumC0098s m() {
        Integer num = (Integer) ((CaptureResult) this.f10418M).get(CaptureResult.CONTROL_AF_STATE);
        if (num == null) {
            return EnumC0098s.UNKNOWN;
        }
        switch (num.intValue()) {
            case 0:
                return EnumC0098s.INACTIVE;
            case 1:
            case 3:
                return EnumC0098s.SCANNING;
            case 2:
                return EnumC0098s.PASSIVE_FOCUSED;
            case 4:
                return EnumC0098s.LOCKED_FOCUSED;
            case 5:
                return EnumC0098s.LOCKED_NOT_FOCUSED;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return EnumC0098s.PASSIVE_NOT_FOCUSED;
            default:
                x.c("C2CameraCaptureResult", "Undefined af state: " + num);
                return EnumC0098s.UNKNOWN;
        }
    }

    public void n(String str, Object obj) {
        int length = str.length();
        String valueOf = String.valueOf(obj);
        StringBuilder sb = new StringBuilder(length + 1 + valueOf.length());
        sb.append(str);
        sb.append("=");
        sb.append(valueOf);
        ((ArrayList) this.f10417L).add(sb.toString());
    }

    public void p() {
        e3.m mVar = (e3.m) this.f10417L;
        if (mVar != null) {
            ((AtomicBoolean) mVar.f7338Q).set(true);
            ((ScheduledFuture) mVar.f7337M).cancel(true);
        }
        this.f10417L = null;
    }

    public int q(List list, J.i iVar, CameraCaptureSession.CaptureCallback captureCallback) {
        return ((CameraCaptureSession) this.f10417L).captureBurst(list, new C1750j(iVar, captureCallback), ((v.g) this.f10418M).f13658a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.List] */
    public ArrayList r() {
        ?? arrayList;
        ArrayList arrayList2 = new ArrayList();
        io.flutter.plugin.editing.a aVar = (io.flutter.plugin.editing.a) this.f10418M;
        Context context = (Context) this.f10417L;
        Class cls = (Class) aVar.f7823L;
        Bundle bundle = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                Log.w("ComponentDiscovery", "Context has no PackageManager.");
            } else {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) cls), RecognitionOptions.ITF);
                if (serviceInfo == null) {
                    Log.w("ComponentDiscovery", cls + " has no service info.");
                } else {
                    bundle = serviceInfo.metaData;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("ComponentDiscovery", "Application info not found.");
        }
        if (bundle == null) {
            Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
            arrayList = Collections.EMPTY_LIST;
        } else {
            arrayList = new ArrayList();
            for (String str : bundle.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str)) && str.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str.substring(31));
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new I3.b(1, (String) it.next()));
        }
        return arrayList2;
    }

    public CameraCharacteristics s(String str) {
        try {
            return ((CameraManager) this.f10417L).getCameraCharacteristics(str);
        } catch (CameraAccessException e5) {
            throw new C1821a(e5);
        }
    }

    public Set t() {
        return Collections.EMPTY_SET;
    }

    public String toString() {
        switch (this.f10416H) {
            case 20:
                StringBuilder sb = new StringBuilder(100);
                sb.append(this.f10418M.getClass().getSimpleName());
                sb.append('{');
                ArrayList arrayList = (ArrayList) this.f10417L;
                int size = arrayList.size();
                for (int i6 = 0; i6 < size; i6++) {
                    sb.append((String) arrayList.get(i6));
                    if (i6 < size - 1) {
                        sb.append(", ");
                    }
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public String u(String str) {
        String str2 = (String) this.f10418M;
        Resources resources = (Resources) this.f10417L;
        int identifier = resources.getIdentifier(str, "string", str2);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    public void v(k0.e eVar) {
        J.e eVar2 = (J.e) this.f10418M;
        A2.f fVar = (A2.f) this.f10417L;
        int i6 = eVar.f11403b;
        if (i6 == 0) {
            eVar2.execute(new K.h(fVar, 6, eVar.f11402a));
        } else {
            eVar2.execute(new RunnableC0053p(fVar, i6));
        }
    }

    public void w(String str, Executor executor, CameraDevice.StateCallback stateCallback) {
        executor.getClass();
        stateCallback.getClass();
        try {
            ((CameraManager) this.f10417L).openCamera(str, new C1759t(executor, stateCallback), ((t) this.f10418M).f13679b);
        } catch (CameraAccessException e5) {
            throw new C1821a(e5);
        }
    }

    public void x(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
        v.o oVar;
        if (executor != null) {
            t tVar = (t) this.f10418M;
            synchronized (tVar.f13678a) {
                try {
                    oVar = (v.o) tVar.f13678a.get(availabilityCallback);
                    if (oVar == null) {
                        oVar = new v.o(executor, availabilityCallback);
                        tVar.f13678a.put(availabilityCallback, oVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            ((CameraManager) this.f10417L).registerAvailabilityCallback(oVar, tVar.f13679b);
            return;
        }
        throw new IllegalArgumentException("executor was null");
    }

    public int y(List list, J.i iVar, CameraCaptureSession.CaptureCallback captureCallback) {
        return ((CameraCaptureSession) this.f10417L).setRepeatingBurst(list, new C1750j(iVar, captureCallback), ((v.g) this.f10418M).f13658a);
    }

    public int z(CaptureRequest captureRequest, J.i iVar, CameraCaptureSession.CaptureCallback captureCallback) {
        return ((CameraCaptureSession) this.f10417L).setRepeatingRequest(captureRequest, new C1750j(iVar, captureCallback), ((v.g) this.f10418M).f13658a);
    }

    public /* synthetic */ q(Object obj, int i6, Object obj2) {
        this.f10416H = i6;
        this.f10417L = obj;
        this.f10418M = obj2;
    }

    public /* synthetic */ q(Object obj, Object obj2, int i6, boolean z3) {
        this.f10416H = i6;
        this.f10418M = obj;
        this.f10417L = obj2;
    }

    public q(int i6) {
        this.f10416H = i6;
        switch (i6) {
            case 22:
                s2.e eVar = s2.e.f12777d;
                this.f10417L = new SparseIntArray();
                this.f10418M = eVar;
                return;
            default:
                this.f10417L = Collections.synchronizedMap(new WeakHashMap());
                this.f10418M = Collections.synchronizedMap(new WeakHashMap());
                return;
        }
    }

    public q(Context context) {
        this.f10416H = 21;
        v2.v.g(context);
        Resources resources = context.getResources();
        this.f10417L = resources;
        this.f10418M = resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
    }

    public q(IBinder iBinder) {
        this.f10416H = 7;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.f10417L = new Messenger(iBinder);
            this.f10418M = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.f10418M = new r2.g(iBinder);
            this.f10417L = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public /* synthetic */ q(Object obj) {
        this.f10416H = 20;
        v2.v.g(obj);
        this.f10418M = obj;
        this.f10417L = new ArrayList();
    }

    public q(String str, A2.g gVar, u uVar) {
        this.f10416H = 9;
        this.f10418M = str;
        this.f10417L = gVar;
    }

    public q(CameraCaptureSession cameraCaptureSession, v.g gVar) {
        this.f10416H = 18;
        cameraCaptureSession.getClass();
        this.f10417L = cameraCaptureSession;
        this.f10418M = gVar;
    }

    public q(M m6) {
        this.f10416H = 12;
        this.f10417L = m6;
        B b6 = new B();
        this.f10418M = b6;
        b6.i(new C0010f(EnumC0033v.CLOSED, null));
    }

    public q(Context context, t tVar) {
        this.f10416H = 19;
        this.f10417L = (CameraManager) context.getSystemService("camera");
        this.f10418M = tVar;
    }

    public q(String str) {
        this.f10416H = 25;
        this.f10417L = (ExtraSupportedOutputSizeQuirk) AbstractC1880a.f13997a.b(ExtraSupportedOutputSizeQuirk.class);
        this.f10418M = new U3.g(str);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [android.text.Editable$Factory, y0.a] */
    public q(AbstractC1433n abstractC1433n) {
        this.f10416H = 26;
        this.f10417L = abstractC1433n;
        y0.h hVar = new y0.h(abstractC1433n);
        this.f10418M = hVar;
        abstractC1433n.addTextChangedListener(hVar);
        if (C1913a.f14097b == null) {
            synchronized (C1913a.f14096a) {
                try {
                    if (C1913a.f14097b == null) {
                        ?? factory = new Editable.Factory();
                        try {
                            C1913a.f14098c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, C1913a.class.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        C1913a.f14097b = factory;
                    }
                } finally {
                }
            }
        }
        abstractC1433n.setEditableFactory(C1913a.f14097b);
    }

    public q(J.i iVar) {
        this.f10416H = 14;
        this.f10418M = new AtomicBoolean(true);
    }

    public q(C1737A c1737a) {
        this.f10416H = 11;
        this.f10418M = c1737a;
        this.f10417L = null;
    }
}
