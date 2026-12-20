package J7;

import java.nio.charset.Charset;
import java.util.Map;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements G7.d {
    @Override // G7.a
    public final void encode(Object obj, G7.e eVar) {
        Map.Entry entry = (Map.Entry) obj;
        G7.e eVar2 = eVar;
        Charset charset = com.google.firebase.encoders.proto.b.f22137f;
        eVar2.add(com.google.firebase.encoders.proto.b.f22138g, entry.getKey());
        eVar2.add(com.google.firebase.encoders.proto.b.f22139h, entry.getValue());
    }
}
