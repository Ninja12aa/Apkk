package r7;

import O0.v;
import S0.AbstractC0251a;
import S0.C0273x;
import S0.I;
import X4.AbstractC0301a;
import android.content.Context;
import android.net.Uri;
import i4.e;
import java.util.Collections;
import java.util.List;
import javax.net.SocketFactory;
import org.apache.tika.utils.StringUtils;
import s8.k;
import v0.C1338A;
import v0.C1376s;
import v0.C1377t;
import v0.C1378u;
import v0.C1379v;
import v0.C1381x;
import v0.X;
import x4.i0;

/* loaded from: classes.dex */
public final class l extends AbstractC0301a {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f15791b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(String str, int i9) {
        super(str);
        this.f15791b = i9;
    }

    @Override // X4.AbstractC0301a
    public final C1381x b() {
        switch (this.f15791b) {
            case 0:
                a1.u uVar = new a1.u();
                new X();
                List list = Collections.EMPTY_LIST;
                i0 i0Var = i0.f17552e;
                G0.t tVar = new G0.t();
                C1379v c1379v = C1379v.f17008a;
                Uri parse = Uri.parse(this.f7533a);
                return new C1381x(StringUtils.EMPTY, new C1376s(uVar), parse != null ? new C1378u(parse, null, null, list, i0Var, null, -9223372036854775807L) : null, new C1377t(tVar), C1338A.f16729B, c1379v);
            default:
                a1.u uVar2 = new a1.u();
                new X();
                List list2 = Collections.EMPTY_LIST;
                i0 i0Var2 = i0.f17552e;
                G0.t tVar2 = new G0.t();
                C1379v c1379v2 = C1379v.f17008a;
                Uri parse2 = Uri.parse(this.f7533a);
                return new C1381x(StringUtils.EMPTY, new C1376s(uVar2), parse2 != null ? new C1378u(parse2, null, null, list2, i0Var2, null, -9223372036854775807L) : null, new C1377t(tVar2), C1338A.f16729B, c1379v2);
        }
    }

    @Override // X4.AbstractC0301a
    public final I c(Context context) {
        switch (this.f15791b) {
            case 0:
                return new C0273x(context);
            default:
                return new I() { // from class: androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory

                    /* renamed from: a, reason: collision with root package name */
                    public final SocketFactory f9156a = SocketFactory.getDefault();

                    @Override // S0.I
                    public final AbstractC0251a c(C1381x c1381x) {
                        c1381x.f17010b.getClass();
                        C1378u c1378u = c1381x.f17010b;
                        c1378u.getClass();
                        String scheme = c1378u.f17002a.getScheme();
                        return new v(c1381x, (scheme == null || !k.g("rtspt", scheme)) ? new e(13) : new O0.I(), this.f9156a);
                    }
                };
        }
    }
}
