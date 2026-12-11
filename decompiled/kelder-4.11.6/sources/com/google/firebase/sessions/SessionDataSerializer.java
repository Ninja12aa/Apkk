package com.google.firebase.sessions;

import C0.C0042c;
import C0.u0;
import F4.p;
import I4.f;
import X2.N2;
import a5.AbstractC0617a;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Map;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class SessionDataSerializer implements u0 {
    private final SessionGenerator sessionGenerator;

    public SessionDataSerializer(SessionGenerator sessionGenerator) {
        l.f(sessionGenerator, "sessionGenerator");
        this.sessionGenerator = sessionGenerator;
    }

    @Override // C0.u0
    public Object readFrom(InputStream inputStream, f fVar) {
        try {
            r5.b bVar = r5.b.f11703d;
            String str = new String(N2.b(inputStream), AbstractC0617a.f5265a);
            bVar.getClass();
            return (SessionData) bVar.a(SessionData.Companion.serializer(), str);
        } catch (Exception e6) {
            throw new C0042c("Cannot parse session data", e6);
        }
    }

    @Override // C0.u0
    public SessionData getDefaultValue() {
        return new SessionData(this.sessionGenerator.generateNewSession(null), (Time) null, (Map) null, 6, (kotlin.jvm.internal.f) null);
    }

    @Override // C0.u0
    public Object writeTo(SessionData sessionData, OutputStream outputStream, f fVar) {
        byte[] bytes = r5.b.f11703d.b(SessionData.Companion.serializer(), sessionData).getBytes(AbstractC0617a.f5265a);
        l.e(bytes, "getBytes(...)");
        outputStream.write(bytes);
        return p.f1660a;
    }
}
