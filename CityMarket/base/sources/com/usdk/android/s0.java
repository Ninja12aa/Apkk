package com.usdk.android;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes3.dex */
final class s0 extends g0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SerializedName("errorCode")
    String f26312f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SerializedName("errorDescription")
    String f26313g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @SerializedName("errorDetail")
    String f26314h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @SerializedName("errorComponent")
    String f26315i = ErrorComponent.THREE_DS_SDK.getValue();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @SerializedName("errorMessageType")
    String f26316j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public transient String f26317k;

    private s0() {
        this.f26182d = MessageType.ERROR.getValue();
    }

    public static s0 a(L l9, Error error, String str) {
        s0 s0Var = new s0();
        s0Var.f26183e = l9.f26085n.getValue();
        Re.b bVar = l9.f26072a;
        s0Var.f26179a = bVar.f6643d;
        s0Var.f26180b = bVar.f6640a;
        s0Var.f26181c = l9.f26073b;
        s0Var.f26312f = error.getCode();
        s0Var.f26313g = error.getDescription();
        s0Var.f26314h = str;
        s0Var.f26317k = l9.f26080i;
        return s0Var;
    }
}
