package com.google.firebase.components;

import com.google.firebase.events.Event;
import com.google.firebase.inject.Provider;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f8051S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f8052T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Object f8053U;

    public /* synthetic */ e(int i5, Object obj, Object obj2) {
        this.f8051S = i5;
        this.f8053U = obj;
        this.f8052T = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8051S) {
            case 0:
                ((OptionalProvider) this.f8053U).set((Provider) this.f8052T);
                break;
            case 1:
                ((LazySet) this.f8053U).add((Provider) this.f8052T);
                break;
            default:
                EventBus.lambda$publish$0((Map.Entry) this.f8053U, (Event) this.f8052T);
                break;
        }
    }
}
