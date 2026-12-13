package W;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* loaded from: classes.dex */
public final class g implements h {

    /* renamed from: a, reason: collision with root package name */
    public final InputContentInfo f7168a;

    public g(Object obj) {
        this.f7168a = (InputContentInfo) obj;
    }

    @Override // W.h
    public final Object d() {
        return this.f7168a;
    }

    @Override // W.h
    public final Uri e() {
        return this.f7168a.getContentUri();
    }

    @Override // W.h
    public final ClipDescription getDescription() {
        return this.f7168a.getDescription();
    }

    @Override // W.h
    public final void h() {
        this.f7168a.requestPermission();
    }

    @Override // W.h
    public final Uri i() {
        return this.f7168a.getLinkUri();
    }

    public g(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.f7168a = new InputContentInfo(uri, clipDescription, uri2);
    }
}
