package com.squareup.picasso;

import android.content.Context;
import java.io.File;
import va.b0;
import va.d0;
import va.e;
import va.z;

/* loaded from: classes3.dex */
public final class o implements u7.b {

    /* renamed from: a, reason: collision with root package name */
    final e.a f25912a;

    /* renamed from: b, reason: collision with root package name */
    private final va.c f25913b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f25914c;

    public o(Context context) {
        this(w.f(context));
    }

    @Override // u7.b
    public d0 a(b0 b0Var) {
        return this.f25912a.a(b0Var).execute();
    }

    public o(File file) {
        this(file, w.a(file));
    }

    public o(File file, long j10) {
        this(new z.a().c(new va.c(file, j10)).b());
        this.f25914c = false;
    }

    public o(z zVar) {
        this.f25914c = true;
        this.f25912a = zVar;
        this.f25913b = zVar.f();
    }
}
