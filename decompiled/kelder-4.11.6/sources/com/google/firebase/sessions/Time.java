package com.google.firebase.sessions;

import W2.u;
import X2.R3;
import b5.C0704a;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import q5.k;
import q5.p;

/* loaded from: classes.dex */
public final class Time {
    public static final Companion Companion = new Companion(null);
    private final long ms;
    private final long seconds;
    private final long us;

    public static final class Companion {
        private Companion() {
        }

        public final m5.a serializer() {
            return Time$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(f fVar) {
            this();
        }
    }

    public /* synthetic */ Time(int i5, long j, long j6, long j7, p pVar) {
        if (1 != (i5 & 1)) {
            k.d(i5, 1, Time$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.ms = j;
        this.us = (i5 & 2) == 0 ? 1000 * j : j6;
        if ((i5 & 4) == 0) {
            this.seconds = j / 1000;
        } else {
            this.seconds = j7;
        }
    }

    public static /* synthetic */ Time copy$default(Time time, long j, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            j = time.ms;
        }
        return time.copy(j);
    }

    public static final /* synthetic */ void write$Self$com_google_firebase_firebase_sessions(Time time, p5.a aVar, o5.d dVar) {
        Y0.b bVar = (Y0.b) aVar;
        bVar.m(dVar, 0, time.ms);
        if (bVar.k(dVar) || time.us != time.ms * 1000) {
            bVar.m(dVar, 1, time.us);
        }
        if (!bVar.k(dVar) && time.seconds == time.ms / 1000) {
            return;
        }
        bVar.m(dVar, 2, time.seconds);
    }

    public final long component1() {
        return this.ms;
    }

    public final Time copy(long j) {
        return new Time(j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Time) && this.ms == ((Time) obj).ms;
    }

    public final long getMs() {
        return this.ms;
    }

    public final long getSeconds() {
        return this.seconds;
    }

    public final long getUs() {
        return this.us;
    }

    public int hashCode() {
        return Long.hashCode(this.ms);
    }

    /* renamed from: minus-5sfh64U, reason: not valid java name */
    public final long m7minus5sfh64U(Time time) {
        l.f(time, "time");
        u uVar = C0704a.f6386T;
        return R3.c(this.ms - time.ms, b5.c.f6392U);
    }

    public String toString() {
        return "Time(ms=" + this.ms + ')';
    }

    public Time(long j) {
        this.ms = j;
        long j6 = 1000;
        this.us = j * j6;
        this.seconds = j / j6;
    }
}
