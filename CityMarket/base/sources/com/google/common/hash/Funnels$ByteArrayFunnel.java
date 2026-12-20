package com.google.common.hash;

/* JADX INFO: loaded from: classes.dex */
enum Funnels$ByteArrayFunnel implements f<byte[]> {
    INSTANCE;

    @Override // com.google.common.hash.f
    public void funnel(byte[] bArr, o oVar) {
        oVar.a(bArr);
    }

    @Override // java.lang.Enum
    public String toString() {
        return "Funnels.byteArrayFunnel()";
    }
}
