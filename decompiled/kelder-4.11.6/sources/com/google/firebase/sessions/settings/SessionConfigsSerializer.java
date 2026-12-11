package com.google.firebase.sessions.settings;

import C0.C0042c;
import C0.u0;
import F4.p;
import I4.f;
import X2.N2;
import a5.AbstractC0617a;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.jvm.internal.l;
import r5.b;

/* loaded from: classes.dex */
public final class SessionConfigsSerializer implements u0 {
    public static final SessionConfigsSerializer INSTANCE = new SessionConfigsSerializer();
    private static final SessionConfigs defaultValue = new SessionConfigs(null, null, null, null, null);

    private SessionConfigsSerializer() {
    }

    @Override // C0.u0
    public Object readFrom(InputStream inputStream, f fVar) {
        try {
            b bVar = b.f11703d;
            String str = new String(N2.b(inputStream), AbstractC0617a.f5265a);
            bVar.getClass();
            return (SessionConfigs) bVar.a(SessionConfigs.Companion.serializer(), str);
        } catch (Exception e6) {
            throw new C0042c("Cannot parse session configs", e6);
        }
    }

    @Override // C0.u0
    public SessionConfigs getDefaultValue() {
        return defaultValue;
    }

    @Override // C0.u0
    public Object writeTo(SessionConfigs sessionConfigs, OutputStream outputStream, f fVar) {
        byte[] bytes = b.f11703d.b(SessionConfigs.Companion.serializer(), sessionConfigs).getBytes(AbstractC0617a.f5265a);
        l.e(bytes, "getBytes(...)");
        outputStream.write(bytes);
        return p.f1660a;
    }
}
