package com.google.firebase.crashlytics.ndk;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.io.File;

/* JADX INFO: compiled from: SessionFilesProvider.java */
/* JADX INFO: loaded from: classes.dex */
public class g implements p293s7.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f22132a;

    public g(f fVar) {
        this.f22132a = fVar;
    }

    @Override // p293s7.g
    public final File a() {
        return this.f22132a.f22121d;
    }

    @Override // p293s7.g
    public final File b() {
        return this.f22132a.f22123f;
    }

    @Override // p293s7.g
    public final File c() {
        return this.f22132a.f22122e;
    }

    @Override // p293s7.g
    public final CrashlyticsReport.a d() {
        f.c cVar = this.f22132a.f22118a;
        if (cVar != null) {
            return cVar.f22131b;
        }
        return null;
    }

    @Override // p293s7.g
    public final File e() {
        return this.f22132a.f22118a.f22130a;
    }

    @Override // p293s7.g
    public final File f() {
        return this.f22132a.f22120c;
    }

    @Override // p293s7.g
    public final File g() {
        return this.f22132a.f22119b;
    }
}
