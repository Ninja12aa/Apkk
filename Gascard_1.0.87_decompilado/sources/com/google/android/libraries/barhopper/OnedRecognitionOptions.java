package com.google.android.libraries.barhopper;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class OnedRecognitionOptions {
    private int ean13UpcaMinConsistentLines = 1;
    private int ean8MinConsistentLines = 3;
    private int upceMinConsistentLines = 3;
    private int code128MinConsistentLines = 1;
    private int code39MinConsistentLines = 2;
    private int code93MinConsistentLines = 2;
    private int itfMinConsistentLines = 3;
    private int codabarMinConsistentLines = 2;
    private int code128MinCodeLength = 2;
    private int code39MinCodeLength = 2;
    private int code93MinCodeLength = 2;
    private int itfMinCodeLength = 6;
    private int codabarMinCodeLength = 6;
    private boolean code39UseCheckDigit = false;
    private boolean code39UseExtendedMode = false;

    public int getCodabarMinCodeLength() {
        return this.codabarMinCodeLength;
    }

    public int getCodabarMinConsistentLines() {
        return this.codabarMinConsistentLines;
    }

    public int getCode128MinCodeLength() {
        return this.code128MinCodeLength;
    }

    public int getCode128MinConsistentLines() {
        return this.code128MinConsistentLines;
    }

    public int getCode39MinCodeLength() {
        return this.code39MinCodeLength;
    }

    public int getCode39MinConsistentLines() {
        return this.code39MinConsistentLines;
    }

    public boolean getCode39UseCheckDigit() {
        return this.code39UseCheckDigit;
    }

    public boolean getCode39UseExtendedMode() {
        return this.code39UseExtendedMode;
    }

    public int getCode93MinCodeLength() {
        return this.code93MinCodeLength;
    }

    public int getCode93MinConsistentLines() {
        return this.code93MinConsistentLines;
    }

    public int getEan13UpcaMinConsistentLines() {
        return this.ean13UpcaMinConsistentLines;
    }

    public int getEan8MinConsistentLines() {
        return this.ean8MinConsistentLines;
    }

    public int getItfMinCodeLength() {
        return this.itfMinCodeLength;
    }

    public int getItfMinConsistentLines() {
        return this.itfMinConsistentLines;
    }

    public int getUpceMinConsistentLines() {
        return this.upceMinConsistentLines;
    }

    public OnedRecognitionOptions setCodabarMinCodeLength(int i6) {
        this.codabarMinCodeLength = i6;
        return this;
    }

    public OnedRecognitionOptions setCodabarMinConsistentLines(int i6) {
        this.codabarMinConsistentLines = i6;
        return this;
    }

    public OnedRecognitionOptions setCode128MinCodeLength(int i6) {
        this.code128MinCodeLength = i6;
        return this;
    }

    public OnedRecognitionOptions setCode128MinConsistentLines(int i6) {
        this.code128MinConsistentLines = i6;
        return this;
    }

    public OnedRecognitionOptions setCode39MinCodeLength(int i6) {
        this.code39MinCodeLength = i6;
        return this;
    }

    public OnedRecognitionOptions setCode39MinConsistentLines(int i6) {
        this.code39MinConsistentLines = i6;
        return this;
    }

    public OnedRecognitionOptions setCode39UseCheckDigit(boolean z3) {
        this.code39UseCheckDigit = z3;
        return this;
    }

    public OnedRecognitionOptions setCode39UseExtendedMode(boolean z3) {
        this.code39UseExtendedMode = z3;
        return this;
    }

    public OnedRecognitionOptions setCode93MinCodeLength(int i6) {
        this.code93MinCodeLength = i6;
        return this;
    }

    public OnedRecognitionOptions setCode93MinConsistentLines(int i6) {
        this.code93MinConsistentLines = i6;
        return this;
    }

    public OnedRecognitionOptions setEan13UpcaMinConsistentLines(int i6) {
        this.ean13UpcaMinConsistentLines = i6;
        return this;
    }

    public OnedRecognitionOptions setEan8MinConsistentLines(int i6) {
        this.ean8MinConsistentLines = i6;
        return this;
    }

    public OnedRecognitionOptions setItfMinCodeLength(int i6) {
        this.itfMinCodeLength = i6;
        return this;
    }

    public OnedRecognitionOptions setItfMinConsistentLines(int i6) {
        this.itfMinConsistentLines = i6;
        return this;
    }

    public OnedRecognitionOptions setUpceMinConsistentLines(int i6) {
        this.upceMinConsistentLines = i6;
        return this;
    }
}
