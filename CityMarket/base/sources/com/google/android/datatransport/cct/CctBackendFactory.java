package com.google.android.datatransport.cct;

import V4.b;
import Y4.c;
import Y4.f;
import Y4.k;
import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class CctBackendFactory implements c {
    @Override // Y4.c
    public k create(f fVar) {
        return new b(fVar.a(), fVar.d(), fVar.c());
    }
}
