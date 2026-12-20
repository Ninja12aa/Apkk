package J0;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: InputContentInfoCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f3372a;

    /* JADX INFO: compiled from: InputContentInfoCompat.java */
    public static final class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final InputContentInfo f3373a;

        public a(@NonNull Uri uri, @NonNull ClipDescription clipDescription, Uri uri2) {
            this.f3373a = new InputContentInfo(uri, clipDescription, uri2);
        }

        public a(@NonNull Object obj) {
            this.f3373a = (InputContentInfo) obj;
        }

        @Override // J0.d.b
        @NonNull
        public final Uri a() {
            return this.f3373a.getContentUri();
        }

        @Override // J0.d.b
        public final void b() {
            this.f3373a.requestPermission();
        }

        @Override // J0.d.b
        @NonNull
        public final Object c() {
            return this.f3373a;
        }

        @Override // J0.d.b
        @NonNull
        public final ClipDescription getDescription() {
            return this.f3373a.getDescription();
        }

        @Override // J0.d.b
        public final Uri k() {
            return this.f3373a.getLinkUri();
        }
    }

    /* JADX INFO: compiled from: InputContentInfoCompat.java */
    public interface b {
        @NonNull
        Uri a();

        void b();

        Object c();

        @NonNull
        ClipDescription getDescription();

        Uri k();
    }

    private d(@NonNull b bVar) {
        this.f3372a = bVar;
    }

    public d(@NonNull Uri uri, @NonNull ClipDescription clipDescription, Uri uri2) {
        this.f3372a = new a(uri, clipDescription, uri2);
    }

    public static d a(InputContentInfo inputContentInfo) {
        if (inputContentInfo == null) {
            return null;
        }
        return new d(new a(inputContentInfo));
    }
}
