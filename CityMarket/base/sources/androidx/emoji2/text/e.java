package androidx.emoji2.text;

import androidx.annotation.NonNull;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: EmojiCompatInitializer.java */
/* JADX INFO: loaded from: classes.dex */
public class e extends d.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d.i f14863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ThreadPoolExecutor f14864b;

    public e(EmojiCompatInitializer.b bVar, d.i iVar, ThreadPoolExecutor threadPoolExecutor) {
        this.f14863a = iVar;
        this.f14864b = threadPoolExecutor;
    }

    @Override // androidx.emoji2.text.d.i
    public final void a(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.f14864b;
        try {
            this.f14863a.a(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // androidx.emoji2.text.d.i
    public final void b(@NonNull h hVar) {
        ThreadPoolExecutor threadPoolExecutor = this.f14864b;
        try {
            this.f14863a.b(hVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
