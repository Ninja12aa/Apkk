package com.google.firebase.heartbeatinfo;

import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8135a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DefaultHeartBeatController f8136b;

    public /* synthetic */ b(DefaultHeartBeatController defaultHeartBeatController, int i5) {
        this.f8135a = i5;
        this.f8136b = defaultHeartBeatController;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String lambda$getHeartBeatsHeader$1;
        Void lambda$registerHeartBeat$0;
        switch (this.f8135a) {
            case 0:
                lambda$getHeartBeatsHeader$1 = this.f8136b.lambda$getHeartBeatsHeader$1();
                return lambda$getHeartBeatsHeader$1;
            default:
                lambda$registerHeartBeat$0 = this.f8136b.lambda$registerHeartBeat$0();
                return lambda$registerHeartBeat$0;
        }
    }
}
