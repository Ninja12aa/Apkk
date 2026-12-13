package com.google.firebase.storage;

import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    public final j f11058a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t f11059b;

    public s(t tVar, j jVar) {
        this.f11059b = tVar;
        if (jVar != null) {
            this.f11058a = jVar;
            return;
        }
        if (tVar.isCanceled()) {
            this.f11058a = j.a(Status.f9978v);
        } else if (tVar.f11069h == 64) {
            this.f11058a = j.a(Status.f9976t);
        } else {
            this.f11058a = null;
        }
    }
}
