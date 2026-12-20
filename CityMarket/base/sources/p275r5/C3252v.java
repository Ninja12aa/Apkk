package p275r5;

import androidx.annotation.NonNull;
import java.util.Arrays;

/* JADX INFO: renamed from: r5.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public class C3252v implements p5.a.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public static final C3252v f35650c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f35651b;

    /* JADX INFO: renamed from: r5.v$a */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f35652a;

        private a() {
            throw null;
        }

        public /* synthetic */ a(byte[] bArr) {
        }
    }

    static {
        byte[] bArr = null;
        f35650c = new C3252v(new a(bArr).f35652a, bArr);
    }

    public /* synthetic */ C3252v(String str, byte[] bArr) {
        this.f35651b = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C3252v) {
            return C3246o.a(this.f35651b, ((C3252v) obj).f35651b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f35651b});
    }
}
