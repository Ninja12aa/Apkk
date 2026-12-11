package com.google.mlkit.common.internal;

import J3.b;
import J3.c;
import K3.d;
import K3.h;
import K3.i;
import K3.k;
import L3.a;
import W2.g;
import X2.AbstractC0274k3;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import java.util.List;

/* loaded from: classes.dex */
public class CommonComponentRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        Component component = k.f2292b;
        Component build = Component.builder(a.class).add(Dependency.required((Class<?>) h.class)).factory(new H3.a(0)).build();
        Component build2 = Component.builder(i.class).factory(new H3.a(1)).build();
        Component build3 = Component.builder(c.class).add(Dependency.setOf((Class<?>) b.class)).factory(new H3.a(2)).build();
        Component build4 = Component.builder(d.class).add(Dependency.requiredProvider((Class<?>) i.class)).factory(new H3.a(3)).build();
        Component build5 = Component.builder(K3.a.class).factory(new H3.a(4)).build();
        Component build6 = Component.builder(K3.b.class).add(Dependency.required((Class<?>) K3.a.class)).factory(new H3.a(5)).build();
        Component build7 = Component.builder(I3.a.class).add(Dependency.required((Class<?>) h.class)).factory(new H3.a(6)).build();
        Component build8 = Component.intoSetBuilder(b.class).add(Dependency.requiredProvider((Class<?>) I3.a.class)).factory(new H3.a(7)).build();
        W2.b bVar = W2.d.f3577T;
        Object[] objArr = {component, build, build2, build3, build4, build5, build6, build7, build8};
        AbstractC0274k3.a(9, objArr);
        return new g(9, objArr);
    }
}
