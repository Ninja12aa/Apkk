package com.google.crypto.tink.config.internal;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class TinkFipsUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Logger f21136a = Logger.getLogger(TinkFipsUtil.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicBoolean f21137b = new AtomicBoolean(false);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static abstract class AlgorithmFipsCompatibility {
        public static final AlgorithmFipsCompatibility ALGORITHM_NOT_FIPS = new AnonymousClass1();
        public static final AlgorithmFipsCompatibility ALGORITHM_REQUIRES_BORINGCRYPTO = new AnonymousClass2();
        private static final /* synthetic */ AlgorithmFipsCompatibility[] $VALUES = $values();

        /* JADX INFO: renamed from: com.google.crypto.tink.config.internal.TinkFipsUtil$AlgorithmFipsCompatibility$1, reason: invalid class name */
        public final enum AnonymousClass1 extends AlgorithmFipsCompatibility {
            public /* synthetic */ AnonymousClass1() {
                this("ALGORITHM_NOT_FIPS", 0);
            }

            private AnonymousClass1(String str, int i10) {
                super(str, i10, 0);
            }

            @Override // com.google.crypto.tink.config.internal.TinkFipsUtil.AlgorithmFipsCompatibility
            public boolean isCompatible() {
                return !TinkFipsUtil.f21137b.get();
            }
        }

        /* JADX INFO: renamed from: com.google.crypto.tink.config.internal.TinkFipsUtil$AlgorithmFipsCompatibility$2, reason: invalid class name */
        public final enum AnonymousClass2 extends AlgorithmFipsCompatibility {
            public /* synthetic */ AnonymousClass2() {
                this("ALGORITHM_REQUIRES_BORINGCRYPTO", 1);
            }

            private AnonymousClass2(String str, int i10) {
                super(str, i10, 0);
            }

            @Override // com.google.crypto.tink.config.internal.TinkFipsUtil.AlgorithmFipsCompatibility
            public boolean isCompatible() {
                Boolean bool;
                if (TinkFipsUtil.f21137b.get()) {
                    try {
                        bool = (Boolean) Class.forName("org.conscrypt.Conscrypt").getMethod("isBoringSslFIPSBuild", null).invoke(null, null);
                    } catch (Exception unused) {
                        TinkFipsUtil.f21136a.info("Conscrypt is not available or does not support checking for FIPS build.");
                        bool = Boolean.FALSE;
                    }
                    if (!bool.booleanValue()) {
                        return false;
                    }
                }
                return true;
            }
        }

        private static /* synthetic */ AlgorithmFipsCompatibility[] $values() {
            return new AlgorithmFipsCompatibility[]{ALGORITHM_NOT_FIPS, ALGORITHM_REQUIRES_BORINGCRYPTO};
        }

        private AlgorithmFipsCompatibility(String str, int i10) {
            super(str, i10);
        }

        public /* synthetic */ AlgorithmFipsCompatibility(String str, int i10, int i11) {
            this(str, i10);
        }

        public static AlgorithmFipsCompatibility valueOf(String str) {
            return (AlgorithmFipsCompatibility) Enum.valueOf(AlgorithmFipsCompatibility.class, str);
        }

        public static AlgorithmFipsCompatibility[] values() {
            return (AlgorithmFipsCompatibility[]) $VALUES.clone();
        }

        public abstract boolean isCompatible();
    }

    private TinkFipsUtil() {
    }
}
