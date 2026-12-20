package fe;

/* loaded from: classes3.dex */
class j implements g0 {
    j() {
    }

    @Override // fe.g0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Character a(String str) {
        if (str.length() == 1) {
            return Character.valueOf(str.charAt(0));
        }
        throw new w("Cannot convert '%s' to a character", str);
    }
}
