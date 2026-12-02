package org.tukaani.xz.lz;

import org.tukaani.xz.ArrayCache;

/* loaded from: classes5.dex */
final class BT4 extends LZEncoder {
    private int cyclicPos;
    private final int cyclicSize;
    private final int depthLimit;
    private final Hash234 hash;
    private int lzPos;
    private final Matches matches;
    private final int[] tree;

    /* JADX INFO: Access modifiers changed from: package-private */
    public BT4(int i, int i2, int i3, int i4, int i5, int i6, ArrayCache arrayCache) {
        super(i, i2, i3, i4, i5, arrayCache);
        this.cyclicPos = -1;
        int i7 = i + 1;
        this.cyclicSize = i7;
        this.lzPos = i7;
        this.hash = new Hash234(i, arrayCache);
        this.tree = arrayCache.getIntArray(i7 * 2, false);
        this.matches = new Matches(i4 - 1);
        this.depthLimit = i6 <= 0 ? (i4 / 2) + 16 : i6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int getMemoryUsage(int i) {
        return Hash234.getMemoryUsage(i) + (i / 128) + 10;
    }

    private int movePos() {
        int movePos = movePos(this.niceLen, 4);
        if (movePos != 0) {
            int i = this.lzPos + 1;
            this.lzPos = i;
            if (i == Integer.MAX_VALUE) {
                int i2 = Integer.MAX_VALUE - this.cyclicSize;
                this.hash.normalize(i2);
                normalize(this.tree, this.cyclicSize * 2, i2);
                this.lzPos -= i2;
            }
            int i3 = this.cyclicPos + 1;
            this.cyclicPos = i3;
            if (i3 == this.cyclicSize) {
                this.cyclicPos = 0;
            }
        }
        return movePos;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0038, code lost:
    
        if (r12.buf[(r12.readPos + r8) - r6] == r12.buf[r12.readPos + r8]) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003a, code lost:
    
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003c, code lost:
    
        if (r8 != r13) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x005a, code lost:
    
        if (r12.buf[(r12.readPos + r8) - r6] == r12.buf[r12.readPos + r8]) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003e, code lost:
    
        r13 = r12.tree;
        r13[r1] = r13[r0];
        r13[r2] = r13[r0 + 1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006f, code lost:
    
        if ((r12.buf[(r12.readPos + r8) - r6] & 255) >= (r12.buf[r12.readPos + r8] & 255)) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0071, code lost:
    
        r5 = r12.tree;
        r5[r1] = r14;
        r0 = r0 + 1;
        r14 = r5[r0];
        r1 = r0;
        r5 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007c, code lost:
    
        r4 = r12.tree;
        r4[r2] = r14;
        r14 = r4[r0];
        r2 = r0;
        r4 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0086, code lost:
    
        r13 = r12.tree;
        r13[r2] = 0;
        r13[r1] = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008c, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void skip(int i, int i2) {
        int i3;
        int i4 = this.depthLimit;
        int i5 = this.cyclicPos;
        int i6 = (i5 << 1) + 1;
        int i7 = i5 << 1;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            int i10 = this.lzPos - i2;
            int i11 = i4 - 1;
            if (i4 == 0 || i10 >= (i3 = this.cyclicSize)) {
                break;
            }
            int i12 = this.cyclicPos;
            int i13 = i12 - i10;
            if (i10 <= i12) {
                i3 = 0;
            }
            int i14 = (i13 + i3) << 1;
            int min = Math.min(i8, i9);
            i4 = i11;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00fb, code lost:
    
        if (r16.buf[(r16.readPos + r14) - r12] == r16.buf[r16.readPos + r14]) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00fd, code lost:
    
        r14 = r14 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00ff, code lost:
    
        if (r14 >= r1) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0110, code lost:
    
        if (r16.buf[(r16.readPos + r14) - r12] == r16.buf[r16.readPos + r14]) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0112, code lost:
    
        if (r14 <= r7) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0114, code lost:
    
        r16.matches.len[r16.matches.count] = r14;
        r16.matches.dist[r16.matches.count] = r12 - 1;
        r16.matches.count++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0132, code lost:
    
        if (r14 < r3) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0141, code lost:
    
        r7 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0157, code lost:
    
        if ((r16.buf[(r16.readPos + r14) - r12] & 255) >= (r16.buf[r16.readPos + r14] & 255)) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0159, code lost:
    
        r2 = r16.tree;
        r2[r5] = r6;
        r4 = r4 + 1;
        r6 = r2[r4];
        r5 = r4;
        r11 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0165, code lost:
    
        r2 = r16.tree;
        r2[r9] = r6;
        r6 = r2[r4];
        r9 = r4;
        r10 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0134, code lost:
    
        r1 = r16.tree;
        r1[r5] = r1[r4];
        r1[r9] = r1[r4 + 1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0172, code lost:
    
        r1 = r16.tree;
        r1[r9] = 0;
        r1[r5] = 0;
     */
    @Override // org.tukaani.xz.lz.LZEncoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Matches getMatches() {
        int i;
        int i2;
        int i3 = 0;
        this.matches.count = 0;
        int i4 = this.matchLenMax;
        int i5 = this.niceLen;
        int movePos = movePos();
        if (movePos < i4) {
            if (movePos == 0) {
                return this.matches;
            }
            i4 = movePos;
            if (i5 > movePos) {
                i5 = i4;
            }
        }
        this.hash.calcHashes(this.buf, this.readPos);
        int hash2Pos = this.lzPos - this.hash.getHash2Pos();
        int hash3Pos = this.lzPos - this.hash.getHash3Pos();
        int hash4Pos = this.hash.getHash4Pos();
        this.hash.updateTables(this.lzPos);
        if (hash2Pos >= this.cyclicSize || this.buf[this.readPos - hash2Pos] != this.buf[this.readPos]) {
            i = 0;
        } else {
            i = 2;
            this.matches.len[0] = 2;
            this.matches.dist[0] = hash2Pos - 1;
            this.matches.count = 1;
        }
        if (hash2Pos != hash3Pos && hash3Pos < this.cyclicSize && this.buf[this.readPos - hash3Pos] == this.buf[this.readPos]) {
            int[] iArr = this.matches.dist;
            Matches matches = this.matches;
            int i6 = matches.count;
            matches.count = i6 + 1;
            iArr[i6] = hash3Pos - 1;
            hash2Pos = hash3Pos;
            i = 3;
        }
        if (this.matches.count > 0) {
            while (i < i4 && this.buf[(this.readPos + i) - hash2Pos] == this.buf[this.readPos + i]) {
                i++;
            }
            this.matches.len[this.matches.count - 1] = i;
            if (i >= i5) {
                skip(i5, hash4Pos);
                return this.matches;
            }
        }
        int i7 = i >= 3 ? i : 3;
        int i8 = this.depthLimit;
        int i9 = this.cyclicPos;
        int i10 = (i9 << 1) + 1;
        int i11 = i9 << 1;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            int i14 = this.lzPos - hash4Pos;
            int i15 = i8 - 1;
            if (i8 == 0 || i14 >= (i2 = this.cyclicSize)) {
                break;
            }
            int i16 = this.cyclicPos;
            int i17 = i16 - i14;
            if (i14 <= i16) {
                i2 = i3;
            }
            int i18 = (i17 + i2) << 1;
            int min = Math.min(i12, i13);
            i8 = i15;
            i3 = 0;
        }
        return this.matches;
    }

    @Override // org.tukaani.xz.lz.LZEncoder
    public void putArraysToCache(ArrayCache arrayCache) {
        arrayCache.putArray(this.tree);
        this.hash.putArraysToCache(arrayCache);
        super.putArraysToCache(arrayCache);
    }

    @Override // org.tukaani.xz.lz.LZEncoder
    public void skip(int i) {
        while (true) {
            int i2 = i - 1;
            if (i <= 0) {
                return;
            }
            int i3 = this.niceLen;
            int movePos = movePos();
            if (movePos < i3) {
                if (movePos == 0) {
                    i = i2;
                } else {
                    i3 = movePos;
                }
            }
            this.hash.calcHashes(this.buf, this.readPos);
            int hash4Pos = this.hash.getHash4Pos();
            this.hash.updateTables(this.lzPos);
            skip(i3, hash4Pos);
            i = i2;
        }
    }
}
