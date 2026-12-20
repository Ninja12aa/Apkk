package com.google.firebase.messaging;

import java.util.HashMap;

/* JADX INFO: compiled from: ProtoEncoderDoNotUse.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final J7.e f22399a;

    static {
        J7.e.a aVar = new J7.e.a();
        C2462a.f22300a.configure(aVar);
        f22399a = new J7.e(new HashMap(aVar.f3823a), new HashMap(aVar.f3824b), aVar.f3825c);
    }

    private u() {
    }

    public abstract U7.a a();
}
