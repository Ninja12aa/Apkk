package com.huawei.hms.common.internal;

/* JADX INFO: loaded from: classes.dex */
public class ResolveClientBean {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AnyClient f22815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f22816c;

    public ResolveClientBean(AnyClient anyClient, int i10) {
        this.f22815b = anyClient;
        this.f22814a = Objects.hashCode(anyClient);
        this.f22816c = i10;
    }

    public void clientReconnect() {
        this.f22815b.connect(this.f22816c, true);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ResolveClientBean)) {
            return false;
        }
        return this.f22815b.equals(((ResolveClientBean) obj).f22815b);
    }

    public AnyClient getClient() {
        return this.f22815b;
    }

    public int hashCode() {
        return this.f22814a;
    }
}
