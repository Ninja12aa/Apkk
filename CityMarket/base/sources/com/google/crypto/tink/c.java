package com.google.crypto.tink;

import com.google.crypto.tink.shaded.protobuf.AbstractC2416i;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: ProtoKeySerialization.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC2416i f21119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f21120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f21121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f21122e;

    /* JADX INFO: compiled from: ProtoKeySerialization.java */
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f21123b = new a("UNKNOWN_KEYMATERIAL");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f21124c = new a("SYMMETRIC");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f21125d = new a("ASYMMETRIC_PRIVATE");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f21126e = new a("ASYMMETRIC_PUBLIC");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a f21127f = new a("REMOTE");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f21128a;

        private a(String str) {
            this.f21128a = str;
        }

        public final String toString() {
            return this.f21128a;
        }
    }

    /* JADX INFO: compiled from: ProtoKeySerialization.java */
    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f21129b = new b("UNKNOWN_PREFIX");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f21130c = new b("TINK");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final b f21131d = new b("LEGACY");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final b f21132e = new b("RAW");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final b f21133f = new b("CRUNCHY");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final b f21134g = new b("WITH_ID_REQUIREMENT");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f21135a;

        private b(String str) {
            this.f21135a = str;
        }

        public final String toString() {
            return this.f21135a;
        }
    }

    private c(String str, AbstractC2416i abstractC2416i, a aVar, b bVar, Integer num) {
        this.f21118a = str;
        this.f21119b = abstractC2416i;
        this.f21120c = aVar;
        this.f21121d = bVar;
        this.f21122e = num;
    }

    public static c a(String str, AbstractC2416i abstractC2416i, a aVar, b bVar, Integer num) throws GeneralSecurityException {
        if (num != null && bVar.equals(b.f21132e)) {
            throw new GeneralSecurityException("Cannot set idRequirement for OutputPrefixType RAW");
        }
        if (num == null && !bVar.equals(b.f21132e)) {
            throw new GeneralSecurityException("Cannot have null idRequirement unless OutputPrefixType is RAW");
        }
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt < '!' || cCharAt > '~') {
                throw new GeneralSecurityException("typeURL " + str + " contains non-ascii character at position " + i10);
            }
        }
        return new c(str, abstractC2416i, aVar, bVar, num);
    }
}
