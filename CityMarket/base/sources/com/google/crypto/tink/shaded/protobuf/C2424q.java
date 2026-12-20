package com.google.crypto.tink.shaded.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import okhttp3.internal.http2.Settings;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExtensionRegistryLite.java */
/* JADX INFO: loaded from: classes.dex */
public class C2424q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile C2424q f21371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C2424q f21372c = new C2424q(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<a, GeneratedMessageLite.e<?, ?>> f21373a;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.q$a */
    /* JADX INFO: compiled from: ExtensionRegistryLite.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f21374a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f21375b;

        public a(Object obj, int i10) {
            this.f21374a = obj;
            this.f21375b = i10;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f21374a == aVar.f21374a && this.f21375b == aVar.f21375b;
        }

        public final int hashCode() {
            return (System.identityHashCode(this.f21374a) * Settings.DEFAULT_INITIAL_WINDOW_SIZE) + this.f21375b;
        }
    }

    public C2424q() {
        this.f21373a = new HashMap();
    }

    public C2424q(C2424q c2424q) {
        if (c2424q == f21372c) {
            this.f21373a = Collections.emptyMap();
        } else {
            this.f21373a = Collections.unmodifiableMap(c2424q.f21373a);
        }
    }

    public C2424q(boolean z10) {
        this.f21373a = Collections.emptyMap();
    }

    public static C2424q a() {
        b0 b0Var = b0.f21257c;
        C2424q c2424q = f21371b;
        if (c2424q == null) {
            synchronized (C2424q.class) {
                try {
                    c2424q = f21371b;
                    if (c2424q == null) {
                        Class<?> cls = C2423p.f21369a;
                        C2424q c2424q2 = null;
                        if (cls != null) {
                            try {
                                c2424q2 = (C2424q) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                            } catch (Exception unused) {
                            }
                        }
                        if (c2424q2 == null) {
                            c2424q2 = f21372c;
                        }
                        f21371b = c2424q2;
                        c2424q = c2424q2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c2424q;
    }
}
