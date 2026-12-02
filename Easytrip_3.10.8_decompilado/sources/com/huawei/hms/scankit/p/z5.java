package com.huawei.hms.scankit.p;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: ParticleProperties.java */
/* loaded from: classes5.dex */
public class z5 implements g4 {
    private List<g4> a = new ArrayList();

    @Override // com.huawei.hms.scankit.p.g4
    public void a(w5 w5Var) {
        Iterator<g4> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(w5Var);
        }
    }

    public void a(g4 g4Var) {
        if (this.a == null) {
            this.a = new ArrayList();
        }
        this.a.add(g4Var);
    }
}
