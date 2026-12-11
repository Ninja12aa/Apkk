package com.google.firebase.platforminfo;

import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import com.google.firebase.tracing.ComponentMonitor;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements ComponentFactory {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8209a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f8210b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8211c;

    public /* synthetic */ a(String str, Object obj, int i5) {
        this.f8209a = i5;
        this.f8210b = str;
        this.f8211c = obj;
    }

    @Override // com.google.firebase.components.ComponentFactory
    public final Object create(ComponentContainer componentContainer) {
        LibraryVersion lambda$fromContext$0;
        Object lambda$processRegistrar$0;
        switch (this.f8209a) {
            case 0:
                lambda$fromContext$0 = LibraryVersionComponent.lambda$fromContext$0(this.f8210b, (LibraryVersionComponent.VersionExtractor) this.f8211c, componentContainer);
                return lambda$fromContext$0;
            default:
                lambda$processRegistrar$0 = ComponentMonitor.lambda$processRegistrar$0(this.f8210b, (Component) this.f8211c, componentContainer);
                return lambda$processRegistrar$0;
        }
    }
}
