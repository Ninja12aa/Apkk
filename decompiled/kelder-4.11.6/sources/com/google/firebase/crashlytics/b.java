package com.google.firebase.crashlytics;

import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.Qualified;
import com.google.firebase.perf.FirebasePerfEarly;
import com.google.firebase.perf.FirebasePerfRegistrar;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements ComponentFactory {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8089a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8090b;

    public /* synthetic */ b(int i5, Object obj) {
        this.f8089a = i5;
        this.f8090b = obj;
    }

    @Override // com.google.firebase.components.ComponentFactory
    public final Object create(ComponentContainer componentContainer) {
        FirebaseCrashlytics buildCrashlytics;
        FirebasePerfEarly lambda$getComponents$0;
        switch (this.f8089a) {
            case 0:
                buildCrashlytics = ((CrashlyticsRegistrar) this.f8090b).buildCrashlytics(componentContainer);
                return buildCrashlytics;
            default:
                lambda$getComponents$0 = FirebasePerfRegistrar.lambda$getComponents$0((Qualified) this.f8090b, componentContainer);
                return lambda$getComponents$0;
        }
    }
}
