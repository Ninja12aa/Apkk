package com.huawei.hms.scankit.p;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: ParticleAnimators.java */
/* loaded from: classes5.dex */
public class x5 implements f4 {
    private List<f4> a = new ArrayList();

    @Override // com.huawei.hms.scankit.p.f4
    public void a(w5 w5Var, long j) {
        Iterator<f4> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(w5Var, j);
        }
    }

    public void a(f4 f4Var) {
        if (this.a == null) {
            this.a = new ArrayList();
        }
        this.a.add(f4Var);
    }
}
