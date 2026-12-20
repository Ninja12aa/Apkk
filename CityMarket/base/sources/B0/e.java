package B0;

import android.util.Base64;
import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: compiled from: FontRequest.java */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f322c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<List<byte[]>> f323d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f324e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f325f;

    public e(@NonNull String str, @NonNull String str2, @NonNull String str3, int i10) {
        str.getClass();
        this.f320a = str;
        str2.getClass();
        this.f321b = str2;
        str3.getClass();
        this.f322c = str3;
        this.f323d = null;
        D0.f.b(i10 != 0);
        this.f324e = i10;
        this.f325f = str + "-" + str2 + "-" + str3;
    }

    public e(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull List<List<byte[]>> list) {
        str.getClass();
        this.f320a = str;
        str2.getClass();
        this.f321b = str2;
        str3.getClass();
        this.f322c = str3;
        list.getClass();
        this.f323d = list;
        this.f324e = 0;
        this.f325f = str + "-" + str2 + "-" + str3;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("FontRequest {mProviderAuthority: " + this.f320a + ", mProviderPackage: " + this.f321b + ", mQuery: " + this.f322c + ", mCertificates:");
        int i10 = 0;
        while (true) {
            List<List<byte[]>> list = this.f323d;
            if (i10 >= list.size()) {
                sb2.append("}");
                sb2.append("mCertificatesArray: " + this.f324e);
                return sb2.toString();
            }
            sb2.append(" [");
            List<byte[]> list2 = list.get(i10);
            for (int i11 = 0; i11 < list2.size(); i11++) {
                sb2.append(" \"");
                sb2.append(Base64.encodeToString(list2.get(i11), 0));
                sb2.append("\"");
            }
            sb2.append(" ]");
            i10++;
        }
    }
}
