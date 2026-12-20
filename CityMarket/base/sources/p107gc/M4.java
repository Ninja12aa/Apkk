package p107gc;

import com.usdk_nimbusds.jose.jwk.KeyOperation;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class M4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map<G4, Set<KeyOperation>> f27880a;

    static {
        HashMap map = new HashMap();
        map.put(G4.f27729b, new HashSet(Arrays.asList(KeyOperation.SIGN, KeyOperation.VERIFY)));
        map.put(G4.f27730c, new HashSet(Arrays.asList(KeyOperation.ENCRYPT, KeyOperation.DECRYPT, KeyOperation.WRAP_KEY, KeyOperation.UNWRAP_KEY)));
        f27880a = Collections.unmodifiableMap(map);
    }
}
