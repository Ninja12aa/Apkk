package s3;

import android.content.Context;
import com.google.firebase.crashlytics.internal.persistence.FileStore;
import java.io.File;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class h implements FileStore {

    /* renamed from: a, reason: collision with root package name */
    private final Context f14588a;

    public h(Context context) {
        this.f14588a = context;
    }

    @Override // com.google.firebase.crashlytics.internal.persistence.FileStore
    public String a() {
        return new File(this.f14588a.getFilesDir(), ".com.google.firebase.crashlytics").getPath();
    }

    @Override // com.google.firebase.crashlytics.internal.persistence.FileStore
    public File b() {
        return c(new File(this.f14588a.getFilesDir(), ".com.google.firebase.crashlytics"));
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
