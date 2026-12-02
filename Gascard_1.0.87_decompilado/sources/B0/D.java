package B0;

import android.os.Bundle;
import androidx.lifecycle.EnumC0716n;
import androidx.lifecycle.EnumC0717o;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class D implements M0.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f393a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H f394b;

    public /* synthetic */ D(H h6, int i6) {
        this.f393a = i6;
        this.f394b = h6;
    }

    @Override // M0.d
    public final Bundle a() {
        H h6;
        switch (this.f393a) {
            case 0:
                break;
            default:
                Bundle bundle = new Bundle();
                e.j jVar = this.f394b.f7221a0;
                jVar.getClass();
                LinkedHashMap linkedHashMap = jVar.f7205b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(linkedHashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(linkedHashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(jVar.f7207d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(jVar.f7210g));
                return bundle;
        }
        do {
            h6 = this.f394b;
        } while (H.k(h6.j(), EnumC0717o.CREATED));
        h6.f405m0.e(EnumC0716n.ON_STOP);
        return new Bundle();
    }
}
