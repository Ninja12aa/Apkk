package M1;

import com.google.android.libraries.barhopper.RecognitionOptions;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: M1.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0150w {

    /* renamed from: a, reason: collision with root package name */
    public static final C0150w f2094a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f2095b = new HashMap();

    public static final void a(InterfaceC0145q interfaceC0145q, EnumC0147t enumC0147t) {
        G5.i.f("feature", enumC0147t);
        AbstractC0152y.c(new C0149v(interfaceC0145q, enumC0147t));
    }

    public static final boolean b(EnumC0147t enumC0147t) {
        boolean z3;
        G5.i.f("feature", enumC0147t);
        boolean z4 = false;
        if (EnumC0147t.Unknown != enumC0147t) {
            if (EnumC0147t.Core != enumC0147t) {
                String string = t1.s.a().getSharedPreferences("com.facebook.internal.FEATURE_MANAGER", 0).getString("FBSDKFeature" + enumC0147t, null);
                if (string == null || !string.equals("18.1.3")) {
                    EnumC0147t b6 = enumC0147t.b();
                    if (b6 == enumC0147t) {
                        switch (AbstractC0148u.f2091a[enumC0147t.ordinal()]) {
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                            case 14:
                            case 15:
                            case RecognitionOptions.DATA_MATRIX /* 16 */:
                            case 17:
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case RecognitionOptions.EAN_13 /* 32 */:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                                break;
                            default:
                                z4 = true;
                                break;
                        }
                        return AbstractC0152y.b("FBSDKFeature" + enumC0147t, t1.s.b(), z4);
                    }
                    if (b(b6)) {
                        switch (AbstractC0148u.f2091a[enumC0147t.ordinal()]) {
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                            case 14:
                            case 15:
                            case RecognitionOptions.DATA_MATRIX /* 16 */:
                            case 17:
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case RecognitionOptions.EAN_13 /* 32 */:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                                z3 = false;
                                break;
                            default:
                                z3 = true;
                                break;
                        }
                        if (AbstractC0152y.b("FBSDKFeature" + enumC0147t, t1.s.b(), z3)) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }
}
