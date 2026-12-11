package com.google.mlkit.vision.common.internal;

import N3.c;
import N3.d;
import N3.g;
import X2.Q4;
import X2.S4;
import X2.U4;
import android.support.v4.media.session.a;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import java.util.List;

/* loaded from: classes.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        Object[] objArr = {Component.builder(d.class).add(Dependency.setOf((Class<?>) c.class)).factory(g.f2765a).build()};
        for (int i5 = 0; i5 < 1; i5++) {
            Q4 q42 = S4.f3727T;
            if (objArr[i5] == null) {
                throw new NullPointerException(a.l(i5, "at index "));
            }
        }
        Q4 q43 = S4.f3727T;
        return new U4(1, objArr);
    }
}
