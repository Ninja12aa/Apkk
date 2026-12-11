package com.google.firebase.sessions;

import Y2.Z;
import java.util.Map;
import kotlin.jvm.internal.l;
import n.C1610n;
import q5.k;
import q5.m;
import q5.p;

/* loaded from: classes.dex */
public /* synthetic */ class SessionData$$serializer implements q5.e {
    public static final SessionData$$serializer INSTANCE;
    private static final o5.d descriptor;

    static {
        SessionData$$serializer sessionData$$serializer = new SessionData$$serializer();
        INSTANCE = sessionData$$serializer;
        m mVar = new m("com.google.firebase.sessions.SessionData", sessionData$$serializer, 3);
        mVar.k("sessionDetails", false);
        mVar.k("backgroundTime", true);
        mVar.k("processDataMap", true);
        descriptor = mVar;
    }

    private SessionData$$serializer() {
    }

    @Override // q5.e
    public final m5.a[] childSerializers() {
        F4.d[] dVarArr;
        dVarArr = SessionData.$childSerializers;
        return new m5.a[]{SessionDetails$$serializer.INSTANCE, Z.a(Time$$serializer.INSTANCE), Z.a((m5.a) dVarArr[2].getValue())};
    }

    @Override // m5.a
    public final SessionData deserialize(p5.b decoder) {
        F4.d[] dVarArr;
        l.f(decoder, "decoder");
        o5.d dVar = descriptor;
        C1610n a3 = decoder.a(dVar);
        dVarArr = SessionData.$childSerializers;
        int i5 = 0;
        SessionDetails sessionDetails = null;
        Time time = null;
        Map map = null;
        boolean z2 = true;
        while (z2) {
            int j = a3.j(dVar);
            if (j == -1) {
                z2 = false;
            } else if (j == 0) {
                sessionDetails = (SessionDetails) a3.n(dVar, 0, SessionDetails$$serializer.INSTANCE, sessionDetails);
                i5 |= 1;
            } else if (j == 1) {
                time = (Time) a3.m(dVar, 1, Time$$serializer.INSTANCE, time);
                i5 |= 2;
            } else {
                if (j != 2) {
                    throw new m5.d(j);
                }
                map = (Map) a3.m(dVar, 2, (m5.a) dVarArr[2].getValue(), map);
                i5 |= 4;
            }
        }
        a3.p(dVar);
        return new SessionData(i5, sessionDetails, time, map, (p) null);
    }

    @Override // m5.a
    public final o5.d getDescriptor() {
        return descriptor;
    }

    @Override // m5.a
    public final void serialize(p5.c encoder, SessionData value) {
        l.f(encoder, "encoder");
        l.f(value, "value");
        o5.d dVar = descriptor;
        p5.a a3 = encoder.a(dVar);
        SessionData.write$Self$com_google_firebase_firebase_sessions(value, a3, dVar);
        a3.b(dVar);
    }

    @Override // q5.e
    public m5.a[] typeParametersSerializers() {
        return k.f11568b;
    }
}
