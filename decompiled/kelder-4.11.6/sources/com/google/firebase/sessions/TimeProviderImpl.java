package com.google.firebase.sessions;

import W2.u;
import X2.R3;
import android.os.SystemClock;
import b5.C0704a;

/* loaded from: classes.dex */
public final class TimeProviderImpl implements TimeProvider {
    public static final TimeProviderImpl INSTANCE = new TimeProviderImpl();

    private TimeProviderImpl() {
    }

    @Override // com.google.firebase.sessions.TimeProvider
    public Time currentTime() {
        return new Time(System.currentTimeMillis());
    }

    @Override // com.google.firebase.sessions.TimeProvider
    /* renamed from: elapsedRealtime-UwyO8pc */
    public long mo8elapsedRealtimeUwyO8pc() {
        u uVar = C0704a.f6386T;
        return R3.c(SystemClock.elapsedRealtime(), b5.c.f6392U);
    }
}
