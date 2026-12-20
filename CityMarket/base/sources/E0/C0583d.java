package E0;

import android.content.ClipData;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.ContentInfo;
import androidx.annotation.NonNull;
import java.util.Objects;

/* JADX INFO: renamed from: E0.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ContentInfoCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0583d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final f f1567a;

    /* JADX INFO: renamed from: E0.d$a */
    /* JADX INFO: compiled from: ContentInfoCompat.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final c f1568a;

        public a(@NonNull C0583d c0583d) {
            if (Build.VERSION.SDK_INT >= 31) {
                this.f1568a = new b(c0583d);
            } else {
                this.f1568a = new C0022d(c0583d);
            }
        }

        public a(@NonNull ClipData clipData, int i10) {
            if (Build.VERSION.SDK_INT >= 31) {
                this.f1568a = new b(clipData, i10);
            } else {
                this.f1568a = new C0022d(clipData, i10);
            }
        }
    }

    /* JADX INFO: renamed from: E0.d$b */
    /* JADX INFO: compiled from: ContentInfoCompat.java */
    public static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final ContentInfo.Builder f1569a;

        public b(@NonNull C0583d c0583d) {
            C0584e.m();
            ContentInfo contentInfoX = c0583d.f1567a.x();
            Objects.requireNonNull(contentInfoX);
            this.f1569a = C0582c.i(C0582c.j(contentInfoX));
        }

        public b(@NonNull ClipData clipData, int i10) {
            this.f1569a = C0582c.h(clipData, i10);
        }

        @Override // E0.C0583d.c
        @NonNull
        public final C0583d b() {
            return new C0583d(new e(this.f1569a.build()));
        }

        @Override // E0.C0583d.c
        public final void c(Uri uri) {
            this.f1569a.setLinkUri(uri);
        }

        @Override // E0.C0583d.c
        public final void d(int i10) {
            this.f1569a.setFlags(i10);
        }

        @Override // E0.C0583d.c
        public final void setExtras(Bundle bundle) {
            this.f1569a.setExtras(bundle);
        }
    }

    /* JADX INFO: renamed from: E0.d$c */
    /* JADX INFO: compiled from: ContentInfoCompat.java */
    public interface c {
        @NonNull
        C0583d b();

        void c(Uri uri);

        void d(int i10);

        void setExtras(Bundle bundle);
    }

    /* JADX INFO: renamed from: E0.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ContentInfoCompat.java */
    public static final class C0022d implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final ClipData f1570a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f1571b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1572c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Uri f1573d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Bundle f1574e;

        public C0022d(@NonNull C0583d c0583d) {
            this.f1570a = c0583d.f1567a.w();
            f fVar = c0583d.f1567a;
            this.f1571b = fVar.j();
            this.f1572c = fVar.v();
            this.f1573d = fVar.k();
            this.f1574e = fVar.getExtras();
        }

        public C0022d(@NonNull ClipData clipData, int i10) {
            this.f1570a = clipData;
            this.f1571b = i10;
        }

        @Override // E0.C0583d.c
        @NonNull
        public final C0583d b() {
            return new C0583d(new g(this));
        }

        @Override // E0.C0583d.c
        public final void c(Uri uri) {
            this.f1573d = uri;
        }

        @Override // E0.C0583d.c
        public final void d(int i10) {
            this.f1572c = i10;
        }

        @Override // E0.C0583d.c
        public final void setExtras(Bundle bundle) {
            this.f1574e = bundle;
        }
    }

    /* JADX INFO: renamed from: E0.d$e */
    /* JADX INFO: compiled from: ContentInfoCompat.java */
    public static final class e implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final ContentInfo f1575a;

        public e(@NonNull ContentInfo contentInfo) {
            contentInfo.getClass();
            this.f1575a = C0582c.j(contentInfo);
        }

        @Override // E0.C0583d.f
        public final Bundle getExtras() {
            return this.f1575a.getExtras();
        }

        @Override // E0.C0583d.f
        public final int j() {
            return this.f1575a.getSource();
        }

        @Override // E0.C0583d.f
        public final Uri k() {
            return this.f1575a.getLinkUri();
        }

        @NonNull
        public final String toString() {
            return "ContentInfoCompat{" + this.f1575a + "}";
        }

        @Override // E0.C0583d.f
        public final int v() {
            return this.f1575a.getFlags();
        }

        @Override // E0.C0583d.f
        @NonNull
        public final ClipData w() {
            return this.f1575a.getClip();
        }

        @Override // E0.C0583d.f
        @NonNull
        public final ContentInfo x() {
            return this.f1575a;
        }
    }

    /* JADX INFO: renamed from: E0.d$f */
    /* JADX INFO: compiled from: ContentInfoCompat.java */
    public interface f {
        Bundle getExtras();

        int j();

        Uri k();

        int v();

        @NonNull
        ClipData w();

        ContentInfo x();
    }

    /* JADX INFO: renamed from: E0.d$g */
    /* JADX INFO: compiled from: ContentInfoCompat.java */
    public static final class g implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final ClipData f1576a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f1577b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1578c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Uri f1579d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Bundle f1580e;

        public g(C0022d c0022d) {
            ClipData clipData = c0022d.f1570a;
            clipData.getClass();
            this.f1576a = clipData;
            int i10 = c0022d.f1571b;
            D0.f.c(i10, 0, 5, "source");
            this.f1577b = i10;
            int i11 = c0022d.f1572c;
            if ((i11 & 1) == i11) {
                this.f1578c = i11;
                this.f1579d = c0022d.f1573d;
                this.f1580e = c0022d.f1574e;
            } else {
                throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(i11) + ", but only 0x" + Integer.toHexString(1) + " are allowed");
            }
        }

        @Override // E0.C0583d.f
        public final Bundle getExtras() {
            return this.f1580e;
        }

        @Override // E0.C0583d.f
        public final int j() {
            return this.f1577b;
        }

        @Override // E0.C0583d.f
        public final Uri k() {
            return this.f1579d;
        }

        @NonNull
        public final String toString() {
            String strValueOf;
            String str;
            StringBuilder sb2 = new StringBuilder("ContentInfoCompat{clip=");
            sb2.append(this.f1576a.getDescription());
            sb2.append(", source=");
            int i10 = this.f1577b;
            if (i10 == 0) {
                strValueOf = "SOURCE_APP";
            } else if (i10 == 1) {
                strValueOf = "SOURCE_CLIPBOARD";
            } else if (i10 == 2) {
                strValueOf = "SOURCE_INPUT_METHOD";
            } else if (i10 == 3) {
                strValueOf = "SOURCE_DRAG_AND_DROP";
            } else if (i10 != 4) {
                strValueOf = i10 != 5 ? String.valueOf(i10) : "SOURCE_PROCESS_TEXT";
            } else {
                strValueOf = "SOURCE_AUTOFILL";
            }
            sb2.append(strValueOf);
            sb2.append(", flags=");
            int i11 = this.f1578c;
            sb2.append((i11 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i11));
            Uri uri = this.f1579d;
            if (uri == null) {
                str = "";
            } else {
                str = ", hasLinkUri(" + uri.toString().length() + ")";
            }
            sb2.append(str);
            return p246p8.a.h(this.f1580e != null ? ", hasExtras" : "", "}", sb2);
        }

        @Override // E0.C0583d.f
        public final int v() {
            return this.f1578c;
        }

        @Override // E0.C0583d.f
        @NonNull
        public final ClipData w() {
            return this.f1576a;
        }

        @Override // E0.C0583d.f
        public final ContentInfo x() {
            return null;
        }
    }

    public C0583d(@NonNull f fVar) {
        this.f1567a = fVar;
    }

    @NonNull
    public final String toString() {
        return this.f1567a.toString();
    }
}
