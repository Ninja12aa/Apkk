package com.medallia.digital.mobilesdk;

import com.medallia.digital.mobilesdk.e0;
import com.medallia.digital.mobilesdk.n6;
import java.io.InputStream;
import java.util.HashMap;

/* loaded from: classes3.dex */
class i0 extends e0<byte[]> {

    class a extends t4 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ byte[] f23606a;

        a(byte[] bArr) {
            this.f23606a = bArr;
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            z3.b("Status: " + i0.this.h());
            if (i0.this.g() != null) {
                try {
                    i0.this.g().a(new j6(i0.this.h(), this.f23606a));
                } catch (Exception e10) {
                    z3.c(e10.getMessage());
                }
            }
        }
    }

    protected i0(e0.d dVar, String str, HashMap<String, String> hashMap, int i10, n6.a aVar) {
        super(dVar, str, hashMap, null, i10, aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.e0
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public byte[] b(InputStream inputStream) {
        try {
            return u8.a(inputStream).toByteArray();
        } catch (Exception unused) {
            a(-44);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.e0
    public void a(byte[] bArr) {
        v7.b().a().execute(new a(bArr));
    }
}
