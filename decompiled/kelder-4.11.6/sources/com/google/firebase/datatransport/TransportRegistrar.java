package com.google.firebase.datatransport;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import com.google.firebase.components.Qualified;
import com.google.firebase.concurrent.h;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import j2.InterfaceC1471g;
import java.util.Arrays;
import java.util.List;
import k2.C1487a;
import m2.q;

@Keep
/* loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ InterfaceC1471g lambda$getComponents$0(ComponentContainer componentContainer) {
        q.b((Context) componentContainer.get(Context.class));
        return q.a().c(C1487a.f10482f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ InterfaceC1471g lambda$getComponents$1(ComponentContainer componentContainer) {
        q.b((Context) componentContainer.get(Context.class));
        return q.a().c(C1487a.f10482f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ InterfaceC1471g lambda$getComponents$2(ComponentContainer componentContainer) {
        q.b((Context) componentContainer.get(Context.class));
        return q.a().c(C1487a.f10481e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<Component<?>> getComponents() {
        return Arrays.asList(Component.builder(InterfaceC1471g.class).name(LIBRARY_NAME).add(Dependency.required((Class<?>) Context.class)).factory(new h(9)).build(), Component.builder(Qualified.qualified(LegacyTransportBackend.class, InterfaceC1471g.class)).add(Dependency.required((Class<?>) Context.class)).factory(new h(10)).build(), Component.builder(Qualified.qualified(TransportBackend.class, InterfaceC1471g.class)).add(Dependency.required((Class<?>) Context.class)).factory(new h(11)).build(), LibraryVersionComponent.create(LIBRARY_NAME, "19.0.0"));
    }
}
