package t;

import android.app.KeyguardManager;
import android.content.Context;
import android.os.Build;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import com.linn.datcel.R;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class h implements androidx.lifecycle.C {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16088a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f16089b;

    public /* synthetic */ h(o oVar, int i9) {
        this.f16088a = i9;
        this.f16089b = oVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x00f4, code lost:
    
        if (r9 == false) goto L76;
     */
    @Override // androidx.lifecycle.C
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(Object obj) {
        boolean z8;
        switch (this.f16088a) {
            case 0:
                C1254e c1254e = (C1254e) obj;
                if (c1254e != null) {
                    o oVar = this.f16089b;
                    oVar.getClass();
                    int i9 = c1254e.f16082a;
                    switch (i9) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 7:
                        case 8:
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                        case 10:
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                            break;
                        case 6:
                        default:
                            i9 = 8;
                            break;
                    }
                    Context q4 = oVar.q();
                    int i10 = Build.VERSION.SDK_INT;
                    int i11 = 0;
                    if (i10 < 29 && ((i9 == 7 || i9 == 9) && q4 != null)) {
                        KeyguardManager a2 = D.a(q4);
                        if ((a2 == null ? false : D.b(a2)) && D2.e.p(oVar.f16095l0.c())) {
                            oVar.e0();
                            oVar.f16095l0.d(null);
                            break;
                        }
                    }
                    boolean d0 = oVar.d0();
                    CharSequence charSequence = c1254e.f16083b;
                    if (d0) {
                        if (charSequence == null) {
                            charSequence = P7.i.i(oVar.q(), i9);
                        }
                        if (i9 == 5) {
                            int i12 = oVar.f16095l0.f16109j;
                            if (i12 == 0 || i12 == 3) {
                                oVar.g0(i9, charSequence);
                            }
                            oVar.a0();
                        } else {
                            if (oVar.f16095l0.f16118u) {
                                oVar.f0(i9, charSequence);
                            } else {
                                oVar.i0(charSequence);
                                T3.a aVar = new T3.a(oVar, i9, charSequence);
                                Context q5 = oVar.q();
                                if (q5 != null) {
                                    String str = Build.MODEL;
                                    if (i10 == 28 && str != null) {
                                        for (String str2 : q5.getResources().getStringArray(R.array.hide_fingerprint_instantly_prefixes)) {
                                            if (str.startsWith(str2)) {
                                                z8 = true;
                                                break;
                                            }
                                        }
                                    }
                                    z8 = false;
                                    break;
                                }
                                i11 = 2000;
                                oVar.f16094k0.postDelayed(aVar, i11);
                            }
                            oVar.f16095l0.f16118u = true;
                        }
                    } else {
                        if (charSequence == null) {
                            charSequence = oVar.u(R.string.default_error_msg) + StringUtils.SPACE + i9;
                        }
                        oVar.f0(i9, charSequence);
                    }
                    oVar.f16095l0.d(null);
                }
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    o oVar2 = this.f16089b;
                    if (oVar2.c0()) {
                        oVar2.e0();
                    } else {
                        v vVar = oVar2.f16095l0;
                        String str3 = vVar.f16108i;
                        if (str3 == null) {
                            L0.d dVar = vVar.f16103d;
                            if (dVar != null) {
                                str3 = (String) dVar.f4152f;
                                if (str3 == null) {
                                    str3 = StringUtils.EMPTY;
                                }
                            } else {
                                str3 = null;
                            }
                        }
                        if (str3 == null) {
                            str3 = oVar2.u(R.string.default_error_msg);
                        }
                        oVar2.f0(13, str3);
                        oVar2.Z(2);
                    }
                    oVar2.f16095l0.g(false);
                    break;
                }
                break;
        }
    }
}
