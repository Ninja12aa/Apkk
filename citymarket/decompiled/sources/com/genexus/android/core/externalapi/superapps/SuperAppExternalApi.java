package com.genexus.android.core.externalapi.superapps;

import com.genexus.android.core.externalapi.h;
import java.util.List;
import o4.a;
import o9.o;
import x2.m;

/* loaded from: classes.dex */
public abstract class SuperAppExternalApi extends h implements a {
    public SuperAppExternalApi(m mVar) {
        super(mVar);
    }

    @Override // o4.a
    public List<String> restrictedMethods() {
        return o.h();
    }
}
