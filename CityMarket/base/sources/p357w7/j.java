package p357w7;

import java.io.IOException;

/* JADX INFO: compiled from: QueueFileLogStore.java */
/* JADX INFO: loaded from: classes.dex */
public class j implements i.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ byte[] f36845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int[] f36846b;

    public j(k kVar, byte[] bArr, int[] iArr) {
        this.f36845a = bArr;
        this.f36846b = iArr;
    }

    @Override // w7.i.d
    public final void a(i.c cVar, int i10) throws IOException {
        int[] iArr = this.f36846b;
        try {
            cVar.read(this.f36845a, iArr[0], i10);
            iArr[0] = iArr[0] + i10;
        } finally {
            cVar.close();
        }
    }
}
