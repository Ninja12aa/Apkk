package androidx.datastore.preferences.protobuf;

import java.util.List;

/* JADX INFO: compiled from: UninitializedMessageException.java */
/* JADX INFO: loaded from: classes.dex */
public class l0 extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<String> f14784a;

    public l0(Q q10) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public l0(List<String> list) {
        StringBuilder sb2 = new StringBuilder("Message missing required fields: ");
        boolean z10 = true;
        for (String str : list) {
            if (z10) {
                z10 = false;
            } else {
                sb2.append(", ");
            }
            sb2.append(str);
        }
        super(sb2.toString());
        this.f14784a = list;
    }
}
