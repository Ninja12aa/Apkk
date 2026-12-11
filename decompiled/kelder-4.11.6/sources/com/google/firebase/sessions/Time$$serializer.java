package com.google.firebase.sessions;

import kotlin.jvm.internal.l;
import n.C1610n;
import q5.i;
import q5.k;
import q5.m;

/* loaded from: classes.dex */
public /* synthetic */ class Time$$serializer implements q5.e {
    public static final Time$$serializer INSTANCE;
    private static final o5.d descriptor;

    static {
        Time$$serializer time$$serializer = new Time$$serializer();
        INSTANCE = time$$serializer;
        m mVar = new m("com.google.firebase.sessions.Time", time$$serializer, 3);
        mVar.k("ms", false);
        mVar.k("us", true);
        mVar.k("seconds", true);
        descriptor = mVar;
    }

    private Time$$serializer() {
    }

    @Override // q5.e
    public final m5.a[] childSerializers() {
        i iVar = i.f11563a;
        return new m5.a[]{iVar, iVar, iVar};
    }

    @Override // m5.a
    public final Time deserialize(p5.b decoder) {
        l.f(decoder, "decoder");
        o5.d dVar = descriptor;
        C1610n a3 = decoder.a(dVar);
        int i5 = 0;
        long j = 0;
        long j6 = 0;
        long j7 = 0;
        boolean z2 = true;
        while (z2) {
            int j8 = a3.j(dVar);
            if (j8 == -1) {
                z2 = false;
            } else if (j8 == 0) {
                j = a3.l(dVar, 0);
                i5 |= 1;
            } else if (j8 == 1) {
                j6 = a3.l(dVar, 1);
                i5 |= 2;
            } else {
                if (j8 != 2) {
                    throw new m5.d(j8);
                }
                j7 = a3.l(dVar, 2);
                i5 |= 4;
            }
        }
        a3.p(dVar);
        return new Time(i5, j, j6, j7, null);
    }

    @Override // m5.a
    public final o5.d getDescriptor() {
        return descriptor;
    }

    @Override // m5.a
    public final void serialize(p5.c encoder, Time value) {
        l.f(encoder, "encoder");
        l.f(value, "value");
        o5.d dVar = descriptor;
        p5.a a3 = encoder.a(dVar);
        Time.write$Self$com_google_firebase_firebase_sessions(value, a3, dVar);
        a3.b(dVar);
    }

    @Override // q5.e
    public m5.a[] typeParametersSerializers() {
        return k.f11568b;
    }
}
