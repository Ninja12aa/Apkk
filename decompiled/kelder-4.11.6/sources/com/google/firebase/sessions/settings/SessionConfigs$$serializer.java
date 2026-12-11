package com.google.firebase.sessions.settings;

import Y2.Z;
import kotlin.jvm.internal.l;
import m5.a;
import n.C1610n;
import o5.d;
import p5.b;
import q5.c;
import q5.e;
import q5.f;
import q5.i;
import q5.k;
import q5.m;

/* loaded from: classes.dex */
public /* synthetic */ class SessionConfigs$$serializer implements e {
    public static final SessionConfigs$$serializer INSTANCE;
    private static final d descriptor;

    static {
        SessionConfigs$$serializer sessionConfigs$$serializer = new SessionConfigs$$serializer();
        INSTANCE = sessionConfigs$$serializer;
        m mVar = new m("com.google.firebase.sessions.settings.SessionConfigs", sessionConfigs$$serializer, 5);
        mVar.k("sessionsEnabled", false);
        mVar.k("sessionSamplingRate", false);
        mVar.k("sessionTimeoutSeconds", false);
        mVar.k("cacheDurationSeconds", false);
        mVar.k("cacheUpdatedTimeSeconds", false);
        descriptor = mVar;
    }

    private SessionConfigs$$serializer() {
    }

    @Override // q5.e
    public final a[] childSerializers() {
        a a3 = Z.a(q5.a.f11548a);
        a a6 = Z.a(c.f11550a);
        f fVar = f.f11557a;
        return new a[]{a3, a6, Z.a(fVar), Z.a(fVar), Z.a(i.f11563a)};
    }

    @Override // m5.a
    public final SessionConfigs deserialize(b decoder) {
        l.f(decoder, "decoder");
        d dVar = descriptor;
        C1610n a3 = decoder.a(dVar);
        int i5 = 0;
        Boolean bool = null;
        Double d4 = null;
        Integer num = null;
        Integer num2 = null;
        Long l6 = null;
        boolean z2 = true;
        while (z2) {
            int j = a3.j(dVar);
            if (j == -1) {
                z2 = false;
            } else if (j == 0) {
                bool = (Boolean) a3.m(dVar, 0, q5.a.f11548a, bool);
                i5 |= 1;
            } else if (j == 1) {
                d4 = (Double) a3.m(dVar, 1, c.f11550a, d4);
                i5 |= 2;
            } else if (j == 2) {
                num = (Integer) a3.m(dVar, 2, f.f11557a, num);
                i5 |= 4;
            } else if (j == 3) {
                num2 = (Integer) a3.m(dVar, 3, f.f11557a, num2);
                i5 |= 8;
            } else {
                if (j != 4) {
                    throw new m5.d(j);
                }
                l6 = (Long) a3.m(dVar, 4, i.f11563a, l6);
                i5 |= 16;
            }
        }
        a3.p(dVar);
        return new SessionConfigs(i5, bool, d4, num, num2, l6, null);
    }

    @Override // m5.a
    public final d getDescriptor() {
        return descriptor;
    }

    @Override // m5.a
    public final void serialize(p5.c encoder, SessionConfigs value) {
        l.f(encoder, "encoder");
        l.f(value, "value");
        d dVar = descriptor;
        p5.a a3 = encoder.a(dVar);
        SessionConfigs.write$Self$com_google_firebase_firebase_sessions(value, a3, dVar);
        a3.b(dVar);
    }

    @Override // q5.e
    public a[] typeParametersSerializers() {
        return k.f11568b;
    }
}
