package N4;

import androidx.datastore.preferences.protobuf.C1443e;
import java.util.Arrays;

/* JADX INFO: compiled from: MissingLibraryException.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends RuntimeException {
    /* JADX WARN: Illegal instructions before constructor call */
    public b(String str, String[] strArr, String[] strArr2) {
        StringBuilder sbQ = C1443e.q("Could not find '", str, "'. Looked for: ");
        sbQ.append(Arrays.toString(strArr));
        sbQ.append(", but only found: ");
        super(p246p8.a.h(Arrays.toString(strArr2), ".", sbQ));
    }
}
