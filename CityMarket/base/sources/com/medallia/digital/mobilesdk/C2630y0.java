package com.medallia.digital.mobilesdk;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.y0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2630y0 {

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.y0$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f25433a;

        static {
            int[] iArr = new int[ValueType.values().length];
            f25433a = iArr;
            try {
                iArr[ValueType.TypeInteger.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25433a[ValueType.TypeLong.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25433a[ValueType.TypeString.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f25433a[ValueType.TypeDouble.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f25433a[ValueType.TypeBoolean.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.y0$b */
    public enum b {
        sdkInit,
        updateConfiguration,
        enableIntercept,
        backToForeground,
        customParameters,
        evaluationTimerFG,
        evaluationTimerBG,
        declineInvitation,
        dxaScreenName,
        mxoInteractionName,
        mxoWebviewUrl
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.y0$c */
    public enum c {
        TRIGGER_RULES,
        NEXT_EVALUATION;

        public static c a(String str) {
            if (str == null) {
                return null;
            }
            String upperCase = str.toUpperCase();
            upperCase.getClass();
            if (upperCase.equals("TRIGGER_RULES")) {
                return TRIGGER_RULES;
            }
            if (upperCase.equals("NEXT_EVALUATION")) {
                return NEXT_EVALUATION;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.y0$d */
    public enum d {
        FOREGROUND,
        BACKGROUND;

        public static d a(String str) {
            if (str == null) {
                return null;
            }
            String upperCase = str.toUpperCase();
            upperCase.getClass();
            if (upperCase.equals("FOREGROUND")) {
                return FOREGROUND;
            }
            if (upperCase.equals("BACKGROUND")) {
                return BACKGROUND;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.y0$e */
    public enum e {
        GREATER_THAN,
        SMALLER_THAN,
        EQUALS,
        DOES_NOT_EQUAL,
        MATCH,
        CONTAINS,
        HAS_VALUE,
        ENDS_WITH,
        STARTS_WITH,
        DOES_NOT_CONTAIN,
        DIFF;

        public static e a(String str) {
            if (str == null) {
                return null;
            }
            String upperCase = str.replaceAll("([a-z])([A-Z]+)", "$1_$2").toUpperCase();
            upperCase.getClass();
            switch (upperCase) {
                case "DOES_NOT_EQUAL":
                    return DOES_NOT_EQUAL;
                case "HAS_VALUE":
                    return HAS_VALUE;
                case "SMALLER_THAN":
                    return SMALLER_THAN;
                case "DIFF":
                    return DIFF;
                case "MATCH":
                    return MATCH;
                case "DOES_NOT_CONTAIN":
                    return DOES_NOT_CONTAIN;
                case "CONTAINS":
                    return CONTAINS;
                case "GREATER_THAN":
                    return GREATER_THAN;
                case "ENDS_WITH":
                    return ENDS_WITH;
                case "STARTS_WITH":
                    return STARTS_WITH;
                case "EQUALS":
                    return EQUALS;
                default:
                    return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.y0$f */
    public enum f {
        OR,
        AND,
        MIN,
        MAX;

        public static f a(String str) {
            if (str == null) {
                return null;
            }
            String upperCase = str.toUpperCase();
            upperCase.getClass();
            switch (upperCase) {
                case "OR":
                    return OR;
                case "AND":
                    return AND;
                case "MAX":
                    return MAX;
                case "MIN":
                    return MIN;
                default:
                    return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.y0$g */
    public enum g {
        MULT,
        ADD,
        SUBSTRACT,
        DIVIDE,
        LOWER_CASE,
        UPPER_CASE,
        ABS;

        public static g a(String str) {
            str.getClass();
            switch (str) {
                case "UPPER_CASE":
                    return UPPER_CASE;
                case "SUBSTRACT":
                    return SUBSTRACT;
                case "ABS":
                    return ABS;
                case "ADD":
                    return ADD;
                case "MULT":
                    return MULT;
                case "LOWER_CASE":
                    return LOWER_CASE;
                case "DIVIDE":
                    return DIVIDE;
                default:
                    return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.y0$h */
    public enum h {
        TIME_NOW;

        public static h a(String str) {
            if (str == null) {
                return null;
            }
            String upperCase = str.toUpperCase();
            upperCase.getClass();
            if (upperCase.equals("TIME_NOW")) {
                return TIME_NOW;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.y0$i */
    public static class i {

        /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.y0$i$a */
        public enum a {
            DXA_SCREEN_NAME;

            public static a a(String str) {
                if (str != null && str.equals("DXAScreenName")) {
                    return DXA_SCREEN_NAME;
                }
                return null;
            }
        }

        /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.y0$i$b */
        public enum b {
            MXO_INTERACTION_NAME,
            MXO_WEB_VIEW_URL;

            public static b a(String str) {
                if (str == null) {
                    return null;
                }
                if (str.equals("MXOInteractionName")) {
                    return MXO_INTERACTION_NAME;
                }
                if (str.equals("MXOWebViewURL")) {
                    return MXO_WEB_VIEW_URL;
                }
                return null;
            }
        }

        /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.y0$i$c */
        public enum c {
            DXA,
            MXO;

            public static c a(String str) {
                if (str == null) {
                    return null;
                }
                if (str.equals("DXA")) {
                    return DXA;
                }
                if (str.equals("MXO")) {
                    return MXO;
                }
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.y0$j */
    public enum j {
        VALUE,
        TIMESTAMP;

        public static j a(String str) {
            if (str == null) {
                return null;
            }
            String upperCase = str.toUpperCase();
            upperCase.getClass();
            if (upperCase.equals("TIMESTAMP")) {
                return TIMESTAMP;
            }
            if (upperCase.equals("VALUE")) {
                return VALUE;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.y0$k */
    public enum k {
        USER_JOURNEY,
        OS,
        CUSTOM_PARAM,
        OCQ_RULE,
        SDKS_BRIDGE;

        public static k a(String str) {
            if (str == null) {
                return null;
            }
            switch (str) {
                case "USER_JOURNEY":
                    return USER_JOURNEY;
                case "CUSTOM_PARAM":
                    return CUSTOM_PARAM;
                case "OS":
                    return OS;
                case "SDKS_BRIDGE":
                    return SDKS_BRIDGE;
                case "OCQ_RULE":
                    return OCQ_RULE;
                default:
                    return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.y0$l */
    public enum l {
        INTEGER,
        STRING,
        DOUBLE,
        BOOLEAN;

        public static l a(ValueType valueType) {
            if (valueType == null) {
                return null;
            }
            int i10 = a.f25433a[valueType.ordinal()];
            if (i10 == 1 || i10 == 2) {
                return INTEGER;
            }
            if (i10 == 3) {
                return STRING;
            }
            if (i10 == 4) {
                return DOUBLE;
            }
            if (i10 != 5) {
                return null;
            }
            return BOOLEAN;
        }

        public static l a(String str) {
            if (str == null) {
                return null;
            }
            String upperCase = str.toUpperCase();
            upperCase.getClass();
            switch (upperCase) {
                case "STRING":
                    return STRING;
                case "INTEGER":
                    return INTEGER;
                case "BOOLEAN":
                    return BOOLEAN;
                case "DOUBLE":
                    return DOUBLE;
                default:
                    return null;
            }
        }
    }

    public static ArrayList<d> a(b bVar) {
        ArrayList<d> arrayList = new ArrayList<>();
        switch (bVar) {
            case sdkInit:
            case updateConfiguration:
            case backToForeground:
            case customParameters:
            case dxaScreenName:
            case mxoInteractionName:
            case mxoWebviewUrl:
                arrayList.add(d.BACKGROUND);
                arrayList.add(d.FOREGROUND);
                break;
            case enableIntercept:
            case evaluationTimerFG:
                arrayList.add(d.FOREGROUND);
                break;
            case evaluationTimerBG:
            case declineInvitation:
                arrayList.add(d.BACKGROUND);
                break;
        }
        return arrayList;
    }
}
