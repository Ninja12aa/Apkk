package e2;

import android.graphics.Rect;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarDisplayFeature;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import b2.C0423b;
import b2.C0424c;
import b2.C0432k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import y7.o;

/* renamed from: e2.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0679f {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f11516b = 0;

    /* renamed from: a, reason: collision with root package name */
    public final int f11517a;

    public C0679f() {
        h.e.m(3, "verificationMode");
        this.f11517a = 3;
    }

    public static boolean a(SidecarDisplayFeature sidecarDisplayFeature, SidecarDisplayFeature sidecarDisplayFeature2) {
        if (kotlin.jvm.internal.k.a(sidecarDisplayFeature, sidecarDisplayFeature2)) {
            return true;
        }
        if (sidecarDisplayFeature == null || sidecarDisplayFeature2 == null || sidecarDisplayFeature.getType() != sidecarDisplayFeature2.getType()) {
            return false;
        }
        return kotlin.jvm.internal.k.a(sidecarDisplayFeature.getRect(), sidecarDisplayFeature2.getRect());
    }

    public static boolean b(List list, List list2) {
        if (list == list2) {
            return true;
        }
        if (list.size() == list2.size()) {
            int size = list.size();
            for (int i9 = 0; i9 < size; i9++) {
                if (a((SidecarDisplayFeature) list.get(i9), (SidecarDisplayFeature) list2.get(i9))) {
                }
            }
            return true;
        }
        return false;
    }

    public final C0432k c(SidecarWindowLayoutInfo sidecarWindowLayoutInfo, SidecarDeviceState sidecarDeviceState) {
        if (sidecarWindowLayoutInfo == null) {
            return new C0432k(o.f17859a);
        }
        SidecarDeviceState sidecarDeviceState2 = new SidecarDeviceState();
        AbstractC0674a.d(sidecarDeviceState2, AbstractC0674a.b(sidecarDeviceState));
        return new C0432k(d(AbstractC0674a.c(sidecarWindowLayoutInfo), sidecarDeviceState2));
    }

    public final ArrayList d(List list, SidecarDeviceState sidecarDeviceState) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0424c e9 = e((SidecarDisplayFeature) it.next(), sidecarDeviceState);
            if (e9 != null) {
                arrayList.add(e9);
            }
        }
        return arrayList;
    }

    public final C0424c e(SidecarDisplayFeature feature, SidecarDeviceState sidecarDeviceState) {
        C0423b c0423b;
        C0423b c0423b2;
        kotlin.jvm.internal.k.f(feature, "feature");
        Y1.a aVar = Y1.a.f7815a;
        int i9 = this.f11517a;
        h.e.m(i9, "verificationMode");
        SidecarDisplayFeature sidecarDisplayFeature = (SidecarDisplayFeature) new Y1.f(feature, i9, aVar).S("Type must be either TYPE_FOLD or TYPE_HINGE", C0675b.f11512a).S("Feature bounds must not be 0", C0676c.f11513a).S("TYPE_FOLD must have 0 area", C0677d.f11514a).S("Feature be pinned to either left or top", C0678e.f11515a).c();
        if (sidecarDisplayFeature == null) {
            return null;
        }
        int type = sidecarDisplayFeature.getType();
        if (type == 1) {
            c0423b = C0423b.f9365t;
        } else {
            if (type != 2) {
                return null;
            }
            c0423b = C0423b.f9366u;
        }
        int b9 = AbstractC0674a.b(sidecarDeviceState);
        if (b9 == 0 || b9 == 1) {
            return null;
        }
        if (b9 != 2) {
            c0423b2 = C0423b.f9363e;
            if (b9 != 3 && b9 == 4) {
                return null;
            }
        } else {
            c0423b2 = C0423b.f9364f;
        }
        Rect rect = feature.getRect();
        kotlin.jvm.internal.k.e(rect, "feature.rect");
        return new C0424c(new Y1.b(rect), c0423b, c0423b2);
    }
}
