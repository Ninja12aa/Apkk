package i1;

import B.C0009c0;
import B.D;
import D.X;
import X2.AbstractC0323t;
import X2.AbstractC0352x4;
import Y2.P7;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import androidx.camera.camera2.internal.compat.quirk.AeFpsRangeLegacyQuirk;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionOnClosedNotCalledQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedSurfaceCombinationsQuirk;
import androidx.camera.camera2.internal.compat.quirk.SmallDisplaySizeQuirk;
import androidx.camera.camera2.internal.compat.quirk.TorchFlashRequiredFor3aUpdateQuirk;
import c5.C0754h;
import io.flutter.Build;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import k3.AbstractC1497j;
import k3.AbstractC1499l;
import k3.C1504q;
import k3.InterfaceC1489b;
import k3.InterfaceC1491d;
import k3.InterfaceC1493f;
import k3.InterfaceC1494g;
import m.C1566e;
import m.InterfaceC1575n;
import m.MenuC1570i;
import m.MenuItemC1571j;
import m.ViewOnKeyListenerC1567f;
import m.s;
import n.AbstractC1609m;
import n.C1605i;
import n.InterfaceC1598e0;
import n.InterfaceC1619x;
import u.AbstractC1781v;
import u.e0;
import u.o0;
import u.w0;
import v.C1797f;
import v.C1798g;
import v.C1800i;
import v.C1802k;
import v.C1803l;
import x.AbstractC1845a;

/* loaded from: classes.dex */
public class n implements InterfaceC1493f, InterfaceC1489b, InterfaceC1491d, InterfaceC1598e0, InterfaceC1575n, InterfaceC1619x, H.c {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f9993S;

    /* renamed from: T, reason: collision with root package name */
    public Object f9994T;

    public n(int i5) {
        this.f9993S = i5;
        switch (i5) {
            case 12:
                break;
            case Build.API_LEVELS.API_23 /* 23 */:
                this.f9994T = (SmallDisplaySizeQuirk) AbstractC1845a.f12383a.c(SmallDisplaySizeQuirk.class);
                break;
            case 24:
                this.f9994T = (ExtraSupportedSurfaceCombinationsQuirk) AbstractC1845a.f12383a.c(ExtraSupportedSurfaceCombinationsQuirk.class);
                break;
            default:
                this.f9994T = new C1504q();
                break;
        }
    }

    public static n i(C1800i c1800i) {
        CameraCharacteristics.Key key;
        int i5 = Build.VERSION.SDK_INT;
        n nVar = null;
        if (i5 >= 33) {
            key = CameraCharacteristics.REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES;
            DynamicRangeProfiles b2 = w.b.b(c1800i.a(key));
            if (b2 != null) {
                v0.e.g(i5 >= 33, "DynamicRangeProfiles can only be converted to DynamicRangesCompat on API 33 or higher.");
                nVar = new n(20, new w.d(b2));
            }
        }
        return nVar == null ? w.e.f12262a : nVar;
    }

    @Override // m.InterfaceC1575n
    public void a(MenuC1570i menuC1570i, boolean z2) {
        if (menuC1570i instanceof s) {
            ((s) menuC1570i).f10861v.j().c(false);
        }
        InterfaceC1575n interfaceC1575n = ((C1605i) this.f9994T).f11145W;
        if (interfaceC1575n != null) {
            interfaceC1575n.a(menuC1570i, z2);
        }
    }

