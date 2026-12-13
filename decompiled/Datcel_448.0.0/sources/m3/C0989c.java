package m3;

import android.os.Bundle;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.internal.D;
import java.util.Arrays;
import java.util.Set;

/* renamed from: m3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0989c implements e {

    /* renamed from: b, reason: collision with root package name */
    public static final C0989c f14250b = new C0989c(new Bundle());

    /* renamed from: a, reason: collision with root package name */
    public final Bundle f14251a;

    public /* synthetic */ C0989c(Bundle bundle) {
        this.f14251a = bundle;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0989c)) {
            return false;
        }
        Bundle bundle = ((C0989c) obj).f14251a;
        Bundle bundle2 = this.f14251a;
        if (bundle2 == null || bundle == null) {
            return bundle2 == bundle;
        }
        if (bundle2.size() == bundle.size()) {
            Set<String> keySet = bundle2.keySet();
            if (keySet.containsAll(bundle.keySet())) {
                for (String str : keySet) {
                    if (!D.j(bundle2.get(str), bundle.get(str))) {
                    }
                }
            }
        }
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f14251a});
    }
}
