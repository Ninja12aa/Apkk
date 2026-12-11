package com.google.firebase.remoteconfig.internal.rollouts;

import com.google.firebase.remoteconfig.interop.rollouts.RolloutsState;
import com.google.firebase.remoteconfig.interop.rollouts.RolloutsStateSubscriber;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f8227S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ RolloutsStateSubscriber f8228T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ RolloutsState f8229U;

    public /* synthetic */ a(RolloutsStateSubscriber rolloutsStateSubscriber, RolloutsState rolloutsState, int i5) {
        this.f8227S = i5;
        this.f8228T = rolloutsStateSubscriber;
        this.f8229U = rolloutsState;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8227S) {
            case 0:
                this.f8228T.onRolloutsStateChanged(this.f8229U);
                break;
            default:
                this.f8228T.onRolloutsStateChanged(this.f8229U);
                break;
        }
    }
}
