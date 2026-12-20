package com.medallia.digital.mobilesdk;

import com.medallia.digital.mobilesdk.MDExternalError;

/* loaded from: classes3.dex */
class f4 extends y2 {

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'd' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    static final class a {
        public static final a A;
        public static final a B;
        public static final a C;
        public static final a D;
        public static final a E;
        public static final a F;
        public static final a G;
        public static final a H;
        public static final a I;
        public static final a J;
        public static final a K;
        public static final a L;
        public static final a M;
        public static final a N;
        public static final a O;
        public static final a P;
        public static final a Q;
        public static final a R;
        public static final a S;
        public static final a T;
        public static final a U;
        public static final a V;
        public static final a W;
        public static final a X;
        public static final a Y;
        public static final a Z;

        /* renamed from: a0, reason: collision with root package name */
        public static final a f23379a0;

        /* renamed from: b0, reason: collision with root package name */
        public static final a f23380b0;

        /* renamed from: c0, reason: collision with root package name */
        public static final a f23381c0;

        /* renamed from: d, reason: collision with root package name */
        public static final a f23382d;

        /* renamed from: d0, reason: collision with root package name */
        public static final a f23383d0;

        /* renamed from: e, reason: collision with root package name */
        public static final a f23384e;

        /* renamed from: e0, reason: collision with root package name */
        public static final a f23385e0;

        /* renamed from: f, reason: collision with root package name */
        public static final a f23386f;

        /* renamed from: f0, reason: collision with root package name */
        private static final /* synthetic */ a[] f23387f0;

        /* renamed from: g, reason: collision with root package name */
        public static final a f23388g;

        /* renamed from: h, reason: collision with root package name */
        public static final a f23389h;

        /* renamed from: i, reason: collision with root package name */
        public static final a f23390i;

        /* renamed from: j, reason: collision with root package name */
        public static final a f23391j;

        /* renamed from: k, reason: collision with root package name */
        public static final a f23392k;

        /* renamed from: l, reason: collision with root package name */
        public static final a f23393l;

        /* renamed from: m, reason: collision with root package name */
        public static final a f23394m;

        /* renamed from: n, reason: collision with root package name */
        public static final a f23395n;

        /* renamed from: o, reason: collision with root package name */
        public static final a f23396o;

        /* renamed from: p, reason: collision with root package name */
        public static final a f23397p;

        /* renamed from: q, reason: collision with root package name */
        public static final a f23398q;

        /* renamed from: r, reason: collision with root package name */
        public static final a f23399r;

        /* renamed from: s, reason: collision with root package name */
        public static final a f23400s;

        /* renamed from: t, reason: collision with root package name */
        public static final a f23401t;

        /* renamed from: u, reason: collision with root package name */
        public static final a f23402u;

        /* renamed from: v, reason: collision with root package name */
        public static final a f23403v;

        /* renamed from: w, reason: collision with root package name */
        public static final a f23404w;

        /* renamed from: x, reason: collision with root package name */
        public static final a f23405x;

        /* renamed from: y, reason: collision with root package name */
        public static final a f23406y;

        /* renamed from: z, reason: collision with root package name */
        public static final a f23407z;

        /* renamed from: a, reason: collision with root package name */
        private final int f23408a;

        /* renamed from: b, reason: collision with root package name */
        private final String f23409b;

        /* renamed from: c, reason: collision with root package name */
        private final MDExternalError.ExternalError f23410c;

        static {
            MDExternalError.ExternalError externalError = MDExternalError.ExternalError.API_TOKEN_NOT_VALID;
            a aVar = new a("API_TOKEN_PARSE_ERROR", 0, 2001, externalError, "Could not parse ApiToken");
            f23382d = aVar;
            MDExternalError.ExternalError externalError2 = MDExternalError.ExternalError.AUTHORIZATION_FAILED_20;
            a aVar2 = new a("API_TOKEN_PROPERTY_ID_NO_DATA", 1, 2002, externalError2, "Property id is missing");
            f23384e = aVar2;
            a aVar3 = new a("API_TOKEN_TOKEN_FIELD_NO_DATA", 2, 2003, externalError2, "Token data is missing");
            f23386f = aVar3;
            a aVar4 = new a("EMPTY_AUTH_GW", 3, 2004, externalError2, "Auth url is missing");
            f23388g = aVar4;
            a aVar5 = new a("EMPTY_AUTH_GW_1", 4, 20041, MDExternalError.ExternalError.AUTHORIZATION_FAILED_17, "Auth url is missing");
            f23389h = aVar5;
            a aVar6 = new a("AUTH_NETWORK_ERROR", 5, 2005, MDExternalError.ExternalError.NO_INTERNET_CONNECTION_AVAILABLE, "Authenticate network error");
            f23390i = aVar6;
            a aVar7 = new a("AUTH_NETWORK_ERROR_1", 6, 20051, MDExternalError.ExternalError.NO_INTERNET_CONNECTION_AVAILABLE_11, "Authenticate network error");
            f23391j = aVar7;
            MDExternalError.ExternalError externalError3 = MDExternalError.ExternalError.REQUEST_TIMEOUT;
            a aVar8 = new a("AUTH_TIMEOUT", 7, 2006, externalError3, "Authenticate timeout error");
            f23392k = aVar8;
            a aVar9 = new a("API_TOKEN_EMPTY", 8, 2007, externalError, "Api token is empty");
            f23393l = aVar9;
            a aVar10 = new a("ACCESS_TOKEN_PARSE_LOCAL", 9, 2020, MDExternalError.ExternalError.AUTHORIZATION_FAILED_18, "Could not parse AccessToken");
            f23394m = aVar10;
            a aVar11 = new a("ACCESS_TOKEN_PARSE", 10, 2021, MDExternalError.ExternalError.AUTHORIZATION_FAILED_19, "Could not parse AccessToken");
            f23395n = aVar11;
            a aVar12 = new a("GET_CONFIG_EMPTY_ENDPOINT", 11, 2022, externalError2, "Get config url is missing");
            f23396o = aVar12;
            a aVar13 = new a("ACCESS_PROPERTY_ID_NO_DATA", 12, 2023, externalError2, "Property id is missing");
            f23397p = aVar13;
            a aVar14 = new a("CREATION_DATE_NO_DATA", 13, 2024, externalError2, "Create time is missing");
            f23398q = aVar14;
            a aVar15 = new a("TTL_NO_DATA", 14, 2025, externalError2, "Ttl is missing");
            f23399r = aVar15;
            a aVar16 = new a("ACCESS_TOKEN_TOKEN_FIELD_NO_DATA", 15, 2026, externalError2, "Token data is missing");
            f23400s = aVar16;
            a aVar17 = new a("ACCESS_TOKEN_EMPTY", 16, 2027, externalError, "Access token is empty");
            f23401t = aVar17;
            a aVar18 = new a("UUID_EMPTY", 17, 2028, null, "UUID is empty");
            f23402u = aVar18;
            a aVar19 = new a("RESOURCE_EMPTY_ENDPOINT", 18, 2029, null, "Resource endpoint is missing");
            f23403v = aVar19;
            MDExternalError.ExternalError externalError4 = MDExternalError.ExternalError.SERVER_COM_ERROR;
            a aVar20 = new a("GET_CONFIG_ERROR", 19, 2041, externalError4, "Get configuration error");
            f23404w = aVar20;
            a aVar21 = new a("CONFIGURATION_TIMEOUT", 20, 2042, externalError3, "Configuration timeout");
            f23405x = aVar21;
            a aVar22 = new a("CONFIGURATION", 21, 2043, externalError4, "Could not create configuration");
            f23406y = aVar22;
            a aVar23 = new a("EMPTY_CONFIGURATION", 22, 2044, externalError4, "Configuration is empty");
            f23407z = aVar23;
            a aVar24 = new a("LOCAL_CONFIGURATION_IS_NOT_AVAILABLE", 23, 2045, MDExternalError.ExternalError.UNSPECIFIED_CONFIGURATION_ERROR_13, "Local configuration file is not available");
            A = aVar24;
            a aVar25 = new a("LOCAL_CONFIGURATION_TS_IS_NOT_AVAILABLE", 24, 2046, MDExternalError.ExternalError.UNSPECIFIED_CONFIGURATION_ERROR_14, "Local configuration timestamp is not available");
            B = aVar25;
            a aVar26 = new a("LOCAL_CONFIGURATION_IS_EXPIRED", 25, 2047, MDExternalError.ExternalError.UNSPECIFIED_CONFIGURATION_ERROR_15, "Local configuration is expired");
            C = aVar26;
            a aVar27 = new a("REMOTE_CONFIGURATION_AUTH_FAILED", 26, 2048, MDExternalError.ExternalError.UNSPECIFIED_CONFIGURATION_ERROR_16, "Remote configuration authentication failed");
            D = aVar27;
            a aVar28 = new a("REMOTE_CONFIGURATION_IS_CORRUPTED", 27, 2049, null, "Remote configuration is corrupted or not available");
            E = aVar28;
            a aVar29 = new a("SUBMIT_FEEDBACK_ERROR", 28, 2161, null, "Submit feedback error");
            F = aVar29;
            a aVar30 = new a("FEEDBACK_TIMEOUT", 29, 2162, externalError3, "Feedback timeout");
            G = aVar30;
            a aVar31 = new a("FEEDBACK_PARSE_ERROR", 30, 2163, null, "Could not parse feedback");
            H = aVar31;
            a aVar32 = new a("SUBMIT_FEEDBACK_EMPTY_ENDPOINT", 31, 2164, null, "Empty submit feedback endpoint");
            I = aVar32;
            a aVar33 = new a("EMPTY_FEEDBACK", 32, 2165, null, "Feedback contains no data");
            J = aVar33;
            a aVar34 = new a("DESERIALIZE_FEEDBACK", 33, 2166, null, "Deserialize Feedback failed");
            K = aVar34;
            a aVar35 = new a("DESERIALIZE_FEEDBACK_PAYLOAD", 34, 2167, null, "Deserialize Feedback payload failed");
            L = aVar35;
            a aVar36 = new a("SUBMIT_ANALYTICS_ERROR", 35, 2171, null, "Submit analytics error");
            M = aVar36;
            a aVar37 = new a("SUBMIT_ANALYTICS_EMPTY_ENDPOINT", 36, 2172, null, "Empty submit analytics endpoint");
            N = aVar37;
            a aVar38 = new a("SUBMIT_ANALYTICS_ABOVE_MAX_SIZE", 37, 2173, null, "Analytics elements is above max size element");
            O = aVar38;
            a aVar39 = new a("GET_RESOURCE_ERROR", 38, 2181, null, "Get resource failed");
            P = aVar39;
            a aVar40 = new a("GET_RESOURCE_TIMEOUT", 39, 2182, externalError3, "Get resource timeout");
            Q = aVar40;
            a aVar41 = new a("NO_INTERNET_CONNECTION_AVAILABLE", 40, 2183, MDExternalError.ExternalError.NO_INTERNET_CONNECTION_AVAILABLE_13, "Internet connection is not available");
            R = aVar41;
            a aVar42 = new a("LL_GET_PRESIGNED_URL_ERROR", 41, 2401, null, "LL get presigned Url error");
            S = aVar42;
            a aVar43 = new a("LL_UPLOADING_MEDIA_ERROR", 42, 2402, null, "LL uploading media error");
            T = aVar43;
            a aVar44 = new a("LL_PROCESSING_MEDIA_ERROR", 43, 2403, null, "LL processing media error");
            U = aVar44;
            a aVar45 = new a("LL_PROCESSING_MEDIA_END_POINT", 44, 2404, null, "Empty process media endpoint");
            V = aVar45;
            a aVar46 = new a("LL_EMPTY_MEDIA_DATA_OBJECT", 45, 2405, null, "Empty media data object");
            W = aVar46;
            a aVar47 = new a("LL_SUBMIT_MEDIA_FEEDBACK_FAILED", 46, 2406, null, "Submit media feedback failed");
            X = aVar47;
            a aVar48 = new a("SUBMIT_MEDIA_FEEDBACK_EMPTY_ENDPOINT", 47, 2407, null, "Submit media feedback empty endpoint");
            Y = aVar48;
            a aVar49 = new a("LL_NO_CONNECTION_AVAILABLE", 48, 2408, null, "Error no Connection Available");
            Z = aVar49;
            a aVar50 = new a("QUARANTINE_VALIDATION_ERROR", 49, 2501, null, "Quarantine Validation Error");
            f23379a0 = aVar50;
            a aVar51 = new a("QUARANTINE_VALIDATION_EMPTY_ENDPOINT", 50, 2502, null, "Quarantine Validation Empty Endpoint Error");
            f23380b0 = aVar51;
            a aVar52 = new a("QUARANTINE_VALIDATION_TIMEOUT", 51, 2503, null, "Quarantine Validation TIMEOUT");
            f23381c0 = aVar52;
            a aVar53 = new a("QUARANTINE_C_UUID_EMPTY_ENDPOINT", 52, 2504, null, "Quarantine CUUID Empty Endpoint Error");
            f23383d0 = aVar53;
            a aVar54 = new a("QUARANTINE_NETWORK_ERROR", 53, 2505, MDExternalError.ExternalError.NO_INTERNET_CONNECTION_AVAILABLE_14, "Internet connection is not available");
            f23385e0 = aVar54;
            f23387f0 = new a[]{aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, aVar10, aVar11, aVar12, aVar13, aVar14, aVar15, aVar16, aVar17, aVar18, aVar19, aVar20, aVar21, aVar22, aVar23, aVar24, aVar25, aVar26, aVar27, aVar28, aVar29, aVar30, aVar31, aVar32, aVar33, aVar34, aVar35, aVar36, aVar37, aVar38, aVar39, aVar40, aVar41, aVar42, aVar43, aVar44, aVar45, aVar46, aVar47, aVar48, aVar49, aVar50, aVar51, aVar52, aVar53, aVar54};
        }

        private a(String str, int i10, int i11, MDExternalError.ExternalError externalError, String str2) {
            this.f23408a = i11;
            this.f23409b = str2;
            this.f23410c = externalError;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f23387f0.clone();
        }

        public int a() {
            return this.f23408a;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f23409b;
        }

        public String b() {
            return this.f23409b;
        }
    }

    protected f4(a aVar) {
        super(aVar.f23408a, aVar.f23410c, aVar.f23409b);
    }
}
