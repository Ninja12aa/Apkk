package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    private final Feature[] f7165a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f7166b;

    /* renamed from: c, reason: collision with root package name */
    private final int f7167c;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private RemoteCall f7168a;

        /* renamed from: c, reason: collision with root package name */
        private Feature[] f7170c;

        /* renamed from: b, reason: collision with root package name */
        private boolean f7169b = true;

        /* renamed from: d, reason: collision with root package name */
        private int f7171d = 0;

        /* synthetic */ a(r1.t tVar) {
        }

        public d a() {
            boolean z6;
            if (this.f7168a != null) {
                z6 = true;
            } else {
                z6 = false;
            }
            t1.e.b(z6, "execute parameter required");
            return new r0(this, this.f7170c, this.f7169b, this.f7171d);
        }

        public a b(RemoteCall remoteCall) {
            this.f7168a = remoteCall;
            return this;
        }

        public a c(boolean z6) {
            this.f7169b = z6;
            return this;
        }

        public a d(Feature... featureArr) {
            this.f7170c = featureArr;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public d(Feature[] featureArr, boolean z6, int i6) {
        this.f7165a = featureArr;
        boolean z7 = false;
        if (featureArr != null && z6) {
            z7 = true;
        }
        this.f7166b = z7;
        this.f7167c = i6;
    }

    public static a a() {
        return new a(null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void b(Api.AnyClient anyClient, com.google.android.gms.tasks.d dVar);

    public boolean c() {
        return this.f7166b;
    }

    public final int d() {
        return this.f7167c;
    }

    public final Feature[] e() {
        return this.f7165a;
    }
}
