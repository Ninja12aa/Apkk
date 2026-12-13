package f;

import android.os.Bundle;
import androidx.lifecycle.EnumC0402m;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import l0.AbstractActivityC0918A;

/* loaded from: classes.dex */
public final /* synthetic */ class g implements O1.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11850a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractActivityC0918A f11851b;

    public /* synthetic */ g(AbstractActivityC0918A abstractActivityC0918A, int i9) {
        this.f11850a = i9;
        this.f11851b = abstractActivityC0918A;
    }

    @Override // O1.d
    public final Bundle a() {
        switch (this.f11850a) {
            case 0:
                Bundle bundle = new Bundle();
                k kVar = this.f11851b.f11878u;
                kVar.getClass();
                LinkedHashMap linkedHashMap = kVar.f11860b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(linkedHashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(linkedHashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(kVar.f11862d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(kVar.f11865g));
                return bundle;
            default:
                AbstractActivityC0918A abstractActivityC0918A = this.f11851b;
                while (AbstractActivityC0918A.q(abstractActivityC0918A.p())) {
                }
                abstractActivityC0918A.f13733G.e(EnumC0402m.ON_STOP);
                return new Bundle();
        }
    }
}
