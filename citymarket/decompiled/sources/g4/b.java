package g4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import k3.w;
import u3.g0;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public final w f28109a;

    /* renamed from: b, reason: collision with root package name */
    public final String f28110b;

    /* renamed from: c, reason: collision with root package name */
    public final List f28111c;

    protected b(w wVar, String str) {
        List arrayList;
        this.f28109a = wVar;
        k3.m W0 = wVar.W0();
        if (W0 != null) {
            this.f28110b = W0.k("@service" + str);
            String k10 = W0.k("@service" + str + "Inputs");
            arrayList = g0.f34473r.i(k10) ? Arrays.asList(g0.f34473r.I(k10, ",")) : new ArrayList();
        } else {
            this.f28110b = null;
            arrayList = new ArrayList();
        }
        this.f28111c = arrayList;
    }
}
