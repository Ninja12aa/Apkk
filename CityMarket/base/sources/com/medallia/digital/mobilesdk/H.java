package com.medallia.digital.mobilesdk;

import java.io.InputStream;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
class H extends E<byte[]> {

    public class a extends RunnableC2573n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ byte[] f23790a;

        public a(byte[] bArr) {
            this.f23790a = bArr;
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            J1.b("Status: " + H.this.h());
            if (H.this.g() != null) {
                try {
                    H.this.g().a(new C2514d3(H.this.h(), this.f23790a));
                } catch (Exception e10) {
                    J1.c(e10.getMessage());
                }
            }
        }
    }

    public H(E.c cVar, String str, HashMap<String, String> map, int i10, C2538h3.a aVar) {
        super(cVar, str, map, null, i10, aVar);
    }

    @Override // com.medallia.digital.mobilesdk.E
    public void a(byte[] bArr) {
        S3.b().a().execute(new a(bArr));
    }

    @Override // com.medallia.digital.mobilesdk.E
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public byte[] b(InputStream inputStream) {
        try {
            return r4.a(inputStream).toByteArray();
        } catch (Exception unused) {
            a(-44);
            return null;
        }
    }
}
