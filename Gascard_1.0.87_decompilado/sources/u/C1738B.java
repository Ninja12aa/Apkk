package u;

import B.AbstractC0025m0;
import B.C0010f;
import B.EnumC0033v;
import H.C0111y0;
import O2.J0;
import P2.AbstractC0474i;
import P2.AbstractC0504n;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.util.Size;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import m0.AbstractC1394c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1738B implements H.C {

    /* renamed from: a, reason: collision with root package name */
    public final String f13120a;

    /* renamed from: b, reason: collision with root package name */
    public final v.i f13121b;

    /* renamed from: c, reason: collision with root package name */
    public final Q3.c f13122c;

    /* renamed from: e, reason: collision with root package name */
    public C1752l f13124e;

    /* renamed from: h, reason: collision with root package name */
    public final I.h f13127h;

    /* renamed from: i, reason: collision with root package name */
    public final C0111y0 f13128i;

    /* renamed from: d, reason: collision with root package name */
    public final Object f13123d = new Object();

    /* renamed from: f, reason: collision with root package name */
    public I.h f13125f = null;

    /* renamed from: g, reason: collision with root package name */
    public I.h f13126g = null;

    public C1738B(String str, v.p pVar) {
        str.getClass();
        this.f13120a = str;
        v.i b6 = pVar.b(str);
        this.f13121b = b6;
        Q3.c cVar = new Q3.c(1);
        cVar.f3867L = this;
        this.f13122c = cVar;
        this.f13128i = AbstractC0474i.a(b6);
        new HashMap();
        try {
            Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            E1.x.m("Camera2EncoderProfilesProvider", "Camera id is not an integer: " + str + ", unable to create Camera2EncoderProfilesProvider");
        }
        this.f13127h = new I.h(new C0010f(EnumC0033v.CLOSED, null));
    }

    @Override // H.C
    public final Set a() {
        return ((w.b) w.c.d(this.f13121b).f13853a).a();
    }

    @Override // H.C
    public final int b() {
        return f(0);
    }

    @Override // H.C
    public final int c() {
        boolean z3;
        Integer num = (Integer) this.f13121b.a(CameraCharacteristics.LENS_FACING);
        if (num != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC1394c.a("Unable to get the lens facing of the camera.", z3);
        int intValue = num.intValue();
        if (intValue == 0) {
            return 0;
        }
        if (intValue == 1) {
            return 1;
        }
        if (intValue == 2) {
            return 2;
        }
        throw new IllegalArgumentException(AbstractC0025m0.k("The given lens facing integer: ", intValue, " can not be recognized."));
    }

    @Override // H.C
    public final String d() {
        return this.f13120a;
    }

    @Override // H.C
    public final androidx.lifecycle.B e() {
        synchronized (this.f13123d) {
            try {
                C1752l c1752l = this.f13124e;
                if (c1752l == null) {
                    if (this.f13125f == null) {
                        this.f13125f = new I.h(0);
                    }
                    return this.f13125f;
                }
                I.h hVar = this.f13125f;
                if (hVar != null) {
                    return hVar;
                }
                return c1752l.j.f13379b;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // H.C
    public final int f(int i6) {
        Integer num = (Integer) this.f13121b.a(CameraCharacteristics.SENSOR_ORIENTATION);
        num.getClass();
        int intValue = num.intValue();
        int b6 = J0.b(i6);
        boolean z3 = true;
        if (1 != c()) {
            z3 = false;
        }
        return J0.a(b6, intValue, z3);
    }

    @Override // H.C
    public final Object g() {
        return (CameraCharacteristics) this.f13121b.f13660b.f8262H;
    }

    @Override // H.C
    public final boolean h() {
        v.i iVar = this.f13121b;
        Objects.requireNonNull(iVar);
        return AbstractC0504n.a(new io.sentry.android.core.Z(24, iVar));
    }

    @Override // H.C
    public final C0111y0 j() {
        return this.f13128i;
    }

    @Override // H.C
    public final List k(int i6) {
        Size[] b6 = this.f13121b.c().b(i6);
        if (b6 != null) {
            return Arrays.asList(b6);
        }
        return Collections.EMPTY_LIST;
    }

    @Override // H.C
    public final Rect l() {
        Rect rect = (Rect) this.f13121b.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        if ("robolectric".equals(Build.FINGERPRINT) && rect == null) {
            return new Rect(0, 0, 4000, 3000);
        }
        rect.getClass();
        return rect;
    }

    @Override // H.C
    public final androidx.lifecycle.B m() {
        synchronized (this.f13123d) {
            try {
                C1752l c1752l = this.f13124e;
                if (c1752l == null) {
                    if (this.f13126g == null) {
                        w0 a6 = x0.a(this.f13121b);
                        y0 y0Var = new y0(a6.f(), a6.g());
                        y0Var.f(1.0f);
                        this.f13126g = new I.h(L.a.e(y0Var));
                    }
                    return this.f13126g;
                }
                I.h hVar = this.f13126g;
                if (hVar != null) {
                    return hVar;
                }
                return c1752l.f13296i.f13409d;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // H.C
    public final androidx.lifecycle.B n() {
        return this.f13127h;
    }

    @Override // H.C
    public final Set o() {
        HashSet hashSet = new HashSet();
        int[] iArr = (int[]) this.f13121b.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        if (iArr != null) {
            for (int i6 : iArr) {
                hashSet.add(Integer.valueOf(i6));
            }
        }
        return hashSet;
    }

    @Override // H.C
    public final Set p() {
        int[] iArr;
        io.flutter.plugin.editing.a aVar = (io.flutter.plugin.editing.a) this.f13121b.c().f13680a;
        aVar.getClass();
        int[] iArr2 = null;
        try {
            iArr = ((StreamConfigurationMap) aVar.f7823L).getOutputFormats();
        } catch (IllegalArgumentException | NullPointerException e5) {
            E1.x.n("StreamConfigurationMapCompatBaseImpl", "Failed to get output formats from StreamConfigurationMap", e5);
            iArr = null;
        }
        if (iArr != null) {
            iArr2 = (int[]) iArr.clone();
        }
        if (iArr2 == null) {
            return new HashSet();
        }
        HashSet hashSet = new HashSet();
        for (int i6 : iArr2) {
            hashSet.add(Integer.valueOf(i6));
        }
        return hashSet;
    }

    public final void r(C1752l c1752l) {
        String str;
        synchronized (this.f13123d) {
            try {
                this.f13124e = c1752l;
                I.h hVar = this.f13126g;
                if (hVar != null) {
                    hVar.m(c1752l.f13296i.f13409d);
                }
                I.h hVar2 = this.f13125f;
                if (hVar2 != null) {
                    hVar2.m(this.f13124e.j.f13379b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Integer num = (Integer) this.f13121b.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        num.getClass();
        int intValue = num.intValue();
        if (intValue != 0) {
            if (intValue != 1) {
                if (intValue != 2) {
                    if (intValue != 3) {
                        if (intValue != 4) {
                            str = AbstractC0025m0.i(intValue, "Unknown value: ");
                        } else {
                            str = "INFO_SUPPORTED_HARDWARE_LEVEL_EXTERNAL";
                        }
                    } else {
                        str = "INFO_SUPPORTED_HARDWARE_LEVEL_3";
                    }
                } else {
                    str = "INFO_SUPPORTED_HARDWARE_LEVEL_LEGACY";
                }
            } else {
                str = "INFO_SUPPORTED_HARDWARE_LEVEL_FULL";
            }
        } else {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_LIMITED";
        }
        E1.x.h("Camera2CameraInfo", "Device Level: " + str);
    }
}
