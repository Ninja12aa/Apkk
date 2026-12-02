package R4;

import B0.RunnableC0042e;
import O2.O0;
import V4.D;
import android.content.Context;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.net.Uri;
import android.os.Build;
import android.os.RemoteException;
import android.util.Log;
import android.view.KeyEvent;
import com.google.android.gms.internal.auth.C0809p;
import d3.InterfaceFutureC0908a;
import io.flutter.plugins.googlemaps.A;
import io.flutter.plugins.googlemaps.AbstractC1085l;
import io.flutter.plugins.googlemaps.C1097y;
import io.flutter.plugins.googlemaps.w0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import q2.C1567k;
import u.C1739C;
import u.C1750j;
import u1.C1777l;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class s {

    /* renamed from: c, reason: collision with root package name */
    public static A f3988c;

    /* renamed from: a, reason: collision with root package name */
    public boolean f3989a;

    /* renamed from: b, reason: collision with root package name */
    public Object f3990b;

    public s(Uri uri, boolean z3, boolean z4) {
        this.f3990b = uri;
        this.f3989a = z3;
    }

    public static boolean a(v.i iVar) {
        int[] iArr;
        if (Build.VERSION.SDK_INT > 34 && (iArr = (int[]) iVar.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES)) != null) {
            for (int i6 : iArr) {
                if (i6 == 6) {
                    return true;
                }
            }
        }
        return false;
    }

    public CameraCaptureSession.CaptureCallback b(CameraCaptureSession.CaptureCallback captureCallback) {
        if (this.f3989a) {
            C1750j c1750j = new C1750j(3);
            a0.m mVar = (a0.m) c1750j.f13258b;
            ((List) this.f3990b).add(mVar);
            Log.d("RequestMonitor", "RequestListener " + c1750j + " monitoring " + this);
            mVar.f5390L.a(new RunnableC0042e(this, c1750j, mVar, 20), O0.a());
            return new C1739C(Arrays.asList(c1750j, captureCallback));
        }
        return captureCallback;
    }

    public InterfaceFutureC0908a c() {
        List list = (List) this.f3990b;
        if (list.isEmpty()) {
            return K.k.f1612M;
        }
        K.m mVar = new K.m(new ArrayList(new ArrayList(list)), false, O0.a());
        C1777l c1777l = new C1777l(26);
        return K.i.d(K.i.g(mVar, new A.j(8, c1777l), O0.a()));
    }

    public void d(boolean z3) {
        if (!this.f3989a) {
            this.f3989a = true;
            D d6 = (D) this.f3990b;
            int i6 = d6.f4675b - 1;
            d6.f4675b = i6;
            boolean z4 = z3 | d6.f4674a;
            d6.f4674a = z4;
            if (i6 == 0 && !z4) {
                ((C1567k) d6.f4677d).D((KeyEvent) d6.f4676c);
                return;
            }
            return;
        }
        throw new IllegalStateException("The onKeyEventHandledCallback should be called exactly once.");
    }

    public void e(U2.g gVar) {
        this.f3989a = true;
        if (f3988c != null) {
            int i6 = AbstractC1085l.f8207a[gVar.ordinal()];
            if (i6 != 1) {
                if (i6 != 2) {
                    f3988c.b(new C1097y("Unknown renderer type", "Initialized with unknown renderer type", gVar.name()));
                } else {
                    f3988c.a(w0.LEGACY);
                }
            } else {
                f3988c.a(w0.LATEST);
            }
            f3988c = null;
        }
    }

    public void f() {
        LinkedList linkedList = new LinkedList((List) this.f3990b);
        while (!linkedList.isEmpty()) {
            InterfaceFutureC0908a interfaceFutureC0908a = (InterfaceFutureC0908a) linkedList.poll();
            Objects.requireNonNull(interfaceFutureC0908a);
            interfaceFutureC0908a.cancel(true);
        }
    }

    public void g() {
        Log.i("GoogleMapInitializer", "Google Maps warmup started.");
        try {
            U2.f fVar = new U2.f((Context) this.f3990b);
            L4.a aVar = fVar.f4425H;
            fVar.a(null);
            aVar.getClass();
            aVar.s(null, new F2.e(aVar, 1));
            C1567k c1567k = (C1567k) aVar.f1918b;
            if (c1567k != null) {
                try {
                    V2.h hVar = (V2.h) c1567k.f12439M;
                    hVar.r(hVar.o(), 4);
                } catch (RemoteException e5) {
                    throw new RuntimeException(e5);
                }
            } else {
                aVar.r(5);
            }
            fVar.b();
            Log.i("GoogleMapInitializer", "Maps warmup complete.");
        } catch (Exception e6) {
            throw new C1097y("Could not warm up", e6.toString(), null);
        }
    }

    public void h(String str, long j) {
        new C0809p(this, str, Long.valueOf(j), 0);
    }

    public C0809p i(String str, boolean z3) {
        return new C0809p(this, str, Boolean.valueOf(z3), 1);
    }

    public s(boolean z3) {
        this.f3990b = Collections.synchronizedList(new ArrayList());
        this.f3989a = z3;
    }
}
