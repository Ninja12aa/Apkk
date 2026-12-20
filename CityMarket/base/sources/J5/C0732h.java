package J5;

import java.nio.charset.Charset;
import java.util.Map;

/* JADX INFO: renamed from: J5.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0732h implements G7.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ C0732h f3554a = new C0732h();

    private /* synthetic */ C0732h() {
    }

    @Override // G7.a
    public final void encode(Object obj, G7.e eVar) {
        Map.Entry entry = (Map.Entry) obj;
        G7.e eVar2 = eVar;
        Charset charset = C0739i.f3558f;
        eVar2.add(C0739i.f3559g, entry.getKey());
        eVar2.add(C0739i.f3560h, entry.getValue());
    }
}
