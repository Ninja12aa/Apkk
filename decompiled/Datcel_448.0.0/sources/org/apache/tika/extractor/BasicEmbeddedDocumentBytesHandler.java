package org.apache.tika.extractor;

import C0.C0030x;
import S0.f0;
import d8.d;
import e8.a;
import h8.e;
import h8.f;
import i8.b;
import i8.c;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.pipes.extractor.EmbeddedDocumentBytesConfig;

/* loaded from: classes.dex */
public class BasicEmbeddedDocumentBytesHandler extends AbstractEmbeddedDocumentBytesHandler {
    private final EmbeddedDocumentBytesConfig config;
    Map<Integer, byte[]> docBytes = new HashMap();

    public BasicEmbeddedDocumentBytesHandler(EmbeddedDocumentBytesConfig embeddedDocumentBytesConfig) {
        this.config = embeddedDocumentBytesConfig;
    }

    @Override // org.apache.tika.extractor.AbstractEmbeddedDocumentBytesHandler, org.apache.tika.extractor.EmbeddedDocumentBytesHandler
    public void add(int i9, Metadata metadata, InputStream inputStream) {
        super.add(i9, metadata, inputStream);
        Map<Integer, byte[]> map = this.docBytes;
        Integer valueOf = Integer.valueOf(i9);
        byte[] bArr = d.f11483a;
        int i10 = c.f12648f;
        new e();
        c cVar = new c();
        b bVar = new b(new f0(19), new C0030x(cVar, 27));
        try {
            d.b(inputStream, bVar);
            byte[] b9 = cVar.b();
            bVar.close();
            map.put(valueOf, b9);
        } catch (Throwable th) {
            try {
                bVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    public InputStream getDocument(int i9) {
        e eVar = new e();
        eVar.f11834b = new a(this.docBytes.get(Integer.valueOf(i9)));
        a aVar = eVar.f11834b;
        if (aVar == null) {
            throw new IllegalStateException("origin == null");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream((byte[]) aVar.f11833b);
        f fVar = new f();
        fVar.f12400a = byteArrayInputStream;
        fVar.f12404e = -1;
        fVar.f12401b = new byte[8192];
        return fVar;
    }
}
