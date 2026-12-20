package androidx.emoji2.text;

import android.os.Build;
import androidx.annotation.NonNull;
import java.util.ArrayList;

/* JADX INFO: compiled from: EmojiCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends d.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d.a f14843a;

    public c(d.a aVar) {
        this.f14843a = aVar;
    }

    @Override // androidx.emoji2.text.d.i
    public final void a(Throwable th) {
        this.f14843a.f14857a.e(th);
    }

    @Override // androidx.emoji2.text.d.i
    public final void b(@NonNull h hVar) {
        d.a aVar = this.f14843a;
        aVar.f14856c = hVar;
        h hVar2 = aVar.f14856c;
        d dVar = aVar.f14857a;
        aVar.f14855b = new f(hVar2, dVar.f14852g, dVar.f14854i, false, null, Build.VERSION.SDK_INT >= 34 ? U0.d.a() : U0.e.a());
        d dVar2 = aVar.f14857a;
        dVar2.getClass();
        ArrayList arrayList = new ArrayList();
        dVar2.f14846a.writeLock().lock();
        try {
            dVar2.f14848c = 1;
            arrayList.addAll(dVar2.f14847b);
            dVar2.f14847b.clear();
            dVar2.f14846a.writeLock().unlock();
            dVar2.f14849d.post(new d.g(arrayList, dVar2.f14848c));
        } catch (Throwable th) {
            dVar2.f14846a.writeLock().unlock();
            throw th;
        }
    }
}
