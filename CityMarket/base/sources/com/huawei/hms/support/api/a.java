package com.huawei.hms.support.api;

import com.huawei.hms.support.api.client.ResultCallback;

/* JADX INFO: compiled from: ErrorResultImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ResultCallback f22947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ErrorResultImpl f22948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ErrorResultImpl f22949c;

    public a(ErrorResultImpl errorResultImpl, ResultCallback resultCallback, ErrorResultImpl errorResultImpl2) {
        this.f22949c = errorResultImpl;
        this.f22947a = resultCallback;
        this.f22948b = errorResultImpl2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ErrorResultImpl errorResultImpl = this.f22949c;
        this.f22947a.onResult(errorResultImpl.a(errorResultImpl.f22933h, this.f22948b));
    }
}
