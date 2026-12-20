package com.google.firebase.installations.local;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: PersistedInstallationEntry.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f22186a = 0;

    /* JADX INFO: compiled from: PersistedInstallationEntry.java */
    public static abstract class a {
    }

    static {
        com.google.firebase.installations.local.a.b bVar = new com.google.firebase.installations.local.a.b();
        bVar.d(0L);
        bVar.c(PersistedInstallation.RegistrationStatus.ATTEMPT_MIGRATION);
        bVar.b(0L);
        bVar.a();
    }

    public abstract String a();

    public abstract long b();

    public abstract String c();

    public abstract String d();

    public abstract String e();

    @NonNull
    public abstract PersistedInstallation.RegistrationStatus f();

    public abstract long g();

    public final boolean h() {
        return f() == PersistedInstallation.RegistrationStatus.REGISTERED;
    }

    @NonNull
    public abstract com.google.firebase.installations.local.a.b i();
}
