package io.sentry;

import B.AbstractC0025m0;
import io.sentry.SentryBaseEvent;
import io.sentry.protocol.User;
import io.sentry.util.AutoClosableReentrantLock;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class Session implements T {

    /* renamed from: H, reason: collision with root package name */
    public final Date f8709H;

    /* renamed from: L, reason: collision with root package name */
    public Date f8710L;

    /* renamed from: M, reason: collision with root package name */
    public final AtomicInteger f8711M;

    /* renamed from: Q, reason: collision with root package name */
    public final String f8712Q;

    /* renamed from: X, reason: collision with root package name */
    public final String f8713X;

    /* renamed from: Y, reason: collision with root package name */
    public Boolean f8714Y;

    /* renamed from: Z, reason: collision with root package name */
    public State f8715Z;

    /* renamed from: a0, reason: collision with root package name */
    public Long f8716a0;

    /* renamed from: b0, reason: collision with root package name */
    public Double f8717b0;

    /* renamed from: c0, reason: collision with root package name */
    public final String f8718c0;

    /* renamed from: d0, reason: collision with root package name */
    public String f8719d0;

    /* renamed from: e0, reason: collision with root package name */
    public final String f8720e0;

    /* renamed from: f0, reason: collision with root package name */
    public final String f8721f0;

    /* renamed from: g0, reason: collision with root package name */
    public String f8722g0;
    public boolean h0;

    /* renamed from: i0, reason: collision with root package name */
    public final AutoClosableReentrantLock f8723i0 = new Object();

    /* renamed from: j0, reason: collision with root package name */
    public ConcurrentHashMap f8724j0;

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public enum State {
        Ok,
        Exited,
        Crashed,
        Abnormal,
        Unhandled
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    public Session(State state, Date date, Date date2, int i6, String str, String str2, Boolean bool, Long l4, Double d6, String str3, String str4, String str5, String str6, String str7) {
        this.f8715Z = state;
        this.f8709H = date;
        this.f8710L = date2;
        this.f8711M = new AtomicInteger(i6);
        this.f8712Q = str;
        this.f8713X = str2;
        this.f8714Y = bool;
        this.f8716a0 = l4;
        this.f8717b0 = d6;
        this.f8718c0 = str3;
        this.f8719d0 = str4;
        this.f8720e0 = str5;
        this.f8721f0 = str6;
        this.f8722g0 = str7;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Session clone() {
        Session session = new Session(this.f8715Z, this.f8709H, this.f8710L, this.f8711M.get(), this.f8712Q, this.f8713X, this.f8714Y, this.f8716a0, this.f8717b0, this.f8718c0, this.f8719d0, this.f8720e0, this.f8721f0, this.f8722g0);
        session.h0 = this.h0;
        return session;
    }

    public final void b(Date date) {
        State state;
        AutoClosableReentrantLock autoClosableReentrantLock = this.f8723i0;
        autoClosableReentrantLock.a();
        try {
            this.f8714Y = null;
            if (this.f8715Z == State.Ok) {
                if (this.h0) {
                    state = State.Unhandled;
                } else {
                    state = State.Exited;
                }
                this.f8715Z = state;
            }
            if (date != null) {
                this.f8710L = date;
            } else {
                this.f8710L = new Date();
            }
            if (this.f8710L != null) {
                this.f8717b0 = Double.valueOf(Math.abs(r6.getTime() - this.f8709H.getTime()) / 1000.0d);
                long time = this.f8710L.getTime();
                if (time < 0) {
                    time = Math.abs(time);
                }
                this.f8716a0 = Long.valueOf(time);
            }
            autoClosableReentrantLock.close();
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final boolean c(State state, String str, boolean z3, String str2) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f8723i0;
        autoClosableReentrantLock.a();
        boolean z4 = true;
        boolean z6 = false;
        if (state != null) {
            try {
                this.f8715Z = state;
                if (state != State.Ok) {
                    this.h0 = false;
                }
                z6 = true;
            } catch (Throwable th) {
                try {
                    autoClosableReentrantLock.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (str != null) {
            this.f8719d0 = str;
            z6 = true;
        }
        if (z3) {
            this.f8711M.addAndGet(1);
            z6 = true;
        }
        if (str2 != null) {
            this.f8722g0 = str2;
        } else {
            z4 = z6;
        }
        if (z4) {
            this.f8714Y = null;
            Date date = new Date();
            this.f8710L = date;
            long time = date.getTime();
            if (time < 0) {
                time = Math.abs(time);
            }
            this.f8716a0 = Long.valueOf(time);
        }
        autoClosableReentrantLock.close();
        return z4;
    }

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        String str = this.f8713X;
        if (str != null) {
            objectWriter.H("sid").q(str);
        }
        String str2 = this.f8712Q;
        if (str2 != null) {
            objectWriter.H("did").q(str2);
        }
        if (this.f8714Y != null) {
            objectWriter.H("init").A(this.f8714Y);
        }
        objectWriter.H("started").v(iLogger, this.f8709H);
        objectWriter.H("status").v(iLogger, this.f8715Z.name().toLowerCase(Locale.ROOT));
        if (this.f8716a0 != null) {
            objectWriter.H("seq").k(this.f8716a0);
        }
        objectWriter.H("errors").h(this.f8711M.intValue());
        if (this.f8717b0 != null) {
            objectWriter.H("duration").k(this.f8717b0);
        }
        if (this.f8710L != null) {
            objectWriter.H("timestamp").v(iLogger, this.f8710L);
        }
        if (this.f8722g0 != null) {
            objectWriter.H("abnormal_mechanism").v(iLogger, this.f8722g0);
        }
        if (this.h0) {
            objectWriter.H("non_terminating_unhandled_error").I(this.h0);
        }
        objectWriter.H("attrs");
        objectWriter.d();
        objectWriter.H("release").v(iLogger, this.f8721f0);
        String str3 = this.f8720e0;
        if (str3 != null) {
            objectWriter.H(SentryBaseEvent.JsonKeys.ENVIRONMENT).v(iLogger, str3);
        }
        String str4 = this.f8718c0;
        if (str4 != null) {
            objectWriter.H(User.JsonKeys.IP_ADDRESS).v(iLogger, str4);
        }
        if (this.f8719d0 != null) {
            objectWriter.H("user_agent").v(iLogger, this.f8719d0);
        }
        objectWriter.f();
        ConcurrentHashMap concurrentHashMap = this.f8724j0;
        if (concurrentHashMap != null) {
            for (K k6 : concurrentHashMap.keySet()) {
                AbstractC0025m0.z(this.f8724j0, k6, objectWriter, k6, iLogger);
            }
        }
        objectWriter.f();
    }
}
