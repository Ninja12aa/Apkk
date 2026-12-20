package com.android.volley;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public interface b {

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public byte[] f6145a;

        /* renamed from: b, reason: collision with root package name */
        public String f6146b;

        /* renamed from: c, reason: collision with root package name */
        public long f6147c;

        /* renamed from: d, reason: collision with root package name */
        public long f6148d;

        /* renamed from: e, reason: collision with root package name */
        public long f6149e;

        /* renamed from: f, reason: collision with root package name */
        public long f6150f;

        /* renamed from: g, reason: collision with root package name */
        public Map f6151g = Collections.emptyMap();

        /* renamed from: h, reason: collision with root package name */
        public List f6152h;

        public boolean a() {
            return b(System.currentTimeMillis());
        }

        boolean b(long j10) {
            return this.f6149e < j10;
        }

        boolean c(long j10) {
            return this.f6150f < j10;
        }
    }

    void a(String str, boolean z10);

    void b(String str, a aVar);

    a get(String str);

    void initialize();
}
