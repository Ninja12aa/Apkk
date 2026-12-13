package E0;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* renamed from: E0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0038c extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    public final ContentResolver f1901a;

    /* renamed from: b, reason: collision with root package name */
    public final Uri f1902b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0039d f1903c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0038c(C0039d c0039d, Handler handler, ContentResolver contentResolver, Uri uri) {
        super(handler);
        this.f1903c = c0039d;
        this.f1901a = contentResolver;
        this.f1902b = uri;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z8) {
        C0039d c0039d = this.f1903c;
        c0039d.a(C0037b.c(c0039d.f1904a, c0039d.f1912i, c0039d.f1911h));
    }
}
