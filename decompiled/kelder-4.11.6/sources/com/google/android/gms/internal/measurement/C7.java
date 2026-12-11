package com.google.android.gms.internal.measurement;

import java.util.UUID;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public abstract class C7 implements W7 {

    /* renamed from: S, reason: collision with root package name */
    public final E7 f6770S;

    /* renamed from: T, reason: collision with root package name */
    public final UUID f6771T;

    /* renamed from: U, reason: collision with root package name */
    public final String f6772U;

    /* renamed from: V, reason: collision with root package name */
    public final String f6773V;

    /* renamed from: W, reason: collision with root package name */
    public Thread f6774W;

    /* JADX WARN: Multi-variable type inference failed */
    public C7(String str, E7 e7, V7 v7) {
        str.getClass();
        this.f6773V = str;
        this.f6770S = e7;
        C7 c7 = (C7) e7;
        this.f6771T = c7.f6771T;
        this.f6772U = c7.f6772U;
        this.f6774W = Thread.currentThread();
    }

    public static String a(UUID uuid) {
        return "tk-trace-id: ".concat(String.valueOf(Long.toString(uuid.getLeastSignificantBits() >>> 1, 36)));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        V7 c6 = I7.c();
        W7 w7 = c6.f7165b;
        String str = this.f6773V;
        if (w7 == null) {
            throw new H7(AbstractC1781v.f(new StringBuilder(String.valueOf(str).length() + 101), "Tried to end [", str, "], but no trace was active. This is caused by mismatched or missing calls to beginSpan."));
        }
        if (this == w7) {
            I7.b(c6, ((C7) w7).f6770S);
            this.f6774W = null;
            return;
        }
        int length = String.valueOf(str).length();
        String str2 = ((C7) w7).f6773V;
        StringBuilder sb = new StringBuilder(length + 79 + String.valueOf(str2).length() + 1);
        sb.append("Tried to end span ");
        sb.append(str);
        sb.append(", but that span is not the current span. The current span is ");
        sb.append(str2);
        sb.append(".");
        throw new H7(sb.toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:99:0x0202, code lost:
    
        if (r4.g(r14, r15, r12, (r12 + r15) - r14) != false) goto L74;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0223 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x02ea A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 787
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C7.toString():java.lang.String");
    }

    public C7(String str, UUID uuid, String str2, V7 v7) {
        str.getClass();
        this.f6773V = str;
        this.f6770S = null;
        this.f6771T = uuid;
        this.f6772U = str2;
        v7.getClass();
        this.f6774W = Thread.currentThread();
    }
}
