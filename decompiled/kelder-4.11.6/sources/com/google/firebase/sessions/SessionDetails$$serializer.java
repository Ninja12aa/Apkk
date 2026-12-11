package com.google.firebase.sessions;

import kotlin.jvm.internal.l;
import n.C1610n;
import q5.f;
import q5.i;
import q5.k;
import q5.m;
import q5.q;

/* loaded from: classes.dex */
public /* synthetic */ class SessionDetails$$serializer implements q5.e {
    public static final SessionDetails$$serializer INSTANCE;
    private static final o5.d descriptor;

    static {
        SessionDetails$$serializer sessionDetails$$serializer = new SessionDetails$$serializer();
        INSTANCE = sessionDetails$$serializer;
        m mVar = new m("com.google.firebase.sessions.SessionDetails", sessionDetails$$serializer, 4);
        mVar.k("sessionId", false);
        mVar.k("firstSessionId", false);
        mVar.k("sessionIndex", false);
        mVar.k("sessionStartTimestampUs", false);
        descriptor = mVar;
    }

    private SessionDetails$$serializer() {
    }

    @Override // q5.e
    public final m5.a[] childSerializers() {
        q qVar = q.f11586a;
        return new m5.a[]{qVar, qVar, f.f11557a, i.f11563a};
    }

    @Override // m5.a
    public final SessionDetails deserialize(p5.b decoder) {
        l.f(decoder, "decoder");
        o5.d dVar = descriptor;
        C1610n a3 = decoder.a(dVar);
        int i5 = 0;
        int i6 = 0;
        String str = null;
        String str2 = null;
        long j = 0;
        boolean z2 = true;
        while (z2) {
            int j6 = a3.j(dVar);
            if (j6 == -1) {
                z2 = false;
            } else if (j6 == 0) {
                str = a3.o(dVar, 0);
                i5 |= 1;
            } else if (j6 == 1) {
                str2 = a3.o(dVar, 1);
                i5 |= 2;
            } else if (j6 == 2) {
                i6 = a3.k(dVar, 2);
                i5 |= 4;
            } else {
                if (j6 != 3) {
                    throw new m5.d(j6);
                }
                j = a3.l(dVar, 3);
                i5 |= 8;
            }
        }
        a3.p(dVar);
        return new SessionDetails(i5, str, str2, i6, j, null);
    }

    @Override // m5.a
    public final o5.d getDescriptor() {
        return descriptor;
    }

    @Override // m5.a
    public final void serialize(p5.c encoder, SessionDetails value) {
        l.f(encoder, "encoder");
        l.f(value, "value");
        o5.d dVar = descriptor;
        p5.a a3 = encoder.a(dVar);
        SessionDetails.write$Self$com_google_firebase_firebase_sessions(value, a3, dVar);
        a3.b(dVar);
    }

    @Override // q5.e
    public m5.a[] typeParametersSerializers() {
        return k.f11568b;
    }
}
