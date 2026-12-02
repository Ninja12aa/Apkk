package com.dexterous.flutterlocalnotifications;

import io.flutter.plugin.common.MethodChannel;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b implements i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MethodChannel.Result f6462a;

    public b(MethodChannel.Result result) {
        this.f6462a = result;
    }

    @Override // com.dexterous.flutterlocalnotifications.i
    public final void a(boolean z3) {
        this.f6462a.a(Boolean.valueOf(z3));
    }

    @Override // com.dexterous.flutterlocalnotifications.i
    public final void b() {
        this.f6462a.c("permissionRequestInProgress", "Another permission request is already in progress", null);
    }
}
