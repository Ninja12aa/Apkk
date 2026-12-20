package p071e7;

import V6.l;
import W6.C1253f;
import W6.C1254g;
import android.support.v4.media.session.c;
import androidx.datastore.preferences.protobuf.C1443e;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.proto.KeyData;
import p055d7.B;
import p055d7.C2688j;
import p134i7.u;

/* JADX INFO: compiled from: HmacKeyManager.java */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final B f26783a = new B(f.class, d.class, new C1443e(17));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final B f26784b = new B(f.class, l.class, new c(20));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C2688j f26785c = new C2688j("type.googleapis.com/google.crypto.tink.HmacKey", l.class, KeyData.KeyMaterialType.SYMMETRIC, u.R());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C1253f f26786d = new C1253f();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C1254g f26787e = new C1254g(4);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f26788f = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;

    private g() {
    }
}
