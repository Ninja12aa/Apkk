package k6;

import org.apache.tika.pipes.PipesConfigBase;

/* renamed from: k6.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0916a extends e {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f13704c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0916a(Z5.a aVar, int i9) {
        super(aVar);
        this.f13704c = i9;
    }

    @Override // E4.g
    public final String o() {
        if (((Z5.a) this.f2062a).f8176b != 60) {
            throw V5.i.f7080c;
        }
        StringBuilder sb = new StringBuilder();
        s(5, sb);
        w(sb, 45, 15);
        return sb.toString();
    }

    @Override // k6.e
    public final void u(int i9, StringBuilder sb) {
        switch (this.f13704c) {
            case 0:
                sb.append("(3103)");
                break;
            default:
                if (i9 >= 10000) {
                    sb.append("(3203)");
                    break;
                } else {
                    sb.append("(3202)");
                    break;
                }
        }
    }

    @Override // k6.e
    public final int v(int i9) {
        switch (this.f13704c) {
            case 0:
                return i9;
            default:
                return i9 < 10000 ? i9 : i9 - PipesConfigBase.DEFAULT_MAX_FILES_PROCESSED_PER_PROCESS;
        }
    }
}
