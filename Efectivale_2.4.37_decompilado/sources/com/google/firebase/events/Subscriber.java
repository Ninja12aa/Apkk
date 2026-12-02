package com.google.firebase.events;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public interface Subscriber {
    void a(Class cls, EventHandler eventHandler);

    void b(Class cls, Executor executor, EventHandler eventHandler);
}
