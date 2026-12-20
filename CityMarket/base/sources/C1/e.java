package C1;

import java.util.HashSet;

/* JADX INFO: compiled from: StartupApiFeature.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashSet f952a = new HashSet();

    /* JADX INFO: compiled from: StartupApiFeature.java */
    public static class a extends e {
        public a(String str, String str2) {
            super(str, str2);
        }
    }

    /* JADX INFO: compiled from: StartupApiFeature.java */
    public static class b extends e {
        public b(String str, String str2) {
            super(str, str2);
        }
    }

    public e(String str, String str2) {
        f952a.add(this);
    }
}
