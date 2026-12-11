package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.m3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1118m3 implements Iterator {

    /* renamed from: S, reason: collision with root package name */
    public String f7912S;

    /* renamed from: U, reason: collision with root package name */
    public final CharSequence f7914U;

    /* renamed from: T, reason: collision with root package name */
    public int f7913T = 2;

    /* renamed from: V, reason: collision with root package name */
    public int f7915V = 0;

    /* renamed from: W, reason: collision with root package name */
    public int f7916W = Integer.MAX_VALUE;

    public C1118m3(C1166s5 c1166s5, CharSequence charSequence) {
        this.f7914U = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i5;
        int i6 = this.f7913T;
        if (i6 == 4) {
            throw new IllegalStateException();
        }
        int i7 = i6 - 1;
        String str = null;
        if (i6 == 0) {
            throw null;
        }
        if (i7 == 0) {
            return true;
        }
        if (i7 != 2) {
            this.f7913T = 4;
            int i8 = this.f7915V;
            while (true) {
                int i9 = this.f7915V;
                if (i9 == -1) {
                    this.f7913T = 3;
                    break;
                }
                CharSequence charSequence = this.f7914U;
                int length = charSequence.length() - 4;
                while (true) {
                    if (i9 > length) {
                        i9 = -1;
                        break;
                    }
                    for (int i10 = 0; i10 < 4; i10++) {
                        if (charSequence.charAt(i10 + i9) != "#vk ".charAt(i10)) {
                            break;
                        }
                    }
                    break;
                    i9++;
                }
                if (i9 == -1) {
                    i9 = charSequence.length();
                    this.f7915V = -1;
                    i5 = -1;
                } else {
                    i5 = i9 + 4;
                    this.f7915V = i5;
                }
                if (i5 == i8) {
                    int i11 = i5 + 1;
                    this.f7915V = i11;
                    if (i11 > charSequence.length()) {
                        this.f7915V = -1;
                    }
                } else {
                    if (i8 < i9) {
                        charSequence.charAt(i8);
                    }
                    if (i8 < i9) {
                        charSequence.charAt(i9 - 1);
                    }
                    int i12 = this.f7916W;
                    if (i12 == 1) {
                        i9 = charSequence.length();
                        this.f7915V = -1;
                        if (i9 > i8) {
                            charSequence.charAt(i9 - 1);
                        }
                    } else {
                        this.f7916W = i12 - 1;
                    }
                    str = charSequence.subSequence(i8, i9).toString();
                }
            }
            this.f7912S = str;
            if (this.f7913T != 3) {
                this.f7913T = 1;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f7913T = 2;
        String str = this.f7912S;
        this.f7912S = null;
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
