package org.apache.commons.collections4.sequence;

import java.util.List;
import org.apache.commons.collections4.Equator;
import org.apache.commons.collections4.functors.DefaultEquator;

/* loaded from: classes3.dex */
public class SequencesComparator<T> {
    private final Equator<? super T> equator;
    private final List<T> sequence1;
    private final List<T> sequence2;
    private final int[] vDown;
    private final int[] vUp;

    private static class Snake {
        private final int diag;
        private final int end;
        private final int start;

        public Snake(int i10, int i11, int i12) {
            this.start = i10;
            this.end = i11;
            this.diag = i12;
        }

        public int getDiag() {
            return this.diag;
        }

        public int getEnd() {
            return this.end;
        }

        public int getStart() {
            return this.start;
        }
    }

    public SequencesComparator(List<T> list, List<T> list2) {
        this(list, list2, DefaultEquator.defaultEquator());
    }

    private void buildScript(int i10, int i11, int i12, int i13, EditScript<T> editScript) {
        Snake middleSnake = getMiddleSnake(i10, i11, i12, i13);
        if (middleSnake != null && ((middleSnake.getStart() != i11 || middleSnake.getDiag() != i11 - i13) && (middleSnake.getEnd() != i10 || middleSnake.getDiag() != i10 - i12))) {
            buildScript(i10, middleSnake.getStart(), i12, middleSnake.getStart() - middleSnake.getDiag(), editScript);
            for (int start = middleSnake.getStart(); start < middleSnake.getEnd(); start++) {
                editScript.append(new KeepCommand<>(this.sequence1.get(start)));
            }
            buildScript(middleSnake.getEnd(), i11, middleSnake.getEnd() - middleSnake.getDiag(), i13, editScript);
            return;
        }
        int i14 = i10;
        int i15 = i12;
        while (true) {
            if (i14 >= i11 && i15 >= i13) {
                return;
            }
            if (i14 < i11 && i15 < i13 && this.equator.equate(this.sequence1.get(i14), this.sequence2.get(i15))) {
                editScript.append(new KeepCommand<>(this.sequence1.get(i14)));
                i14++;
            } else if (i11 - i10 > i13 - i12) {
                editScript.append(new DeleteCommand<>(this.sequence1.get(i14)));
                i14++;
            } else {
                editScript.append(new InsertCommand<>(this.sequence2.get(i15)));
            }
            i15++;
        }
    }

    private Snake buildSnake(int i10, int i11, int i12, int i13) {
        int i14 = i10;
        while (true) {
            int i15 = i14 - i11;
            if (i15 >= i13 || i14 >= i12 || !this.equator.equate(this.sequence1.get(i14), this.sequence2.get(i15))) {
                break;
            }
            i14++;
        }
        return new Snake(i10, i14, i11);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0043, code lost:
    
        if (r11[r10 - 1] < r11[r10 + 1]) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00bc, code lost:
    
        if (r11[r12 + 1] <= r11[r12 - 1]) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0123, code lost:
    
        r5 = r5 + 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f6 A[LOOP:4: B:55:0x00dc->B:59:0x00f6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0104 A[EDGE_INSN: B:60:0x0104->B:61:0x0104 BREAK  A[LOOP:4: B:55:0x00dc->B:59:0x00f6], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Snake getMiddleSnake(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21 = i11 - i10;
        int i22 = i13 - i12;
        if (i21 == 0 || i22 == 0) {
            return null;
        }
        int i23 = i21 - i22;
        int i24 = i22 + i21;
        if (i24 % 2 != 0) {
            i24++;
        }
        int i25 = i24 / 2;
        int i26 = i25 + 1;
        this.vDown[i26] = i10;
        this.vUp[i26] = i11 + 1;
        int i27 = 0;
        while (i27 <= i25) {
            int i28 = -i27;
            for (int i29 = i28; i29 <= i27; i29 += 2) {
                int i30 = i29 + i25;
                if (i29 != i28) {
                    if (i29 != i27) {
                        int[] iArr = this.vDown;
                    }
                    int[] iArr2 = this.vDown;
                    iArr2[i30] = iArr2[i30 - 1] + 1;
                    i18 = this.vDown[i30];
                    for (i19 = ((i18 - i10) + i12) - i29; i18 < i11 && i19 < i13 && this.equator.equate(this.sequence1.get(i18), this.sequence2.get(i19)); i19++) {
                        i18++;
                        this.vDown[i30] = i18;
                    }
                    if (i23 % 2 == 0 && i23 - i27 <= i29 && i29 <= i23 + i27 && (i20 = this.vUp[i30 - i23]) <= this.vDown[i30]) {
                        return buildSnake(i20, (i29 + i10) - i12, i11, i13);
                    }
                }
                int[] iArr3 = this.vDown;
                iArr3[i30] = iArr3[i30 + 1];
                i18 = this.vDown[i30];
                while (i18 < i11) {
                    i18++;
                    this.vDown[i30] = i18;
                }
                if (i23 % 2 == 0) {
                }
            }
            int i31 = i23 - i27;
            int i32 = i31;
            while (true) {
                int i33 = i23 + i27;
                if (i32 <= i33) {
                    int i34 = (i32 + i25) - i23;
                    if (i32 != i31) {
                        if (i32 != i33) {
                            int[] iArr4 = this.vUp;
                        }
                        int[] iArr5 = this.vUp;
                        iArr5[i34] = iArr5[i34 - 1];
                        i14 = this.vUp[i34] - 1;
                        i15 = ((i14 - i10) + i12) - i32;
                        while (i14 >= i10 && i15 >= i12) {
                            i16 = i25;
                            if (this.equator.equate(this.sequence1.get(i14), this.sequence2.get(i15))) {
                                break;
                            }
                            this.vUp[i34] = i14;
                            i15--;
                            i14--;
                            i25 = i16;
                        }
                        i16 = i25;
                        if (i23 % 2 != 0 && i28 <= i32 && i32 <= i27 && (i17 = this.vUp[i34]) <= this.vDown[i34 + i23]) {
                            return buildSnake(i17, (i32 + i10) - i12, i11, i13);
                        }
                        i32 += 2;
                        i25 = i16;
                    }
                    this.vUp[i34] = r11[i34 + 1] - 1;
                    i14 = this.vUp[i34] - 1;
                    i15 = ((i14 - i10) + i12) - i32;
                    while (i14 >= i10) {
                        i16 = i25;
                        if (this.equator.equate(this.sequence1.get(i14), this.sequence2.get(i15))) {
                        }
                    }
                    i16 = i25;
                    if (i23 % 2 != 0) {
                    }
                    i32 += 2;
                    i25 = i16;
                }
            }
        }
        throw new RuntimeException("Internal Error");
    }

    public EditScript<T> getScript() {
        EditScript<T> editScript = new EditScript<>();
        buildScript(0, this.sequence1.size(), 0, this.sequence2.size(), editScript);
        return editScript;
    }

    public SequencesComparator(List<T> list, List<T> list2, Equator<? super T> equator) {
        this.sequence1 = list;
        this.sequence2 = list2;
        this.equator = equator;
        int size = list.size() + list2.size() + 2;
        this.vDown = new int[size];
        this.vUp = new int[size];
    }
}
