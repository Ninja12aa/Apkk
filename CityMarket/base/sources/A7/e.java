package A7;

import android.util.JsonReader;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.io.File;
import java.io.IOException;
import java.io.StringReader;
import java.util.Optional;
import java.util.function.Function;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        File file = (File) obj;
        try {
            p388y7.a aVar = g.f154g;
            String strF = g.f(file);
            aVar.getClass();
            try {
                JsonReader jsonReader = new JsonReader(new StringReader(strF));
                try {
                    CrashlyticsReport.e eVarH = p388y7.a.h(jsonReader);
                    jsonReader.close();
                    return Optional.of(eVarH);
                } catch (Throwable th) {
                    try {
                        jsonReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IllegalStateException e10) {
                throw new IOException(e10);
            }
        } catch (IOException e11) {
            p293s7.f.f35828b.g("Unable to read the Profiling Manager file ", e11);
            return Optional.empty();
        }
    }
}
