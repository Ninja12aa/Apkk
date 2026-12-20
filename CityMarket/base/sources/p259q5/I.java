package p259q5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p243p5.a;
import p275r5.A;
import p275r5.C3236e;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class I extends M {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f34940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ N f34941c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(N n10, ArrayList arrayList) {
        super(n10, null);
        Objects.requireNonNull(n10);
        this.f34941c = n10;
        this.f34940b = arrayList;
    }

    @Override // p259q5.M
    public final void a() {
        Set setEmptySet;
        N n10 = this.f34941c;
        X x10 = n10.f34954a;
        T t10 = x10.f35038r;
        C3236e c3236e = n10.f34971r;
        if (c3236e == null) {
            setEmptySet = Collections.emptySet();
        } else {
            HashSet hashSet = new HashSet(c3236e.f35554b);
            Map map = c3236e.f35556d;
            for (a aVar : map.keySet()) {
                if (!x10.f35031k.containsKey(aVar.f34405b)) {
                    hashSet.addAll(((A) map.get(aVar)).f35469a);
                }
            }
            setEmptySet = hashSet;
        }
        t10.f35008p = setEmptySet;
        ArrayList arrayList = this.f34940b;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((a.f) arrayList.get(i10)).o(n10.f34968o, x10.f35038r.f35008p);
        }
    }
}
