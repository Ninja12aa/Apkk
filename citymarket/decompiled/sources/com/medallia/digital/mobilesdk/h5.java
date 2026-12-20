package com.medallia.digital.mobilesdk;

/* loaded from: classes3.dex */
enum h5 {
    upload,
    video,
    audio;

    protected static h5 a(String str) {
        h5 h5Var = upload;
        if (h5Var.name().equals(str)) {
            return h5Var;
        }
        h5 h5Var2 = video;
        return h5Var2.name().equals(str) ? h5Var2 : audio;
    }

    protected static String b(String str) {
        if (upload.name().equals(str) || video.name().equals(str)) {
            return "video/mp4";
        }
        if (audio.name().equals(str)) {
            return "audio/wav";
        }
        return null;
    }

    protected static String c(String str) {
        if (upload.name().equals(str) || video.name().equals(str)) {
            return ".mp4";
        }
        if (audio.name().equals(str)) {
            return ".wav";
        }
        return null;
    }

    protected static String d(String str) {
        if (str == null || !str.contains(o2.f23978c)) {
            return str;
        }
        String[] split = str.split(o2.f23978c);
        return split.length > 0 ? split[0] : str;
    }
}
