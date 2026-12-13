package G0;

import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import v0.C1372o;
import x4.AbstractC1451L;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    public final C1372o f2351a;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC1451L f2352b;

    /* renamed from: c, reason: collision with root package name */
    public final long f2353c;

    /* renamed from: d, reason: collision with root package name */
    public final List f2354d;

    /* renamed from: e, reason: collision with root package name */
    public final j f2355e;

    public m(C1372o c1372o, AbstractC1451L abstractC1451L, s sVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        AbstractC1506a.c(!abstractC1451L.isEmpty());
        this.f2351a = c1372o;
        this.f2352b = AbstractC1451L.D(abstractC1451L);
        this.f2354d = arrayList == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(arrayList);
        this.f2355e = sVar.a(this);
        String str = AbstractC1527v.f17731a;
        this.f2353c = AbstractC1527v.U(sVar.f2371c, 1000000L, sVar.f2370b, RoundingMode.DOWN);
    }

    public abstract String a();

    public abstract F0.k d();

    public abstract j f();
}
