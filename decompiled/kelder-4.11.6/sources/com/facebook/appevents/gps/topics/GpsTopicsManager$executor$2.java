package com.facebook.appevents.gps.topics;

import R4.a;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.m;

/* loaded from: classes.dex */
public final class GpsTopicsManager$executor$2 extends m implements a {
    public static final GpsTopicsManager$executor$2 INSTANCE = new GpsTopicsManager$executor$2();

    public GpsTopicsManager$executor$2() {
        super(0);
    }

    @Override // R4.a
    public final ExecutorService invoke() {
        return Executors.newCachedThreadPool();
    }
}
