package j$.time.format;

/* loaded from: classes2.dex */
public final class j extends k {
    @Override // j$.time.format.k
    public final k d(String str, String str2, k kVar) {
        return new k(str, str2, kVar);
    }

    @Override // j$.time.format.k
    public final boolean b(char c6, char c7) {
        return p.b(c6, c7);
    }

    @Override // j$.time.format.k
    public final boolean e(CharSequence charSequence, int i6, int i7) {
        int length = this.f10611a.length();
        if (length > i7 - i6) {
            return false;
        }
        int i8 = 0;
        while (true) {
            int i9 = length - 1;
            if (length <= 0) {
                return true;
            }
            int i10 = i8 + 1;
            int i11 = i6 + 1;
            if (!p.b(this.f10611a.charAt(i8), charSequence.charAt(i6))) {
                return false;
            }
            i6 = i11;
            length = i9;
            i8 = i10;
        }
    }
}
