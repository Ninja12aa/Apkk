package com.google.firebase.ktx;

import P7.i;
import Z4.a;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import r2.AbstractC1198l;

@Keep
/* loaded from: classes.dex */
public final class FirebaseCommonLegacyRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<a> getComponents() {
        return AbstractC1198l.m(i.f("fire-core-ktx", "21.0.0"));
    }
}
