package K;

import B.D;
import D.C0100p0;
import D.C0111v0;
import D.N;
import D.O;
import D.X;
import X2.O2;
import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.Preview3AThreadCrashQuirk;
import androidx.camera.camera2.internal.compat.quirk.StillCaptureFlashStopRepeatingQuirk;
import androidx.camera.camera2.internal.compat.quirk.TorchIsClosedAfterImageCapturingQuirk;
import androidx.camera.camera2.internal.compat.quirk.UseTorchAsFlashQuirk;
import androidx.camera.core.internal.compat.quirk.SurfaceOrderQuirk;
import com.google.android.gms.internal.measurement.AbstractC0823f0;
import com.google.android.gms.internal.measurement.InterfaceC0820e7;
import com.google.android.gms.internal.measurement.Q5;
import com.google.android.gms.internal.measurement.W6;
import com.google.android.gms.internal.measurement.X6;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import t.C1737a;
import x.AbstractC1845a;

/* loaded from: classes.dex */
public final class b implements X6 {

    /* renamed from: S, reason: collision with root package name */
    public boolean f2180S;

    public b(D d4, int i5) {
        switch (i5) {
            case 6:
                this.f2180S = d4.b(UseTorchAsFlashQuirk.class);
                break;
            default:
                this.f2180S = d4.b(Preview3AThreadCrashQuirk.class);
                break;
        }
    }

    public static O b(O o6) {
        N n4 = new N();
        n4.f942c = o6.f954c;
        Iterator it = Collections.unmodifiableList(o6.f952a).iterator();
        while (it.hasNext()) {
            ((HashSet) n4.f943d).add((X) it.next());
        }
        n4.c(o6.f953b);
        C0100p0 s6 = C0100p0.s();
        s6.x(C1737a.J(CaptureRequest.FLASH_MODE), 0);
        n4.c(new C1737a(2, C0111v0.q(s6)));
        return n4.d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.X6
    public /* bridge */ /* synthetic */ Object a(W6 w6) {
        Q5 a3;
        InputStream d4 = AbstractC0823f0.d(w6);
        try {
            int i5 = 4096;
            if (this.f2180S) {
                if (d4 instanceof InterfaceC0820e7) {
                    long length = ((InterfaceC0820e7) d4).zza().length();
                    if (length == 0) {
                        i5 = 512;
                    } else if (length < 4096) {
                        i5 = (int) length;
                    }
                }
                a3 = Q5.a(com.google.android.gms.internal.measurement.X.i(d4, i5), true);
            } else {
                a3 = Q5.a(com.google.android.gms.internal.measurement.X.i(d4, 4096), false);
            }
            O2.a(d4, null);
            return a3;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                O2.a(d4, th);
                throw th2;
            }
        }
    }

    public boolean c(ArrayList arrayList, boolean z2) {
        if (!this.f2180S || !z2) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) ((CaptureRequest) it.next()).get(CaptureRequest.FLASH_MODE);
            if (num != null && num.intValue() == 2) {
                return true;
            }
        }
        return false;
    }

    public boolean d(ArrayList arrayList, boolean z2) {
        if (!this.f2180S || !z2) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            int intValue = ((Integer) ((CaptureRequest) it.next()).get(CaptureRequest.CONTROL_AE_MODE)).intValue();
            if (intValue == 2 || intValue == 3) {
                return true;
            }
        }
        return false;
    }

    public b(int i5) {
        switch (i5) {
            case 4:
                this.f2180S = ((StillCaptureFlashStopRepeatingQuirk) AbstractC1845a.f12383a.c(StillCaptureFlashStopRepeatingQuirk.class)) != null;
                break;
            case 5:
                this.f2180S = AbstractC1845a.f12383a.c(TorchIsClosedAfterImageCapturingQuirk.class) != null;
                break;
            default:
                this.f2180S = J.b.f2134a.c(SurfaceOrderQuirk.class) != null;
                break;
        }
    }
}
