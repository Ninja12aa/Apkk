package c6;

import android.os.Environment;

/* loaded from: classes.dex */
enum b {
    Image("image/*", ".jpg", Environment.DIRECTORY_PICTURES),
    Video("video/*", ".mp4", Environment.DIRECTORY_MOVIES),
    Audio("audio/*", ".mp3", Environment.DIRECTORY_MUSIC);


    /* renamed from: a, reason: collision with root package name */
    private final String f5783a;

    /* renamed from: b, reason: collision with root package name */
    private final String f5784b;

    /* renamed from: c, reason: collision with root package name */
    private final String f5785c;

    b(String str, String str2, String str3) {
        this.f5783a = str;
        this.f5784b = str2;
        this.f5785c = str3;
    }

    public String b() {
        return this.f5784b;
    }

    public String c() {
        return this.f5783a;
    }

    public String d() {
        return this.f5785c;
    }
}
