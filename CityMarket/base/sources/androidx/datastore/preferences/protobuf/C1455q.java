package androidx.datastore.preferences.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import okhttp3.internal.http2.Settings;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExtensionRegistryLite.java */
/* JADX INFO: loaded from: classes.dex */
public class C1455q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile C1455q f14803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C1455q f14804c = new C1455q(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<a, GeneratedMessageLite.e<?, ?>> f14805a;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.q$a */
    /* JADX INFO: compiled from: ExtensionRegistryLite.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f14806a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f14807b;

        public a(Object obj, int i10) {
            this.f14806a = obj;
            this.f14807b = i10;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f14806a == aVar.f14806a && this.f14807b == aVar.f14807b;
        }

        public final int hashCode() {
            return (System.identityHashCode(this.f14806a) * Settings.DEFAULT_INITIAL_WINDOW_SIZE) + this.f14807b;
        }
    }

    public C1455q() {
        this.f14805a = new HashMap();
    }

    public C1455q(C1455q c1455q) {
        if (c1455q == f14804c) {
            this.f14805a = Collections.emptyMap();
        } else {
            this.f14805a = Collections.unmodifiableMap(c1455q.f14805a);
        }
    }

    public C1455q(boolean z10) {
        this.f14805a = Collections.emptyMap();
    }

    public static C1455q a() {
        c0 c0Var = c0.f14696c;
        C1455q c1455q = f14803b;
        if (c1455q == null) {
            synchronized (C1455q.class) {
                try {
                    c1455q = f14803b;
                    if (c1455q == null) {
                        Class<?> cls = C1454p.f14794a;
                        C1455q c1455q2 = null;
                        if (cls != null) {
                            try {
                                c1455q2 = (C1455q) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                            } catch (Exception unused) {
                            }
                        }
                        if (c1455q2 == null) {
                            c1455q2 = f14804c;
                        }
                        f14803b = c1455q2;
                        c1455q = c1455q2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c1455q;
    }
}
