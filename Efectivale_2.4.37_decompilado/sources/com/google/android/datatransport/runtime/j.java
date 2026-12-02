package com.google.android.datatransport.runtime;

import com.google.android.datatransport.Transformer;
import com.google.android.datatransport.runtime.b;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class j {

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class a {
        public abstract j a();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract a b(c1.b bVar);

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract a c(c1.c cVar);

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract a d(Transformer transformer);

        public abstract a e(k kVar);

        public abstract a f(String str);
    }

    public static a a() {
        return new b.C0088b();
    }

    public abstract c1.b b();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract c1.c c();

    public byte[] d() {
        return (byte[]) e().apply(c().b());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract Transformer e();

    public abstract k f();

    public abstract String g();
}
