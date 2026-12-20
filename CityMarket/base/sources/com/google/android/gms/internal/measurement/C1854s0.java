package com.google.android.gms.internal.measurement;

import java.util.Set;
import java.util.logging.Level;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1854s0 implements InterfaceC1702j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Level f18321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f18322c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final P f18323d;

    private C1854s0() {
        this("", true, 2, Level.ALL, false, C1888u0.f18396f, C1888u0.f18397g);
    }

    private C1854s0(String str, boolean z10, int i10, Level level, boolean z11, Set set, P p10) {
        this.f18320a = "";
        this.f18321b = level;
        this.f18322c = set;
        this.f18323d = p10;
    }

    public /* synthetic */ C1854s0(byte[] bArr) {
        this("", true, 2, Level.ALL, false, C1888u0.f18396f, C1888u0.f18397g);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1702j0
    public final F a(String str) {
        return new C1888u0(this.f18320a, str, true, 2, this.f18321b, this.f18322c, this.f18323d, null);
    }

    public final C1854s0 b() {
        return new C1854s0(this.f18320a, true, 2, Level.OFF, false, this.f18322c, this.f18323d);
    }
}
