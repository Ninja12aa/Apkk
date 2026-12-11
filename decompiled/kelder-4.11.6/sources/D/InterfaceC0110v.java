package D;

import android.hardware.camera2.CaptureResult;
import java.util.ArrayList;
import u.AbstractC1781v;

/* renamed from: D.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC0110v {
    default void a(F.m mVar) {
        int i5;
        int l6 = l();
        if (l6 == 1) {
            return;
        }
        int j = AbstractC1781v.j(l6);
        if (j == 1) {
            i5 = 32;
        } else if (j == 2) {
            i5 = 0;
        } else {
            if (j != 3) {
                B5.a.h("ExifData", "Unknown flash state: ".concat(l6 != 1 ? l6 != 2 ? l6 != 3 ? l6 != 4 ? "null" : "FIRED" : "READY" : "NONE" : "UNKNOWN"));
                return;
            }
            i5 = 1;
        }
        int i6 = i5 & 1;
        ArrayList arrayList = mVar.f1451a;
        if (i6 == 1) {
            mVar.c("LightSource", arrayList, String.valueOf(4));
        }
        mVar.c("Flash", arrayList, String.valueOf(i5));
    }

    V0 b();

    long c();

    EnumC0104s i();

    EnumC0108u k();

    int l();

    default CaptureResult o() {
        return null;
    }

    EnumC0106t p();
}
