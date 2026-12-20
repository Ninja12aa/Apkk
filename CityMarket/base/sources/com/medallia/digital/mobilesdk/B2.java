package com.medallia.digital.mobilesdk;

/* JADX INFO: loaded from: classes3.dex */
enum B2 {
    upload,
    video,
    audio;

    public static B2 a(String str) {
        B2 b10 = upload;
        if (b10.name().equals(str)) {
            return b10;
        }
        B2 b11 = video;
        return b11.name().equals(str) ? b11 : audio;
    }

    public static String b(String str) {
        if (upload.name().equals(str) || video.name().equals(str)) {
            return "video/mp4";
        }
        if (audio.name().equals(str)) {
            return "audio/wav";
        }
        return null;
    }

    public static String c(String str) {
        if (upload.name().equals(str) || video.name().equals(str)) {
            return ".mp4";
        }
        if (audio.name().equals(str)) {
            return ".wav";
        }
        return null;
    }

    public static String d(String str) {
        if (str == null || !str.contains(W0.f24417c)) {
            return str;
        }
        String[] strArrSplit = str.split(W0.f24417c);
        return strArrSplit.length > 0 ? strArrSplit[0] : str;
    }
}
