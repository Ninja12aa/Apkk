package androidx.core.view;

import android.content.ClipData;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Objects;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private final f f3048a;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final c f3049a;

        public a(ClipData clipData, int i10) {
            this.f3049a = Build.VERSION.SDK_INT >= 31 ? new b(clipData, i10) : new C0041d(clipData, i10);
        }

        public d a() {
            return this.f3049a.build();
        }

        public a b(Bundle bundle) {
            this.f3049a.setExtras(bundle);
            return this;
        }

        public a c(int i10) {
            this.f3049a.b(i10);
            return this;
        }

        public a d(Uri uri) {
            this.f3049a.a(uri);
            return this;
        }
    }

    private static final class b implements c {

        /* renamed from: a, reason: collision with root package name */
        private final ContentInfo.Builder f3050a;

        b(ClipData clipData, int i10) {
            this.f3050a = i.a(clipData, i10);
        }

        @Override // androidx.core.view.d.c
        public void a(Uri uri) {
            this.f3050a.setLinkUri(uri);
        }

        @Override // androidx.core.view.d.c
        public void b(int i10) {
            this.f3050a.setFlags(i10);
        }

        @Override // androidx.core.view.d.c
        public d build() {
            ContentInfo build;
            build = this.f3050a.build();
            return new d(new e(build));
        }

        @Override // androidx.core.view.d.c
        public void setExtras(Bundle bundle) {
            this.f3050a.setExtras(bundle);
        }
    }

    private interface c {
        void a(Uri uri);

        void b(int i10);

        d build();

        void setExtras(Bundle bundle);
    }

    /* renamed from: androidx.core.view.d$d, reason: collision with other inner class name */
    private static final class C0041d implements c {

        /* renamed from: a, reason: collision with root package name */
        ClipData f3051a;

        /* renamed from: b, reason: collision with root package name */
        int f3052b;

        /* renamed from: c, reason: collision with root package name */
        int f3053c;

        /* renamed from: d, reason: collision with root package name */
        Uri f3054d;

        /* renamed from: e, reason: collision with root package name */
        Bundle f3055e;

        C0041d(ClipData clipData, int i10) {
            this.f3051a = clipData;
            this.f3052b = i10;
        }

        @Override // androidx.core.view.d.c
        public void a(Uri uri) {
            this.f3054d = uri;
        }

        @Override // androidx.core.view.d.c
        public void b(int i10) {
            this.f3053c = i10;
        }

        @Override // androidx.core.view.d.c
        public d build() {
            return new d(new g(this));
        }

        @Override // androidx.core.view.d.c
        public void setExtras(Bundle bundle) {
            this.f3055e = bundle;
        }
    }

    private static final class e implements f {

        /* renamed from: a, reason: collision with root package name */
        private final ContentInfo f3056a;

        e(ContentInfo contentInfo) {
            this.f3056a = androidx.core.view.c.a(androidx.core.util.h.g(contentInfo));
        }

        @Override // androidx.core.view.d.f
        public int a() {
            int source;
            source = this.f3056a.getSource();
            return source;
        }

        @Override // androidx.core.view.d.f
        public ClipData b() {
            ClipData clip;
            clip = this.f3056a.getClip();
            return clip;
        }

        @Override // androidx.core.view.d.f
        public int c() {
            int flags;
            flags = this.f3056a.getFlags();
            return flags;
        }

        @Override // androidx.core.view.d.f
        public ContentInfo d() {
            return this.f3056a;
        }

        public String toString() {
            return "ContentInfoCompat{" + this.f3056a + "}";
        }
    }

    private interface f {
        int a();

        ClipData b();

        int c();

        ContentInfo d();
    }

    private static final class g implements f {

        /* renamed from: a, reason: collision with root package name */
        private final ClipData f3057a;

        /* renamed from: b, reason: collision with root package name */
        private final int f3058b;

        /* renamed from: c, reason: collision with root package name */
        private final int f3059c;

        /* renamed from: d, reason: collision with root package name */
        private final Uri f3060d;

        /* renamed from: e, reason: collision with root package name */
        private final Bundle f3061e;

        g(C0041d c0041d) {
            this.f3057a = (ClipData) androidx.core.util.h.g(c0041d.f3051a);
            this.f3058b = androidx.core.util.h.c(c0041d.f3052b, 0, 5, "source");
            this.f3059c = androidx.core.util.h.f(c0041d.f3053c, 1);
            this.f3060d = c0041d.f3054d;
            this.f3061e = c0041d.f3055e;
        }

        @Override // androidx.core.view.d.f
        public int a() {
            return this.f3058b;
        }

        @Override // androidx.core.view.d.f
        public ClipData b() {
            return this.f3057a;
        }

        @Override // androidx.core.view.d.f
        public int c() {
            return this.f3059c;
        }

        @Override // androidx.core.view.d.f
        public ContentInfo d() {
            return null;
        }

        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("ContentInfoCompat{clip=");
            sb2.append(this.f3057a.getDescription());
            sb2.append(", source=");
            sb2.append(d.e(this.f3058b));
            sb2.append(", flags=");
            sb2.append(d.a(this.f3059c));
            if (this.f3060d == null) {
                str = "";
            } else {
                str = ", hasLinkUri(" + this.f3060d.toString().length() + ")";
            }
            sb2.append(str);
            sb2.append(this.f3061e != null ? ", hasExtras" : "");
            sb2.append("}");
            return sb2.toString();
        }
    }

    d(f fVar) {
        this.f3048a = fVar;
    }

    static String a(int i10) {
        return (i10 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i10);
    }

    static String e(int i10) {
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? String.valueOf(i10) : "SOURCE_PROCESS_TEXT" : "SOURCE_AUTOFILL" : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP";
    }

    public static d g(ContentInfo contentInfo) {
        return new d(new e(contentInfo));
    }

    public ClipData b() {
        return this.f3048a.b();
    }

    public int c() {
        return this.f3048a.c();
    }

    public int d() {
        return this.f3048a.a();
    }

    public ContentInfo f() {
        ContentInfo d10 = this.f3048a.d();
        Objects.requireNonNull(d10);
        return androidx.core.view.c.a(d10);
    }

    public String toString() {
        return this.f3048a.toString();
    }
}
