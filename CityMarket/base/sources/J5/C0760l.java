package J5;

import androidx.annotation.NonNull;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: renamed from: J5.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0760l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f3583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f3584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final G7.d f3585c;

    public C0760l(Map map, Map map2, G7.d dVar) {
        this.f3583a = map;
        this.f3584b = map2;
        this.f3585c = dVar;
    }

    @NonNull
    public final byte[] a(@NonNull C0841y3 c0841y3) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            C0739i c0739i = new C0739i(byteArrayOutputStream, this.f3583a, this.f3584b, this.f3585c);
            G7.d dVar = (G7.d) c0739i.f3563b.get(C0841y3.class);
            if (dVar == null) {
                throw new G7.b("No encoder for ".concat(String.valueOf(C0841y3.class)));
            }
            dVar.encode(c0841y3, c0739i);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
        }
    }
}
