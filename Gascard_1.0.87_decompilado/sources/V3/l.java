package V3;

import S3.E;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class l implements E {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f4618H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Object f4619L;

    public /* synthetic */ l(int i6, Object obj) {
        this.f4618H = i6;
        this.f4619L = obj;
    }

    @Override // S3.E
    public final S3.D create(S3.l lVar, Z3.a aVar) {
        switch (this.f4618H) {
            case 0:
                if (aVar.f5347a == Number.class) {
                    return (n) this.f4619L;
                }
                return null;
            case 1:
                if (aVar.f5347a == Object.class) {
                    return new p(lVar, (S3.C) this.f4619L);
                }
                return null;
            default:
                Class cls = aVar.f5347a;
                if (cls != Calendar.class && cls != GregorianCalendar.class) {
                    return null;
                }
                return (S3.i) this.f4619L;
        }
    }

    public String toString() {
        switch (this.f4618H) {
            case 2:
                return "Factory[type=" + Calendar.class.getName() + "+" + GregorianCalendar.class.getName() + ",adapter=" + ((S3.i) this.f4619L) + "]";
            default:
                return super.toString();
        }
    }
}
