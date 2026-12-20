package c6;

import android.content.Intent;

/* loaded from: classes.dex */
class g extends f {

    /* renamed from: n, reason: collision with root package name */
    private final int f5787n;

    public g(int i10) {
        super(702, "android.media.action.VIDEO_CAPTURE", b.Video);
        this.f5787n = i10;
    }

    @Override // c6.f, c6.a
    public Intent a() {
        Intent a10 = super.a();
        a10.putExtra("android.intent.extra.videoQuality", this.f5787n);
        return a10;
    }
}
