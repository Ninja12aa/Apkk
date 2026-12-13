package C6;

import Z6.r;
import android.content.Context;
import s3.k;

/* loaded from: classes.dex */
public class h implements V6.b {

    /* renamed from: a, reason: collision with root package name */
    public r f1190a;

    /* renamed from: b, reason: collision with root package name */
    public k f1191b;

    @Override // V6.b
    public final void onAttachedToEngine(V6.a aVar) {
        Context context = aVar.f7106a;
        Z6.f fVar = aVar.f7108c;
        this.f1191b = new k(context, fVar);
        r rVar = new r(fVar, "com.ryanheise.just_audio.methods");
        this.f1190a = rVar;
        rVar.b(this.f1191b);
        aVar.f7107b.f5337u.add(new g(this, 0));
    }

    @Override // V6.b
    public final void onDetachedFromEngine(V6.a aVar) {
        this.f1191b.y();
        this.f1191b = null;
        this.f1190a.b(null);
    }
}
