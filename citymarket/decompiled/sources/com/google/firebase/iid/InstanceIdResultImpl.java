package com.google.firebase.iid;

/* loaded from: classes2.dex */
final class InstanceIdResultImpl implements InstanceIdResult {

    /* renamed from: id, reason: collision with root package name */
    private final String f8789id;
    private final String token;

    InstanceIdResultImpl(String str, String str2) {
        this.f8789id = str;
        this.token = str2;
    }

    @Override // com.google.firebase.iid.InstanceIdResult
    public final String getId() {
        return this.f8789id;
    }

    @Override // com.google.firebase.iid.InstanceIdResult
    public final String getToken() {
        return this.token;
    }
}
