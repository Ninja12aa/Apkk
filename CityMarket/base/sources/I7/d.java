package I7;

import androidx.annotation.NonNull;
import java.io.IOException;
import java.io.StringWriter;

/* JADX INFO: compiled from: JsonDataEncoderBuilder.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f2928a;

    public d(e eVar) {
        this.f2928a = eVar;
    }

    public final String a(@NonNull Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            e eVar = this.f2928a;
            f fVar = new f(stringWriter, eVar.f2933a, eVar.f2934b, eVar.f2935c, eVar.f2936d);
            fVar.a(obj);
            fVar.c();
            fVar.f2939b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }
}
