package com.usdk.android;

import android.graphics.Bitmap;

/* JADX INFO: renamed from: com.usdk.android.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2654a implements C2670q.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2655b.c f26125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2655b f26126b;

    public C2654a(C2655b c2655b, C2655b.c cVar) {
        this.f26126b = c2655b;
        this.f26125a = cVar;
    }

    @Override // com.usdk.android.C2670q.b
    public final void a(Bitmap bitmap) {
        C2655b.c cVar = this.f26125a;
        C2655b c2655b = this.f26126b;
        if (bitmap == null) {
            c2655b.b(cVar);
        } else {
            c2655b.f26130b = bitmap;
            ((m0) cVar).a();
        }
    }
}
