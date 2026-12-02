package io.sentry;

import io.sentry.SentryBaseEvent;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class X0 implements T {

    /* renamed from: H, reason: collision with root package name */
    public final String f8792H;

    /* renamed from: L, reason: collision with root package name */
    public final Integer f8793L;

    /* renamed from: M, reason: collision with root package name */
    public final String f8794M;

    /* renamed from: Q, reason: collision with root package name */
    public final String f8795Q;

    /* renamed from: X, reason: collision with root package name */
    public final e1 f8796X;

    /* renamed from: Y, reason: collision with root package name */
    public final int f8797Y;

    /* renamed from: Z, reason: collision with root package name */
    public final Callable f8798Z;

    /* renamed from: a0, reason: collision with root package name */
    public final String f8799a0;

    /* renamed from: b0, reason: collision with root package name */
    public final Callable f8800b0;

    /* renamed from: c0, reason: collision with root package name */
    public HashMap f8801c0;

    public X0(e1 e1Var, int i6, Callable callable, String str, String str2, String str3, String str4, Integer num, Callable callable2) {
        io.sentry.util.a.s("type is required", e1Var);
        this.f8796X = e1Var;
        this.f8792H = str;
        this.f8797Y = i6;
        this.f8794M = str2;
        this.f8798Z = callable;
        this.f8799a0 = str3;
        this.f8795Q = str4;
        this.f8793L = num;
        this.f8800b0 = callable2;
    }

    public final int a() {
        Callable callable = this.f8798Z;
        if (callable != null) {
            try {
                return ((Integer) callable.call()).intValue();
            } catch (Throwable unused) {
                return -1;
            }
        }
        return this.f8797Y;
    }

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        String str = this.f8792H;
        if (str != null) {
            objectWriter.H("content_type").q(str);
        }
        String str2 = this.f8794M;
        if (str2 != null) {
            objectWriter.H("filename").q(str2);
        }
        objectWriter.H("type").v(iLogger, this.f8796X);
        String str3 = this.f8799a0;
        if (str3 != null) {
            objectWriter.H("attachment_type").q(str3);
        }
        String str4 = this.f8795Q;
        if (str4 != null) {
            objectWriter.H(SentryBaseEvent.JsonKeys.PLATFORM).q(str4);
        }
        Integer num = this.f8793L;
        if (num != null) {
            objectWriter.H("item_count").k(num);
        }
        objectWriter.H("length").h(a());
        Integer num2 = null;
        Callable callable = this.f8800b0;
        if (callable != null) {
            try {
                num2 = (Integer) callable.call();
            } catch (Throwable unused) {
            }
        }
        if (num2 != null) {
            objectWriter.H("meta_length").k(num2);
        }
        HashMap hashMap = this.f8801c0;
        if (hashMap != null) {
            for (String str5 : hashMap.keySet()) {
                Object obj = this.f8801c0.get(str5);
                objectWriter.H(str5);
                objectWriter.v(iLogger, obj);
            }
        }
        objectWriter.f();
    }

    public X0(e1 e1Var, Callable callable, String str, String str2, String str3, String str4, Integer num) {
        this(e1Var, -1, callable, str, str2, str3, str4, num, null);
    }

    public X0(e1 e1Var, Callable callable, String str, String str2, String str3) {
        this(e1Var, callable, str, str2, str3, null, null);
    }
}
