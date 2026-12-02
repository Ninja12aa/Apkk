package androidx.constraintlayout.core.motion.utils;

/* loaded from: classes.dex */
public interface TypedValues {

    /* loaded from: classes.dex */
    public interface OnSwipe {
    }

    int getId(String str);

    boolean setValue(int i, float f);

    boolean setValue(int i, int i2);

    boolean setValue(int i, String str);

    boolean setValue(int i, boolean z);

    /* loaded from: classes.dex */
    public interface AttributesType {
        public static final String[] KEY_WORDS = {"curveFit", "visibility", "alpha", "translationX", "translationY", "translationZ", "elevation", "rotationX", "rotationY", "rotationZ", "scaleX", "scaleY", "pivotX", "pivotY", "progress", "pathRotate", "easing", "CUSTOM", "frame", "target", "pivotTarget"};

        /* renamed from: androidx.constraintlayout.core.motion.utils.TypedValues$AttributesType$-CC, reason: invalid class name */
        /* loaded from: classes.dex */
        public abstract /* synthetic */ class CC {
            static {
                String[] strArr = AttributesType.KEY_WORDS;
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            public static int getId(String str) {
                char c;
                str.hashCode();
                switch (str.hashCode()) {
                    case -1310311125:
                        if (str.equals("easing")) {
                            c = 0;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1249320806:
                        if (str.equals("rotationX")) {
                            c = 1;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1249320805:
                        if (str.equals("rotationY")) {
                            c = 2;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1249320804:
                        if (str.equals("rotationZ")) {
                            c = 3;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1225497657:
                        if (str.equals("translationX")) {
                            c = 4;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1225497656:
                        if (str.equals("translationY")) {
                            c = 5;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1225497655:
                        if (str.equals("translationZ")) {
                            c = 6;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1001078227:
                        if (str.equals("progress")) {
                            c = 7;
                            break;
                        }
                        c = 65535;
                        break;
                    case -987906986:
                        if (str.equals("pivotX")) {
                            c = '\b';
                            break;
                        }
                        c = 65535;
                        break;
                    case -987906985:
                        if (str.equals("pivotY")) {
                            c = '\t';
                            break;
                        }
                        c = 65535;
                        break;
                    case -908189618:
                        if (str.equals("scaleX")) {
                            c = '\n';
                            break;
                        }
                        c = 65535;
                        break;
                    case -908189617:
                        if (str.equals("scaleY")) {
                            c = 11;
                            break;
                        }
                        c = 65535;
                        break;
                    case -880905839:
                        if (str.equals("target")) {
                            c = '\f';
                            break;
                        }
                        c = 65535;
                        break;
                    case -4379043:
                        if (str.equals("elevation")) {
                            c = '\r';
                            break;
                        }
                        c = 65535;
                        break;
                    case 92909918:
                        if (str.equals("alpha")) {
                            c = 14;
                            break;
                        }
                        c = 65535;
                        break;
                    case 97692013:
                        if (str.equals("frame")) {
                            c = 15;
                            break;
                        }
                        c = 65535;
                        break;
                    case 579057826:
                        if (str.equals("curveFit")) {
                            c = 16;
                            break;
                        }
                        c = 65535;
                        break;
                    case 803192288:
                        if (str.equals("pathRotate")) {
                            c = 17;
                            break;
                        }
                        c = 65535;
                        break;
                    case 1167159411:
                        if (str.equals("pivotTarget")) {
                            c = 18;
                            break;
                        }
                        c = 65535;
                        break;
                    case 1941332754:
                        if (str.equals("visibility")) {
                            c = 19;
                            break;
                        }
                        c = 65535;
                        break;
                    default:
                        c = 65535;
                        break;
                }
                switch (c) {
                    case 0:
                        return 317;
                    case 1:
                        return 308;
                    case 2:
                        return 309;
                    case 3:
                        return 310;
                    case 4:
                        return 304;
                    case 5:
                        return 305;
                    case 6:
                        return 306;
                    case 7:
                        return 315;
                    case '\b':
                        return 313;
                    case '\t':
                        return 314;
                    case '\n':
                        return 311;
                    case 11:
                        return 312;
                    case '\f':
                        return 101;
                    case '\r':
                        return 307;
                    case 14:
                        return 303;
                    case 15:
                        return 100;
                    case 16:
                        return 301;
                    case 17:
                        return 316;
                    case 18:
                        return 318;
                    case 19:
                        return 302;
                    default:
                        return -1;
                }
            }

            public static int getType(int i) {
                if (i == 100) {
                    return 2;
                }
                if (i == 101) {
                    return 8;
                }
                switch (i) {
                    case 301:
                    case 302:
                        return 2;
                    case 303:
                    case 304:
                    case 305:
                    case 306:
                    case 307:
                    case 308:
                    case 309:
                    case 310:
                    case 311:
                    case 312:
                    case 313:
                    case 314:
                    case 315:
                    case 316:
                        return 4;
                    case 317:
                    case 318:
                        return 8;
                    default:
                        return -1;
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public interface CycleType {
        public static final String[] KEY_WORDS = {"curveFit", "visibility", "alpha", "translationX", "translationY", "translationZ", "elevation", "rotationX", "rotationY", "rotationZ", "scaleX", "scaleY", "pivotX", "pivotY", "progress", "pathRotate", "easing", "waveShape", "customWave", "period", "offset", "phase"};

        /* renamed from: androidx.constraintlayout.core.motion.utils.TypedValues$CycleType$-CC, reason: invalid class name */
        /* loaded from: classes.dex */
        public abstract /* synthetic */ class CC {
            static {
                String[] strArr = CycleType.KEY_WORDS;
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            public static int getId(String str) {
                char c;
                str.hashCode();
                switch (str.hashCode()) {
                    case -1310311125:
                        if (str.equals("easing")) {
                            c = 0;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1249320806:
                        if (str.equals("rotationX")) {
                            c = 1;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1249320805:
                        if (str.equals("rotationY")) {
                            c = 2;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1249320804:
                        if (str.equals("rotationZ")) {
                            c = 3;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1225497657:
                        if (str.equals("translationX")) {
                            c = 4;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1225497656:
                        if (str.equals("translationY")) {
                            c = 5;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1225497655:
                        if (str.equals("translationZ")) {
                            c = 6;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1001078227:
                        if (str.equals("progress")) {
                            c = 7;
                            break;
                        }
                        c = 65535;
                        break;
                    case -987906986:
                        if (str.equals("pivotX")) {
                            c = '\b';
                            break;
                        }
                        c = 65535;
                        break;
                    case -987906985:
                        if (str.equals("pivotY")) {
                            c = '\t';
                            break;
                        }
                        c = 65535;
                        break;
                    case -908189618:
                        if (str.equals("scaleX")) {
                            c = '\n';
                            break;
                        }
                        c = 65535;
                        break;
                    case -908189617:
                        if (str.equals("scaleY")) {
                            c = 11;
                            break;
                        }
                        c = 65535;
                        break;
                    case 92909918:
                        if (str.equals("alpha")) {
                            c = '\f';
                            break;
                        }
                        c = 65535;
                        break;
                    case 579057826:
                        if (str.equals("curveFit")) {
                            c = '\r';
                            break;
                        }
                        c = 65535;
                        break;
                    case 803192288:
                        if (str.equals("pathRotate")) {
                            c = 14;
                            break;
                        }
                        c = 65535;
                        break;
                    case 1941332754:
                        if (str.equals("visibility")) {
                            c = 15;
                            break;
                        }
                        c = 65535;
                        break;
                    default:
                        c = 65535;
                        break;
                }
                switch (c) {
                    case 0:
                        return 420;
                    case 1:
                        return 308;
                    case 2:
                        return 309;
                    case 3:
                        return 310;
                    case 4:
                        return 304;
                    case 5:
                        return 305;
                    case 6:
                        return 306;
                    case 7:
                        return 315;
                    case '\b':
                        return 313;
                    case '\t':
                        return 314;
                    case '\n':
                        return 311;
                    case 11:
                        return 312;
                    case '\f':
                        return 403;
                    case '\r':
                        return 401;
                    case 14:
                        return 416;
                    case 15:
                        return 402;
                    default:
                        return -1;
                }
            }

            public static int getType(int i) {
                if (i == 100) {
                    return 2;
                }
                if (i == 101) {
                    return 8;
                }
                if (i == 416) {
                    return 4;
                }
                if (i == 420 || i == 421) {
                    return 8;
                }
                switch (i) {
                    case 304:
                    case 305:
                    case 306:
                    case 307:
                    case 308:
                    case 309:
                    case 310:
                    case 311:
                    case 312:
                    case 313:
                    case 314:
                    case 315:
                        return 4;
                    default:
                        switch (i) {
                            case 401:
                            case 402:
                                return 2;
                            case 403:
                                return 4;
                            default:
                                switch (i) {
                                    case 423:
                                    case 424:
                                    case 425:
                                        return 4;
                                    default:
                                        return -1;
                                }
                        }
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public interface TriggerType {
        public static final String[] KEY_WORDS = {"viewTransitionOnCross", "viewTransitionOnPositiveCross", "viewTransitionOnNegativeCross", "postLayout", "triggerSlack", "triggerCollisionView", "triggerCollisionId", "triggerID", "positiveCross", "negativeCross", "triggerReceiver", "CROSS"};

        /* renamed from: androidx.constraintlayout.core.motion.utils.TypedValues$TriggerType$-CC, reason: invalid class name */
        /* loaded from: classes.dex */
        public abstract /* synthetic */ class CC {
            static {
                String[] strArr = TriggerType.KEY_WORDS;
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            public static int getId(String str) {
                char c;
                str.hashCode();
                switch (str.hashCode()) {
                    case -1594793529:
                        if (str.equals("positiveCross")) {
                            c = 0;
                            break;
                        }
                        c = 65535;
                        break;
                    case -966421266:
                        if (str.equals("viewTransitionOnPositiveCross")) {
                            c = 1;
                            break;
                        }
                        c = 65535;
                        break;
                    case -786670827:
                        if (str.equals("triggerCollisionId")) {
                            c = 2;
                            break;
                        }
                        c = 65535;
                        break;
                    case -648752941:
                        if (str.equals("triggerID")) {
                            c = 3;
                            break;
                        }
                        c = 65535;
                        break;
                    case -638126837:
                        if (str.equals("negativeCross")) {
                            c = 4;
                            break;
                        }
                        c = 65535;
                        break;
                    case -76025313:
                        if (str.equals("triggerCollisionView")) {
                            c = 5;
                            break;
                        }
                        c = 65535;
                        break;
                    case -9754574:
                        if (str.equals("viewTransitionOnNegativeCross")) {
                            c = 6;
                            break;
                        }
                        c = 65535;
                        break;
                    case 64397344:
                        if (str.equals("CROSS")) {
                            c = 7;
                            break;
                        }
                        c = 65535;
                        break;
                    case 364489912:
                        if (str.equals("triggerSlack")) {
                            c = '\b';
                            break;
                        }
                        c = 65535;
                        break;
                    case 1301930599:
                        if (str.equals("viewTransitionOnCross")) {
                            c = '\t';
                            break;
                        }
                        c = 65535;
                        break;
                    case 1401391082:
                        if (str.equals("postLayout")) {
                            c = '\n';
                            break;
                        }
                        c = 65535;
                        break;
                    case 1535404999:
                        if (str.equals("triggerReceiver")) {
                            c = 11;
                            break;
                        }
                        c = 65535;
                        break;
                    default:
                        c = 65535;
                        break;
                }
                switch (c) {
                    case 0:
                        return 309;
                    case 1:
                        return 302;
                    case 2:
                        return 307;
                    case 3:
                        return 308;
                    case 4:
                        return 310;
                    case 5:
                        return 306;
                    case 6:
                        return 303;
                    case 7:
                        return 312;
                    case '\b':
                        return 305;
                    case '\t':
                        return 301;
                    case '\n':
                        return 304;
                    case 11:
                        return 311;
                    default:
                        return -1;
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public interface PositionType {
        public static final String[] KEY_WORDS = {"transitionEasing", "drawPath", "percentWidth", "percentHeight", "sizePercent", "percentX", "percentY"};

        /* renamed from: androidx.constraintlayout.core.motion.utils.TypedValues$PositionType$-CC, reason: invalid class name */
        /* loaded from: classes.dex */
        public abstract /* synthetic */ class CC {
            static {
                String[] strArr = PositionType.KEY_WORDS;
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            public static int getId(String str) {
                char c;
                str.hashCode();
                switch (str.hashCode()) {
                    case -1812823328:
                        if (str.equals("transitionEasing")) {
                            c = 0;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1127236479:
                        if (str.equals("percentWidth")) {
                            c = 1;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1017587252:
                        if (str.equals("percentHeight")) {
                            c = 2;
                            break;
                        }
                        c = 65535;
                        break;
                    case -827014263:
                        if (str.equals("drawPath")) {
                            c = 3;
                            break;
                        }
                        c = 65535;
                        break;
                    case -200259324:
                        if (str.equals("sizePercent")) {
                            c = 4;
                            break;
                        }
                        c = 65535;
                        break;
                    case 428090547:
                        if (str.equals("percentX")) {
                            c = 5;
                            break;
                        }
                        c = 65535;
                        break;
                    case 428090548:
                        if (str.equals("percentY")) {
                            c = 6;
                            break;
                        }
                        c = 65535;
                        break;
                    default:
                        c = 65535;
                        break;
                }
                switch (c) {
                    case 0:
                        return 501;
                    case 1:
                        return 503;
                    case 2:
                        return 504;
                    case 3:
                        return 502;
                    case 4:
                        return 505;
                    case 5:
                        return 506;
                    case 6:
                        return 507;
                    default:
                        return -1;
                }
            }

            public static int getType(int i) {
                if (i == 100) {
                    return 2;
                }
                if (i == 101) {
                    return 8;
                }
                switch (i) {
                    case 501:
                    case 502:
                        return 8;
                    case 503:
                    case 504:
                    case 505:
                    case 506:
                    case 507:
                        return 4;
                    case 508:
                        return 2;
                    default:
                        return -1;
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public interface MotionType {
        public static final String[] KEY_WORDS = {"Stagger", "PathRotate", "QuantizeMotionPhase", "TransitionEasing", "QuantizeInterpolator", "AnimateRelativeTo", "AnimateCircleAngleTo", "PathMotionArc", "DrawPath", "PolarRelativeTo", "QuantizeMotionSteps", "QuantizeInterpolatorType", "QuantizeInterpolatorID"};

        /* renamed from: androidx.constraintlayout.core.motion.utils.TypedValues$MotionType$-CC, reason: invalid class name */
        /* loaded from: classes.dex */
        public abstract /* synthetic */ class CC {
            static {
                String[] strArr = MotionType.KEY_WORDS;
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            public static int getId(String str) {
                char c;
                str.hashCode();
                switch (str.hashCode()) {
                    case -2033446275:
                        if (str.equals("AnimateCircleAngleTo")) {
                            c = 0;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1532277420:
                        if (str.equals("QuantizeMotionPhase")) {
                            c = 1;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1529145600:
                        if (str.equals("QuantizeMotionSteps")) {
                            c = 2;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1498310144:
                        if (str.equals("PathRotate")) {
                            c = 3;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1030753096:
                        if (str.equals("QuantizeInterpolator")) {
                            c = 4;
                            break;
                        }
                        c = 65535;
                        break;
                    case -762370135:
                        if (str.equals("DrawPath")) {
                            c = 5;
                            break;
                        }
                        c = 65535;
                        break;
                    case -232872051:
                        if (str.equals("Stagger")) {
                            c = 6;
                            break;
                        }
                        c = 65535;
                        break;
                    case 1138491429:
                        if (str.equals("PolarRelativeTo")) {
                            c = 7;
                            break;
                        }
                        c = 65535;
                        break;
                    case 1539234834:
                        if (str.equals("QuantizeInterpolatorType")) {
                            c = '\b';
                            break;
                        }
                        c = 65535;
                        break;
                    case 1583722451:
                        if (str.equals("QuantizeInterpolatorID")) {
                            c = '\t';
                            break;
                        }
                        c = 65535;
                        break;
                    case 1639368448:
                        if (str.equals("TransitionEasing")) {
                            c = '\n';
                            break;
                        }
                        c = 65535;
                        break;
                    case 1900899336:
                        if (str.equals("AnimateRelativeTo")) {
                            c = 11;
                            break;
                        }
                        c = 65535;
                        break;
                    case 2109694967:
                        if (str.equals("PathMotionArc")) {
                            c = '\f';
                            break;
                        }
                        c = 65535;
                        break;
                    default:
                        c = 65535;
                        break;
                }
                switch (c) {
                    case 0:
                        return 606;
                    case 1:
                        return 602;
                    case 2:
                        return 610;
                    case 3:
                        return 601;
                    case 4:
                        return 604;
                    case 5:
                        return 608;
                    case 6:
                        return 600;
                    case 7:
                        return 609;
                    case '\b':
                        return 611;
                    case '\t':
                        return 612;
                    case '\n':
                        return 603;
                    case 11:
                        return 605;
                    case '\f':
                        return 607;
                    default:
                        return -1;
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public interface Custom {
        public static final String[] KEY_WORDS = {"float", "color", "string", "boolean", "dimension", "refrence"};

        /* renamed from: androidx.constraintlayout.core.motion.utils.TypedValues$Custom$-CC, reason: invalid class name */
        /* loaded from: classes.dex */
        public abstract /* synthetic */ class CC {
            static {
                String[] strArr = Custom.KEY_WORDS;
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            public static int getId(String str) {
                char c;
                str.hashCode();
                switch (str.hashCode()) {
                    case -1095013018:
                        if (str.equals("dimension")) {
                            c = 0;
                            break;
                        }
                        c = 65535;
                        break;
                    case -891985903:
                        if (str.equals("string")) {
                            c = 1;
                            break;
                        }
                        c = 65535;
                        break;
                    case -710953590:
                        if (str.equals("refrence")) {
                            c = 2;
                            break;
                        }
                        c = 65535;
                        break;
                    case 64711720:
                        if (str.equals("boolean")) {
                            c = 3;
                            break;
                        }
                        c = 65535;
                        break;
                    case 94842723:
                        if (str.equals("color")) {
                            c = 4;
                            break;
                        }
                        c = 65535;
                        break;
                    case 97526364:
                        if (str.equals("float")) {
                            c = 5;
                            break;
                        }
                        c = 65535;
                        break;
                    case 1958052158:
                        if (str.equals("integer")) {
                            c = 6;
                            break;
                        }
                        c = 65535;
                        break;
                    default:
                        c = 65535;
                        break;
                }
                switch (c) {
                    case 0:
                        return 905;
                    case 1:
                        return 903;
                    case 2:
                        return 906;
                    case 3:
                        return 904;
                    case 4:
                        return 902;
                    case 5:
                        return 901;
                    case 6:
                        return 900;
                    default:
                        return -1;
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public interface MotionScene {
        public static final String[] KEY_WORDS = {"defaultDuration", "layoutDuringTransition"};

        /* renamed from: androidx.constraintlayout.core.motion.utils.TypedValues$MotionScene$-CC, reason: invalid class name */
        /* loaded from: classes.dex */
        public abstract /* synthetic */ class CC {
            static {
                String[] strArr = MotionScene.KEY_WORDS;
            }

            public static int getType(int i) {
                if (i != 600) {
                    return i != 601 ? -1 : 1;
                }
                return 2;
            }

            public static int getId(String str) {
                str.hashCode();
                if (str.equals("defaultDuration")) {
                    return 600;
                }
                return !str.equals("layoutDuringTransition") ? -1 : 601;
            }
        }
    }

    /* loaded from: classes.dex */
    public interface TransitionType {
        public static final String[] KEY_WORDS = {"duration", "from", "to", "pathMotionArc", "autoTransition", "motionInterpolator", "staggered", "from", "transitionFlags"};

        /* renamed from: androidx.constraintlayout.core.motion.utils.TypedValues$TransitionType$-CC, reason: invalid class name */
        /* loaded from: classes.dex */
        public abstract /* synthetic */ class CC {
            static {
                String[] strArr = TransitionType.KEY_WORDS;
            }

            public static int getType(int i) {
                if (i == 509) {
                    return 2;
                }
                switch (i) {
                    case 700:
                        return 2;
                    case 701:
                    case 702:
                        return 8;
                    default:
                        switch (i) {
                            case 705:
                            case 707:
                                return 8;
                            case 706:
                                return 4;
                            default:
                                return -1;
                        }
                }
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            public static int getId(String str) {
                char c;
                str.hashCode();
                switch (str.hashCode()) {
                    case -1996906958:
                        if (str.equals("transitionFlags")) {
                            c = 0;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1992012396:
                        if (str.equals("duration")) {
                            c = 1;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1357874275:
                        if (str.equals("motionInterpolator")) {
                            c = 2;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1298065308:
                        if (str.equals("autoTransition")) {
                            c = 3;
                            break;
                        }
                        c = 65535;
                        break;
                    case 3707:
                        if (str.equals("to")) {
                            c = 4;
                            break;
                        }
                        c = 65535;
                        break;
                    case 3151786:
                        if (str.equals("from")) {
                            c = 5;
                            break;
                        }
                        c = 65535;
                        break;
                    case 1310733335:
                        if (str.equals("pathMotionArc")) {
                            c = 6;
                            break;
                        }
                        c = 65535;
                        break;
                    case 1839260940:
                        if (str.equals("staggered")) {
                            c = 7;
                            break;
                        }
                        c = 65535;
                        break;
                    default:
                        c = 65535;
                        break;
                }
                switch (c) {
                    case 0:
                        return 707;
                    case 1:
                        return 700;
                    case 2:
                        return 705;
                    case 3:
                        return 704;
                    case 4:
                        return 702;
                    case 5:
                        return 701;
                    case 6:
                        return 509;
                    case 7:
                        return 706;
                    default:
                        return -1;
                }
            }
        }
    }
}
