package p158k;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: AppLocalesMetadataHolderService.java */
/* JADX INFO: loaded from: classes.dex */
public final class p extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f30941a = 0;

    /* JADX INFO: compiled from: AppLocalesMetadataHolderService.java */
    public static class a {
        private a() {
        }

        public static int a() {
            return 512;
        }
    }

    @Override // android.app.Service
    @NonNull
    public final IBinder onBind(@NonNull Intent intent) {
        throw new UnsupportedOperationException();
    }
}
