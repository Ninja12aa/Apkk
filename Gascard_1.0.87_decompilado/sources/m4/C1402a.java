package m4;

import B0.a0;
import B4.b;
import E4.c;
import F4.g;
import O2.AbstractC0384x0;
import U3.p;
import android.graphics.drawable.Drawable;
import android.media.CamcorderProfile;
import android.text.TextUtils;
import androidx.cardview.widget.CardView;
import androidx.lifecycle.V;
import androidx.lifecycle.Y;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import com.github.dart_lang.jni.R;
import com.google.crypto.tink.shaded.protobuf.D;
import io.sentry.DataCategory;
import io.sentry.SentryEnvelope;
import io.sentry.W0;
import io.sentry.clientreport.DiscardReason;
import io.sentry.clientreport.IClientReportRecorder;
import java.security.Provider;
import java.util.ArrayDeque;
import java.util.EnumMap;
import javax.crypto.Mac;
import l3.q;
import n0.InterfaceC1464k;
import n1.h;
import n4.C1487b;
import n4.C1488c;
import p4.C1546a;
import r3.k;
import u.InterfaceC1745e;
import u0.j;
import w3.r;
import y4.EnumC1927a;
import y4.d;
import y4.f;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: m4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1402a implements Y, c, I0.a, p, IClientReportRecorder, w3.c, InterfaceC1464k, D, k, InterfaceC1745e, f {

    /* renamed from: H, reason: collision with root package name */
    public static C1402a f11755H;

    public static String p(StringBuilder sb) {
        char c6;
        char c7;
        int length = sb.length();
        if (length != 0) {
            char c8 = 0;
            char charAt = sb.charAt(0);
            if (length >= 2) {
                c6 = sb.charAt(1);
            } else {
                c6 = 0;
            }
            if (length >= 3) {
                c7 = sb.charAt(2);
            } else {
                c7 = 0;
            }
            if (length >= 4) {
                c8 = sb.charAt(3);
            }
            int i6 = (charAt << 18) + (c6 << '\f') + (c7 << 6) + c8;
            char c9 = (char) ((i6 >> 16) & 255);
            char c10 = (char) ((i6 >> 8) & 255);
            char c11 = (char) (i6 & 255);
            StringBuilder sb2 = new StringBuilder(3);
            sb2.append(c9);
            if (length >= 2) {
                sb2.append(c10);
            }
            if (length >= 3) {
                sb2.append(c11);
            }
            return sb2.toString();
        }
        throw new IllegalStateException("StringBuilder must not be empty");
    }

    @Override // androidx.lifecycle.Y
    public V a(Class cls) {
        return new a0(true);
    }

    @Override // r3.k
    public Object c(String str, Provider provider) {
        if (provider == null) {
            return Mac.getInstance(str);
        }
        return Mac.getInstance(str, provider);
    }

    @Override // u.InterfaceC1745e
    public CamcorderProfile e(int i6, int i7) {
        return CamcorderProfile.get(i6, i7);
    }

    @Override // u.InterfaceC1745e
    public boolean f(int i6, int i7) {
        return CamcorderProfile.hasProfile(i6, i7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // y4.f
    public b i(String str, EnumC1927a enumC1927a, EnumMap enumMap) {
        f fVar;
        switch (d.f14136a[enumC1927a.ordinal()]) {
            case 1:
                fVar = new g(1);
                break;
            case 2:
                fVar = new g(2);
                break;
            case 3:
                fVar = new g(0);
                break;
            case 4:
                fVar = new A2.f(4);
                break;
            case 5:
                fVar = new h(4);
                break;
            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                fVar = new F4.h(2);
                break;
            case j.DOUBLE_FIELD_NUMBER /* 7 */:
                fVar = new F4.h(3);
                break;
            case 8:
                fVar = new F4.h(1);
                break;
            case 9:
                fVar = new F4.h(0);
                break;
            case 10:
                fVar = new F3.f(4);
                break;
            case 11:
                fVar = new Object();
                break;
            case 12:
                fVar = new C1546a(1);
                break;
            case 13:
                fVar = new h(19);
                break;
            default:
                throw new IllegalArgumentException("No encoder available for format ".concat(String.valueOf(enumC1927a)));
        }
        return fVar.i(str, enumC1927a, enumMap);
    }

    @Override // w3.c
    public Object j(q qVar) {
        return new C1488c(qVar.e(r.a(C1487b.class)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x0051, code lost:
    
        O2.AbstractC0384x0.b(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0054, code lost:
    
        throw null;
     */
    @Override // E4.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void l(E4.d dVar) {
        boolean z3;
        String str = dVar.f907a;
        StringBuilder sb = dVar.f909c;
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            z3 = true;
            if (!dVar.b()) {
                break;
            }
            char a6 = dVar.a();
            if (a6 >= ' ' && a6 <= '?') {
                sb2.append(a6);
            } else if (a6 < '@' || a6 > '^') {
                break;
            } else {
                sb2.append((char) (a6 - '@'));
            }
            dVar.f910d++;
            if (sb2.length() >= 4) {
                sb.append(p(sb2));
                sb2.delete(0, 4);
                if (AbstractC0384x0.f(str, dVar.f910d, 4) != 4) {
                    dVar.f911e = 0;
                    break;
                }
            }
        }
        sb2.append((char) 31);
        try {
            int length = sb2.length();
            if (length == 0) {
                return;
            }
            if (length == 1) {
                dVar.c(sb.length());
                int length2 = dVar.f912f.f920b - sb.length();
                int length3 = (str.length() - dVar.f913g) - dVar.f910d;
                if (length3 > length2) {
                    dVar.c(sb.length() + 1);
                    length2 = dVar.f912f.f920b - sb.length();
                }
                if (length3 <= length2 && length2 <= 2) {
                    return;
                }
            }
            if (length <= 4) {
                int i6 = length - 1;
                String p6 = p(sb2);
                if (dVar.b() || i6 > 2) {
                    z3 = false;
                }
                if (i6 <= 2) {
                    dVar.c(sb.length() + i6);
                    if (dVar.f912f.f920b - sb.length() >= 3) {
                        dVar.c(sb.length() + p6.length());
                        z3 = false;
                    }
                }
                if (z3) {
                    dVar.f912f = null;
                    dVar.f910d -= i6;
                } else {
                    sb.append(p6);
                }
                return;
            }
            throw new IllegalStateException("Count must not exceed 4");
        } finally {
            dVar.f911e = 0;
        }
    }

    @Override // I0.a
    public CharSequence m(Preference preference) {
        ListPreference listPreference = (ListPreference) preference;
        if (!TextUtils.isEmpty(null)) {
            return null;
        }
        return listPreference.f6078H.getString(R.string.not_set);
    }

    @Override // U3.p
    public Object n() {
        return new ArrayDeque();
    }

    public void q(V0.a aVar, float f2) {
        X.a aVar2 = (X.a) ((Drawable) aVar.f4558L);
        CardView cardView = (CardView) aVar.f4559M;
        boolean useCompatPadding = cardView.getUseCompatPadding();
        boolean preventCornerOverlap = cardView.getPreventCornerOverlap();
        if (f2 != aVar2.f5031e || aVar2.f5032f != useCompatPadding || aVar2.f5033g != preventCornerOverlap) {
            aVar2.f5031e = f2;
            aVar2.f5032f = useCompatPadding;
            aVar2.f5033g = preventCornerOverlap;
            aVar2.b(null);
            aVar2.invalidateSelf();
        }
        if (!cardView.getUseCompatPadding()) {
            aVar.Z(0, 0, 0, 0);
            return;
        }
        X.a aVar3 = (X.a) ((Drawable) aVar.f4558L);
        float f6 = aVar3.f5031e;
        float f7 = aVar3.f5027a;
        int ceil = (int) Math.ceil(X.b.a(f6, f7, cardView.getPreventCornerOverlap()));
        int ceil2 = (int) Math.ceil(X.b.b(f6, f7, cardView.getPreventCornerOverlap()));
        aVar.Z(ceil, ceil2, ceil, ceil2);
    }

    @Override // io.sentry.clientreport.IClientReportRecorder
    public SentryEnvelope g(SentryEnvelope sentryEnvelope) {
        return sentryEnvelope;
    }

    @Override // io.sentry.clientreport.IClientReportRecorder
    public void b(DiscardReason discardReason, DataCategory dataCategory) {
    }

    @Override // io.sentry.clientreport.IClientReportRecorder
    public void h(DiscardReason discardReason, W0 w02) {
    }

    @Override // io.sentry.clientreport.IClientReportRecorder
    public void k(DiscardReason discardReason, SentryEnvelope sentryEnvelope) {
    }

    @Override // io.sentry.clientreport.IClientReportRecorder
    public void d(DiscardReason discardReason, DataCategory dataCategory, long j) {
    }

    @Override // n0.InterfaceC1464k
    public void onScrollLimit(int i6, int i7, int i8, boolean z3) {
    }

    @Override // n0.InterfaceC1464k
    public void onScrollProgress(int i6, int i7, int i8, int i9) {
    }
}
