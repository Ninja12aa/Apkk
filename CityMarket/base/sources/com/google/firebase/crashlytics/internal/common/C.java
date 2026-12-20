package com.google.firebase.crashlytics.internal.common;

import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: CrashlyticsFileMarker.java */
/* JADX INFO: loaded from: classes.dex */
public class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A7.i f21493b;

    public C(String str, A7.i iVar) {
        this.f21492a = str;
        this.f21493b = iVar;
    }

    public final void a() {
        String str = this.f21492a;
        try {
            A7.i iVar = this.f21493b;
            iVar.getClass();
            new File(iVar.f164c, str).createNewFile();
        } catch (IOException e10) {
            p293s7.f.f35828b.c("Error creating marker: " + str, e10);
        }
    }
}
