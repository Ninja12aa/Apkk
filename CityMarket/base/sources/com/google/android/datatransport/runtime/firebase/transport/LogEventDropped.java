package com.google.android.datatransport.runtime.firebase.transport;

import J7.b;

/* JADX INFO: loaded from: classes.dex */
public final class LogEventDropped {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f17085c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f17086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Reason f17087b;

    public enum Reason implements b {
        REASON_UNKNOWN(0),
        MESSAGE_TOO_OLD(1),
        CACHE_FULL(2),
        PAYLOAD_TOO_BIG(3),
        MAX_RETRIES_REACHED(4),
        INVALID_PAYLOD(5),
        SERVER_ERROR(6);

        private final int number_;

        Reason(int i10) {
            this.number_ = i10;
        }

        @Override // J7.b
        public int getNumber() {
            return this.number_;
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f17088a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Reason f17089b = Reason.REASON_UNKNOWN;
    }

    static {
        a aVar = new a();
        new LogEventDropped(aVar.f17088a, aVar.f17089b);
    }

    public LogEventDropped(long j10, Reason reason) {
        this.f17086a = j10;
        this.f17087b = reason;
    }
}