    @Override // n.InterfaceC1598e0
    public void b(MenuC1570i menuC1570i, MenuItemC1571j menuItemC1571j) {
        ViewOnKeyListenerC1567f viewOnKeyListenerC1567f = (ViewOnKeyListenerC1567f) this.f9994T;
        viewOnKeyListenerC1567f.f10759X.removeCallbacksAndMessages(null);
        ArrayList arrayList = viewOnKeyListenerC1567f.f10761Z;
        int size = arrayList.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                i5 = -1;
                break;
            } else if (menuC1570i == ((C1566e) arrayList.get(i5)).f10753b) {
                break;
            } else {
                i5++;
            }
        }
        if (i5 == -1) {
            return;
        }
        int i6 = i5 + 1;
        viewOnKeyListenerC1567f.f10759X.postAtTime(new P7(this, i6 < arrayList.size() ? (C1566e) arrayList.get(i6) : null, menuItemC1571j, menuC1570i), menuC1570i, SystemClock.uptimeMillis() + 200);
    }

    @Override // n.InterfaceC1598e0
    public void d(MenuC1570i menuC1570i, MenuItemC1571j menuItemC1571j) {
        ((ViewOnKeyListenerC1567f) this.f9994T).f10759X.removeCallbacksAndMessages(menuC1570i);
    }

    @Override // m.InterfaceC1575n
    public boolean e(MenuC1570i menuC1570i) {
        C1605i c1605i = (C1605i) this.f9994T;
        if (menuC1570i == c1605i.f11143U) {
            return false;
        }
        ((s) menuC1570i).f10862w.getClass();
        c1605i.getClass();
        InterfaceC1575n interfaceC1575n = c1605i.f11145W;
        if (interfaceC1575n != null) {
            return interfaceC1575n.e(menuC1570i);
        }
        return false;
    }

    @Override // k3.InterfaceC1489b
    public /* bridge */ /* synthetic */ Object g(AbstractC1497j abstractC1497j) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll((List) this.f9994T);
        return AbstractC0352x4.e(arrayList);
    }

    public KeyListener j(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        ((C0009c0) ((J3.c) this.f9994T).f2167T).getClass();
        if (keyListener instanceof J0.e) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new J0.e(keyListener);
    }

    public void k(InterfaceC1494g interfaceC1494g) {
        n nVar = new n(this, interfaceC1494g);
        ((C1504q) this.f9994T).e(AbstractC1499l.f10496a, nVar);
    }

    public void l(boolean z2) {
        J0.i iVar = (J0.i) ((C0009c0) ((J3.c) this.f9994T).f2167T).f193U;
        if (iVar.f2154U != z2) {
            if (iVar.f2153T != null) {
                H0.i a3 = H0.i.a();
                J0.h hVar = iVar.f2153T;
                a3.getClass();
                v0.e.f(hVar, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = a3.f1777a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    a3.f1778b.remove(hVar);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            iVar.f2154U = z2;
            if (z2) {
                J0.i.a(iVar.f2152S, H0.i.a().b());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m() {
        /*
            r5 = this;
            r0 = 0
            java.lang.Object r1 = r5.f9994T
            androidx.camera.camera2.internal.compat.quirk.TorchFlashRequiredFor3aUpdateQuirk r1 = (androidx.camera.camera2.internal.compat.quirk.TorchFlashRequiredFor3aUpdateQuirk) r1
            if (r1 == 0) goto L20
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 28
            r4 = 1
            if (r2 >= r3) goto L13
            r1.getClass()
        L11:
            r1 = r0
            goto L1d
        L13:
            v.i r1 = r1.f5537a
            r2 = 5
            int r1 = u.C1772l.t(r1, r2)
            if (r1 != r2) goto L11
            r1 = r4
        L1d:
            if (r1 != 0) goto L20
            r0 = r4
        L20:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "shouldUseFlashModeTorch: "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "UseFlashModeTorchFor3aUpdate"
            B5.a.b(r2, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: i1.n.m():boolean");
    }

    @Override // k3.InterfaceC1491d
    public void onComplete(AbstractC1497j abstractC1497j) {
        Exception h6 = abstractC1497j.h();
        if (h6 != null) {
            ((C0754h) this.f9994T).resumeWith(AbstractC0323t.a(h6));
        } else if (((C1504q) abstractC1497j).f10517d) {
            ((C0754h) this.f9994T).m(null);
        } else {
            ((C0754h) this.f9994T).resumeWith(abstractC1497j.i());
        }
    }

    @Override // k3.InterfaceC1493f
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        switch (this.f9993S) {
            case 2:
                ((InterfaceC1494g) this.f9994T).onCanceled();
                break;
            case 14:
                break;
            default:
                break;
        }
    }

    @Override // H.c
    public void q(Throwable th) {
        w0 w0Var;
        switch (this.f9993S) {
            case 14:
                synchronized (((e0) this.f9994T).f11946a) {
                    try {
                        ((e0) this.f9994T).f11949d.q();
                        int j = AbstractC1781v.j(((e0) this.f9994T).f11954i);
                        if ((j == 3 || j == 5 || j == 6) && !(th instanceof CancellationException)) {
                            B5.a.i("CaptureSession", "Opening session with fail ".concat(AbstractC1781v.l(((e0) this.f9994T).f11954i)), th);
                            ((e0) this.f9994T).d();
                        }
                    } finally {
                    }
                }
                return;
            default:
                w0 w0Var2 = (w0) this.f9994T;
                synchronized (w0Var2.f12125a) {
                    try {
                        List list = w0Var2.f12134k;
                        if (list != null) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                ((X) it.next()).b();
                            }
                            w0Var2.f12134k = null;
                        }
                    } finally {
                    }
                }
                w0Var2.f12144u.f();
                o0 o0Var = w0Var2.f12126b;
                Iterator it2 = o0Var.g().iterator();
                while (it2.hasNext() && (w0Var = (w0) it2.next()) != w0Var2) {
                    synchronized (w0Var.f12125a) {
                        try {
                            List list2 = w0Var.f12134k;
                            if (list2 != null) {
                                Iterator it3 = list2.iterator();
                                while (it3.hasNext()) {
                                    ((X) it3.next()).b();
                                }
                                w0Var.f12134k = null;
                            }
                        } finally {
                        }
                    }
                    w0Var.f12144u.f();
                }
                synchronized (o0Var.f12062b) {
                    ((LinkedHashSet) o0Var.f12065e).remove(w0Var2);
                }
                return;
        }
    }

    public /* synthetic */ n(int i5, Object obj) {
        this.f9993S = i5;
        this.f9994T = obj;
    }

    public n(n nVar, InterfaceC1494g interfaceC1494g) {
        this.f9993S = 2;
        this.f9994T = interfaceC1494g;
        Objects.requireNonNull(nVar);
    }

    public n(D d4, int i5) {
        this.f9993S = i5;
        switch (i5) {
            case 25:
                this.f9994T = (CaptureSessionOnClosedNotCalledQuirk) d4.c(CaptureSessionOnClosedNotCalledQuirk.class);
                break;
            case Build.API_LEVELS.API_26 /* 26 */:
            default:
                AeFpsRangeLegacyQuirk aeFpsRangeLegacyQuirk = (AeFpsRangeLegacyQuirk) d4.c(AeFpsRangeLegacyQuirk.class);
                if (aeFpsRangeLegacyQuirk == null) {
                    this.f9994T = null;
                    break;
                } else {
                    this.f9994T = aeFpsRangeLegacyQuirk.f5509a;
                    break;
                }
            case Build.API_LEVELS.API_27 /* 27 */:
                this.f9994T = (TorchFlashRequiredFor3aUpdateQuirk) d4.c(TorchFlashRequiredFor3aUpdateQuirk.class);
                break;
        }
    }

    public n(CameraCaptureSession cameraCaptureSession, Handler handler) {
        this.f9993S = 16;
        if (Build.VERSION.SDK_INT >= 28) {
            this.f9994T = new C1797f(cameraCaptureSession, null);
        } else {
            this.f9994T = new n2.g(cameraCaptureSession, new C1798g(handler));
        }
    }

    public n(AbstractC1609m abstractC1609m) {
        this.f9993S = 10;
        this.f9994T = new J3.c(abstractC1609m);
    }

    public n(CameraDevice cameraDevice, Handler handler) {
        this.f9993S = 18;
        if (Build.VERSION.SDK_INT >= 28) {
            cameraDevice.getClass();
            this.f9994T = new C1803l(cameraDevice, null);
        } else {
            this.f9994T = new C1802k(cameraDevice, new C1798g(handler));
        }
    }

    @Override // n.InterfaceC1619x
    public void c(int i5) {
    }

    @Override // n.InterfaceC1619x
    public void f(int i5) {
    }

    @Override // n.InterfaceC1619x
    public void h(int i5, float f6) {
    }
}
