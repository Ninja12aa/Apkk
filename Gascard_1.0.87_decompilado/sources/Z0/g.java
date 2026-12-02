package Z0;

import android.graphics.Rect;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarDisplayFeature;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import t5.p;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f5306b = 0;

    /* renamed from: a, reason: collision with root package name */
    public final T0.i f5307a;

    public g() {
        T0.i iVar = T0.i.QUIET;
        G5.i.f("verificationMode", iVar);
        this.f5307a = iVar;
    }

    public static boolean a(SidecarDisplayFeature sidecarDisplayFeature, SidecarDisplayFeature sidecarDisplayFeature2) {
        if (G5.i.a(sidecarDisplayFeature, sidecarDisplayFeature2)) {
            return true;
        }
        if (sidecarDisplayFeature == null || sidecarDisplayFeature2 == null || sidecarDisplayFeature.getType() != sidecarDisplayFeature2.getType()) {
            return false;
        }
        return G5.i.a(sidecarDisplayFeature.getRect(), sidecarDisplayFeature2.getRect());
    }

    public static boolean b(List list, List list2) {
        if (list != list2) {
            if (list.size() == list2.size()) {
                int size = list.size();
                for (int i6 = 0; i6 < size; i6++) {
                    if (a((SidecarDisplayFeature) list.get(i6), (SidecarDisplayFeature) list2.get(i6))) {
                    }
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final W0.j c(SidecarWindowLayoutInfo sidecarWindowLayoutInfo, SidecarDeviceState sidecarDeviceState) {
        if (sidecarWindowLayoutInfo == null) {
            return new W0.j(p.f13078H);
        }
        SidecarDeviceState sidecarDeviceState2 = new SidecarDeviceState();
        b.d(sidecarDeviceState2, b.b(sidecarDeviceState));
        return new W0.j(d(b.c(sidecarWindowLayoutInfo), sidecarDeviceState2));
    }

    public final ArrayList d(List list, SidecarDeviceState sidecarDeviceState) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            W0.c e5 = e((SidecarDisplayFeature) it.next(), sidecarDeviceState);
            if (e5 != null) {
                arrayList.add(e5);
            }
        }
        return arrayList;
    }

    public final W0.c e(SidecarDisplayFeature sidecarDisplayFeature, SidecarDeviceState sidecarDeviceState) {
        W0.b bVar;
        W0.b bVar2 = W0.b.f4788X;
        G5.i.f("feature", sidecarDisplayFeature);
        SidecarDisplayFeature sidecarDisplayFeature2 = (SidecarDisplayFeature) new T0.h(sidecarDisplayFeature, this.f5307a, T0.a.f4203a).c("Type must be either TYPE_FOLD or TYPE_HINGE", c.f5302H).c("Feature bounds must not be 0", d.f5303H).c("TYPE_FOLD must have 0 area", e.f5304H).c("Feature be pinned to either left or top", f.f5305H).a();
        if (sidecarDisplayFeature2 != null) {
            int type = sidecarDisplayFeature2.getType();
            if (type != 1) {
                if (type == 2) {
                    bVar = W0.b.f4791a0;
                } else {
                    return null;
                }
            } else {
                bVar = W0.b.f4790Z;
            }
            int b6 = b.b(sidecarDeviceState);
            if (b6 != 0 && b6 != 1) {
                if (b6 != 2) {
                    if (b6 != 3 && b6 == 4) {
                        return null;
                    }
                } else {
                    bVar2 = W0.b.f4789Y;
                }
                Rect rect = sidecarDisplayFeature.getRect();
                G5.i.e("feature.rect", rect);
                return new W0.c(new T0.b(rect), bVar, bVar2);
            }
            return null;
        }
        return null;
    }
}
