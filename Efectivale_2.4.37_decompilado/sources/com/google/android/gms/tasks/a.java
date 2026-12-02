package com.google.android.gms.tasks;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class a extends IllegalStateException {
    private a(String str, Throwable th) {
        super(str, th);
    }

    public static IllegalStateException a(c cVar) {
        String str;
        if (!cVar.m()) {
            return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
        Exception i6 = cVar.i();
        if (i6 != null) {
            str = "failure";
        } else if (cVar.n()) {
            str = "result ".concat(String.valueOf(cVar.j()));
        } else if (cVar.l()) {
            str = "cancellation";
        } else {
            str = "unknown issue";
        }
        return new a("Complete with: ".concat(str), i6);
    }
}
