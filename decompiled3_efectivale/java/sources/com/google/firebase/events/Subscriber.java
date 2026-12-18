package com.google.firebase.events;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public interface Subscriber {
    void a(Class cls, EventHandler eventHandler);

    void b(Class cls, Executor executor, EventHandler eventHandler);
}
