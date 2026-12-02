package W4;

import M2.o;
import android.app.Activity;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.lifecycle.AbstractC0718p;
import g5.InterfaceC1020n;
import g5.InterfaceC1021o;
import g5.InterfaceC1022p;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.embedding.engine.plugins.lifecycle.HiddenLifecycleReference;
import io.flutter.plugins.googlemaps.C1081j;
import java.util.HashSet;
import java.util.Iterator;
import q2.C1567k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d implements ActivityPluginBinding {

    /* renamed from: a, reason: collision with root package name */
    public final Activity f4950a;

    /* renamed from: b, reason: collision with root package name */
    public final HiddenLifecycleReference f4951b;

    /* renamed from: c, reason: collision with root package name */
    public final HashSet f4952c = new HashSet();

    /* renamed from: d, reason: collision with root package name */
    public final HashSet f4953d = new HashSet();

    /* renamed from: e, reason: collision with root package name */
    public final HashSet f4954e = new HashSet();

    /* renamed from: f, reason: collision with root package name */
    public final HashSet f4955f = new HashSet();

    /* renamed from: g, reason: collision with root package name */
    public final HashSet f4956g;

    public d(Activity activity, AbstractC0718p abstractC0718p) {
        new HashSet();
        this.f4956g = new HashSet();
        this.f4950a = activity;
        this.f4951b = new HiddenLifecycleReference(abstractC0718p);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding
    public final HiddenLifecycleReference a() {
        return this.f4951b;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding
    public final void b(InterfaceC1020n interfaceC1020n) {
        this.f4953d.remove(interfaceC1020n);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding
    public final void c(InterfaceC1021o interfaceC1021o) {
        this.f4954e.add(interfaceC1021o);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding
    public final void d(InterfaceC1022p interfaceC1022p) {
        this.f4952c.remove(interfaceC1022p);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding
    public final void e(InterfaceC1020n interfaceC1020n) {
        this.f4953d.add(interfaceC1020n);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding
    public final Activity f() {
        return this.f4950a;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding
    public final void g(InterfaceC1022p interfaceC1022p) {
        this.f4952c.add(interfaceC1022p);
    }

    public final void h(Bundle bundle) {
        Iterator it = this.f4956g.iterator();
        while (it.hasNext()) {
            C1081j c1081j = (C1081j) it.next();
            if (!c1081j.f8184g0) {
                L4.a aVar = c1081j.f8175X.f4425H;
                C1567k c1567k = (C1567k) aVar.f1918b;
                if (c1567k != null) {
                    try {
                        Bundle bundle2 = new Bundle();
                        V2.d.b(bundle, bundle2);
                        V2.h hVar = (V2.h) c1567k.f12439M;
                        Parcel o6 = hVar.o();
                        o.c(o6, bundle2);
                        Parcel n6 = hVar.n(o6, 7);
                        if (n6.readInt() != 0) {
                            bundle2.readFromParcel(n6);
                        }
                        n6.recycle();
                        V2.d.b(bundle2, bundle);
                    } catch (RemoteException e5) {
                        throw new RuntimeException(e5);
                    }
                } else {
                    Bundle bundle3 = (Bundle) aVar.f1919c;
                    if (bundle3 != null) {
                        bundle.putAll(bundle3);
                    }
                }
            }
        }
    }
}
