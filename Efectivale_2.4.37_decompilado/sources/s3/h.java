package s3;

import android.content.Context;
import com.google.firebase.crashlytics.internal.persistence.FileStore;
import java.io.File;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class h implements FileStore {

    /* renamed from: a, reason: collision with root package name */
    private final Context f14590a;

    public h(Context context) {
        this.f14590a = context;
    }

    @Override // com.google.firebase.crashlytics.internal.persistence.FileStore
    public String a() {
        return new File(this.f14590a.getFilesDir(), ".com.google.firebase.crashlytics").getPath();
    }

    @Override // com.google.firebase.crashlytics.internal.persistence.FileStore
    public File b() {
        return c(new File(this.f14590a.getFilesDir(), ".com.google.firebase.crashlytics"));
    }

    File c(File file) {
        if (file != null) {
            if (!file.exists() && !file.mkdirs()) {
                n3.e.f().k("Couldn't create file");
                return null;
            }
            return file;
        }
        n3.e.f().k("Null File");
        return null;
    }
}
