package com.google.android.gms.internal.measurement;

import java.util.concurrent.Callable;

/* renamed from: com.google.android.gms.internal.measurement.u3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class CallableC0968u3 implements Callable {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ CallableC0968u3 f7591b = new CallableC0968u3(0);

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ CallableC0968u3 f7592c = new CallableC0968u3(1);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7593a;

    public /* synthetic */ CallableC0968u3(int i5) {
        this.f7593a = i5;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f7593a) {
            case 0:
                P5 p52 = new P5("internal.platform", 4);
                p52.f7057T.put("getVersion", new P5("getVersion", 3));
                return p52;
            default:
                return null;
        }
    }
}
