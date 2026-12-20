package p055d7;

import com.google.crypto.tink.c;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.OutputPrefixType;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: ProtoConversions.java */
/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: compiled from: ProtoConversions.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f26504a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f26505b;

        static {
            int[] iArr = new int[OutputPrefixType.values().length];
            f26505b = iArr;
            try {
                iArr[OutputPrefixType.UNKNOWN_PREFIX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26505b[OutputPrefixType.TINK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f26505b[OutputPrefixType.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f26505b[OutputPrefixType.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f26505b[OutputPrefixType.CRUNCHY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f26505b[OutputPrefixType.WITH_ID_REQUIREMENT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f26505b[OutputPrefixType.UNRECOGNIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr2 = new int[KeyData.KeyMaterialType.values().length];
            f26504a = iArr2;
            try {
                iArr2[KeyData.KeyMaterialType.UNKNOWN_KEYMATERIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f26504a[KeyData.KeyMaterialType.SYMMETRIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f26504a[KeyData.KeyMaterialType.ASYMMETRIC_PRIVATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f26504a[KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f26504a[KeyData.KeyMaterialType.REMOTE.ordinal()] = 5;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f26504a[KeyData.KeyMaterialType.UNRECOGNIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    private F() {
    }

    public static c.a a(KeyData.KeyMaterialType keyMaterialType) throws GeneralSecurityException {
        switch (a.f26504a[keyMaterialType.ordinal()]) {
            case 1:
                return c.a.f21123b;
            case 2:
                return c.a.f21124c;
            case 3:
                return c.a.f21125d;
            case 4:
                return c.a.f21126e;
            case 5:
                return c.a.f21127f;
            case 6:
                throw new GeneralSecurityException("Unknown KeyMaterialType: ".concat(String.valueOf(keyMaterialType)));
            default:
                throw new GeneralSecurityException("Unknown KeyMaterialType: ".concat(String.valueOf(keyMaterialType)));
        }
    }

    public static c.b b(OutputPrefixType outputPrefixType) throws GeneralSecurityException {
        switch (a.f26505b[outputPrefixType.ordinal()]) {
            case 1:
                return c.b.f21129b;
            case 2:
                return c.b.f21130c;
            case 3:
                return c.b.f21131d;
            case 4:
                return c.b.f21132e;
            case 5:
                return c.b.f21133f;
            case 6:
                return c.b.f21134g;
            case 7:
                throw new GeneralSecurityException("Unknown OutputPrefixType: ".concat(String.valueOf(outputPrefixType)));
            default:
                throw new GeneralSecurityException("Unknown OutputPrefixType: ".concat(String.valueOf(outputPrefixType)));
        }
    }

    public static p166k7.a c(c.b bVar, Integer num) throws GeneralSecurityException {
        if (bVar == c.b.f21132e) {
            if (num == null) {
                return v.f26556a;
            }
            throw new GeneralSecurityException("RAW output prefix type cannot have an id requirement");
        }
        if (num == null) {
            throw new GeneralSecurityException(android.support.v4.media.session.c.k("idRequirement must be non-null for ", String.valueOf(bVar), " type"));
        }
        if (bVar == c.b.f21130c) {
            return v.b(num.intValue());
        }
        if (bVar == c.b.f21131d || bVar == c.b.f21133f) {
            return v.a(num.intValue());
        }
        throw new GeneralSecurityException("Unknown OutputPrefixType: ".concat(String.valueOf(bVar)));
    }

    public static KeyData.KeyMaterialType d(c.a aVar) {
        if (aVar.equals(c.a.f21123b)) {
            return KeyData.KeyMaterialType.UNKNOWN_KEYMATERIAL;
        }
        if (aVar.equals(c.a.f21124c)) {
            return KeyData.KeyMaterialType.SYMMETRIC;
        }
        if (aVar.equals(c.a.f21125d)) {
            return KeyData.KeyMaterialType.ASYMMETRIC_PRIVATE;
        }
        if (aVar.equals(c.a.f21126e)) {
            return KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC;
        }
        if (aVar.equals(c.a.f21127f)) {
            return KeyData.KeyMaterialType.REMOTE;
        }
        throw new GeneralSecurityException("Unknown KeyMaterialType: ".concat(String.valueOf(aVar)));
    }

    public static OutputPrefixType e(c.b bVar) {
        if (bVar.equals(c.b.f21129b)) {
            return OutputPrefixType.UNKNOWN_PREFIX;
        }
        if (bVar.equals(c.b.f21130c)) {
            return OutputPrefixType.TINK;
        }
        if (bVar.equals(c.b.f21131d)) {
            return OutputPrefixType.LEGACY;
        }
        if (bVar.equals(c.b.f21132e)) {
            return OutputPrefixType.RAW;
        }
        if (bVar.equals(c.b.f21133f)) {
            return OutputPrefixType.CRUNCHY;
        }
        if (bVar.equals(c.b.f21134g)) {
            return OutputPrefixType.WITH_ID_REQUIREMENT;
        }
        throw new GeneralSecurityException("Unknown OutputPrefixType: ".concat(String.valueOf(bVar)));
    }
}
