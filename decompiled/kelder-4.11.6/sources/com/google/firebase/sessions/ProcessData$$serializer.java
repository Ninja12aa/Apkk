package com.google.firebase.sessions;

import kotlin.jvm.internal.l;
import n.C1610n;
import q5.f;
import q5.k;
import q5.m;
import q5.q;

/* loaded from: classes.dex */
public /* synthetic */ class ProcessData$$serializer implements q5.e {
    public static final ProcessData$$serializer INSTANCE;
    private static final o5.d descriptor;

    static {
        ProcessData$$serializer processData$$serializer = new ProcessData$$serializer();
        INSTANCE = processData$$serializer;
        m mVar = new m("com.google.firebase.sessions.ProcessData", processData$$serializer, 2);
        mVar.k("pid", false);
        mVar.k("uuid", false);
        descriptor = mVar;
    }

    private ProcessData$$serializer() {
    }

    @Override // q5.e
    public final m5.a[] childSerializers() {
        return new m5.a[]{f.f11557a, q.f11586a};
    }

    @Override // m5.a
    public final ProcessData deserialize(p5.b decoder) {
        l.f(decoder, "decoder");
        o5.d dVar = descriptor;
        C1610n a3 = decoder.a(dVar);
        boolean z2 = true;
        int i5 = 0;
        int i6 = 0;
        String str = null;
        while (z2) {
            int j = a3.j(dVar);
            if (j == -1) {
                z2 = false;
            } else if (j == 0) {
                i6 = a3.k(dVar, 0);
                i5 |= 1;
            } else {
                if (j != 1) {
                    throw new m5.d(j);
                }
                str = a3.o(dVar, 1);
                i5 |= 2;
            }
        }
        a3.p(dVar);
        return new ProcessData(i5, i6, str, null);
    }

    @Override // m5.a
    public final o5.d getDescriptor() {
        return descriptor;
    }

    @Override // m5.a
    public final void serialize(p5.c encoder, ProcessData value) {
        l.f(encoder, "encoder");
        l.f(value, "value");
        o5.d dVar = descriptor;
        p5.a a3 = encoder.a(dVar);
        ProcessData.write$Self$com_google_firebase_firebase_sessions(value, a3, dVar);
        a3.b(dVar);
    }

    @Override // q5.e
    public m5.a[] typeParametersSerializers() {
        return k.f11568b;
    }
}
