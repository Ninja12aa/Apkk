package com.google.firebase.datatransport;

import B.l;
import E.z;
import U4.j;
import V4.a;
import W7.f;
import X4.r;
import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import p261q7.b;
import p261q7.i;
import p261q7.s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ j lambda$getComponents$0(b bVar) {
        r.b((Context) bVar.get(Context.class));
        return r.a().c(a.f8502f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ j lambda$getComponents$1(b bVar) {
        r.b((Context) bVar.get(Context.class));
        return r.a().c(a.f8502f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ j lambda$getComponents$2(b bVar) {
        r.b((Context) bVar.get(Context.class));
        return r.a().c(a.f8501e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @NonNull
    public List<p261q7.a<?>> getComponents() {
        q7.a.b bVarA = p261q7.a.a(j.class);
        bVarA.f35212a = LIBRARY_NAME;
        bVarA.a(i.e(Context.class));
        bVarA.f35217f = new z(2);
        p261q7.a aVarB = bVarA.b();
        q7.a.b bVarB = p261q7.a.b(new s(E7.a.class, j.class));
        bVarB.a(i.e(Context.class));
        bVarB.f35217f = new Dc.a(3);
        p261q7.a aVarB2 = bVarB.b();
        q7.a.b bVarB2 = p261q7.a.b(new s(E7.b.class, j.class));
        bVarB2.a(i.e(Context.class));
        bVarB2.f35217f = new l(4);
        return Arrays.asList(aVarB, aVarB2, bVarB2.b(), f.a(LIBRARY_NAME, "21.0.0"));
    }
}
