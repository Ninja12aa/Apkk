package com.google.firebase.database;

import Q4.i;
import S0.f0;
import Y4.InterfaceC0323a;
import Z4.a;
import Z4.b;
import Z4.h;
import androidx.annotation.Keep;
import b5.j;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

@Keep
/* loaded from: classes.dex */
public class DatabaseRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-rtdb";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ j lambda$getComponents$0(b bVar) {
        return new j((i) bVar.a(i.class), bVar.h(InterfaceC0323a.class), bVar.h(W4.b.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<a> getComponents() {
        D6.i b9 = a.b(j.class);
        b9.f1555c = LIBRARY_NAME;
        b9.d(h.b(i.class));
        b9.d(new h(0, 2, InterfaceC0323a.class));
        b9.d(new h(0, 2, W4.b.class));
        b9.f1556d = new f0(16);
        return Arrays.asList(b9.e(), P7.i.f(LIBRARY_NAME, "21.0.0"));
    }
}
