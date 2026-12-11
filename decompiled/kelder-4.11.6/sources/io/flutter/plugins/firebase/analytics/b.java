package io.flutter.plugins.firebase.analytics;

import F4.i;
import F4.j;
import F4.p;
import R4.l;
import Y2.S4;
import io.flutter.Build;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi;
import io.flutter.plugins.firebase.performance.FirebasePerformanceHostApi;
import java.util.List;
import x1.C1860g;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements l {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f10062S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ BasicMessageChannel.Reply f10063T;

    public /* synthetic */ b(BasicMessageChannel.Reply reply, int i5) {
        this.f10062S = i5;
        this.f10063T = reply;
    }

    @Override // R4.l
    public final Object invoke(Object obj) {
        p up$lambda$30$lambda$29$lambda$28;
        p up$lambda$33$lambda$32$lambda$31;
        p up$lambda$15$lambda$14$lambda$13;
        p up$lambda$24$lambda$23$lambda$22;
        p up$lambda$12$lambda$11$lambda$10;
        p up$lambda$3$lambda$2$lambda$1;
        p up$lambda$9$lambda$8$lambda$7;
        p up$lambda$21$lambda$20$lambda$19;
        p up$lambda$6$lambda$5$lambda$4;
        p up$lambda$27$lambda$26$lambda$25;
        p up$lambda$36$lambda$35$lambda$34;
        p up$lambda$18$lambda$17$lambda$16;
        p up$lambda$3$lambda$2$lambda$12;
        p up$lambda$9$lambda$8$lambda$72;
        p up$lambda$6$lambda$5$lambda$42;
        p up$lambda$15$lambda$14$lambda$132;
        p up$lambda$12$lambda$11$lambda$102;
        p up$lambda$18$lambda$17$lambda$162;
        switch (this.f10062S) {
            case 0:
                up$lambda$30$lambda$29$lambda$28 = FirebaseAnalyticsHostApi.Companion.setUp$lambda$30$lambda$29$lambda$28(this.f10063T, (j) obj);
                break;
            case 1:
                up$lambda$33$lambda$32$lambda$31 = FirebaseAnalyticsHostApi.Companion.setUp$lambda$33$lambda$32$lambda$31(this.f10063T, (j) obj);
                break;
            case 2:
                up$lambda$15$lambda$14$lambda$13 = FirebaseAnalyticsHostApi.Companion.setUp$lambda$15$lambda$14$lambda$13(this.f10063T, (j) obj);
                break;
            case 3:
                up$lambda$24$lambda$23$lambda$22 = FirebaseAnalyticsHostApi.Companion.setUp$lambda$24$lambda$23$lambda$22(this.f10063T, (j) obj);
                break;
            case 4:
                up$lambda$12$lambda$11$lambda$10 = FirebaseAnalyticsHostApi.Companion.setUp$lambda$12$lambda$11$lambda$10(this.f10063T, (j) obj);
                break;
            case 5:
                up$lambda$3$lambda$2$lambda$1 = FirebaseAnalyticsHostApi.Companion.setUp$lambda$3$lambda$2$lambda$1(this.f10063T, (j) obj);
                break;
            case 6:
                up$lambda$9$lambda$8$lambda$7 = FirebaseAnalyticsHostApi.Companion.setUp$lambda$9$lambda$8$lambda$7(this.f10063T, (j) obj);
                break;
            case 7:
                up$lambda$21$lambda$20$lambda$19 = FirebaseAnalyticsHostApi.Companion.setUp$lambda$21$lambda$20$lambda$19(this.f10063T, (j) obj);
                break;
            case 8:
                up$lambda$6$lambda$5$lambda$4 = FirebaseAnalyticsHostApi.Companion.setUp$lambda$6$lambda$5$lambda$4(this.f10063T, (j) obj);
                break;
            case 9:
                up$lambda$27$lambda$26$lambda$25 = FirebaseAnalyticsHostApi.Companion.setUp$lambda$27$lambda$26$lambda$25(this.f10063T, (j) obj);
                break;
            case 10:
                up$lambda$36$lambda$35$lambda$34 = FirebaseAnalyticsHostApi.Companion.setUp$lambda$36$lambda$35$lambda$34(this.f10063T, (j) obj);
                break;
            case 11:
                up$lambda$18$lambda$17$lambda$16 = FirebaseAnalyticsHostApi.Companion.setUp$lambda$18$lambda$17$lambda$16(this.f10063T, (j) obj);
                break;
            case 12:
                up$lambda$3$lambda$2$lambda$12 = FirebasePerformanceHostApi.Companion.setUp$lambda$3$lambda$2$lambda$1(this.f10063T, (j) obj);
                break;
            case 13:
                up$lambda$9$lambda$8$lambda$72 = FirebasePerformanceHostApi.Companion.setUp$lambda$9$lambda$8$lambda$7(this.f10063T, (j) obj);
                break;
            case 14:
                up$lambda$6$lambda$5$lambda$42 = FirebasePerformanceHostApi.Companion.setUp$lambda$6$lambda$5$lambda$4(this.f10063T, (j) obj);
                break;
            case 15:
                up$lambda$15$lambda$14$lambda$132 = FirebasePerformanceHostApi.Companion.setUp$lambda$15$lambda$14$lambda$13(this.f10063T, (j) obj);
                break;
            case 16:
                up$lambda$12$lambda$11$lambda$102 = FirebasePerformanceHostApi.Companion.setUp$lambda$12$lambda$11$lambda$10(this.f10063T, (j) obj);
                break;
            case 17:
                up$lambda$18$lambda$17$lambda$162 = FirebasePerformanceHostApi.Companion.setUp$lambda$18$lambda$17$lambda$16(this.f10063T, (j) obj);
                break;
            case IWLAN_VALUE:
                j jVar = (j) obj;
                Throwable a3 = j.a(jVar.f1649S);
                BasicMessageChannel.Reply reply = this.f10063T;
                if (a3 != null) {
                    reply.reply(S4.a(a3));
                } else {
                    Object obj2 = jVar.f1649S;
                    if (obj2 instanceof i) {
                        obj2 = null;
                    }
                    reply.reply(G4.l.e((C1860g) obj2));
                }
                break;
            case LTE_CA_VALUE:
                j jVar2 = (j) obj;
                Throwable a6 = j.a(jVar2.f1649S);
                BasicMessageChannel.Reply reply2 = this.f10063T;
                if (a6 != null) {
                    reply2.reply(S4.a(a6));
                } else {
                    Object obj3 = jVar2.f1649S;
                    if (obj3 instanceof i) {
                        obj3 = null;
                    }
                    reply2.reply(G4.l.e((C1860g) obj3));
                }
                break;
            case 20:
                j jVar3 = (j) obj;
                Throwable a7 = j.a(jVar3.f1649S);
                BasicMessageChannel.Reply reply3 = this.f10063T;
                if (a7 != null) {
                    reply3.reply(S4.a(a7));
                } else {
                    Object obj4 = jVar3.f1649S;
                    if (obj4 instanceof i) {
                        obj4 = null;
                    }
                    reply3.reply(G4.l.e((C1860g) obj4));
                }
                break;
            case Build.API_LEVELS.API_21 /* 21 */:
                j jVar4 = (j) obj;
                Throwable a8 = j.a(jVar4.f1649S);
                BasicMessageChannel.Reply reply4 = this.f10063T;
                if (a8 != null) {
                    reply4.reply(S4.a(a8));
                } else {
                    Object obj5 = jVar4.f1649S;
                    if (obj5 instanceof i) {
                        obj5 = null;
                    }
                    reply4.reply(G4.l.e((C1860g) obj5));
                }
                break;
            case Build.API_LEVELS.API_22 /* 22 */:
                j jVar5 = (j) obj;
                Throwable a9 = j.a(jVar5.f1649S);
                BasicMessageChannel.Reply reply5 = this.f10063T;
                if (a9 != null) {
                    reply5.reply(S4.a(a9));
                } else {
                    Object obj6 = jVar5.f1649S;
                    if (obj6 instanceof i) {
                        obj6 = null;
                    }
                    reply5.reply(G4.l.e((List) obj6));
                }
                break;
            case Build.API_LEVELS.API_23 /* 23 */:
                j jVar6 = (j) obj;
                Throwable a10 = j.a(jVar6.f1649S);
                BasicMessageChannel.Reply reply6 = this.f10063T;
                if (a10 != null) {
                    reply6.reply(S4.a(a10));
                } else {
                    Object obj7 = jVar6.f1649S;
                    if (obj7 instanceof i) {
                        obj7 = null;
                    }
                    reply6.reply(G4.l.e((Boolean) obj7));
                }
                break;
            case 24:
                j jVar7 = (j) obj;
                Throwable a11 = j.a(jVar7.f1649S);
                BasicMessageChannel.Reply reply7 = this.f10063T;
                if (a11 != null) {
                    reply7.reply(S4.a(a11));
                } else {
                    Object obj8 = jVar7.f1649S;
                    if (obj8 instanceof i) {
                        obj8 = null;
                    }
                    reply7.reply(G4.l.e((Boolean) obj8));
                }
                break;
            case 25:
                j jVar8 = (j) obj;
                Throwable a12 = j.a(jVar8.f1649S);
                BasicMessageChannel.Reply reply8 = this.f10063T;
                if (a12 != null) {
                    reply8.reply(S4.a(a12));
                } else {
                    Object obj9 = jVar8.f1649S;
                    if (obj9 instanceof i) {
                        obj9 = null;
                    }
                    reply8.reply(G4.l.e((Boolean) obj9));
                }
                break;
            case Build.API_LEVELS.API_26 /* 26 */:
                Throwable a13 = j.a(((j) obj).f1649S);
                BasicMessageChannel.Reply reply9 = this.f10063T;
                if (a13 != null) {
                    reply9.reply(S4.a(a13));
                } else {
                    reply9.reply(G4.l.e(null));
                }
                break;
            default:
                j jVar9 = (j) obj;
                Throwable a14 = j.a(jVar9.f1649S);
                BasicMessageChannel.Reply reply10 = this.f10063T;
                if (a14 != null) {
                    reply10.reply(S4.a(a14));
                } else {
                    Object obj10 = jVar9.f1649S;
                    if (obj10 instanceof i) {
                        obj10 = null;
                    }
                    reply10.reply(G4.l.e((Boolean) obj10));
                }
                break;
        }
        return p.f1660a;
    }
}
