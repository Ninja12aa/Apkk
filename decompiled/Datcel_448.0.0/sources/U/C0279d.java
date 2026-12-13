package U;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Locale;
import org.apache.tika.utils.StringUtils;

/* renamed from: U.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0279d implements InterfaceC0278c, InterfaceC0280e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6667a = 0;

    /* renamed from: b, reason: collision with root package name */
    public ClipData f6668b;

    /* renamed from: c, reason: collision with root package name */
    public int f6669c;

    /* renamed from: d, reason: collision with root package name */
    public int f6670d;

    /* renamed from: e, reason: collision with root package name */
    public Uri f6671e;

    /* renamed from: f, reason: collision with root package name */
    public Bundle f6672f;

    public /* synthetic */ C0279d() {
    }

    @Override // U.InterfaceC0280e
    public ClipData a() {
        return this.f6668b;
    }

    @Override // U.InterfaceC0280e
    public int b() {
        return this.f6670d;
    }

    @Override // U.InterfaceC0278c
    public C0281f build() {
        return new C0281f(new C0279d(this));
    }

    @Override // U.InterfaceC0280e
    public ContentInfo c() {
        return null;
    }

    @Override // U.InterfaceC0280e
    public int d() {
        return this.f6669c;
    }

    @Override // U.InterfaceC0278c
    public void e(Bundle bundle) {
        this.f6672f = bundle;
    }

    @Override // U.InterfaceC0278c
    public void g(Uri uri) {
        this.f6671e = uri;
    }

    @Override // U.InterfaceC0278c
    public void j(int i9) {
        this.f6670d = i9;
    }

    public String toString() {
        String str;
        switch (this.f6667a) {
            case 1:
                StringBuilder sb = new StringBuilder("ContentInfoCompat{clip=");
                sb.append(this.f6668b.getDescription());
                sb.append(", source=");
                int i9 = this.f6669c;
                sb.append(i9 != 0 ? i9 != 1 ? i9 != 2 ? i9 != 3 ? i9 != 4 ? i9 != 5 ? String.valueOf(i9) : "SOURCE_PROCESS_TEXT" : "SOURCE_AUTOFILL" : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP");
                sb.append(", flags=");
                int i10 = this.f6670d;
                sb.append((i10 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i10));
                String str2 = StringUtils.EMPTY;
                Uri uri = this.f6671e;
                if (uri == null) {
                    str = StringUtils.EMPTY;
                } else {
                    str = ", hasLinkUri(" + uri.toString().length() + ")";
                }
                sb.append(str);
                if (this.f6672f != null) {
                    str2 = ", hasExtras";
                }
                return B2.v.n(sb, str2, "}");
            default:
                return super.toString();
        }
    }

    public C0279d(C0279d c0279d) {
        ClipData clipData = c0279d.f6668b;
        clipData.getClass();
        this.f6668b = clipData;
        int i9 = c0279d.f6669c;
        if (i9 < 0) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException("source is out of range of [0, 5] (too low)");
        }
        if (i9 > 5) {
            Locale locale2 = Locale.US;
            throw new IllegalArgumentException("source is out of range of [0, 5] (too high)");
        }
        this.f6669c = i9;
        int i10 = c0279d.f6670d;
        if ((i10 & 1) == i10) {
            this.f6670d = i10;
            this.f6671e = c0279d.f6671e;
            this.f6672f = c0279d.f6672f;
        } else {
            throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(i10) + ", but only 0x" + Integer.toHexString(1) + " are allowed");
        }
    }
}
