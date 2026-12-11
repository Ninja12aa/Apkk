package com.google.mlkit.vision.text.internal;

import H3.a;
import K3.d;
import K3.h;
import Q3.i;
import Y2.AbstractC0535t;
import Y2.r;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import java.util.List;

/* loaded from: classes.dex */
public class TextRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        Object[] objArr = {Component.builder(i.class).add(Dependency.required((Class<?>) h.class)).factory(new a(9)).build(), Component.builder(Q3.h.class).add(Dependency.required((Class<?>) i.class)).add(Dependency.required((Class<?>) d.class)).factory(new a(10)).build()};
        for (int i5 = 0; i5 < 2; i5++) {
            r rVar = AbstractC0535t.f4884T;
            if (objArr[i5] == null) {
                throw new NullPointerException(android.support.v4.media.session.a.l(i5, "at index "));
            }
        }
        return AbstractC0535t.j(2, objArr);
    }
}
