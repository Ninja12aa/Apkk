package be;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
class a2 implements a0 {

    /* renamed from: a, reason: collision with root package name */
    private List f5349a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private ae.k f5350b;

    public void a(ae.k kVar) {
        this.f5349a.add(kVar);
    }

    public void b(ae.k kVar) {
        if (kVar != null) {
            a(kVar);
        }
        this.f5350b = kVar;
    }
}
