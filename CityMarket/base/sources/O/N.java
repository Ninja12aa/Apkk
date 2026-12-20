package O;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: EncoderProfilesProxy.java */
/* JADX INFO: loaded from: classes.dex */
public interface N {

    /* JADX INFO: compiled from: EncoderProfilesProxy.java */
    public static abstract class a {
        public abstract int a();

        public abstract int b();

        public abstract int c();

        public abstract String d();

        public abstract int e();

        public abstract int f();
    }

    /* JADX INFO: compiled from: EncoderProfilesProxy.java */
    public static abstract class b implements N {
        public static C0956g b(int i10, int i11, ArrayList arrayList, ArrayList arrayList2) {
            return new C0956g(i10, i11, Collections.unmodifiableList(new ArrayList(arrayList)), Collections.unmodifiableList(new ArrayList(arrayList2)));
        }
    }

    /* JADX INFO: compiled from: EncoderProfilesProxy.java */
    public static abstract class c {
        public abstract int a();

        public abstract int b();

        public abstract int c();

        public abstract int d();

        public abstract int e();

        public abstract int f();

        public abstract int g();

        public abstract String h();

        public abstract int i();

        public abstract int j();
    }

    List<c> a();
}
