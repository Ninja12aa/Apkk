package O;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: EncoderProfilesProvider.java */
/* JADX INFO: loaded from: classes.dex */
public interface M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List<Integer> f5305a;

    /* JADX INFO: compiled from: EncoderProfilesProvider.java */
    public class a implements M {
        @Override // O.M
        public final boolean a(int i10) {
            return false;
        }

        @Override // O.M
        public final N b(int i10) {
            return null;
        }
    }

    static {
        new a();
        f5305a = Collections.unmodifiableList(Arrays.asList(13, 10, 8, 11, 6, 5, 4, 9, 3, 7, 2));
    }

    boolean a(int i10);

    N b(int i10);
}
