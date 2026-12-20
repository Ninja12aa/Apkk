package X5;

import androidx.annotation.NonNull;
import java.util.Arrays;
import p275r5.C3246o;

/* JADX INFO: renamed from: X5.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1276p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public static final p243p5.a<a> f9512a = new p243p5.a<>("Wallet.API", new A(), new p5.a.g());

    /* JADX INFO: renamed from: X5.p$a */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
    public static final class a implements p5.a.d.InterfaceC0436a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f9513b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f9514c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f9515d;

        /* JADX INFO: renamed from: X5.p$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
        public static final class C0128a {
        }

        private a() {
            this(new C0128a());
        }

        private a(C0128a c0128a) {
            c0128a.getClass();
            this.f9513b = 3;
            this.f9514c = 1;
            this.f9515d = true;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (C3246o.a(Integer.valueOf(this.f9513b), Integer.valueOf(aVar.f9513b)) && C3246o.a(Integer.valueOf(this.f9514c), Integer.valueOf(aVar.f9514c)) && C3246o.a(null, null) && C3246o.a(Boolean.valueOf(this.f9515d), Boolean.valueOf(aVar.f9515d))) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{Integer.valueOf(this.f9513b), Integer.valueOf(this.f9514c), null, Boolean.valueOf(this.f9515d)});
        }
    }

    static {
        new M5.s();
        new M5.b();
        new M5.w();
    }

    private C1276p() {
    }
}
