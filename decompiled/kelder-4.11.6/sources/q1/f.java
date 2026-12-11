package q1;

import G4.s;
import android.graphics.Rect;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarDisplayFeature;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.l;
import n1.C1630b;
import n1.C1631c;
import n1.C1638j;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f11527b = 0;

    /* renamed from: a, reason: collision with root package name */
    public final int f11528a;

    public f() {
        android.support.v4.media.session.a.p(3, "verificationMode");
        this.f11528a = 3;
    }

    public static boolean a(SidecarDisplayFeature sidecarDisplayFeature, SidecarDisplayFeature sidecarDisplayFeature2) {
        if (l.a(sidecarDisplayFeature, sidecarDisplayFeature2)) {
            return true;
        }
        if (sidecarDisplayFeature == null || sidecarDisplayFeature2 == null || sidecarDisplayFeature.getType() != sidecarDisplayFeature2.getType()) {
            return false;
        }
        return l.a(sidecarDisplayFeature.getRect(), sidecarDisplayFeature2.getRect());
    }

    public static boolean b(List list, List list2) {
        if (list == list2) {
            return true;
        }
        if (list.size() == list2.size()) {
            int size = list.size();
            for (int i5 = 0; i5 < size; i5++) {
                if (a((SidecarDisplayFeature) list.get(i5), (SidecarDisplayFeature) list2.get(i5))) {
                }
            }
            return true;
        }
        return false;
    }

    public final ArrayList c(List list, SidecarDeviceState sidecarDeviceState) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1631c e6 = e((SidecarDisplayFeature) it.next(), sidecarDeviceState);
            if (e6 != null) {
                arrayList.add(e6);
            }
        }
        return arrayList;
    }

    public final C1638j d(SidecarWindowLayoutInfo sidecarWindowLayoutInfo, SidecarDeviceState sidecarDeviceState) {
        if (sidecarWindowLayoutInfo == null) {
            return new C1638j(s.f1729S);
        }
        SidecarDeviceState sidecarDeviceState2 = new SidecarDeviceState();
        AbstractC1686a.d(sidecarDeviceState2, AbstractC1686a.b(sidecarDeviceState));
        return new C1638j(c(AbstractC1686a.c(sidecarWindowLayoutInfo), sidecarDeviceState2));
    }

    public final C1631c e(SidecarDisplayFeature feature, SidecarDeviceState sidecarDeviceState) {
        C1630b c1630b;
        C1630b c1630b2;
        l.f(feature, "feature");
        k1.a aVar = k1.a.f10456a;
        int i5 = this.f11528a;
        android.support.v4.media.session.a.p(i5, "verificationMode");
        SidecarDisplayFeature sidecarDisplayFeature = (SidecarDisplayFeature) new k1.g(feature, i5, aVar).c(C1687b.f11523S, "Type must be either TYPE_FOLD or TYPE_HINGE").c(C1688c.f11524S, "Feature bounds must not be 0").c(d.f11525S, "TYPE_FOLD must have 0 area").c(e.f11526S, "Feature be pinned to either left or top").a();
        if (sidecarDisplayFeature == null) {
            return null;
        }
        int type = sidecarDisplayFeature.getType();
        if (type == 1) {
            c1630b = C1630b.f11283h;
        } else {
            if (type != 2) {
                return null;
            }
            c1630b = C1630b.f11284i;
        }
        int b2 = AbstractC1686a.b(sidecarDeviceState);
        if (b2 == 0 || b2 == 1) {
            return null;
        }
        if (b2 != 2) {
            c1630b2 = C1630b.f11281f;
            if (b2 != 3 && b2 == 4) {
                return null;
            }
        } else {
            c1630b2 = C1630b.f11282g;
        }
        Rect rect = feature.getRect();
        l.e(rect, "feature.rect");
        return new C1631c(new k1.b(rect), c1630b, c1630b2);
    }
}
