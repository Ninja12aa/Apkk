package p248pa;

import X9.C1277a;
import com.onesignal.inAppMessages.internal.Trigger;
import java.text.DecimalFormat;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import p136i9.c;
import p136i9.g;
import p136i9.h;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: TriggerController.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lpa/e;", "Loa/a;", "Li9/c;", "Loa/c;", "Loa/d;", "triggerModelStore", "Lpa/a;", "_dynamicTriggerController", "<init>", "(Loa/d;Lpa/a;)V", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class e implements p232oa.a, c<p232oa.c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p248pa.a f34496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ConcurrentHashMap<String, Object> f34497b;

    /* JADX INFO: compiled from: TriggerController.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34498a;

        static {
            int[] iArr = new int[Trigger.OSTriggerOperator.values().length];
            try {
                iArr[Trigger.OSTriggerOperator.EQUAL_TO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Trigger.OSTriggerOperator.NOT_EQUAL_TO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Trigger.OSTriggerOperator.EXISTS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Trigger.OSTriggerOperator.CONTAINS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Trigger.OSTriggerOperator.NOT_EXISTS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Trigger.OSTriggerOperator.LESS_THAN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Trigger.OSTriggerOperator.GREATER_THAN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Trigger.OSTriggerOperator.LESS_THAN_OR_EQUAL_TO.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[Trigger.OSTriggerOperator.GREATER_THAN_OR_EQUAL_TO.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f34498a = iArr;
        }
    }

    /* JADX INFO: compiled from: TriggerController.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Loa/b;", "it", "", "invoke", "(Loa/b;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<p232oa.b, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p232oa.c f34499a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(p232oa.c cVar) {
            super(1);
            this.f34499a = cVar;
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(p232oa.b bVar) {
            p232oa.b it = bVar;
            Intrinsics.checkNotNullParameter(it, "it");
            it.t(this.f34499a.getKey());
            return Unit.f31176a;
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to pa.e for r1v1 'this'  java.lang.Object
        	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
        	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
        	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public e(@org.jetbrains.annotations.NotNull p232oa.d r2, @org.jetbrains.annotations.NotNull p248pa.a r3) {
        /*
            r1 = this;
            java.lang.String r0 = "triggerModelStore"
            p174kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "_dynamicTriggerController"
            p174kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r1.<init>()
            r1.f34496a = r3
            java.util.concurrent.ConcurrentHashMap r3 = new java.util.concurrent.ConcurrentHashMap
            r3.<init>()
            r1.f34497b = r3
            r2.getClass()
            java.lang.String r3 = "handler"
            p174kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r3)
            g9.b<i9.c<TModel extends i9.g>> r2 = r2.f28822c
            r2.q(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p248pa.e.<init>(oa.d, pa.a):void");
    }

    public static boolean f(Number number, Number number2, Trigger.OSTriggerOperator oSTriggerOperator) {
        double dDoubleValue = number.doubleValue();
        double dDoubleValue2 = number2.doubleValue();
        switch (a.f34498a[oSTriggerOperator.ordinal()]) {
            case 1:
                if (dDoubleValue2 == dDoubleValue) {
                    return true;
                }
                break;
            case 2:
                if (dDoubleValue2 != dDoubleValue) {
                    return true;
                }
                break;
            case 3:
            case 4:
            case 5:
                S9.a.c("Attempted to use an invalid operator with a numeric value: " + oSTriggerOperator, null);
                break;
            case 6:
                if (dDoubleValue2 < dDoubleValue) {
                    return true;
                }
                break;
            case 7:
                if (dDoubleValue2 > dDoubleValue) {
                    return true;
                }
                break;
            case 8:
                if (dDoubleValue2 < dDoubleValue || dDoubleValue2 == dDoubleValue) {
                    return true;
                }
                break;
            case 9:
                if (dDoubleValue2 > dDoubleValue || dDoubleValue2 == dDoubleValue) {
                    return true;
                }
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return false;
    }

    public static boolean l(String str, String str2, Trigger.OSTriggerOperator oSTriggerOperator) {
        int i10 = a.f34498a[oSTriggerOperator.ordinal()];
        if (i10 == 1) {
            return Intrinsics.a(str, str2);
        }
        if (i10 != 2) {
            S9.a.c("Attempted to use an invalid operator for a string trigger comparison: " + oSTriggerOperator, null);
        } else if (!Intrinsics.a(str, str2)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x017f  */
    /* JADX WARN: Code duplicated, block: B:110:0x0185  */
    /* JADX WARN: Code duplicated, block: B:118:0x019e  */
    /* JADX WARN: Code duplicated, block: B:120:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:122:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:125:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:126:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:131:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:13:0x003b  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ba A[Catch: all -> 0x0089, TryCatch #1 {all -> 0x0089, blocks: (B:21:0x0054, B:25:0x005c, B:42:0x0099, B:43:0x00b7, B:44:0x00ba, B:67:0x00fd, B:74:0x0113, B:78:0x011e, B:46:0x00ce, B:49:0x00d6, B:52:0x00df, B:60:0x00ef, B:30:0x006e, B:34:0x0076, B:37:0x007e, B:41:0x0098, B:40:0x008c), top: B:145:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ce A[Catch: all -> 0x0089, TryCatch #1 {all -> 0x0089, blocks: (B:21:0x0054, B:25:0x005c, B:42:0x0099, B:43:0x00b7, B:44:0x00ba, B:67:0x00fd, B:74:0x0113, B:78:0x011e, B:46:0x00ce, B:49:0x00d6, B:52:0x00df, B:60:0x00ef, B:30:0x006e, B:34:0x0076, B:37:0x007e, B:41:0x0098, B:40:0x008c), top: B:145:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d6 A[Catch: all -> 0x0089, TryCatch #1 {all -> 0x0089, blocks: (B:21:0x0054, B:25:0x005c, B:42:0x0099, B:43:0x00b7, B:44:0x00ba, B:67:0x00fd, B:74:0x0113, B:78:0x011e, B:46:0x00ce, B:49:0x00d6, B:52:0x00df, B:60:0x00ef, B:30:0x006e, B:34:0x0076, B:37:0x007e, B:41:0x0098, B:40:0x008c), top: B:145:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00db  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:58:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:67:0x00fd A[Catch: all -> 0x0089, TRY_LEAVE, TryCatch #1 {all -> 0x0089, blocks: (B:21:0x0054, B:25:0x005c, B:42:0x0099, B:43:0x00b7, B:44:0x00ba, B:67:0x00fd, B:74:0x0113, B:78:0x011e, B:46:0x00ce, B:49:0x00d6, B:52:0x00df, B:60:0x00ef, B:30:0x006e, B:34:0x0076, B:37:0x007e, B:41:0x0098, B:40:0x008c), top: B:145:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0109  */
    /* JADX WARN: Code duplicated, block: B:90:0x014a  */
    /* JADX WARN: Instruction removed from duplicated block: B:44:0x00ba, please report this as an issue */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
    @Override // p232oa.a
    public final boolean B(@NotNull C1277a message) {
        boolean z10;
        Object obj;
        Object obj2;
        boolean zF;
        boolean z11;
        String string;
        Number number;
        long jB;
        long startTime;
        long j10;
        String str;
        long jDoubleValue;
        double d10;
        double d11;
        Trigger.OSTriggerOperator oSTriggerOperator;
        boolean zA;
        long j11;
        Intrinsics.checkNotNullParameter(message, "message");
        int i10 = 1;
        if (message.f9627c.isEmpty()) {
            return true;
        }
        Iterator it = message.f9627c.iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) it.next()).iterator();
            while (true) {
                if (it2.hasNext()) {
                    Trigger trigger = (Trigger) it2.next();
                    Trigger.OSTriggerKind oSTriggerKind = trigger.f25815b;
                    if (oSTriggerKind == Trigger.OSTriggerKind.UNKNOWN) {
                        z11 = false;
                    } else if (oSTriggerKind != Trigger.OSTriggerKind.CUSTOM) {
                        p248pa.a aVar = this.f34496a;
                        aVar.getClass();
                        Intrinsics.checkNotNullParameter(trigger, "trigger");
                        if (trigger.f25818e != null) {
                            synchronized (aVar.f34488e) {
                                try {
                                    if (trigger.f25818e instanceof Number) {
                                        int i11 = pa.a.b.f34489a[trigger.f25815b.ordinal()];
                                        if (i11 != i10) {
                                            if (i11 != 2) {
                                                j10 = 0;
                                            } else {
                                                p216na.a aVar2 = aVar.f34484a;
                                                if (aVar2.f33678b == null) {
                                                    Long l9 = aVar2.f33679c;
                                                    if (l9 == null) {
                                                        j10 = 999999;
                                                    } else {
                                                        jB = aVar.f34486c.b();
                                                        startTime = l9.longValue();
                                                    }
                                                }
                                            }
                                            str = trigger.f25814a;
                                            Number number2 = (Number) trigger.f25818e;
                                            Intrinsics.c(number2);
                                            jDoubleValue = (long) (number2.doubleValue() * ((double) 1000));
                                            d10 = jDoubleValue;
                                            d11 = j10;
                                            oSTriggerOperator = trigger.f25817d;
                                            switch (pa.a.b.f34490b[oSTriggerOperator.ordinal()]) {
                                                case 1:
                                                    if (d11 < d10) {
                                                        zA = false;
                                                    } else {
                                                        zA = true;
                                                    }
                                                    break;
                                                case 2:
                                                    if (d11 <= d10 && !p248pa.a.a(d10, d11)) {
                                                        zA = false;
                                                    } else {
                                                        zA = true;
                                                    }
                                                    break;
                                                case 3:
                                                    if (d11 >= d10) {
                                                        zA = false;
                                                    } else {
                                                        zA = true;
                                                    }
                                                    break;
                                                case 4:
                                                    if (d11 >= d10 && !p248pa.a.a(d10, d11)) {
                                                        zA = false;
                                                    } else {
                                                        zA = true;
                                                    }
                                                    break;
                                                case 5:
                                                    zA = p248pa.a.a(d10, d11);
                                                    break;
                                                case 6:
                                                    if (p248pa.a.a(d10, d11)) {
                                                        zA = true;
                                                    } else {
                                                        zA = false;
                                                    }
                                                    break;
                                                default:
                                                    S9.a.c("Attempted to apply an invalid operator on a time-based in-app-message trigger: " + oSTriggerOperator, null);
                                                    zA = false;
                                                    break;
                                            }
                                            if (zA) {
                                                aVar.f34487d.a(new p248pa.b(str));
                                                z11 = true;
                                            } else {
                                                j11 = jDoubleValue - j10;
                                                if (j11 > 0 && !aVar.f34488e.contains(str)) {
                                                    d dVar = d.f34495a;
                                                    c cVar = new c(aVar, str);
                                                    dVar.getClass();
                                                    d.a(cVar, str, j11);
                                                    aVar.f34488e.add(str);
                                                }
                                            }
                                        } else {
                                            jB = aVar.f34486c.b();
                                            startTime = aVar.f34485b.getStartTime();
                                        }
                                        j10 = jB - startTime;
                                        str = trigger.f25814a;
                                        Number number3 = (Number) trigger.f25818e;
                                        Intrinsics.c(number3);
                                        jDoubleValue = (long) (number3.doubleValue() * ((double) 1000));
                                        d10 = jDoubleValue;
                                        d11 = j10;
                                        oSTriggerOperator = trigger.f25817d;
                                        switch (pa.a.b.f34490b[oSTriggerOperator.ordinal()]) {
                                            case 1:
                                                if (d11 < d10) {
                                                    zA = false;
                                                } else {
                                                    zA = true;
                                                }
                                                break;
                                            case 2:
                                                if (d11 <= d10) {
                                                }
                                                zA = true;
                                                break;
                                            case 3:
                                                if (d11 >= d10) {
                                                    zA = false;
                                                } else {
                                                    zA = true;
                                                }
                                                break;
                                            case 4:
                                                if (d11 >= d10) {
                                                }
                                                zA = true;
                                                break;
                                            case 5:
                                                zA = p248pa.a.a(d10, d11);
                                                break;
                                            case 6:
                                                if (p248pa.a.a(d10, d11)) {
                                                    zA = false;
                                                } else {
                                                    zA = true;
                                                }
                                                break;
                                            default:
                                                S9.a.c("Attempted to apply an invalid operator on a time-based in-app-message trigger: " + oSTriggerOperator, null);
                                                zA = false;
                                                break;
                                        }
                                        if (zA) {
                                            aVar.f34487d.a(new p248pa.b(str));
                                            z11 = true;
                                        } else {
                                            j11 = jDoubleValue - j10;
                                            if (j11 > 0) {
                                                d dVar2 = d.f34495a;
                                                c cVar2 = new c(aVar, str);
                                                dVar2.getClass();
                                                d.a(cVar2, str, j11);
                                                aVar.f34488e.add(str);
                                            }
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                        z11 = false;
                    } else {
                        Trigger.OSTriggerOperator oSTriggerOperator2 = trigger.f25817d;
                        Object obj3 = this.f34497b.get(trigger.f25816c);
                        if (obj3 == null) {
                            if (oSTriggerOperator2 == Trigger.OSTriggerOperator.NOT_EXISTS) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                        } else if (oSTriggerOperator2 == Trigger.OSTriggerOperator.EXISTS) {
                            z11 = true;
                        } else if (oSTriggerOperator2 == Trigger.OSTriggerOperator.NOT_EXISTS) {
                            z11 = false;
                        } else if (oSTriggerOperator2 != Trigger.OSTriggerOperator.CONTAINS) {
                            boolean z12 = obj3 instanceof String;
                            if (z12) {
                                Object obj4 = trigger.f25818e;
                                if (obj4 instanceof String) {
                                    String str2 = (String) obj4;
                                    Intrinsics.c(str2);
                                    if (l(str2, (String) obj3, oSTriggerOperator2)) {
                                        z11 = true;
                                    } else {
                                        obj = trigger.f25818e;
                                        if ((obj instanceof Number) && (obj3 instanceof Number)) {
                                            number = (Number) obj;
                                            Intrinsics.c(number);
                                            if (f(number, (Number) obj3, oSTriggerOperator2)) {
                                                z11 = true;
                                            }
                                        }
                                        obj2 = trigger.f25818e;
                                        if (obj2 == null) {
                                            z11 = false;
                                        } else {
                                            if (oSTriggerOperator2.checksEquality()) {
                                                String string2 = obj2.toString();
                                                string = obj3.toString();
                                                if (obj3 instanceof Number) {
                                                    string = new DecimalFormat("0.#").format(obj3);
                                                    Intrinsics.checkNotNullExpressionValue(string, "format(...)");
                                                }
                                                zF = l(string2, string, oSTriggerOperator2);
                                            } else if (z12 || !(obj2 instanceof Number)) {
                                                zF = false;
                                            } else {
                                                try {
                                                    zF = f(Double.valueOf(((Number) obj2).doubleValue()), Double.valueOf(Double.parseDouble((String) obj3)), oSTriggerOperator2);
                                                } catch (NumberFormatException unused) {
                                                    zF = false;
                                                }
                                            }
                                            z11 = zF;
                                        }
                                    }
                                } else {
                                    obj = trigger.f25818e;
                                    if (obj instanceof Number) {
                                        number = (Number) obj;
                                        Intrinsics.c(number);
                                        if (f(number, (Number) obj3, oSTriggerOperator2)) {
                                            z11 = true;
                                        }
                                    }
                                    obj2 = trigger.f25818e;
                                    if (obj2 == null) {
                                        z11 = false;
                                    } else {
                                        if (oSTriggerOperator2.checksEquality()) {
                                            String string3 = obj2.toString();
                                            string = obj3.toString();
                                            if (obj3 instanceof Number) {
                                                string = new DecimalFormat("0.#").format(obj3);
                                                Intrinsics.checkNotNullExpressionValue(string, "format(...)");
                                            }
                                            zF = l(string3, string, oSTriggerOperator2);
                                        } else if (z12) {
                                            zF = false;
                                        } else {
                                            zF = false;
                                        }
                                        z11 = zF;
                                    }
                                }
                            } else {
                                obj = trigger.f25818e;
                                if (obj instanceof Number) {
                                    number = (Number) obj;
                                    Intrinsics.c(number);
                                    if (f(number, (Number) obj3, oSTriggerOperator2)) {
                                        z11 = true;
                                    }
                                }
                                obj2 = trigger.f25818e;
                                if (obj2 == null) {
                                    z11 = false;
                                } else {
                                    if (oSTriggerOperator2.checksEquality()) {
                                        String string4 = obj2.toString();
                                        string = obj3.toString();
                                        if (obj3 instanceof Number) {
                                            string = new DecimalFormat("0.#").format(obj3);
                                            Intrinsics.checkNotNullExpressionValue(string, "format(...)");
                                        }
                                        zF = l(string4, string, oSTriggerOperator2);
                                    } else if (z12) {
                                        zF = false;
                                    } else {
                                        zF = false;
                                    }
                                    z11 = zF;
                                }
                            }
                        } else if ((obj3 instanceof Collection) && ((Collection) obj3).contains(trigger.f25818e)) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                    }
                    if (z11) {
                        i10 = 1;
                    } else {
                        z10 = false;
                    }
                } else {
                    z10 = true;
                }
            }
            if (z10) {
                return true;
            }
            i10 = 1;
        }
        return false;
    }

    @Override // p136i9.c
    public final void D(g gVar, String tag) {
        p232oa.c model = (p232oa.c) gVar;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tag, "tag");
        String key = model.getKey();
        Object value = model.getValue();
        synchronized (this.f34497b) {
            this.f34497b.put(key, value);
            Unit unit = Unit.f31176a;
        }
        this.f34496a.f34487d.a(new f(model));
    }

    @Override // p136i9.c
    public final void a(@NotNull h args, @NotNull String tag) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(tag, "tag");
        g gVar = args.f28815a;
        Intrinsics.d(gVar, "null cannot be cast to non-null type com.onesignal.inAppMessages.internal.triggers.TriggerModel");
        p232oa.c cVar = (p232oa.c) gVar;
        String key = cVar.getKey();
        Object value = cVar.getValue();
        synchronized (this.f34497b) {
            this.f34497b.put(key, value);
            Unit unit = Unit.f31176a;
        }
        this.f34496a.f34487d.a(new b(cVar));
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    @Override // p232oa.a
    public final boolean h(@NotNull C1277a message, @NotNull Collection<String> triggersKeys) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(triggersKeys, "triggersKeys");
        if (message.f9627c == null) {
            return false;
        }
        for (String str : triggersKeys) {
            Iterator it = message.f9627c.iterator();
            while (it.hasNext()) {
                for (Trigger trigger : (List) it.next()) {
                    if (Intrinsics.a(str, trigger.f25816c) || Intrinsics.a(str, trigger.f25814a)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // p104g9.d
    public final void q(p232oa.b bVar) {
        p232oa.b handler = bVar;
        Intrinsics.checkNotNullParameter(handler, "handler");
        p248pa.a aVar = this.f34496a;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(handler, "handler");
        aVar.f34487d.q(handler);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, java.util.List] */
    @Override // p232oa.a
    public final boolean r(@NotNull C1277a message) {
        Intrinsics.checkNotNullParameter(message, "message");
        ?? r10 = message.f9627c;
        if (r10 == 0 || r10.isEmpty()) {
            return false;
        }
        Iterator it = message.f9627c.iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) it.next()).iterator();
            while (it2.hasNext()) {
                Trigger.OSTriggerKind oSTriggerKind = ((Trigger) it2.next()).f25815b;
                if (oSTriggerKind == Trigger.OSTriggerKind.CUSTOM || oSTriggerKind == Trigger.OSTriggerKind.UNKNOWN) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // p136i9.c
    public final void u(g gVar, String tag) {
        p232oa.c model = (p232oa.c) gVar;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tag, "tag");
        String key = model.getKey();
        synchronized (this.f34497b) {
            this.f34497b.remove(key);
        }
    }
}
