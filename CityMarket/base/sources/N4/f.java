package N4;

import android.content.Context;
import androidx.camera.camera2.pipe.internal.j;
import io.flutter.Log;
import io.flutter.embedding.engine.FlutterJNI;
import java.io.File;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: compiled from: ReLinkerInstance.java */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f5008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f5009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f5010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j f5011d;

    public f() {
        this(new g(), new a());
    }

    public f(d dVar, c cVar) {
        this.f5008a = new HashSet();
        if (dVar == null) {
            throw new IllegalArgumentException("Cannot pass null library loader");
        }
        if (cVar == null) {
            throw new IllegalArgumentException("Cannot pass null library installer");
        }
        this.f5009b = dVar;
        this.f5010c = cVar;
    }

    public final File a(Context context, String str, String str2) {
        String strA = ((g) this.f5009b).a(str);
        return (str2 == null || str2.length() == 0) ? new File(context.getDir("lib", 0), strA) : new File(context.getDir("lib", 0), Dc.a.l(strA, ".", str2));
    }

    public final void b(String str, Object... objArr) {
        String str2 = String.format(Locale.US, str, objArr);
        if (this.f5011d != null) {
            Log.d(FlutterJNI.TAG, str2);
        }
    }
}
