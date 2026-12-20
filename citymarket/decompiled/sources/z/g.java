package z;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.view.inputmethod.InputContentInfo;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    private final c f36690a;

    private static final class a implements c {

        /* renamed from: a, reason: collision with root package name */
        final InputContentInfo f36691a;

        a(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f36691a = new InputContentInfo(uri, clipDescription, uri2);
        }

        @Override // z.g.c
        public Uri a() {
            return this.f36691a.getContentUri();
        }

        @Override // z.g.c
        public void b() {
            this.f36691a.requestPermission();
        }

        @Override // z.g.c
        public Uri c() {
            return this.f36691a.getLinkUri();
        }

        @Override // z.g.c
        public ClipDescription d() {
            return this.f36691a.getDescription();
        }

        @Override // z.g.c
        public Object e() {
            return this.f36691a;
        }

        a(Object obj) {
            this.f36691a = (InputContentInfo) obj;
        }
    }

    private static final class b implements c {

        /* renamed from: a, reason: collision with root package name */
        private final Uri f36692a;

        /* renamed from: b, reason: collision with root package name */
        private final ClipDescription f36693b;

        /* renamed from: c, reason: collision with root package name */
        private final Uri f36694c;

        b(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f36692a = uri;
            this.f36693b = clipDescription;
            this.f36694c = uri2;
        }

        @Override // z.g.c
        public Uri a() {
            return this.f36692a;
        }

        @Override // z.g.c
        public void b() {
        }

        @Override // z.g.c
        public Uri c() {
            return this.f36694c;
        }

        @Override // z.g.c
        public ClipDescription d() {
            return this.f36693b;
        }

        @Override // z.g.c
        public Object e() {
            return null;
        }
    }

    private interface c {
        Uri a();

        void b();

        Uri c();

        ClipDescription d();

        Object e();
    }

    public g(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.f36690a = Build.VERSION.SDK_INT >= 25 ? new a(uri, clipDescription, uri2) : new b(uri, clipDescription, uri2);
    }

    public static g f(Object obj) {
        if (obj != null && Build.VERSION.SDK_INT >= 25) {
            return new g(new a(obj));
        }
        return null;
    }

    public Uri a() {
        return this.f36690a.a();
    }

    public ClipDescription b() {
        return this.f36690a.d();
    }

    public Uri c() {
        return this.f36690a.c();
    }

    public void d() {
        this.f36690a.b();
    }

    public Object e() {
        return this.f36690a.e();
    }

    private g(c cVar) {
        this.f36690a = cVar;
    }
}
