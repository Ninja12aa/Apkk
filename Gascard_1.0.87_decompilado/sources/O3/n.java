package O3;

import M1.InterfaceC0145q;
import O2.AbstractC0216g1;
import O2.O6;
import com.google.firebase.messaging.FirebaseMessaging;
import g5.InterfaceC1009c;
import io.flutter.plugins.googlemaps.C1097y;
import io.sentry.IScope;
import io.sentry.ScopeCallback;
import io.sentry.Sentry;
import io.sentry.SentryOptions;
import io.sentry.android.core.ActivityLifecycleIntegration;
import io.sentry.flutter.SentryFlutterPlugin;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class n implements b3.h, InterfaceC1009c, Sentry.OptionsConfiguration, ScopeCallback, InterfaceC0145q {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f3243H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ String f3244L;

    public /* synthetic */ n(F3.f fVar, String str, int i6) {
        this.f3243H = i6;
        this.f3244L = str;
    }

    @Override // g5.InterfaceC1009c
    public void K(Object obj) {
        switch (this.f3243H) {
            case 2:
                if (obj instanceof List) {
                    List list = (List) obj;
                    if (list.size() > 1) {
                        new C1097y((String) list.get(0), (String) list.get(1), list.get(2));
                        return;
                    }
                    return;
                }
                O6.a(this.f3244L);
                return;
            case 3:
                if (obj instanceof List) {
                    List list2 = (List) obj;
                    if (list2.size() > 1) {
                        new C1097y((String) list2.get(0), (String) list2.get(1), list2.get(2));
                        return;
                    }
                    return;
                }
                O6.a(this.f3244L);
                return;
            case 4:
                if (obj instanceof List) {
                    List list3 = (List) obj;
                    if (list3.size() > 1) {
                        new C1097y((String) list3.get(0), (String) list3.get(1), list3.get(2));
                        return;
                    }
                    return;
                }
                O6.a(this.f3244L);
                return;
            case 5:
                if (obj instanceof List) {
                    List list4 = (List) obj;
                    if (list4.size() > 1) {
                        new C1097y((String) list4.get(0), (String) list4.get(1), list4.get(2));
                        return;
                    }
                    return;
                }
                O6.a(this.f3244L);
                return;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                if (obj instanceof List) {
                    List list5 = (List) obj;
                    if (list5.size() > 1) {
                        new C1097y((String) list5.get(0), (String) list5.get(1), list5.get(2));
                        return;
                    }
                    return;
                }
                O6.a(this.f3244L);
                return;
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                if (obj instanceof List) {
                    List list6 = (List) obj;
                    if (list6.size() > 1) {
                        new C1097y((String) list6.get(0), (String) list6.get(1), list6.get(2));
                        return;
                    }
                    return;
                }
                O6.a(this.f3244L);
                return;
            case 8:
                if (obj instanceof List) {
                    List list7 = (List) obj;
                    if (list7.size() > 1) {
                        new C1097y((String) list7.get(0), (String) list7.get(1), list7.get(2));
                        return;
                    }
                    return;
                }
                O6.a(this.f3244L);
                return;
            case 9:
                if (obj instanceof List) {
                    List list8 = (List) obj;
                    if (list8.size() > 1) {
                        new C1097y((String) list8.get(0), (String) list8.get(1), list8.get(2));
                        return;
                    }
                    return;
                }
                O6.a(this.f3244L);
                return;
            case 10:
                if (obj instanceof List) {
                    List list9 = (List) obj;
                    if (list9.size() > 1) {
                        new C1097y((String) list9.get(0), (String) list9.get(1), list9.get(2));
                        return;
                    }
                    return;
                }
                O6.a(this.f3244L);
                return;
            case 11:
                if (obj instanceof List) {
                    List list10 = (List) obj;
                    if (list10.size() > 1) {
                        new C1097y((String) list10.get(0), (String) list10.get(1), list10.get(2));
                        return;
                    }
                    return;
                }
                O6.a(this.f3244L);
                return;
            case 12:
                if (obj instanceof List) {
                    List list11 = (List) obj;
                    if (list11.size() > 1) {
                        new C1097y((String) list11.get(0), (String) list11.get(1), list11.get(2));
                        return;
                    }
                    return;
                }
                O6.a(this.f3244L);
                return;
            case 13:
                if (obj instanceof List) {
                    List list12 = (List) obj;
                    if (list12.size() > 1) {
                        new C1097y((String) list12.get(0), (String) list12.get(1), list12.get(2));
                        return;
                    }
                    return;
                }
                O6.a(this.f3244L);
                return;
            case 14:
                if (obj instanceof List) {
                    List list13 = (List) obj;
                    if (list13.size() > 1) {
                        new C1097y((String) list13.get(0), (String) list13.get(1), list13.get(2));
                        return;
                    }
                    return;
                }
                O6.a(this.f3244L);
                return;
            case 15:
                if (obj instanceof List) {
                    List list14 = (List) obj;
                    if (list14.size() > 1) {
                        new C1097y((String) list14.get(0), (String) list14.get(1), list14.get(2));
                        return;
                    }
                    return;
                }
                O6.a(this.f3244L);
                return;
            default:
                if (obj instanceof List) {
                    List list15 = (List) obj;
                    if (list15.size() > 1) {
                        new C1097y((String) list15.get(0), (String) list15.get(1), list15.get(2));
                        return;
                    }
                    return;
                }
                O6.a(this.f3244L);
                return;
        }
    }

    @Override // b3.h
    public b3.o a(Object obj) {
        int i6 = this.f3243H;
        String str = this.f3244L;
        G g6 = (G) obj;
        switch (i6) {
            case 0:
                A a6 = FirebaseMessaging.f7086l;
                g6.getClass();
                b3.o d6 = g6.d(new D("S", str));
                g6.f();
                return d6;
            default:
                A a7 = FirebaseMessaging.f7086l;
                g6.getClass();
                b3.o d7 = g6.d(new D("U", str));
                g6.f();
                return d7;
        }
    }

    @Override // io.sentry.Sentry.OptionsConfiguration
    public void configure(SentryOptions sentryOptions) {
        Sentry.c(this.f3244L, sentryOptions);
    }

    @Override // M1.InterfaceC0145q
    public void d(boolean z3) {
        boolean z4;
        String str = this.f3244L;
        int i6 = t1.n.f12984H;
        if (z3) {
            try {
                S1.a aVar = new S1.a(str);
                if (aVar.f4053b != null && aVar.f4054c != null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    AbstractC0216g1.g(aVar.f4052a, aVar.toString());
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // io.sentry.ScopeCallback
    public void run(IScope iScope) {
        int i6 = this.f3243H;
        String str = this.f3244L;
        switch (i6) {
            case 18:
                int i7 = ActivityLifecycleIntegration.f8825p0;
                iScope.setScreen(str);
                return;
            default:
                SentryFlutterPlugin.Companion.c(str, iScope);
                return;
        }
    }

    public /* synthetic */ n(String str, int i6) {
        this.f3243H = i6;
        this.f3244L = str;
    }
}
